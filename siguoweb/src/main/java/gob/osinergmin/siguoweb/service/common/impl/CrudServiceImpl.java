package gob.osinergmin.siguoweb.service.common.impl;

import gob.osinergmin.siguoweb.service.common.CrudService;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository("crud")
public class CrudServiceImpl implements CrudService {

    private static final Logger LOG = LoggerFactory.getLogger(CrudServiceImpl.class);
    @PersistenceContext(unitName = "gob.osinergmin.siguoweb:default")
    private EntityManager em;

    @Override
    public EntityManager getEm() {
        return em;
    }

    public void setEm(EntityManager em) {
        this.em = em;
    }

    @Override
    public <T> T create(T t) {
        LOG.info("inserting " + t.getClass().getName());
        this.em.persist(t);
        this.em.flush();
        this.em.refresh(t);
        return t;
    }

    @Override
    public <T> T find(Object id, Class<T> type) {
        LOG.info("finding " + type.getName() + " by id=" + id.toString());
        return (T) this.em.find(type, id);
    }

    @Override
    public <T> T update(T t) {
        LOG.info("updating " + t.getClass().getName());
        this.em.merge(t);
        this.em.flush();
        this.em.refresh(t);
        return t;
    }

    @Override
    public void delete(Object t) {
        LOG.info("deleting " + t.getClass().getName());
        this.em.remove(t);
        this.em.flush();
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName) {
        LOG.info("finding by named query :" + namedQueryName);
        return this.em.createNamedQuery(namedQueryName).getResultList();
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName, Map<String, Object> parameters) {
        return this.findByNamedQuery(namedQueryName, parameters, 0);
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName, int resultLimit) {
        LOG.info("finding by named query :" + namedQueryName);
        return this.em.createNamedQuery(namedQueryName).setMaxResults(resultLimit).getResultList();
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName, Map<String, Object> parameters, int resultLimit) {
        LOG.info("finding by named query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);
        if(resultLimit > 0){
            query.setMaxResults(resultLimit);
        }
        if(parameters != null){
        	Set<Map.Entry<String, Object>> rawParameters = parameters.entrySet();
            for(Map.Entry<String, Object> entry : rawParameters){
                query.setParameter(entry.getKey(), entry.getValue());
            }
        }
        return query.getResultList();
    }
    
    @Override
    public List<Object> findByNativeQuery(String nativeQuery) {
        return this.findByNativeQuery(nativeQuery, null, 0);
    }

    @Override
    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters) {
        return this.findByNativeQuery(nativeQuery, parameters, 0);
    }
    
    @Override
    public List<Object> findByNamedNativeQuery(String namedNativeQueryName) {
    	Session session = ((Session)em.getDelegate());
        String nativeQuery = session.getNamedQuery(namedNativeQueryName).getQueryString();
        return this.findByNativeQuery(nativeQuery, null, 0);
    }
    
    @Override
    public List<Object> findByNamedNativeQuery(String namedNativeQueryName, Map<String, Object> parameters) {
    	Session session = ((Session)em.getDelegate());
        String nativeQuery = session.getNamedQuery(namedNativeQueryName).getQueryString();
        return this.findByNativeQuery(nativeQuery, parameters, 0);
    }

