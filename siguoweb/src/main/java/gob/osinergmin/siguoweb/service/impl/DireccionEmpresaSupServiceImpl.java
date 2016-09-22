package gob.osinergmin.siguoweb.service.impl;

import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionEmpSupDTO;
import gob.osinergmin.mdicommon.domain.in.GuardarCoordenadaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarDireccionEmpresaInRO;
import gob.osinergmin.mdicommon.domain.out.GuardarCoordenadaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDireccionEmpresaOutRO;
import gob.osinergmin.mdicommon.remote.DireccionEmpSupEndpoint;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.DireccionEmpresaSupService;
import gob.osinergmin.siguoweb.service.builderWS.CoordenadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DireccionEmpSupWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.CoordenadaDireccionEmpresaSupException;
import gob.osinergmin.siguoweb.service.exception.DireccionEmpresaSupException;

@Service("DireccionEmpresaSupService")
public class DireccionEmpresaSupServiceImpl implements DireccionEmpresaSupService{
	private static final Logger LOG = LoggerFactory.getLogger(DireccionEmpresaSupServiceImpl.class);

	@Inject
	private DireccionEmpSupEndpoint direccionEmpresaEndpoint;
	
	@Override
	public Long crearDireccionEmpresa(DireccionEmpSupViewDTO direccion,
			UsuarioViewDTO usuario) throws DireccionEmpresaSupException {
		Long idDirecconEmpresa = null;
		try{
			LOG.info("inicio crearDireccionEmpresa");
			GuardarDireccionEmpresaOutRO response = null;			
			GuardarDireccionEmpresaInRO	request = new GuardarDireccionEmpresaInRO();
			request.setDireccion(DireccionEmpSupWSBuilder.getDireccionEmpSupDTO(direccion));
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = direccionEmpresaEndpoint.guardarDireccionEmpresa(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdDireccion()!=null){
				idDirecconEmpresa = response.getIdDireccion();
			}else{
				throw new DireccionEmpresaSupException("Error al consumir web service crearDireccionEmpresa "+response.getMensaje());
			}
			LOG.info("fin crearDireccionEmpresa");
		}catch(DireccionEmpresaSupException ex){
			LOG.error("error crearDireccionEmpresa", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error crearDireccionEmpresa", ex);
			throw new DireccionEmpresaSupException(ex);
		}
		return idDirecconEmpresa;
	}

	@Override
	public Long editarDireccionEmpresa(DireccionEmpSupViewDTO direccion,
			UsuarioViewDTO usuario) throws DireccionEmpresaSupException {
		Long idDirecconEmpresa = null;
		try{
			LOG.info("inicio editarDireccionEmpres");
			GuardarDireccionEmpresaOutRO response = null;			
			GuardarDireccionEmpresaInRO request = new GuardarDireccionEmpresaInRO();
			request.setDireccion(DireccionEmpSupWSBuilder.getDireccionEmpSupDTO(direccion));
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = direccionEmpresaEndpoint.actualizarDireccionEmpresaSupervisada(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdDireccion()!=null){
				idDirecconEmpresa = response.getIdDireccion();
			}else{
				throw new DireccionEmpresaSupException("Error al consumir web service editarDireccionEmpres "+response.getMensaje());
			}
		}catch(DireccionEmpresaSupException ex){
			LOG.error("error editarDireccionEmpres", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error editarDireccionEmpres", ex);
			throw new DireccionEmpresaSupException(ex);
		}
		return idDirecconEmpresa;
	}

	@Override
	public Long eliminarDireccionEmpresa(Long idDireccionEmpresa,
			UsuarioViewDTO usuario) throws DireccionEmpresaSupException {
		Long idDirecconEmpresa = null;
		try{
			LOG.info("inicio eliminarDireccionEmpresa");
			GuardarDireccionEmpresaOutRO response = null;			
			GuardarDireccionEmpresaInRO request = new GuardarDireccionEmpresaInRO();
			DireccionEmpSupDTO direccionDto = new DireccionEmpSupDTO();
			direccionDto.setIdDireccionEmpresaSup(idDireccionEmpresa);
			request.setDireccion(direccionDto);
			request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
			response = direccionEmpresaEndpoint.eliminarDireccionEmpresaSupervisada(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdDireccion()!=null){
				idDirecconEmpresa = response.getIdDireccion();
			}else{
				throw new DireccionEmpresaSupException("Error al consumir web service eliminarDireccionEmpresa "+response.getMensaje());
			}
		}catch(DireccionEmpresaSupException ex){
			LOG.error("error eliminarDireccionEmpresa", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error eliminarDireccionEmpresa", ex);
			throw new DireccionEmpresaSupException(ex);
		}
		return idDirecconEmpresa;
	}

	@Override
	public CoordenadaViewDTO guardarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario) throws CoordenadaDireccionEmpresaSupException {
		CoordenadaViewDTO coordenadaGuardada = null;
		try{
			LOG.info("inicio guardarCoordenada");
			GuardarCoordenadaOutRO response = null;
			GuardarCoordenadaInRO request = new GuardarCoordenadaInRO();
			request.setCoordenada(CoordenadaWSBuilder.getCoordenadaDTO(coordenada));
			request.setUsuario((UsuarioWSBuilder.getUsuarioDTO(usuario)));
			response = direccionEmpresaEndpoint.guardarCoordenada(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getCoordenada()!=null){
				coordenadaGuardada = CoordenadaWSBuilder.getCoordenadaBO(response.getCoordenada());				
			}else{
				throw new CoordenadaDireccionEmpresaSupException("Error al consumir web service guardarCoordenada "+response.getMensaje());
			}
			LOG.info("fin guardarCoordenada");
		}catch(CoordenadaDireccionEmpresaSupException ex){
			LOG.error("error guardarCoordenada", ex);
		}catch(Exception ex){
			LOG.error("error guardarCoordenada", ex);
			throw new CoordenadaDireccionEmpresaSupException(ex);
		}
		return coordenadaGuardada;
	}

	@Override
	public CoordenadaViewDTO editarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario)
			throws CoordenadaDireccionEmpresaSupException {
		CoordenadaViewDTO coordenadaEditada = null;
		try{
			LOG.info("inicio editarCoordenada");
			GuardarCoordenadaOutRO response = null;
			GuardarCoordenadaInRO request = new GuardarCoordenadaInRO();
			request.setCoordenada(CoordenadaWSBuilder.getCoordenadaDTO(coordenada));
			request.setUsuario((UsuarioWSBuilder.getUsuarioDTO(usuario)));
			response = direccionEmpresaEndpoint.actualizarCoordenada(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getCoordenada()!=null){
				coordenadaEditada = CoordenadaWSBuilder.getCoordenadaBO(response.getCoordenada());				
			}else{
				throw new CoordenadaDireccionEmpresaSupException("Error al consumir web service guardarCoordenada "+response.getMensaje());
			}
			LOG.info("fin editarCoordenada");
		}catch(CoordenadaDireccionEmpresaSupException ex){
			LOG.error("error editarCoordenada", ex);
		}catch(Exception ex){
			LOG.error("error editarCoordenada", ex);
			throw new CoordenadaDireccionEmpresaSupException(ex);
		}		
		return coordenadaEditada;
	}
}	
