package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.in.ObtenerMaestrosColumnaInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerMaestrosColumnaOutRO;
import gob.osinergmin.mdicommon.remote.MaestroColumnaEndpoint;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.builderWS.MaestroColumnaWSBuilder;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.util.Constantes;

@Service("MaestroColumnaService")
public class MaestroColumnaServiceImpl implements MaestroColumnaService{
	private static final Logger LOG = LoggerFactory.getLogger(MaestroColumnaServiceImpl.class);
	@Inject
	private MaestroColumnaEndpoint maestroColumnaEndpoint;
	
	@Override
	public List<MaestroColumnaViewDTO> buscarTodos(String dominio) throws MaestroColumnaException{
		List<MaestroColumnaViewDTO> listaColumna = null;
		try{
			LOG.info("inicio buscarTodos");
			ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
			peticion.setDominio(dominio);
			peticion.setAplicacion(Constantes.APPLICACION);
			ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerMaestrosColumna(peticion);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				listaColumna =  MaestroColumnaWSBuilder.getListMaestroColumnaBO(response.getListaColumnas());
			}else{
				throw new MaestroColumnaException("Error al consumir web service buscarTodos " + response.getMensaje());
			}
			LOG.info("fin buscarTodos");
		}catch(MaestroColumnaException ex){
			LOG.error("error buscarTodos", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarTodos", ex);
			throw new MaestroColumnaException(ex);
		}		
		return listaColumna;
	}

	@Override
	public MaestroColumnaViewDTO buscarCodigo(String dominio, String codigo)
			throws MaestroColumnaException {
		MaestroColumnaViewDTO maestroView = null;
		try{
			LOG.info("inicio buscarCodigo");			
			ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
			peticion.setAplicacion(Constantes.APPLICACION);
			peticion.setDominio(dominio);
			peticion.setCodigo(codigo);			
			ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerMaestroColumnaCodigo(peticion);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				if(response.getRegistro()!=null){
					maestroView = MaestroColumnaWSBuilder.getMaestroColumnaBO(response.getRegistro());
				}else{
					throw new MaestroColumnaException("Error al consumir web service buscarCodigo no resultados " + response.getMensaje());
				}				
			}else{
				throw new MaestroColumnaException("Error al consumir web service buscarCodigo " + response.getMensaje());
			}
			LOG.info("fin buscarCodigo");
		}catch(MaestroColumnaException ex){
			LOG.error("error buscarCodigo", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarCodigo", ex);
			throw new MaestroColumnaException(ex);
		}
		return maestroView;
	}

	@Override
	public MaestroColumnaViewDTO buscarDominioUnico(String dominio) throws MaestroColumnaException{
		List<MaestroColumnaViewDTO> listaColumna = null;
		MaestroColumnaViewDTO maestroColumnaViewDTO = null;
		try{
			LOG.info("inicio buscarDominioUnico");
			ObtenerMaestrosColumnaInRO peticion = new ObtenerMaestrosColumnaInRO();
			peticion.setDominio(dominio);
			peticion.setAplicacion(Constantes.APPLICACION);
			ObtenerMaestrosColumnaOutRO response = maestroColumnaEndpoint.obtenerMaestrosColumna(peticion);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				listaColumna =  MaestroColumnaWSBuilder.getListMaestroColumnaBO(response.getListaColumnas());
				if(listaColumna != null && listaColumna.size() > 0) {
					maestroColumnaViewDTO = listaColumna.get(0);
				}
			}else{
				throw new MaestroColumnaException("Error al consumir web service buscarTodos " + response.getMensaje());
			}
			LOG.info("fin buscarDominioUnico");
		}catch(MaestroColumnaException ex){
			LOG.error("error buscarTodos", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error buscarDominioUnico", ex);
			throw new MaestroColumnaException(ex);
		}		
		return maestroColumnaViewDTO;
	}
	
	@Override
	public MaestroColumnaViewDTO buscarPorParametros(String dominio,
			String codigo, int maxresults) throws MaestroColumnaException {
		// TODO Auto-generated method stub
		return null;
	}
}
