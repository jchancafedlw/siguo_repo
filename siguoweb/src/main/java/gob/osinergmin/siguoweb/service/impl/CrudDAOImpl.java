package gob.osinergmin.siguoweb.service.impl;

 

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.service.CrudDAO;

/**
 * @author Julio Piro
 */
@Repository("crudDAO")
public class CrudDAOImpl implements CrudDAO {

    private static final Logger LOG = LoggerFactory.getLogger(CrudDAOImpl.class);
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
        LOG.info("CrudDAOImpl - create - Inicio");
        LOG.info("inserting " + t.getClass().getName());
        this.em.persist(t);
        this.em.flush();
        this.em.refresh(t);
        LOG.info("CrudDAOImpl - create - Fin");
        return t;
    }

    @Override
    public <T> T find(Object id, Class<T> type) {
        LOG.info("CrudDAOImpl - find - Inicio");
        LOG.info("finding " + type.getName() + " by id=" + id.toString());
        return (T) this.em.find(type, id);
    }

    @Override
    public void delete(Object t) {
        LOG.info("CrudDAOImpl - delete - Inicio");
        LOG.info("deleting " + t.getClass().getName());
//        Object ref = this.em.getReference(t.getClass(), t);
        this.em.remove(t);
    }

    @Transactional
    public void deleteAll(Object t) {
        LOG.info("CrudDAOImpl - deleteAll - Inicio");
        LOG.info("deleting " + t.getClass().getName());
        this.em.remove(em.merge(t));
    }

    @Override
    public <T> T deleteCompuesto(Class<T> type, Object o) {
        LOG.info("CrudDAOImpl - deleteCompuesto - Inicio");
        LOG.info("deleting clave compuesta" + type.getClass().getName());
        Object ref = this.em.find(type, o);
        this.em.remove(ref);
        //this.em.flush();
        LOG.info("CrudDAOImpl - deleteCompuesto - Fin");
        return null;
    }

    @Override
    public <T> T update(T t) {
         LOG.info("CrudDAOImpl - update - Inicio");
        LOG.info("updating " + t.getClass().getName());
        return (T) this.em.merge(t);

    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName) {  
        LOG.info("CrudDAOImpl - findByNamedQuery - Inicio");     
        LOG.info("finding by named query :" + namedQueryName);
        return this.em.createNamedQuery(namedQueryName).getResultList();
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName,
            Map<String, Object> parameters) {
        LOG.info("CrudDAOImpl - findByNamedQuery - Inicio");
        return findByNamedQuery(namedQueryName, parameters, 0);
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName, int resultLimit) {
         LOG.info("CrudDAOImpl - findByNamedQuery - Inicio");   
        LOG.info("finding by named query :" + namedQueryName);
        return this.em.createNamedQuery(namedQueryName).
                setMaxResults(resultLimit).
                getResultList();
    }

    @Override
    public List<Object> findByNamedQuery(String namedQueryName,
            Map<String, Object> parameters, int resultLimit) {
         LOG.info("CrudDAOImpl - findByNamedQuery - Inicio");   
        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("finding by named query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);
        if (resultLimit > 0) {
            query.setMaxResults(resultLimit);
        }
        for (Entry<String, Object> entry : rawParameters) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
         LOG.info("CrudDAOImpl - findByNamedQuery - Fin");  
        return query.getResultList();
    }

    @Override
    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters) {
        LOG.info("CrudDAOImpl - findByNativeQuery - Inicio");  
        return findByNativeQuery(nativeQuery, parameters, 0);
    }

    @Override
    public List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters, int resultLimit) {
        LOG.info("CrudDAOImpl - findByNativeQuery - Inicio");  
        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("finding by natived query :" + nativeQuery);
        Query query = this.em.createNativeQuery(nativeQuery);
        if (resultLimit > 0) {
            query.setMaxResults(resultLimit);
        }
        for (Entry<String, Object> entry : rawParameters) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        LOG.info("CrudDAOImpl - findByNativeQuery - Fin"); 
        return query.getResultList();
    }

    @Override
    public Integer actualizarByNamedQuery(String namedQueryName,
            Map<String, Object> parameters) {
         LOG.info("CrudDAOImpl - actualizarByNamedQuery - Inicio"); 
        Integer registrosActualizados = new Integer(0);
        Set<Entry<String, Object>> rawParameters = parameters.entrySet();
        LOG.info("actualizando by named query :" + namedQueryName);
        Query query = this.em.createNamedQuery(namedQueryName);
        for (Entry<String, Object> entry : rawParameters) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        registrosActualizados = query.executeUpdate();
        LOG.info("CrudDAOImpl - actualizarByNamedQuery - Fin");
        return registrosActualizados;
    }

    @Override
    public Long findSequence(String sequence) {
         LOG.info("CrudDAOImpl - findSequence - Inicio"); 
        Long resultado = new Long(0);
        BigDecimal consulta;
        Query query = this.em.createNativeQuery("select " + sequence + ".NEXTVAL from dual");
        consulta = (BigDecimal) query.getSingleResult();
        resultado = consulta.longValue();
        LOG.info("Seq: " + resultado);
        LOG.info("CrudDAOImpl - findSequence - Fin");
        return resultado;

    }
    
    @Override
    public List<Object> findByNamedQuery(String namedQueryName, Map<String, Object> parameters, Integer startIndex, Integer resultsLimit, String sortFieldName, String sortType) {
    	LOG.info("CrudDAOImpl - findByNamedQuery - Inicio"); 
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
        //para indicar el óndice del primer registro que se mostrar y el máximo de estos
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
        LOG.info("CrudDAOImpl - findByNamedQuery - Fin"); 
        return query.getResultList(); 
    }
    
}