    @Override
    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters, int resultLimit) {
        LOG.info("finding by natived query :" + nativeQuery);
        Query query = this.em.createNativeQuery(nativeQuery);
        if(resultLimit > 0){
            query.setMaxResults(resultLimit);
        }
        if(parameters != null){
        	Set<Map.Entry<String, Object>> rawParameters = parameters.entrySet();
            for(Map.Entry<String, Object> entry : rawParameters){
                query.setParameter(entry.getKey(), entry.getValue());
            }
        }
        return query.getResultList();
    }
    
    @Override
    public Object findObjectByNamedQuery(String namedQueryName) {
        return this.findObjectByNamedQuery(namedQueryName, null);
    }

    @Override
    public Object findObjectByNamedQuery(String namedQueryName, Map<String, Object> parameters) {
        LOG.info("finding by findObjectByNamedQuery query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);
        if(parameters != null){
        	Set<Map.Entry<String, Object>> rawParameters = parameters.entrySet();
            for(Map.Entry<String, Object> entry : rawParameters){
                query.setParameter(entry.getKey(), entry.getValue());
            }
        }
        return query.getSingleResult();
    }
    
    @Override
    public Object findObjectByNativeQuery(String nativeQuery) {
        return this.findObjectByNativeQuery(nativeQuery, null);
    }
    
    @Override
    public Object findObjectByNativeQuery(String nativeQuery, Map<String, Object> parameters) {
        LOG.info("finding by findObjectByNativeQuery query :" + nativeQuery);
        Query query = this.em.createNativeQuery(nativeQuery);
        if(parameters != null){
        	Set<Map.Entry<String, Object>> rawParameters = parameters.entrySet();
            for(Map.Entry<String, Object> entry : rawParameters){
                query.setParameter(entry.getKey(), entry.getValue());
            }
        }
        return query.getSingleResult();
    }
    
    @Override
    public List<Object> findByNamedQuery(String namedQueryName, Map<String, Object> parameters, Integer startIndex, Integer resultsLimit, String sortFieldName, String sortType) {
        LOG.info("finding by named query :" + namedQueryName);
        Session session = ((Session)em.getDelegate());
        //para colocar los criterios para mostrar en un determinado orden los resultados
        String stringQuery = session.getNamedQuery(namedQueryName).getQueryString();
        if(sortFieldName != null && !sortFieldName.equals("")){
        	stringQuery = stringQuery + " ORDER BY ";
        	if(sortType != null && !sortType.equals("")){
        		Pattern pattern = Pattern.compile(",");
        		String[] fields = pattern.split(sortFieldName);
        		for(int i=0; i<fields.length; i++){
        			stringQuery = stringQuery + fields[i].trim() + " " + sortType + ", ";
        		}
        		stringQuery = stringQuery.substring(0, stringQuery.length() - 2);
        	}else{
        		stringQuery = stringQuery + sortFieldName;
        	}
        }
        LOG.info("stringQuery :" + stringQuery);
        //para indicar el índice del primer registro que se mostrar y el máximo de estos
        Query query = this.em.createQuery(stringQuery);
        if(startIndex != null && startIndex.intValue() >= 0){
        	query.setFirstResult(startIndex.intValue());
        }
        if(resultsLimit != null && resultsLimit.intValue() > 0){
            query.setMaxResults(resultsLimit.intValue());
        }
        //para colocar los parámetros de ejecución del query
        if(parameters != null){
	        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
	        for (Entry<String, Object> entry : rawParameters) {
	        	query.setParameter(entry.getKey(), entry.getValue());
	        }
        }
        return query.getResultList(); 
    }
    
    @Override
    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters, Integer startIndex, Integer resultsLimit) {
    	LOG.info("finding by natived query :" + nativeQuery);
        //para indicar el índice del primer registro que se mostrar y el máximo de estos
        Query query = this.em.createNativeQuery(nativeQuery);
        if(startIndex != null && startIndex.intValue() >= 0){
        	query.setFirstResult(startIndex.intValue());
        }
        if(resultsLimit != null && resultsLimit.intValue() > 0){
            query.setMaxResults(resultsLimit.intValue());
        }
        //para colocar los parámetros de ejecución del query
        if(parameters != null){
	        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
	        for (Entry<String, Object> entry : rawParameters) {
	        	query.setParameter(entry.getKey(), entry.getValue());
	        }
        }
        return query.getResultList(); 
    }
    
    @Override
    public int executeByNamedQuery(String namedQueryName, Map<String, Object> parameters) {
    	Set<Map.Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("executing by executeByNamedQuery query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);
        for(Map.Entry<String, Object> entry : rawParameters){
            query.setParameter(entry.getKey(), entry.getValue());
        }
        return query.executeUpdate();
    }
    
}
