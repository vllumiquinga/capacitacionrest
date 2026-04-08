package ec.fin.bce.sef.dao;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

import ec.fin.bce.sef.dto.TipoIdentificacionDto;
import ec.fin.bce.sef.enums.EnumTipoIdentificacionSef;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.SefTipoIdentificacion;
import ec.fin.bce.sef.util.Constantes;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class TipoIdentificacionDao extends GenericoDao<SefTipoIdentificacion, Serializable> {

    @PersistenceContext(unitName = Constantes.UNIDAD_PERSISTENCIA)
    protected EntityManager em;

    public TipoIdentificacionDao() {
        super(SefTipoIdentificacion.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return this.em;
    }

    public List<TipoIdentificacionDto> obtenerTodosLosTiposIdentificacion() {

        try {            
            return EnumTipoIdentificacionSef.tiposValidosConsulta().stream().map(EnumTipoIdentificacionSef::toDto)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new SefException(e.getMessage());
        }

    }

}
