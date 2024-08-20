package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.GenericDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

public class GenericController {
	
	protected void assertNotNull(Object param, String message){
		if( param == null ){
			throw new BusinessException(message);
		}
	}
	
	protected void assertNotBlank(String param, String message){
		if( StringUtils.isBlank(param) ){
			throw new BusinessException(message);
		}
	}
	
	protected void assertNotEmpty(Collection<?> param, String message){
		if( param == null || param.isEmpty() ){
			throw new BusinessException(message);
		}
	}
	
	protected void assertFalse(boolean param, String message){
		if( param ){
			throw new BusinessException(message);
		}
	}
	
    protected UsuarioDTO getUserFromSession(HttpServletRequest request){
    	UsuarioDTO usuarioDto = new UsuarioDTO();
        usuarioDto.setCodigo(getUserLoginFromSession(request));
    	usuarioDto.setTerminal(getUserTerminalFromSession());
    	return usuarioDto;
    }
    
    protected String getUserLoginFromSession(HttpServletRequest request){
        return Constantes.getUsuario(request);
    }

    protected String getUserTerminalFromSession(){
        try {
			return Inet4Address.getLocalHost().getHostAddress().toString();
		} catch (UnknownHostException e) {
			return null;
		}
    }
    
    protected void setAuditoria(HttpServletRequest request, boolean update, GenericDTO dto){
        if ( update ) {
            dto.setUsuarioActualizacion(getUserLoginFromSession(request));
            dto.setFechaActualizacion(new Date());
            dto.setIpActualizacion(getUserTerminalFromSession());
            dto.setUsuarioCreacion(getUserLoginFromSession(request));//AFC
            dto.setIpCreacion(getUserTerminalFromSession());//AFC
            dto.setFechaCreacion(new Date());
        } else {
            dto.setUsuarioCreacion(getUserLoginFromSession(request));
            dto.setFechaCreacion(new Date());
            dto.setIpCreacion(getUserTerminalFromSession());
        }
    }
    
    protected void responseSaveSucess(Map<String, Object> response, boolean update){
    	String message = update? ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE: ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE;
    	
    	response.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
		response.put(ConstantesWeb.VV_MENSAJE, message);
    }
    
    protected void responseErrorOnSave(Map<String, Object> response, boolean update){
    	String message = update? ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE: ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
    	
    	response.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
		response.put(ConstantesWeb.VV_MENSAJE, message);
    }
}
