package gob.osinergmin.siguoweb.service.common;

import java.util.List;
import java.util.Map;
import javax.persistence.EntityManager;

public interface CrudService {

    EntityManager getEm();

    <T> T create(T t);

    <T> T find(Object id, Class<T> type);

    <T> T update(T t);

    void delete(Object t);

    List findByNamedQuery(String queryName);

    List findByNamedQuery(String queryName, int resultLimit);

    List findByNamedQuery(String namedQueryName, Map<String, Object> parameters);

    List findByNamedQuery(String namedQueryName, Map<String, Object> parameters, int resultLimit);

    List findByNativeQuery(String nativeQuery);
    
    List findByNativeQuery(String nativeQuery, Map<String, Object> parameters);
    
    List findByNamedNativeQuery(String namedNativeQueryName);
    
    List findByNamedNativeQuery(String namedNativeQueryName, Map<String, Object> parameters);
    
    Object findObjectByNamedQuery(String namedQueryName);
    
    Object findObjectByNamedQuery(String namedQueryName, Map<String, Object> parameters);

    Object findObjectByNativeQuery(String nativeQuery);
    
    Object findObjectByNativeQuery(String nativeQuery, Map<String, Object> parameters);
    
    List<Object> findByNativeQuery(String nativeQuery, Map<String, Object> parameters, int resultLimit);
    
    List findByNamedQuery(String namedQueryName, Map<String, Object> parameters, Integer startIndex, Integer resultsLimit, String sortFieldName, String sortType);
    
    List findByNativeQuery(String nativeQuery, Map<String, Object> parameters, Integer startIndex, Integer resultsLimit);
    
    int executeByNamedQuery(String namedQueryName, Map<String, Object> parameters);
    
}
