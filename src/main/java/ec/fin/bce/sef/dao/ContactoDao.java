package ec.fin.bce.sef.dao;

import java.io.Serializable;
import java.util.List;
import ec.fin.bce.sef.dto.ConsultaContactoDto;
import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.util.Constantes;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class ContactoDao extends GenericoDao<Contacto, Serializable> {

    @PersistenceContext(unitName = Constantes.UNIDAD_PERSISTENCIA)
    protected EntityManager em;

    public ContactoDao() {
        super(Contacto.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return this.em;
    }

    /**
     * Busca contactos que coincidan parcialmente con correo o apellido.
     * 
     * @param consulta DTO con filtros
     * @return Lista de contactos
     */
    public List<Contacto> buscarPorFiltros(ConsultaContactoDto consulta) {
        StringBuilder jpql = new StringBuilder("SELECT c FROM Contacto c WHERE 1=1 ");

        if (consulta.getCorreo() != null && !consulta.getCorreo().isBlank()) {
            jpql.append("AND LOWER(c.correo) LIKE LOWER(:correo) ");
        }
        if (consulta.getApellidos() != null && !consulta.getApellidos().isBlank()) {
            jpql.append("AND LOWER(c.apellido) LIKE LOWER(:apellidos) ");
        }

        var query = em.createQuery(jpql.toString(), Contacto.class);

        if (consulta.getCorreo() != null && !consulta.getCorreo().isBlank()) {
            query.setParameter("correo", "%" + consulta.getCorreo().trim() + "%");
        }
        if (consulta.getApellidos() != null && !consulta.getApellidos().isBlank()) {
            query.setParameter("apellidos", "%" + consulta.getApellidos().trim() + "%");
        }

        return query.getResultList();
    }
}
