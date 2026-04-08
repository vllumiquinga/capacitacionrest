package ec.fin.bce.sef.dao;

import java.io.Serializable;

import ec.fin.bce.sef.modelo.SefControle;
import ec.fin.bce.sef.util.Constantes;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class ParametroDao extends GenericoDao<SefControle, Serializable> {

    @PersistenceContext(unitName = Constantes.UNIDAD_PERSISTENCIA)
    protected EntityManager em;

    public ParametroDao() {
        super(SefControle.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return this.em;
    }

}
