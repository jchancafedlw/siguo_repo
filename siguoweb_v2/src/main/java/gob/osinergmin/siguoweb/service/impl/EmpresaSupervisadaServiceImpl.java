package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.EmpresaCompletaDTO;
import gob.osinergmin.mdicommon.domain.dto.EmpresaSupDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.in.CrearEmpresaSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.EditarEmpresaSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.EliminarEmpresaCompletoInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarDireccionEmpresaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarEmpresaContactoInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerEmpresaSupervisadaCompletoInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerEmpresasSupervisadasInRO;
import gob.osinergmin.mdicommon.domain.out.CrearEmpresaSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.EditarEmpresaSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.EliminarEmpresaCompletoOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDireccionEmpresaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarEmpresaCompletaInRO;
import gob.osinergmin.mdicommon.domain.out.GuardarEmpresaCompletaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarEmpresaContactoOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerEmpresaSupervisadaCompletoOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerEmpresasSupervisadasOutRO;
import gob.osinergmin.mdicommon.remote.DireccionEmpSupEndpoint;
import gob.osinergmin.mdicommon.remote.EmpresaContactoEndpoint;
import gob.osinergmin.mdicommon.remote.EmpresaSupervisadaEndpoint;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroEmSupViewDTO;
import gob.osinergmin.siguoweb.service.EmpresaSupervisadaService;
import gob.osinergmin.siguoweb.service.builderWS.DireccionEmpSupWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaContactoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.EmpresaCompletaException;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import gob.osinergmin.siguoweb.util.StringUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service("EmpresaSupervisadaService")
public class EmpresaSupervisadaServiceImpl implements EmpresaSupervisadaService{	
	private static final Logger LOG = LoggerFactory.getLogger(EmpresaSupervisadaServiceImpl.class);
	
	@Inject
	private EmpresaSupervisadaEndpoint empresaSupervisadaEndpoint;
	
	@Inject
	private DireccionEmpSupEndpoint direccionEmpEndpoint;
	
	@Inject
	private EmpresaContactoEndpoint empresaContactoEndpoint;
	
	@Override
	public Map<String, Object> buscarEmpresaSupervisada(FiltroEmSupViewDTO filtro) throws EmpresaSupervisadaException {
		Map<String, Object> result = null;
		try{
			result = new HashMap<String, Object>();
			ObtenerEmpresasSupervisadasOutRO response = null;
			ObtenerEmpresasSupervisadasInRO resquest = new ObtenerEmpresasSupervisadasInRO();
			resquest.setNombreMultple(filtro.getNombreMultiple());
			resquest.setNroDocumento(filtro.getNroIdentificacion());
			resquest.setTipoDocumentoIdentidad(filtro.getTipoDocumentoIdentidad());
			resquest.setEstado(filtro.getEstado());
			resquest.setResultsNumber(filtro.getResultsNumber());
			resquest.setStartIndex(filtro.getStartIndex());
			response = empresaSupervisadaEndpoint.obtenerEmpresasSupervisadas(resquest);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				result.put("cuenta", response.getContador());
				List<EmpresaSupViewDTO> listaEmpresaView = EmpresaSupervisadaWSBuilder.getListEmpresaSupervisadaBO(response.getListaEmpresas());
				result.put("listado", listaEmpresaView);					
			}else{
				throw new EmpresaSupervisadaException("Error al consumir web service obtenerEmpresasSupervisadas "+response.getMensaje());
			}				
		}catch(EmpresaSupervisadaException ex){
			LOG.error("error buscarEmpresaSupervisada", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarEmpresaSupervisada", ex);
			throw new EmpresaSupervisadaException(ex);
		}
		return result;
	}

