package gob.osinergmin.siguoweb.service;

import java.util.List;
import java.util.Map;
import javax.persistence.EntityManager;

/**
 * Clase dao generica.
 * @author Erick Ortiz
 * @version 1.0
 */
public interface CrudService {

	EntityManager getEm();

	<T> T create(T t);

	<T> T find(Object id, Class<T> type);

	<T> T update(T t);

	void delete(Object t);
	void deleteAll( Object t );

	<T> T deleteCompuesto(Class<T> type, Object o);

	List findByNamedQuery(String queryName);

	List findByNamedQuery(String queryName, int resultLimit);

	List findByNamedQuery(String namedQueryName, Map<String, Object> parameters);

	List findByNamedQuery(String namedQueryName,
			Map<String, Object> parameters, int resultLimit);

	List findByNativeQuery(String nativeQuery, Map<String, Object> parameters);

	List<Object> findByNativeQuery(String nativeQuery,
			Map<String, Object> parameters, int resultLimit);

	Integer actualizarByNamedQuery(String namedQueryName,
			Map<String, Object> parameters);
	
	void create(List<?> domains);

	Object findByNamedQuerySingleResult(String namedQueryName, Map<String, Object> parameters);
	Object findByNamedQuerySingleResult(String namedQueryName);
	<T> void merge(T t);
}
