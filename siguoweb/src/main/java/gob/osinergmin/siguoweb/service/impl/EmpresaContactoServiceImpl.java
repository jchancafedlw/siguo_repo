/**
* Resumen
* Objeto			: EmpresaContactoService.java
* Descripción		: Objeto con la implementación del servicio de Contactos de la Empresa.
* PR de Creación	: 
* Autor				: 
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* SFS-598			24/08/2016		Daniel Cuse					Se crea el método listarDatosContactoTipoRepresentante()
* 																que lista Datos de Contacto por tipo de Contacto.
*/
package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.EmpresaContactoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.in.EditarEmpresaContactoUSInRO;
import gob.osinergmin.mdicommon.domain.in.EliminarEmpresaContactoUSInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarEmpresaContactoUSInRO;
import gob.osinergmin.mdicommon.domain.out.EditarEmpresaContactoUSOutRO;
import gob.osinergmin.mdicommon.domain.out.EliminarEmpresaContactoUSOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarEmpresaContactoUSOutRO;
import gob.osinergmin.mdicommon.remote.EmpresaContactoEndpoint;
import gob.osinergmin.siguoweb.domain.MdiEmpresaContacto;
import gob.osinergmin.siguoweb.domain.builder.EmpresaContactoBuilder;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.EmpresaContactoService;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaContactoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.EmpresaContactoException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
@Service
public class EmpresaContactoServiceImpl implements EmpresaContactoService{
	private static final Logger LOG = LoggerFactory.getLogger(EmpresaContactoServiceImpl.class);

	@Inject
	private EmpresaContactoEndpoint empresaContactoEndpoint;
	
	@Inject
	private CrudService crudService;
	
	@Override
	public Long crearEmpresaContacto(EmpresaContactoViewDTO contacto, UsuarioViewDTO usuario) throws EmpresaContactoException {
		Long idEmpresaContacto = null;
		try{
			LOG.info("inicio crearEmpresaContacto");
			GuardarEmpresaContactoUSOutRO response = null;
			GuardarEmpresaContactoUSInRO request = new GuardarEmpresaContactoUSInRO();
			request.setContacto(EmpresaContactoWSBuilder.getEmpresContactoDTO(contacto));
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = empresaContactoEndpoint.guardarEmpresaContactoUS(request);
			
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdEmpresaContacto()!=null){
				idEmpresaContacto = response.getIdEmpresaContacto();
			}else{
				throw new EmpresaContactoException("Error al consumir web service crearEmpresaContacto "+response.getMensaje());
			}				
			LOG.info("fin crearEmpresaContacto");			
		}catch(EmpresaContactoException ex){
			LOG.error("error crearEmpresaContacto", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error crearEmpresaContacto", ex);
			throw new EmpresaContactoException(ex);
		}
		return idEmpresaContacto;		
	}

