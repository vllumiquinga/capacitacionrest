package ec.fin.bce.sef.dao;

import java.io.Serializable;

import ec.fin.bce.sef.modelo.AdfAcreencia;
import ec.fin.bce.sef.util.Constantes;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class AcreenciaDao extends GenericoDao<AdfAcreencia, Serializable> {

    @PersistenceContext(unitName = Constantes.UNIDAD_PERSISTENCIA)
    protected EntityManager em;

    public AcreenciaDao() {
        super(AdfAcreencia.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return this.em;
    }

}
