package gob.osinergmin.siguoweb.service_old.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.springframework.stereotype.Service;

//import gob.osinergmin.siguocommon.domain.dto.LocalidadDTO;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUbigeosPorDistritos;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUbigeosPorDistritos;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarLocalidad;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.LocalidadEndpoint;
//import gob.osinergmin.siguocommon.remote.UbigeoEndpoint;
import gob.osinergmin.siguoweb.service_old.LocalidadService;
import gob.osinergmin.siguoweb.service_old.exception.LocalidadException;

/**
 * 
 * @author ttorres
 * @version 1.0 03/01/2014
 * @see
 */
@Service("localidadService")
public class LocalidadServiceImpl implements LocalidadService {

//	@Inject
//	private LocalidadEndpoint localidadEndpoint;
//	
//	@Inject
//	private UbigeoEndpoint ubigeoEndpoint;
//	
//	@Override
//	public Map<String, Object> obtenerListadoLocalidades(String nombreLocalidad, String codigoDepartamento, String codigoProvincia,
//			String codigoDistrito, Integer numeroFilas, Integer indiceInicial) {
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<LocalidadDTO> listaLocalidad = null;
//		Long contador = null;
//		
//		//Se crea el filtro de busqueda de localidades
//		FiltroLocalidad filtro = new FiltroLocalidad();
//		filtro.setNombre(nombreLocalidad);
//		filtro.setIdDepartamento(codigoDepartamento);
//		filtro.setIdProvincia(codigoProvincia);
//		filtro.setIdDistrito(codigoDistrito);
//		filtro.setResultsNumber(numeroFilas);
//		filtro.setStartIndex(indiceInicial);
//		
//		RequestBuscarLocalidad requestLocalidad = new RequestBuscarLocalidad();
//		requestLocalidad.setFiltroLocalidad(filtro);
//		
//		//Se consume el webservice de busqueda de localidades
//		ResponseBuscarLocalidad responseLocalidad = localidadEndpoint.buscarLocalidad(requestLocalidad);
//		if (responseLocalidad != null){
//			contador = responseLocalidad.getContador();
//			//Se obtiene la lista de localidades
//			listaLocalidad = responseLocalidad.getListaLocalidad();
//			if (listaLocalidad != null && listaLocalidad.size() > 0){
//				//Se crea la lista de distritos
//				List<UbigeoDTO> listaDistritos = new ArrayList<UbigeoDTO>();
//				UbigeoDTO distrito = null;
//				for (LocalidadDTO localidad : listaLocalidad){
//					distrito = new UbigeoDTO();
//					distrito.setCodigoDepartamento(localidad.getIdDepartamento());
//					distrito.setCodigoProvincia(localidad.getIdProvincia());
//					distrito.setCodigoDistrito(localidad.getIdDistrito());
//					listaDistritos.add(distrito);
//				}
//				RequestBuscarUbigeosPorDistritos requestUbigeo = new RequestBuscarUbigeosPorDistritos();
//				requestUbigeo.setDistritos(listaDistritos);
//				
//				//Se consume el webservice de busqueda de ubigeos
//				ResponseBuscarUbigeosPorDistritos responseUbigeo = ubigeoEndpoint.buscarUbigeosPorDistritos(requestUbigeo);
//				if (responseUbigeo != null){
//					//Se obtiene la lista de ubigeos
//					List<UbigeoDTO> listaUbigeo = responseUbigeo.getUbigeos();
//					if (listaUbigeo != null && listaUbigeo.size() > 0){
//						//Se crea el map de ubigeos
//						Map<String, UbigeoDTO> mapUbigeo = new HashMap<String, UbigeoDTO>();
//						StringBuffer codigo = null;
//						for (UbigeoDTO ubigeo : listaUbigeo){
//							codigo = new StringBuffer();
//							codigo.append(ubigeo.getCodigoDepartamento());
//							codigo.append(ubigeo.getCodigoProvincia());
//							codigo.append(ubigeo.getCodigoDistrito());
//							mapUbigeo.put(codigo.toString(), ubigeo);
//						}
//						//Se completa los datos de las localidades
//						UbigeoDTO ubigeo = null;
//						for (LocalidadDTO localidad : listaLocalidad){
//							//Se obtiene el departamento
//							codigo = new StringBuffer();
//							codigo.append(localidad.getIdDepartamento());
//							codigo.append("0000");
//							ubigeo = mapUbigeo.get(codigo.toString());
//							localidad.setNombreDepartamento(ubigeo.getDescripcion());
//							//Se obtiene la provincia
//							codigo = new StringBuffer();
//							codigo.append(localidad.getIdDepartamento());
//							codigo.append(localidad.getIdProvincia());
//							codigo.append("00");
//							ubigeo = mapUbigeo.get(codigo.toString());
//							localidad.setNombreProvincia(ubigeo.getDescripcion());
//							//Se obtiene el distrito
//							codigo = new StringBuffer();
//							codigo.append(localidad.getIdDepartamento());
//							codigo.append(localidad.getIdProvincia());
//							codigo.append(localidad.getIdDistrito());
//							ubigeo = mapUbigeo.get(codigo.toString());
//							localidad.setNombreDistrito(ubigeo.getDescripcion());
//						}
//					}
//				}
//			}
//		}
//		
//		map.put("listaLocalidad", listaLocalidad);
//		map.put("contador", contador);
//		map.put("filtro", filtro);
//		return map;
//	}
//
//	@Override
//	public LocalidadDTO obtenerLocalidadPorId(Long idLocalidad) {
//		LocalidadDTO localidad = null;
//		//Se crea el filtro de busqueda de localidades
//		FiltroLocalidad filtro = new FiltroLocalidad();
//		filtro.setIdLocalidad(idLocalidad);
//		
//		RequestBuscarLocalidad requestLocalidad = new RequestBuscarLocalidad();
//		requestLocalidad.setFiltroLocalidad(filtro);
//		
//		//Se consume el webservice de busqueda de localidades
//		ResponseBuscarLocalidad responseLocalidad = localidadEndpoint.buscarLocalidad(requestLocalidad);
//		if (responseLocalidad != null){
//			//Se obtiene la lista de localidades
//			List<LocalidadDTO> listaLocalidad = responseLocalidad.getListaLocalidad();
//			if (listaLocalidad != null && listaLocalidad.size() > 0){
//				localidad = listaLocalidad.get(0);
//			}
//		}
//		return localidad;
//	}
//	
//	@Override
//	public LocalidadDTO obtenerLocalidadConUbigeoPorID(Long idLocalidad){
//		LocalidadDTO localidad = obtenerLocalidadPorId(idLocalidad);
//		if (localidad != null){
//			//Se crea la lista de distritos
//			List<UbigeoDTO> listaDistritos = new ArrayList<UbigeoDTO>();
//			UbigeoDTO distrito = new UbigeoDTO();
//			distrito.setCodigoDepartamento(localidad.getIdDepartamento());
//			distrito.setCodigoProvincia(localidad.getIdProvincia());
//			distrito.setCodigoDistrito(localidad.getIdDistrito());
//			listaDistritos.add(distrito);
//			
//			RequestBuscarUbigeosPorDistritos requestUbigeo = new RequestBuscarUbigeosPorDistritos();
//			requestUbigeo.setDistritos(listaDistritos);
//			//Se consume el webservice de busqueda de ubigeos
//			ResponseBuscarUbigeosPorDistritos responseUbigeo = ubigeoEndpoint.buscarUbigeosPorDistritos(requestUbigeo);
//			if (responseUbigeo != null){
//				//Se obtiene la lista de ubigeos
//				List<UbigeoDTO> listaUbigeo = responseUbigeo.getUbigeos();
//				if (listaUbigeo != null && listaUbigeo.size() > 0){
//					//Se crea el map de ubigeos
//					Map<String, UbigeoDTO> mapUbigeo = new HashMap<String, UbigeoDTO>();
//					StringBuffer codigo = null;
//					for (UbigeoDTO ubigeo : listaUbigeo){
//						codigo = new StringBuffer();
//						codigo.append(ubigeo.getCodigoDepartamento());
//						codigo.append(ubigeo.getCodigoProvincia());
//						codigo.append(ubigeo.getCodigoDistrito());
//						mapUbigeo.put(codigo.toString(), ubigeo);
//					}
//					//Se completa los datos de las localidades
//					UbigeoDTO ubigeo = null;
//					//Se obtiene el departamento
//					codigo = new StringBuffer();
//					codigo.append(localidad.getIdDepartamento());
//					codigo.append("0000");
//					ubigeo = mapUbigeo.get(codigo.toString());
//					localidad.setNombreDepartamento(ubigeo.getDescripcion());
//					//Se obtiene la provincia
//					codigo = new StringBuffer();
//					codigo.append(localidad.getIdDepartamento());
//					codigo.append(localidad.getIdProvincia());
//					codigo.append("00");
//					ubigeo = mapUbigeo.get(codigo.toString());
//					localidad.setNombreProvincia(ubigeo.getDescripcion());
//					//Se obtiene el distrito
//					codigo = new StringBuffer();
//					codigo.append(localidad.getIdDepartamento());
//					codigo.append(localidad.getIdProvincia());
//					codigo.append(localidad.getIdDistrito());
//					ubigeo = mapUbigeo.get(codigo.toString());
//					localidad.setNombreDistrito(ubigeo.getDescripcion());
//				}
//			}
//		}
//		
//		return localidad;
//	}
//
//	@Override
//	public Long crearLocalidad(LocalidadDTO localidad, UsuarioDTO usuario) 
//			throws LocalidadException{
//		// TODO validarLocalidad
//		RequestCrearLocalidad requestLocalidad = new RequestCrearLocalidad();
//		requestLocalidad.setLocalidad(localidad);
//		requestLocalidad.setUsuario(usuario);
//		
//		ResponseCrearLocalidad responseLocalidad = localidadEndpoint.crearLocalidad(requestLocalidad);
//		if (responseLocalidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseLocalidad.getId();
//		}else{
//			throw new LocalidadException(responseLocalidad.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public Long editarLocalidad(LocalidadDTO localidad, UsuarioDTO usuario) 
//			throws LocalidadException{
//		// TODO validarLocalidad
//		RequestEditarLocalidad requestLocalidad = new RequestEditarLocalidad();
//		requestLocalidad.setLocalidad(localidad);
//		requestLocalidad.setUsuario(usuario);
//		
//		ResponseEditarLocalidad responseLocalidad = localidadEndpoint.editarLocalidad(requestLocalidad);
//		if (responseLocalidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseLocalidad.getId();
//		}else{
//			throw new LocalidadException(responseLocalidad.getRespuesta().getMensaje());
//		}
//	}

}
