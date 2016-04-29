package gob.osinergmin.siguoweb.service.impl;

import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.PolizaDTO;
import gob.osinergmin.mdicommon.domain.in.EditarPolizaUSInRO;
import gob.osinergmin.mdicommon.domain.in.EliminarPolizaUSInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarPolizaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarPolizaUSInRO;
import gob.osinergmin.mdicommon.domain.out.EditarPolizaUSOutRO;
import gob.osinergmin.mdicommon.domain.out.EliminarPolizaUSOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarPolizaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarPolizaUSOutRO;
import gob.osinergmin.mdicommon.remote.PolizaEndpoint;
import gob.osinergmin.siguoweb.domain.PghPlaca;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.PolizaService;
import gob.osinergmin.siguoweb.service.builderWS.PolizaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.PlacaException;
import gob.osinergmin.siguoweb.service.exception.PolizaException;

/**
 * Consumidor de servicio web
 * @author eortiz
 *
 */
@Service
public class PolizaServiceImpl implements PolizaService{

	private static final Logger LOG = LoggerFactory.getLogger(PolizaServiceImpl.class);
	@Inject
	private PolizaEndpoint polizaEndpoint;
	
	@Override
	public Long crearPoliza(PolizaViewDTO poliza, UsuarioViewDTO usuario)throws PolizaException {
//		LOG.info("inicio crearPoliza");
//		Long idPoliza = null;
//		try{
//			GuardarPolizaOutRO response = null;
//			GuardarPolizaInRO request = new GuardarPolizaInRO();
//			PolizaDTO polizaDto = PolizaWSBuilder.getPolizaDTO(poliza);
//			if(polizaDto.getMoneda()!=null && polizaDto.getMoneda().getIdMaestroColumna()==null){
//				polizaDto.setMoneda(null);
//			}
//			if(polizaDto.getIdCompaniaSeguro()!=null &&  polizaDto.getIdCompaniaSeguro().getIdMaestroColumna()==null){
//				polizaDto.setIdCompaniaSeguro(null);
//			}
//			if(polizaDto.getTipoPoliza()!=null && polizaDto.getTipoPoliza().getIdMaestroColumna()==null){
//				polizaDto.setTipoPoliza(null);				
//			}
//			if(polizaDto.getEstadoProceso()!=null && polizaDto.getEstadoProceso().getIdMaestroColumna()==null){
//				polizaDto.setEstadoProceso(null);
//			}
//			request.setPoliza(polizaDto);
//			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
//			response = polizaEndpoint.guardarPoliza(request);
//			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
//				idPoliza = response.getIdPoliza();
//			}else{
//				throw new PolizaException("Error al consumir web service crearPoliza "+response.getMensaje());
//			}	
//		}catch(PolizaException ex){
//			LOG.error("error crearPoliza", ex);
//			throw ex;
//		}catch(Exception ex){
//			LOG.error("error crearPoliza", ex);
//			throw new PolizaException(ex);
//		}	
//		return idPoliza;
		LOG.info("inicio crearPoliza");
		Long idPoliza = null;
		try{
			GuardarPolizaUSOutRO response = null;
			GuardarPolizaUSInRO request = new GuardarPolizaUSInRO();
			PolizaDTO polizaDto = PolizaWSBuilder.getPolizaDTO(poliza);
			if(polizaDto.getMoneda()!=null && polizaDto.getMoneda().getIdMaestroColumna()==null){
				polizaDto.setMoneda(null);
			}
			if(polizaDto.getIdCompaniaSeguro()!=null &&  polizaDto.getIdCompaniaSeguro().getIdMaestroColumna()==null){
				polizaDto.setIdCompaniaSeguro(null);
			}
			if(polizaDto.getTipoPoliza()!=null && polizaDto.getTipoPoliza().getIdMaestroColumna()==null){
				polizaDto.setTipoPoliza(null);				
			}
			if(polizaDto.getEstadoProceso()!=null && polizaDto.getEstadoProceso().getIdMaestroColumna()==null){
				polizaDto.setEstadoProceso(null);
			}
			request.setPoliza(polizaDto);
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = polizaEndpoint.guardarPolizaUS(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				idPoliza = response.getIdPoliza();
			}else{
				throw new PolizaException("Error al consumir web service crearPoliza "+response.getMensaje());
			}	
		}catch(PolizaException ex){
			LOG.error("error crearPoliza", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error crearPoliza", ex);
			throw new PolizaException(ex);
		}	
		return idPoliza;
	}

	@Override
	public Long editarPoliza(PolizaViewDTO poliza, UsuarioViewDTO usuario)
			throws PolizaException {
//		LOG.info("inicio editarPoliza");
//		Long idPoliza = null;
//		try{
//			GuardarPolizaOutRO response = null;
//			GuardarPolizaInRO request = new GuardarPolizaInRO();
//			PolizaDTO polizaDto = PolizaWSBuilder.getPolizaDTO(poliza);
//			if(polizaDto.getMoneda()!=null && polizaDto.getMoneda().getIdMaestroColumna()==null){
//				polizaDto.setMoneda(null);
//			}
//			if(polizaDto.getIdCompaniaSeguro()!=null &&  polizaDto.getIdCompaniaSeguro().getIdMaestroColumna()==null){
//				polizaDto.setIdCompaniaSeguro(null);
//			}
//			if(polizaDto.getTipoPoliza()!=null && polizaDto.getTipoPoliza().getIdMaestroColumna()==null){
//				polizaDto.setTipoPoliza(null);				
//			}
//			if(polizaDto.getEstadoProceso()!=null && polizaDto.getEstadoProceso().getIdMaestroColumna()==null){
//				polizaDto.setEstadoProceso(null);
//			}
//			request.setPoliza(polizaDto);
//			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
//			response = polizaEndpoint.editarPoliza(request);
//			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
//				idPoliza = response.getIdPoliza();
//			}else{
//				throw new PolizaException("Error al consumir web service editarPoliza "+response.getMensaje());
//			}	
//		}catch(PolizaException ex){
//			LOG.error("error editarPoliza", ex);
//			throw ex;
//		}catch(Exception ex){
//			LOG.error("error editarPoliza", ex);
//			throw new PolizaException(ex);
//		}	
//		return idPoliza;
		LOG.info("inicio editarPoliza");
		Long idPoliza = null;
		try{
			EditarPolizaUSOutRO response = null;
			EditarPolizaUSInRO request = new EditarPolizaUSInRO();
			PolizaDTO polizaDto = PolizaWSBuilder.getPolizaDTO(poliza);
			if(polizaDto.getMoneda()!=null && polizaDto.getMoneda().getIdMaestroColumna()==null){
				polizaDto.setMoneda(null);
			}
			if(polizaDto.getIdCompaniaSeguro()!=null &&  polizaDto.getIdCompaniaSeguro().getIdMaestroColumna()==null){
				polizaDto.setIdCompaniaSeguro(null);
			}
			if(polizaDto.getTipoPoliza()!=null && polizaDto.getTipoPoliza().getIdMaestroColumna()==null){
				polizaDto.setTipoPoliza(null);				
			}
			if(polizaDto.getEstadoProceso()!=null && polizaDto.getEstadoProceso().getIdMaestroColumna()==null){
				polizaDto.setEstadoProceso(null);
			}
			request.setPoliza(polizaDto);
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = polizaEndpoint.editarPolizaUS(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				idPoliza = response.getIdPoliza();
			}else{
				throw new PolizaException("Error al consumir web service editarPoliza "+response.getMensaje());
			}	
		}catch(PolizaException ex){
			LOG.error("error editarPoliza", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error editarPoliza", ex);
			throw new PolizaException(ex);
		}	
		return idPoliza;
	}

	@Override
	public Long eliminarPoliza(Long idPoliza, UsuarioViewDTO usuario)
			throws PolizaException {
//		LOG.info("inicio eliminarPoliza");		
//		try{
//			GuardarPolizaOutRO response = null;
//			PolizaDTO polizaDto = new PolizaDTO();
//			polizaDto.setIdPoliza(idPoliza);
//			GuardarPolizaInRO request = new GuardarPolizaInRO();
//			request.setPoliza(polizaDto);
//			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
//			response = polizaEndpoint.eliminarPoliza(request);
//			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
//				idPoliza = response.getIdPoliza();
//			}else{
//				throw new PolizaException("Error al consumir web service eliminarPoliza "+response.getMensaje());
//			}	
//		}catch(PolizaException ex){
//			LOG.error("error eliminarPoliza", ex);
//			throw ex;
//		}catch(Exception ex){
//			LOG.error("error eliminarPoliza", ex);
//			throw new PolizaException(ex);
//		}
//		return idPoliza;
		LOG.info("inicio eliminarPoliza");		
		try{
			EliminarPolizaUSOutRO response = null;			
			EliminarPolizaUSInRO request = new EliminarPolizaUSInRO();
			request.setIdPoliza(idPoliza);
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = polizaEndpoint.eliminarPolizaUS(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				idPoliza = response.getIdPoliza();
			}else{
				throw new PolizaException("Error al consumir web service eliminarPoliza "+response.getMensaje());
			}	
		}catch(PolizaException ex){
			LOG.error("error eliminarPoliza", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error eliminarPoliza", ex);
			throw new PolizaException(ex);
		}
		return idPoliza;
	}

}
