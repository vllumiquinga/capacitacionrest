package ec.fin.bce.sef.dao;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.fin.bce.sef.dto.ConsultaFormularioDto;
import ec.fin.bce.sef.dto.InformacionFormularioDto;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.SefDetalleFormulario;
import ec.fin.bce.sef.util.Constantes;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Stateless
public class DetalleFormularioDao extends GenericoDao<SefDetalleFormulario, Serializable> {

    @PersistenceContext(unitName = Constantes.UNIDAD_PERSISTENCIA)
    protected EntityManager em;

    public DetalleFormularioDao() {
        super(SefDetalleFormulario.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return this.em;
    }

    public List<InformacionFormularioDto> obtenerDetallesFormulario(ConsultaFormularioDto consulta) {

        CriteriaBuilder cb = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<Tuple> cq = cb.createQuery(Tuple.class);
        Root<SefDetalleFormulario> detalleFormulario = cq.from(SefDetalleFormulario.class);
        detalleFormulario.alias("df");
        Join formulario = detalleFormulario.join("sefFormulario", JoinType.INNER);
        formulario.alias("f");
        Join especie = detalleFormulario.join("sefEspecie", JoinType.INNER);
        especie.alias("e");
        Join usuario = formulario.join("sefUsuario1", JoinType.INNER);
        usuario.alias("us");
        Join tenedorInstitucion = usuario.join("sefTenedor", JoinType.INNER);
        tenedorInstitucion.alias("ins");
        Join tenedorFormulario = formulario.join("sefTenedor", JoinType.INNER);

        cq.multiselect(formulario.get("id").get("numFormulario"), tenedorFormulario.get("ciTenedor"),
                formulario.get(Constantes.FECHA_RECEPCION_BCE), detalleFormulario.get("qtxEspecie"),
                detalleFormulario.get("codEstado"),
                tenedorFormulario.get("tipIdentificacion"), especie.get("nomEspecie"),
                tenedorInstitucion.get("nomTenedor"));

        Predicate[] predicates = this.obtenerPedicadosConsulta(cb, consulta, formulario, tenedorFormulario)
                .toArray(new Predicate[0]);
        cq.where(predicates);
        cq.orderBy(cb.desc(formulario.get(Constantes.FECHA_RECEPCION_BCE)));

        Query q = getEntityManager().createQuery(cq);
        List<Tuple> resultados = q.getResultList();
        if (resultados == null || resultados.isEmpty()) {
            throw new SefException("Con los criterios enviados no existen datos");
        }
        return resultados.stream()
                .map(t -> new InformacionFormularioDto(t.get(0, String.class), t.get(1, String.class),
                        t.get(2, LocalDate.class),
                        t.get(3, BigDecimal.class), t.get(4, String.class), t.get(5, String.class),
                        t.get(6, String.class),
                        t.get(7, String.class)))
                .toList();
    }

    private List<Predicate> obtenerPedicadosConsulta(CriteriaBuilder cb, ConsultaFormularioDto consulta,
            Join formulario,
            Join tenedorFormulario) {

        LocalDate fechaLimite = LocalDate.now().minusYears(consulta.getAniosVigencia());
        LocalDate hoy = LocalDate.now();

        List<Predicate> where = new ArrayList<>();
        where.add(cb.equal(tenedorFormulario.get("ciTenedor"), consulta.getIdentificacion()));
        where.add(cb.greaterThanOrEqualTo(formulario.get(Constantes.FECHA_RECEPCION_BCE), consulta.getFechaCorte()));
        where.add(cb.between(formulario.get(Constantes.FECHA_RECEPCION_BCE), fechaLimite, hoy));
        where.add(cb.equal(tenedorFormulario.get("tipIdentificacion"), consulta.getTipoIdentificacion()));

        if (consulta.getNumeroFormulario() != null && !consulta.getNumeroFormulario().trim().isEmpty()) {
            where.add(cb.equal(formulario.get("id").get("numFormulario"), consulta.getNumeroFormulario()));
        }

        return where;
    }

}