	@Override
	public Map<String, Object> obtenerEmpresaSupervisadaPorId(
			Long idEmpresaSupervisada) throws EmpresaSupervisadaException {
		Map<String, Object> result = null;
		try{
			result = new HashMap<String, Object>();
			ObtenerEmpresaSupervisadaCompletoOutRO response = null;
			ObtenerEmpresaSupervisadaCompletoInRO resquest = new ObtenerEmpresaSupervisadaCompletoInRO();
			resquest.setIdEmpresa(idEmpresaSupervisada);
			response = empresaSupervisadaEndpoint.obtenerEmpresaSupervisadaCompleto(resquest);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				result.put("empresa", EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaBO(response.getEmpresaSupervisada()));				
				List<DireccionEmpSupViewDTO> listaDireccionEmpSupViewDTO = DireccionEmpSupWSBuilder.getListaDireccionEmpSupBO(response.getListaDirecciones());
				if(CollectionUtils.isEmpty(listaDireccionEmpSupViewDTO))
					listaDireccionEmpSupViewDTO = new ArrayList<DireccionEmpSupViewDTO>();			
				result.put("direcciones", listaDireccionEmpSupViewDTO);
				List<EmpresaContactoViewDTO> listaEmpresaContactoViewDTO = EmpresaContactoWSBuilder.getListaEmpresaContactoBO(response.getListaRepresentantes());
				if(CollectionUtils.isEmpty(listaEmpresaContactoViewDTO))
					listaEmpresaContactoViewDTO = new ArrayList<EmpresaContactoViewDTO>();
				result.put("representantes", listaEmpresaContactoViewDTO);
			}else{
				throw new EmpresaSupervisadaException("Error al consumir web service obtenerEmpresaSupervisadaCompleto "+response.getMensaje());
			}		
		}catch(EmpresaSupervisadaException ex){
			LOG.error("error obtenerEmpresaSupervisadaPorId", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error obtenerEmpresaSupervisadaPorId", ex);
			throw new EmpresaSupervisadaException(ex);
		}
		return result;		
	}

	@Override
	public Long crearEmpresaSupervisada(EmpresaSupViewDTO empresa,
			UsuarioViewDTO usuario) throws EmpresaSupervisadaException {
		Long idEmpresa = null;
		try{
			LOG.info("inicio crearEmpresaSupervisada");
			CrearEmpresaSupervisadaOutRO response = null;
			CrearEmpresaSupervisadaInRO request = new CrearEmpresaSupervisadaInRO();
			EmpresaSupDTO empresaDto = EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaDTO(empresa);
			if(empresaDto.getCiiuPrincipal()!=null && empresaDto.getCiiuPrincipal().getIdMaestroColumna()==null){
				empresaDto.setCiiuPrincipal(null);
			}
			request.setEmpresa(empresaDto);
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = empresaSupervisadaEndpoint.crearEmpresaSupervisada(request);							
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				idEmpresa = response.getIdEmpresa();
			}else{
				EmpresaSupervisadaException ex = new EmpresaSupervisadaException("Error al consumir web service guardarEmpresaSupervisada "+response.getMensaje());
				if(response.getMensaje()!=null){
					ex.setTextoMensaje(response.getMensaje());
				}
				throw ex;
			}	
			LOG.info("fin crearEmpresaSupervisada");
		}catch(EmpresaSupervisadaException ex){
			LOG.error("error guardarEmpresaSupervisada", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error guardarEmpresaSupervisada", ex);
			throw new EmpresaSupervisadaException(ex);
		}
		return idEmpresa;
	}

	@Override
	public Long editarEmpresaSupervisada(EmpresaSupViewDTO empresa,
			UsuarioViewDTO usuario) throws EmpresaSupervisadaException {
		Long idEmpresa = null;
		try{
			LOG.info("inicio editarEmpresaSupervisada");
			EditarEmpresaSupervisadaOutRO response = null;
			EditarEmpresaSupervisadaInRO request = new EditarEmpresaSupervisadaInRO();
			EmpresaSupDTO empresaDto = EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaDTO(empresa);
			if(empresaDto.getCiiuPrincipal()!=null && empresaDto.getCiiuPrincipal().getIdMaestroColumna()==null){
				empresaDto.setCiiuPrincipal(null);
			}
			request.setEmpresa(empresaDto);
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = empresaSupervisadaEndpoint.editarEmpresaSupervisada(request);							
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				idEmpresa = response.getIdEmpresa();
			}else{
				throw new EmpresaSupervisadaException("Error al consumir web service guardarEmpresaSupervisada "+response.getMensaje());
			}	
			LOG.info("fin editarEmpresaSupervisada");
		}catch(EmpresaSupervisadaException ex){
			LOG.error("error guardarEmpresaSupervisada", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error guardarEmpresaSupervisada", ex);
			throw new EmpresaSupervisadaException(ex);
		}
		return idEmpresa;
	}

