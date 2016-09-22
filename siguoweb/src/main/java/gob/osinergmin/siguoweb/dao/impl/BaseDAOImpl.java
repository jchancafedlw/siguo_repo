/**
* Resumen
* Objeto			: BaseDAOImpl.java
* Descripción		: Clase BaseDAOImpl que contiene los métodos para hacer consultas..
* PR de Creación	: OSINE_SFS-598-RSIS24.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.dao.impl;
import gob.osinergmin.siguoweb.dao.BaseDAO;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class BaseDAOImpl implements BaseDAO{
	
	private static final Logger LOG = LoggerFactory.getLogger(BaseDAOImpl.class);

	@PersistenceContext(unitName = "gob.osinergmin.siguoweb:default")
    private EntityManager em; 
	
	 public EntityManager getEm() {
        return em;
    }

    public void setEm(EntityManager em) {
        this.em = em;
    }

    public <T> T create(T t) {
        LOG.info("inserting " + t.getClass().getName());
        this.em.persist(t);
        this.em.flush();
        this.em.refresh(t);
        return t;
    }

    public <T> T find(Object id, Class<T> type) {
        LOG.info("finding " + type.getName() + " by id=" + id.toString());
        return (T) this.em.find(type, id);
    }


    public void delete(Object t) {
        LOG.info("deleting " + t.getClass().getName());
//        Object ref = this.em.getReference(t.getClass(), t);
        this.em.remove(t);
    }
    
    @Transactional
    public void deleteAll( Object t ) {
	LOG.info("deleting " + t.getClass().getName());
	this.em.remove(em.merge(t));
    }
    
    public <T> T deleteCompuesto(Class<T> type,Object o) {
        LOG.info("deleting clave compuesta" + type.getClass().getName());
        Object ref = this.em.find(type, o);
        this.em.remove(ref);  
        //this.em.flush();
        return null;     
    }
   
    public <T> T update(T t) {
        LOG.info("updating " + t.getClass().getName());
        return (T) this.em.merge(t);
        
    }

    public List<Object> findByNamedQuery(String namedQueryName) {
        LOG.info("finding by named query :" + namedQueryName);
        return this.em.createNamedQuery(namedQueryName).getResultList();
    }

    public List<Object> findByNamedQuery(String namedQueryName,
            Map<String, Object> parameters) {

        return findByNamedQuery(namedQueryName, parameters, 0);
    }

    public List<Object> findByNamedQuery(String namedQueryName, int resultLimit) {
        LOG.info("finding by named query :" + namedQueryName);
        return this.em.createNamedQuery(namedQueryName).
                setMaxResults(resultLimit).
                getResultList();
    }

    public List<Object> findByNamedQuery(String namedQueryName,
            Map<String, Object> parameters, int resultLimit) {
        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("finding by named query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);
        if (resultLimit > 0) {
            query.setMaxResults(resultLimit);
        }
        for (Entry<String, Object> entry : rawParameters) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        return query.getResultList();
    }

    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters) {
        return findByNativeQuery(nativeQuery, parameters, 0);
    }

    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters, int resultLimit) {
        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("finding by natived query :" + nativeQuery);
        Query query = this.em.createNativeQuery(nativeQuery);
        if (resultLimit > 0) {
            query.setMaxResults(resultLimit);
        }
        for (Entry<String, Object> entry : rawParameters) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        return query.getResultList();
    }
    
    public Integer actualizarByNamedQuery(String namedQueryName,
            Map<String, Object> parameters) {
        Integer registrosActualizados=new Integer(0);
	Set<Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("actualizando by named query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);       
        for (Entry<String, Object> entry : rawParameters) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        registrosActualizados =query.executeUpdate();
        return registrosActualizados;
    }
	
}
