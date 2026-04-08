package ec.fin.bce.sef.dao;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

import ec.fin.bce.sef.exception.CatalogoErrores;
import ec.fin.bce.sef.exception.SefException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

/**
 * @date 31 oct 2025
 * @author rllumiquinga
 * 
 */
public abstract class GenericoDao<T, I extends Serializable> {

    Logger logger = Logger.getLogger(GenericoDao.class.getName());

    private final Class<T> entityClass;

    /**
     * Constructor
     *
     * @param entidad
     */
    protected GenericoDao(final Class<T> entidad) {
        this.entityClass = entidad;
    }

    protected abstract EntityManager getEntityManager();

    public void create(T entity) throws SefException {
        try {
            getEntityManager().persist(entity);
            getEntityManager().flush();
        } catch (Exception e) {
            throw new SefException(CatalogoErrores.ERROR_AL_INSERTAR_REGISTRO + ". " + e.getMessage(), e);
        }

    }

    public T merge(T entity) throws SefException {
        try {
            return getEntityManager().merge(entity);
        } catch (Exception ex) {
            throw new SefException(CatalogoErrores.ERROR_AL_ACTUALIZAR_REGISTRO.getMensajeError(), ex);
        }

    }

    public void edit(T entity) throws SefException {
        try {
            getEntityManager().merge(entity);
            getEntityManager().flush();
        } catch (ConstraintViolationException ex) {
            Set<ConstraintViolation<?>> lista = ex.getConstraintViolations();
            String error = "";
            for (ConstraintViolation c : lista) {
                error = c.getInvalidValue() != null ? (String) c.getInvalidValue() + " " : "";
                error += c.getMessage() != null ? c.getMessage() + " " : "";
                error += c.getMessageTemplate() != null ? c.getMessageTemplate() : "";
            }
            throw new SefException(CatalogoErrores.ERROR_AL_ACTUALIZAR_REGISTRO.getMensajeError() + error, ex);
        } catch (Exception ex) {
            throw new SefException(CatalogoErrores.ERROR_AL_ACTUALIZAR_REGISTRO.getMensajeError(), ex);
        }
    }
    
    public Boolean remove(T entity) throws SefException {
        try {
            getEntityManager().remove(getEntityManager().merge(entity));
            getEntityManager().flush();
            return Boolean.TRUE;
        } catch (Exception ex) {
            throw new SefException(CatalogoErrores.ERROR_AL_BORRAR_REGISTRO.getMensajeError(), ex);
        }
    }

    public T find(I id) throws SefException {
        T t = getEntityManager().find(entityClass, id);
        if (t == null) {
            throw new SefException("El objeto " + entityClass.getSimpleName() + " - " + id + " no existe.");
        }
        return t;
    }

    public List<T> findAll() {
        CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        return getEntityManager().createQuery(cq).getResultList();
    }

    public T findByCampo(String campo, Object value) {
        CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        Root<T> rt = cq.from(entityClass);
        CriteriaBuilder builder = getEntityManager().getCriteriaBuilder();
        cq.select(rt);
        cq.where(builder.equal(rt.get(campo), value));
        Query q = getEntityManager().createQuery(cq);
        return (T) q.getResultList();
    }

    public T findByVariosCampo(Map<String, Object> filtros) throws SefException {
        try {
            CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
            Root<T> rt = cq.from(entityClass);
            CriteriaBuilder builder = getEntityManager().getCriteriaBuilder();
            cq.select(rt);

            List<Predicate> predicates = new ArrayList<>(filtros.size());
            for (Map.Entry<String, Object> entry : filtros.entrySet()) {
                predicates.add(builder.equal(rt.get(entry.getKey()), entry.getValue()));
            }
            cq.where(predicates.toArray(new Predicate[predicates.size()]));
            Query q = getEntityManager().createQuery(cq);
            return (T) q.getSingleResult();
        } catch (NoResultException ex) {
            throw new SefException(CatalogoErrores.ERROR_ELEMENTO_NO_ENCONTRADO.getMensajeError(), ex);
        } catch (NonUniqueResultException ex) {
            throw new SefException(CatalogoErrores.ERROR_VARIOS_RESULTADOS.getMensajeError(), ex);
        }

    }

    public int count() {
        CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        Root<T> rt = cq.from(entityClass);
        cq.select(getEntityManager().getCriteriaBuilder().count(rt));
        Query q = getEntityManager().createQuery(cq);
        return ((Long) q.getSingleResult()).intValue();
    }

}