	@Override
	public Long editarEmpresaContacto(EmpresaContactoViewDTO contacto,
			UsuarioViewDTO usuario) throws EmpresaContactoException {
		Long idEmpresaContacto = null;
		try{
			LOG.info("inicio editarEmpresaContacto");
			EditarEmpresaContactoUSOutRO response = null;
			EditarEmpresaContactoUSInRO request = new EditarEmpresaContactoUSInRO();
			request.setContacto(EmpresaContactoWSBuilder.getEmpresContactoDTO(contacto));
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = empresaContactoEndpoint.editarEmpresaContactoUS(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdEmpresaContacto()!=null){
				idEmpresaContacto = response.getIdEmpresaContacto();
			}else{
				throw new EmpresaContactoException("Error al consumir web service editarEmpresaContacto "+response.getMensaje());
			}				
			LOG.info("fin editarEmpresaContacto");			
		}catch(EmpresaContactoException ex){
			LOG.error("error editarEmpresaContacto", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error editarEmpresaContacto", ex);
			throw new EmpresaContactoException(ex);
		}
		return idEmpresaContacto;	
	}

	@Override
	public Long eliminarEmpresaContacto(Long idEmpresaContacto,
			UsuarioViewDTO usuario) throws EmpresaContactoException {
		Long idEmpresaContactoReturn = null;
		try{
			LOG.info("inicio eliminarEmpresaContacto");
			EliminarEmpresaContactoUSOutRO response = null;
			EliminarEmpresaContactoUSInRO request = new EliminarEmpresaContactoUSInRO();			
			request.setIdEmpresaContacto(idEmpresaContacto);	
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = empresaContactoEndpoint.eliminarEmpresaContactoUS(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdEmpresaContacto()!=null){
				idEmpresaContactoReturn = response.getIdEmpresaContacto();
			}else{
				throw new EmpresaContactoException("Error al consumir web service eliminarEmpresaContacto "+response.getMensaje());
			}				
			LOG.info("fin eliminarEmpresaContacto");			
		}catch(EmpresaContactoException ex){
			LOG.error("error eliminarEmpresaContacto", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error eliminarEmpresaContacto", ex);
			throw new EmpresaContactoException(ex);
		}
		return idEmpresaContactoReturn;	
	}

	@Override
	@Transactional(readOnly=true)
	public List<EmpresaContactoDTO> listarDatosContacto(Long idUnidadSupervisada)
			throws EmpresaContactoException {
		LOG.info("Inicio listarDatosContacto");
		List<EmpresaContactoDTO> retorno =new ArrayList<EmpresaContactoDTO>();
		try{
		
		Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("idUnidadSupervisada",idUnidadSupervisada);
        
        
		List<MdiEmpresaContacto> listaMdiEmpresaContacto = new ArrayList<MdiEmpresaContacto>();
		listaMdiEmpresaContacto = crudService.findByNamedQuery("MdiEmpresaContacto.findByIdUnidadSupervisada", parameters);
		retorno=EmpresaContactoBuilder.getListEmpresaContactoDTO(listaMdiEmpresaContacto);
		LOG.info("Fin listarDatosContacto");
		}catch(Exception ex){
			LOG.error("error listarDatosContacto", ex);
			throw new EmpresaContactoException(ex);
		}
		     
		return retorno;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	public Map<String, Object> gabarEmpresaContacto(EmpresaContactoDTO empresaContactoDTO, UsuarioDTO usuario) throws EmpresaContactoException{
		LOG.info("Inicio gabarEmpresaContacto");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			MdiEmpresaContacto registro = EmpresaContactoBuilder.getMdiEmpresaContacto(empresaContactoDTO);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
        	crudService.create(registro);
        	
			retorno.put("DatosContacto",EmpresaContactoBuilder.getDatosContactoDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
			LOG.info("Fin gabarEmpresaContacto");
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
        	LOG.error("error gabarEmpresaContacto",ex);
        }
		return retorno;
		
		
	}
	
	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	public Map<String, Object> actualizarEmpresaContacto(EmpresaContactoDTO empresaContactoDTO, UsuarioDTO usuario) throws EmpresaContactoException{
		LOG.info("Inicio editarEmpresaContacto");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			MdiEmpresaContacto registro = EmpresaContactoBuilder.getMdiEmpresaContacto(empresaContactoDTO);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_ACTIVO);
        	crudService.update(registro);
        	
			retorno.put("DatosContacto",EmpresaContactoBuilder.getDatosContactoDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
			LOG.info("Fin editarEmpresaContacto");
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
        	LOG.error("error editarEmpresaContacto",ex);
        }
		return retorno;
		
		
	}	
	
	@Override
	@SuppressWarnings("unchecked")
	@Transactional
	
	public Map<String, Object> eliminarEmpresaContacto(EmpresaContactoDTO empresaContactoDTO,
			UsuarioDTO usuario) throws EmpresaContactoException {
		LOG.info("Inicio eliminarEmpresaContacto");
		Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			MdiEmpresaContacto registro = crudService.find(empresaContactoDTO.getIdEmpresaContacto(), MdiEmpresaContacto.class);
        	registro.setDatosAuditoria(usuario);
        	registro.setEstado(Constantes.CONSTANTE_INACTIVO);
        	crudService.update(registro);
			retorno.put("DatosContacto",EmpresaContactoBuilder.getDatosContactoDTO(registro));
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
		LOG.info("Fin eliminarEmpresaContacto");
        }catch(Exception ex){
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
        	LOG.error("Error eliminarEmpresaContacto ",ex);
        }
		return retorno;
	}
	
	/* OSINE_SFS-598 - RSIS 8 - Inicio */	
	@Override
	@Transactional(readOnly=true)
	public List<EmpresaContactoDTO> listarDatosContactoTipoRepresentante(Long idUnidadSupervisada, Long tipoContacto)
			throws EmpresaContactoException {
		LOG.info("Inicio listarDatosContactoTipoRepresentante");
		List<EmpresaContactoDTO> retorno =new ArrayList<EmpresaContactoDTO>();
		try{
		
		Map<String, Object> parameters = new HashMap<String, Object>();
	   parameters.put("idUnidadSupervisada",idUnidadSupervisada);
	    parameters.put("tipoContacto",tipoContacto);
	    
		List<MdiEmpresaContacto> listaMdiEmpresaContacto = new ArrayList<MdiEmpresaContacto>();
		listaMdiEmpresaContacto = crudService.findByNamedQuery("MdiEmpresaContacto.findByIdEmpresaContactoidTipoContacto", parameters);
		retorno=EmpresaContactoBuilder.getListEmpresaContactoDTO(listaMdiEmpresaContacto);
		}catch(Exception ex){
			LOG.error("error listarDatosContacto", ex);
			throw new EmpresaContactoException(ex);
		}
		     
		return retorno;
	}	
	/* OSINE_SFS-598 - RSIS 8 - Fin */
}



