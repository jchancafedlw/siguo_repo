package gob.osinergmin.siguoweb.service_old.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//import gob.osinergmin.siguocommon.domain.dto.MacroRegionDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarMacroRegion;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.RegionEndpoint;
//import gob.osinergmin.siguocommon.remote.UbigeoEndpoint;
import gob.osinergmin.siguoweb.service_old.MacroRegionService;
import gob.osinergmin.siguoweb.service_old.exception.MacroRegionException;

/**
 * 
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
@Service
public class MacroRegionServiceImpl implements MacroRegionService{

//	@Autowired
//	private RegionEndpoint regionEndpoint;
//	@Autowired
//	private UbigeoEndpoint ubigeoEndpoint;
//	
//	@Override
//	public Map<String, Object> obtenerListadoMacroRegiones(String nombre,
//			Integer numeroFilas, Integer indiceInicial)
//			throws MacroRegionException {
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<MacroRegionDTO> listaMacroRegiones = null;
//		Long contador = null;
//		
//		//Se crea el filtro de busqueda de regiones
//		FiltroMacroRegion filtro = new FiltroMacroRegion();
//		filtro.setNombre(nombre);		
//		filtro.setResultsNumber(numeroFilas);
//		filtro.setStartIndex(indiceInicial);		
//		
//		RequestBuscarMacroRegion requestMacroRegion = new RequestBuscarMacroRegion();
//		requestMacroRegion.setFiltroMacroRegion(filtro);	
//		
//		//Se consume el webservice de busqueda de regiones
//		ResponseBuscarMacroRegion responseMacroRegion = regionEndpoint.buscarMacroRegion(requestMacroRegion);
//				
//		if (responseMacroRegion != null && Respuesta.SUCCESS.equals(responseMacroRegion.getRespuesta().getResultado())){
//			contador = responseMacroRegion.getContador();
//			//Se obtiene la lista de localidades
//			listaMacroRegiones = responseMacroRegion.getListRegion();			
//		}else{
//			String mensaje = responseMacroRegion!=null?responseMacroRegion.getRespuesta().getMensaje():"Error al buscar macro region";
//			throw new MacroRegionException(mensaje);
//		}		
//		map.put("listaRegiones", listaMacroRegiones);
//		map.put("contador", contador);
//		return map;
//	}
//
//	@Override
//	public Long crearMacroRegion(MacroRegionDTO macroRegion, UsuarioDTO usuario)
//			throws MacroRegionException {
//		RequestCrearMacroRegion requestUnidad = new RequestCrearMacroRegion();
//		requestUnidad.setMacroRegion(macroRegion);		
//		requestUnidad.setUsuario(usuario);		
//		ResponseCrearMacroRegion responseRegion = regionEndpoint.crearMacroRegion(requestUnidad);		
//		if (responseRegion.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseRegion.getId();
//		}else{
//			throw new MacroRegionException(responseRegion.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public Long editarMacroRegion(MacroRegionDTO macroRegion, UsuarioDTO usuario)
//			throws MacroRegionException {
//		RequestEditarMacroRegion requestRegion = new RequestEditarMacroRegion();
//		requestRegion.setMacroRegion(macroRegion);
//		requestRegion.setUsuario(usuario);				
//		ResponseEditarMacroRegion responseUnidad = regionEndpoint.editarMacroRegion(requestRegion);
//		if (responseUnidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseUnidad.getMacroRegion().getIdMacroRegion();
//		}else{
//			throw new MacroRegionException(responseUnidad.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public MacroRegionDTO obtenerMacroRegionPorId(Long idMacroRegion)
//			throws MacroRegionException {
//		RequestBuscarMacroRegion peticion = new RequestBuscarMacroRegion();
//		FiltroMacroRegion filtro = new FiltroMacroRegion();	
//		filtro.setIdMacroRegion(idMacroRegion);
//		peticion.setFiltroMacroRegion(filtro);
//		ResponseBuscarMacroRegion response = regionEndpoint.buscarMacroRegion(peticion);		
//		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//			if(response.getListRegion().size()>0){
//				return response.getListRegion().get(0);
//			}else{
//				return null;
//			}				
//		}else{
//			throw new MacroRegionException(response.getRespuesta().getMensaje());
//		}
//	}
	
}