	@Override
	public EmpresaCompletaViewDTO crearEmpresaCompleta(EmpresaCompletaViewDTO empresa, UsuarioViewDTO usuario) throws EmpresaSupervisadaException {		
		EmpresaCompletaViewDTO empresaRetorno = null;
		try{
			LOG.info("inicio crearEmpresaCompleta");
			GuardarEmpresaCompletaOutRO response = null;
			GuardarEmpresaCompletaInRO request = new GuardarEmpresaCompletaInRO();
			EmpresaCompletaDTO empresaCompletaDTo = EmpresaSupervisadaWSBuilder.getEmpresaCompletaDTO(empresa);
			request.setEmpresa(empresaCompletaDTo.getEmpresa());
			request.setListaDirecciones(empresaCompletaDTo.getListaDirecciones());
			request.setListaRepresentantes(empresaCompletaDTo.getListaRepresentantes());
//			request.setEmpresaCompleta(EmpresaSupervisadaWSBuilder.getEmpresaCompletaDTO(empresa));
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = direccionEmpEndpoint.guardarEmpresaCompleta333(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				empresaRetorno = new EmpresaCompletaViewDTO();
				empresaRetorno.setEmpresa(EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaBO(response.getEmpresa()));
				empresaRetorno.setListaDirecciones(DireccionEmpSupWSBuilder.getListaDireccionEmpSupBO(response.getListaDirecciones()));
				empresaRetorno.setListaRepresentantes(EmpresaContactoWSBuilder.getListaEmpresaContactoBO(response.getListaRepresentantes()));				
//						EmpresaSupervisadaWSBuilder.getEmpresaCompletaViewBO(response.getEmpresaSupervisadaCompleta());
			}else{
				throw new EmpresaSupervisadaException("Error al consumir web service guardarEmpresaSupervisada "+response.getMensaje());
			}	
			LOG.info("fin crearEmpresaSupervisada");
		}catch(EmpresaSupervisadaException ex){
			LOG.error("error guardarEmpresaSupervisada", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error guardarEmpresaSupervisada", ex);
			throw new EmpresaSupervisadaException(ex);
		}
		return empresaRetorno;
	}

	@Override
	public EmpresaCompletaViewDTO crearEmpresaCompleta2(
			EmpresaCompletaViewDTO empresa, UsuarioViewDTO usuario)
			throws EmpresaSupervisadaException {
		EmpresaCompletaViewDTO empresaRetorno = null;
		CrearEmpresaSupervisadaInRO requestCrearEmpresaSupervisada = null;
		CrearEmpresaSupervisadaOutRO responseCrearEmpresaSupervisadaOutRO = null;
		UsuarioDTO usuarioDto = null;
		try{			
			LOG.info("inicio crearEmpresaCompleta2");
			EmpresaSupViewDTO empresaView = null;
			List<DireccionEmpSupViewDTO> listaDireccionView = null;
			List<EmpresaContactoViewDTO> listaRepresentantesView = null;
			usuarioDto = UsuarioWSBuilder.getUsuarioDTO(usuario);
			
			//creando empresa			
			requestCrearEmpresaSupervisada = new CrearEmpresaSupervisadaInRO();		
			EmpresaSupDTO empresaDto = EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaDTO(empresa.getEmpresa());
			empresaDto.setEstado("1");
			requestCrearEmpresaSupervisada.setEmpresa(empresaDto);
			requestCrearEmpresaSupervisada.setUsuario(usuarioDto);			
			
			responseCrearEmpresaSupervisadaOutRO = empresaSupervisadaEndpoint.crearEmpresaSupervisada(requestCrearEmpresaSupervisada);
			
			if(responseCrearEmpresaSupervisadaOutRO!=null && BaseConstantesOutBean.SUCCESS.equals(responseCrearEmpresaSupervisadaOutRO.getCodigoResultado()) && responseCrearEmpresaSupervisadaOutRO.getIdEmpresa()!=null){
				empresaView = empresa.getEmpresa();
				empresaView.setIdEmpresaSupervisada(responseCrearEmpresaSupervisadaOutRO.getIdEmpresa());
				
				//guardamos direcciones
				if(!CollectionUtils.isEmpty(empresa.getListaDirecciones())){
					GuardarDireccionEmpresaInRO resquestDireccion = null;
					GuardarDireccionEmpresaOutRO responseDireccion = null;
					for(DireccionEmpSupViewDTO direccionItemView : empresa.getListaDirecciones()){
						direccionItemView.setIdEmpresaSupervisada(empresaView.getIdEmpresaSupervisada());
						direccionItemView.setEstado("1");
						resquestDireccion = new GuardarDireccionEmpresaInRO();
						resquestDireccion.setDireccion(DireccionEmpSupWSBuilder.getDireccionEmpSupDTO(direccionItemView));
						resquestDireccion.setUsuario(usuarioDto);						
						responseDireccion = direccionEmpEndpoint.guardarDireccionEmpresa(resquestDireccion);
						if(responseDireccion!=null && BaseConstantesOutBean.SUCCESS.equals(responseDireccion.getCodigoResultado()) && responseDireccion.getIdDireccion()!=null){
							direccionItemView.setIdDireccion(responseDireccion.getIdDireccion());							
						}else{
							throw new EmpresaCompletaException("Fallo al guardar direccion");
						}
					}
				}
				
				//guardamos representantes
				if(!CollectionUtils.isEmpty(empresa.getListaRepresentantes())){
					GuardarEmpresaContactoInRO requestContacto = null;
					GuardarEmpresaContactoOutRO responseContacto = null;
					for(EmpresaContactoViewDTO contactoView : empresa.getListaRepresentantes()){
						contactoView.setIdEmpresaSupervisada(empresaView.getIdEmpresaSupervisada());
						contactoView.setEstado("1");
						requestContacto = new GuardarEmpresaContactoInRO();
						requestContacto.setContacto(EmpresaContactoWSBuilder.getEmpresContactoDTO(contactoView));
						requestContacto.setUsuario(usuarioDto);
						responseContacto = empresaContactoEndpoint.guardarEmpresaContacto(requestContacto);
						if(responseContacto!=null && BaseConstantesOutBean.SUCCESS.equals(responseContacto.getCodigoResultado()) && responseContacto.getIdEmpresaContacto()!=null){
							contactoView.setIdEmpresaContacto(responseContacto.getIdEmpresaContacto());
						}else{
							throw new EmpresaCompletaException("fallo al guardar contacto");
						}						
					}	
					empresaRetorno = empresa;
				}				
			}else{						
				if(responseCrearEmpresaSupervisadaOutRO!=null && !StringUtil.isEmpty(responseCrearEmpresaSupervisadaOutRO.getCodError())){
					EmpresaCompletaException ex2 = new EmpresaCompletaException(responseCrearEmpresaSupervisadaOutRO.getCodError());
					ex2.setCodigoWS(responseCrearEmpresaSupervisadaOutRO.getCodError());
					throw ex2;
				}else{
					throw new EmpresaCompletaException("Error al guardar empresa supervisada");
				}				
			}			
			LOG.info("fin crearEmpresaCompleta2");
		}catch(EmpresaCompletaException ex){
			LOG.error("error guardando empresa completa proceder a deshacer", ex);
			try{
				if(responseCrearEmpresaSupervisadaOutRO!=null && BaseConstantesOutBean.SUCCESS.equals(responseCrearEmpresaSupervisadaOutRO.getCodigoResultado()) && responseCrearEmpresaSupervisadaOutRO.getIdEmpresa()!=null){
//					EliminarEmpresaCompletoInRO requestEliminar = new EliminarEmpresaCompletoInRO();
//					requestEliminar.setIdEmpresa(responseCrearEmpresaSupervisadaOutRO.getIdEmpresa());
//					requestEliminar.setUsuario(usuarioDto);
//					EliminarEmpresaCompletoOutRO responseEliminar = empresaSupervisadaEndpoint.eliminarEmpresaCompleto(requestEliminar);									
				}				
			}catch(Exception ex2){
				//do nothing
			}
			throw new EmpresaSupervisadaException(ex);
		}catch(Exception ex){
			LOG.error("error crearEmpresaCompleta2", ex);
			throw new EmpresaSupervisadaException(ex);
		}
		return empresaRetorno;
	}		
}
