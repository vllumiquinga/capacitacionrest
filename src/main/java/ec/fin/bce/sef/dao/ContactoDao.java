package ec.fin.bce.sef.dao;

import java.io.Serializable;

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
}
