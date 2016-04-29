package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;
import gob.osinergmin.mdicommon.domain.dto.RegistroSuspenHabiliDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.in.EditarRHOInRO;
import gob.osinergmin.mdicommon.domain.in.EliminarRHOInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarRHOInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarRegistroSuspencionHabiliInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerRegistroHidrocarburosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerRegistroSuspencionHabiliInRO;
import gob.osinergmin.mdicommon.domain.out.EditarRHOOutRO;
import gob.osinergmin.mdicommon.domain.out.EliminarRHOOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarRHOOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarRegistroSuspencionHabiliOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerRegistroHidrocarburosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerRegistroSuspencionHabiliOutRO;
import gob.osinergmin.mdicommon.domain.ui.RegistroHidrocarburoFilter;
import gob.osinergmin.mdicommon.remote.RegistroHidrocarburoEndpoint;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroSuspenHabiliViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.RhoService;
import gob.osinergmin.siguoweb.service.builderWS.RegistroSuspenHabiliWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.RhoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.RhoException;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RhoServiceImpl implements RhoService{
	
    private static final Logger LOG = LoggerFactory.getLogger(RhoServiceImpl.class);

    @Inject
    private RegistroHidrocarburoEndpoint rhoEndpoint;

    @Override
    public List<RegistroHidrocarburoViewDTO> buscarRegistroHidrocarburo(Long idUnidadSupervisada) {

	List<RegistroHidrocarburoViewDTO> listaRegistroHidrocarburoView = new ArrayList<RegistroHidrocarburoViewDTO>();
	try {
	    RegistroHidrocarburoFilter registroHidrocarburoFilter = new RegistroHidrocarburoFilter();
	    registroHidrocarburoFilter.setIdUnidadSupervisada(idUnidadSupervisada);
	    registroHidrocarburoFilter.setEstado("1");
	    ObtenerRegistroHidrocarburosInRO peticion = new ObtenerRegistroHidrocarburosInRO();
	    peticion.setRegistroHidrocarburoFilter(registroHidrocarburoFilter);
	    ObtenerRegistroHidrocarburosOutRO response = rhoEndpoint.buscarRegistroHidrocarburo(peticion);

	    if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		List<RegistroHidrocarburoDTO> listaRegistroHidrocarburo = response.getListaRegistroHidrocarburoDTO();
		listaRegistroHidrocarburoView = RhoWSBuilder.getListaRegistroHidrocarburoViewDTO(listaRegistroHidrocarburo);
	    }

	} catch (Exception e) {
	    LOG.error("Error", e);
	}

	return listaRegistroHidrocarburoView;
    }
    
    @Override
    public Long crearRho(RegistroHidrocarburoViewDTO rhoView, UsuarioViewDTO usuario) throws RhoException {
	LOG.info("inicio crearRho");
	Long idRho = null;
	try {
	    GuardarRHOOutRO response = null;
	    GuardarRHOInRO request = new GuardarRHOInRO();
	    RegistroHidrocarburoDTO registroHidrocarburoDTO = RhoWSBuilder.getRegistroHidrocarburoDTO(rhoView);
	    UsuarioDTO usuarioDTO = UsuarioWSBuilder.getUsuarioDTO(usuario);
	    request.setRho(registroHidrocarburoDTO);
	    request.setUsuario(usuarioDTO);
	    response = rhoEndpoint.guardarRHO(request);
	    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		idRho = response.getIdRho();
	    } else {
		throw new RhoException("Error al consumir guardarRHO " + response.getMensaje());
	    }
	    LOG.info("fin crearRho");
	} catch (RhoException ex) {
	    LOG.error("error crearRho", ex);
	    throw ex;
	} catch (Exception ex) {
	    LOG.error("error crearRho " + ex.getMessage(), ex);
	    throw new RhoException(ex);
	}
	return idRho;
    }

    @Override
    public Long editarRho(RegistroHidrocarburoViewDTO rhoView, UsuarioViewDTO usuario) throws RhoException {
	LOG.info("inicio editarRho");
	Long idRho = null;
	try {
	    EditarRHOInRO request = new EditarRHOInRO();
	    request.setRho(RhoWSBuilder.getRegistroHidrocarburoDTO(rhoView));
	    request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
	    EditarRHOOutRO response = rhoEndpoint.editarRHO(request);
	    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) ) {
		idRho = response.getIdRho();
	    } else {
		throw new RhoException("Error al consumir editarRho " + response.getMensaje());
	    }
	    LOG.info("fin editarRho");
	} catch (RhoException ex) {
	    LOG.error("error editarRho", ex);
	    throw ex;
	} catch (Exception ex) {
	    LOG.error("error editarRho " + ex.getMessage(), ex);
	    throw new RhoException(ex);
	}
	return idRho;
    }

    @Override
    public Long elminarRho(Long idRhoView, UsuarioViewDTO usuario) throws RhoException {
	LOG.info("inicio elminarRho");
	Long idRho = null;
	try {
	    EliminarRHOOutRO response = null;
	    EliminarRHOInRO request = new EliminarRHOInRO();
	    request.setIdRho(idRhoView);
	    request.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
	    response = rhoEndpoint.eliminarRHO(request);
	    if (response != null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado()) && response.getIdRho() != null) {
		idRho = response.getIdRho();
	    } else {
		throw new RhoException("Error al consumir elminarRho " + response.getMensaje());
	    }
	    LOG.info("fin elminarRho");
	} catch (Exception ex) {
	    LOG.error("error elminarRho " + ex.getMessage(), ex);
	    throw new RhoException(ex);
	}
	return idRho;
    }

    @Override
    public RegistroSuspenHabiliViewDTO obtenerRegistroSuspencionConfiguracion(Long idRegistroHidrocarburo) {
	RegistroSuspenHabiliViewDTO registroSuspenHabiliViewDTO = null;
	ObtenerRegistroSuspencionHabiliInRO request = new ObtenerRegistroSuspencionHabiliInRO();
	request.setIdRegistroHidrocarburo(idRegistroHidrocarburo);
	ObtenerRegistroSuspencionHabiliOutRO response = rhoEndpoint.buscarRegistroSuspencionConfiguracion(request);
	if (response.getRespuesta().getResultado().equals(BaseConstantesOutBean.SUCCESS)) {
	    if (response.getListaRegistroSuspencionHabiliDTO() != null && !response.getListaRegistroSuspencionHabiliDTO().isEmpty()) {
		RegistroSuspenHabiliDTO registroSuspenHabiliDTO = response.getListaRegistroSuspencionHabiliDTO().get(0);
		registroSuspenHabiliViewDTO = RegistroSuspenHabiliWSBuilder.getRegistroSuspenHabiliView(registroSuspenHabiliDTO);
	    }
	}
	return registroSuspenHabiliViewDTO;
    }
    
    @Override
    public List<RegistroSuspenHabiliViewDTO> obtenerRegistroSuspencion(Long idRegistroHidrocarburo) {
	List<RegistroSuspenHabiliViewDTO> listaRegistroSuspenHabiliViewDTO = null;
	ObtenerRegistroSuspencionHabiliInRO request = new ObtenerRegistroSuspencionHabiliInRO();
	request.setIdRegistroHidrocarburo(idRegistroHidrocarburo);
	ObtenerRegistroSuspencionHabiliOutRO response = rhoEndpoint.buscarRegistroSuspencionConfiguracion(request);
	if (response.getRespuesta().getResultado().equals(BaseConstantesOutBean.SUCCESS)) {
	    if (response.getListaRegistroSuspencionHabiliDTO() != null && !response.getListaRegistroSuspencionHabiliDTO().isEmpty()) {
		List<RegistroSuspenHabiliDTO> listaRegistroSuspenHabiliDTO = response.getListaRegistroSuspencionHabiliDTO();
		listaRegistroSuspenHabiliViewDTO = RegistroSuspenHabiliWSBuilder.getListaRegistroSuspenHabiliViewDTO(listaRegistroSuspenHabiliDTO);
	    }
	}
	return listaRegistroSuspenHabiliViewDTO;
    }
    
    @Override
    public Long crearInicioRegistroSuspencion(RegistroSuspenHabiliViewDTO registroSuspenHabiliView, UsuarioViewDTO usuario) throws RhoException {
	LOG.info("inicio crearRegistroSuspencion");
	Long idRegistroSuspencion = null;
	try {
	    RegistroSuspenHabiliDTO registroSuspenHabiliDTO = RegistroSuspenHabiliWSBuilder.getRegistroSuspenHabiliDTO(registroSuspenHabiliView);
	    UsuarioDTO usuarioDTO = UsuarioWSBuilder.getUsuarioDTO(usuario);
	    
	    GuardarRegistroSuspencionHabiliInRO request = new GuardarRegistroSuspencionHabiliInRO();
	    request.setRegistroSuspencionHabili(registroSuspenHabiliDTO);
	    request.setUsuario(usuarioDTO);
	    
	    GuardarRegistroSuspencionHabiliOutRO response = rhoEndpoint.guardarRegistroSuspencion(request);
	    if (response.getCodigoResultado().equals(BaseConstantesOutBean.SUCCESS)) {
		idRegistroSuspencion = response.getIdRegistroSuspencionHabili();
	    } else {
		throw new RhoException("Error al consumir guardarRegistroSuspencion " + response.getMensaje());
	    }
	    LOG.info("fin crearRho");
	} catch (RhoException ex) {
	    LOG.error("error crearRho", ex);
	    throw ex;
	} catch (Exception ex) {
	    LOG.error("error crearRho " + ex.getMessage(), ex);
	    throw new RhoException(ex);
	}
	return idRegistroSuspencion;
    }
    
    @Override
    public Long crearFinRegistroSuspencion(RegistroSuspenHabiliViewDTO registroSuspenHabiliView, RegistroHidrocarburoViewDTO rhoView, UsuarioViewDTO usuario) throws RhoException {
	LOG.info("inicio crearRegistroSuspencion");
	Long idRegistroSuspencion = null;
	try {
	    RegistroSuspenHabiliDTO registroSuspenHabiliDTO = RegistroSuspenHabiliWSBuilder.getRegistroSuspenHabiliDTO(registroSuspenHabiliView);
	    UsuarioDTO usuarioDTO = UsuarioWSBuilder.getUsuarioDTO(usuario);
	    
	    GuardarRegistroSuspencionHabiliInRO request = new GuardarRegistroSuspencionHabiliInRO();
	    request.setRegistroSuspencionHabili(registroSuspenHabiliDTO);
	    request.setUsuario(usuarioDTO);
	    
	    GuardarRegistroSuspencionHabiliOutRO response = rhoEndpoint.guardarRegistroSuspencion(request);
	    if (response.getCodigoResultado().equals(BaseConstantesOutBean.SUCCESS)) {
		idRegistroSuspencion = response.getIdRegistroSuspencionHabili();
		///////////////////////////////////////
		rhoView.setIdEstadoProceso(new Long(228));// Id MaestroColumna - Fin Suspencion
		
		Long idRHO = null;
		EditarRHOInRO requestRHO = new EditarRHOInRO();
		requestRHO.setRho(RhoWSBuilder.getRegistroHidrocarburoDTO(rhoView));
		requestRHO.setUsuario(UsuarioWSBuilder.getUsuarioDTO(usuario));
		EditarRHOOutRO responseRHO = rhoEndpoint.editarRHO(requestRHO);
		if (responseRHO != null && BaseConstantesOutBean.SUCCESS.equals(responseRHO.getCodigoResultado()) ) {
		    idRHO = responseRHO.getIdRho();
		} else {
		    throw new RhoException("Error al consumir editarRho " + responseRHO.getMensaje());
		}
		////////////////////////////////////////
		
	    } else {
		throw new RhoException("Error al consumir guardarRegistroSuspencion " + response.getMensaje());
	    }
	    LOG.info("fin crearRho");
	} catch (RhoException ex) {
	    LOG.error("error crearRho", ex);
	    throw ex;
	} catch (Exception ex) {
	    LOG.error("error crearRho " + ex.getMessage(), ex);
	    throw new RhoException(ex);
	}
	return idRegistroSuspencion;
    }

    @Override
    public List<RegistroSuspenHabiliViewDTO> buscarRegistroSuspencion(Long idRegistroHidrocarburo) {

	List<RegistroSuspenHabiliViewDTO> listaRegistroSuspenHabiliView = new ArrayList<RegistroSuspenHabiliViewDTO>();
	try {
	    ObtenerRegistroSuspencionHabiliInRO peticion = new ObtenerRegistroSuspencionHabiliInRO();
	    peticion.setIdRegistroHidrocarburo(idRegistroHidrocarburo);
	    ObtenerRegistroSuspencionHabiliOutRO response = rhoEndpoint.buscarRegistroSuspencion(peticion);

	    if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		List<RegistroSuspenHabiliDTO> listaRegistroSuspenHabili = response.getListaRegistroSuspencionHabiliDTO();
		listaRegistroSuspenHabiliView = RegistroSuspenHabiliWSBuilder.getListaRegistroSuspenHabiliViewDTO(listaRegistroSuspenHabili);
	    }

	} catch (Exception e) {
	    LOG.error("Error", e);
	}
	return listaRegistroSuspenHabiliView;
    }
}
