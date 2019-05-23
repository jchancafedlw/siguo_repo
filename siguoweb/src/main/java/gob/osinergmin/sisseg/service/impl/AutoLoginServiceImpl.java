package gob.osinergmin.sisseg.service.impl;

import gob.osinergmin.sisseg.service.AutoLoginService;
import gob.osinergmin.sisseg.service.CrudServiceSisseg;

import java.math.BigDecimal;
import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.springframework.stereotype.Service;

@Service("autoLoginService")
public class AutoLoginServiceImpl implements AutoLoginService{
	
	@Inject
	private CrudServiceSisseg crudServiceSisseg;
	
	@SuppressWarnings("unchecked")
	@Override
	public String getKeyAplicationSec(Long idAplicacion){
		String keyAplicacion = null;
    	StringBuilder sqlNativeQuery = new StringBuilder();
    	sqlNativeQuery.append("SELECT GETKEYAPLC_SEC(?) FROM DUAL");
    	Query query = crudServiceSisseg.getEm().createNativeQuery(sqlNativeQuery.toString());
    	query.setParameter(1, idAplicacion);
    	List<Object[]> resultado = query.getResultList();
    	if(resultado != null && resultado.size() > 0){
    		Object objKeyAplication = resultado.get(0);
    		if(objKeyAplication != null){
    			keyAplicacion =((String)objKeyAplication);
    		}
    	}
		return keyAplicacion;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Long getIdUsuarioSec(String username) throws Exception{
		Long idUsuario = null;
		StringBuilder sqlNativeQuery = new StringBuilder();
    	sqlNativeQuery.append("SELECT GETIDUSUARIO_SEC(?) FROM DUAL");
    	Query query = crudServiceSisseg.getEm().createNativeQuery(sqlNativeQuery.toString());
    	query.setParameter(1, username);
    	List<Object[]> resultado = query.getResultList();
    	if(resultado != null && resultado.size() > 0){
    		Object objIdUsuario = resultado.get(0);
    		if(objIdUsuario != null){
    			idUsuario = ((BigDecimal)objIdUsuario).longValue();
    		}
    	}
		return idUsuario;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Long verificarAccesosSec(Long idUsuario, Long idAplicacion, Long idPagina) throws Exception{
		Long contador = null;
		StringBuilder sqlNativeQuery = new StringBuilder();
    	sqlNativeQuery.append("SELECT VERIFICARACCESOS_SEC(?,?,?) FROM DUAL");
    	Query query = crudServiceSisseg.getEm().createNativeQuery(sqlNativeQuery.toString());
    	query.setParameter(1, idUsuario);
    	query.setParameter(2, idAplicacion);
    	query.setParameter(3, idPagina);
    	List<Object[]> resultado = query.getResultList();
    	if(resultado != null && resultado.size() > 0){
    		Object objContador = resultado.get(0);
    		if(objContador != null){
    			contador = ((BigDecimal)objContador).longValue();
    		}
    	}
		return contador;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Long verificarPasswordSec(String username, String password) throws Exception{
		Long contador = null;
		StringBuilder sqlNativeQuery = new StringBuilder();
    	sqlNativeQuery.append("SELECT VERIFICARCONTRASENA_SEC(?,?) FROM DUAL");
    	Query query = crudServiceSisseg.getEm().createNativeQuery(sqlNativeQuery.toString());
    	query.setParameter(1, username);
    	query.setParameter(2, password);
    	List<Object[]> resultado = query.getResultList();
    	if(resultado != null && resultado.size() > 0){
    		Object objContador = resultado.get(0);
    		if(objContador != null){
    			contador = ((BigDecimal)objContador).longValue();
    		}
    	}
		return contador;
	}
	
}
