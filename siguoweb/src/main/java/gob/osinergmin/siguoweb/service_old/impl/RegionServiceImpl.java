package gob.osinergmin.siguoweb.service_old.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

//import gob.osinergmin.siguocommon.domain.dto.LocalidadDTO;
//import gob.osinergmin.siguocommon.domain.dto.RegionDTO;
//import gob.osinergmin.siguocommon.domain.dto.RegionUbigeoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UnidadMedidaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroDistritosDeRegion;
//import gob.osinergmin.siguocommon.domain.ui.FiltroRegion;
//import gob.osinergmin.siguocommon.domain.ui.FiltroUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestAgregarDistrito;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarDistritosDeRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUbigeosPorDistritos;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarRegion;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestEliminarDistritos;
//import gob.osinergmin.siguocommon.domain.ws.ResponseAgregarDistrito;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarDistritosDeRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUbigeosPorDistritos;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarRegion;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEliminarDistritos;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.RegionEndpoint;
//import gob.osinergmin.siguocommon.remote.UbigeoEndpoint;
//import gob.osinergmin.siguocommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.siguoweb.service_old.RegionService;
import gob.osinergmin.siguoweb.service_old.exception.RegionException;
import gob.osinergmin.siguoweb.service_old.exception.UnidadMedidaException;

/**
 * 
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
@Service
public class RegionServiceImpl implements RegionService{
	
//	@Autowired
//	private RegionEndpoint regionEndpoint;
//	@Autowired
//	private UbigeoEndpoint ubigeoEndpoint;
//
//	@Override
//	public Map<String, Object> obtenerListadoRegiones(String nombre,
//			Integer numeroFilas, Integer indiceInicial) throws RegionException {
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<RegionDTO> listaRegiones = null;
//		Long contador = null;
//		
//		//Se crea el filtro de busqueda de regiones
//		FiltroRegion filtro = new FiltroRegion();
//		filtro.setNombre(nombre);		
//		filtro.setResultsNumber(numeroFilas);
//		filtro.setStartIndex(indiceInicial);		
//		
//		RequestBuscarRegion requestRegion = new RequestBuscarRegion();
//		requestRegion.setFiltroRegion(filtro);	
//		
//		//Se consume el webservice de busqueda de regiones
//		ResponseBuscarRegion responseRegion = regionEndpoint.buscarRegion(requestRegion);
//				
//		if (responseRegion != null && Respuesta.SUCCESS.equals(responseRegion.getRespuesta().getResultado())){
//			contador = responseRegion.getContador();
//			//Se obtiene la lista de localidades
//			listaRegiones = responseRegion.getListRegion();			
//		}else{
//			String mensaje = responseRegion!=null?responseRegion.getRespuesta().getMensaje():"Error al buscar region";
//			throw new RegionException(mensaje);
//		}		
//		map.put("listaRegiones", listaRegiones);
//		map.put("contador", contador);
//		return map;
//	}
//
//	@Override
//	public Long crearRegion(RegionDTO region, UsuarioDTO usuario)
//			throws RegionException {
//		RequestCrearRegion requestUnidad = new RequestCrearRegion();
//		requestUnidad.setRegion(region);		
//		requestUnidad.setUsuario(usuario);		
//		ResponseCrearRegion responseRegion = regionEndpoint.crearRegion(requestUnidad);		
//		if (responseRegion.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseRegion.getId();
//		}else{
//			throw new RegionException(responseRegion.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public Long editarRegion(RegionDTO region, UsuarioDTO usuario)
//			throws RegionException {
//		RequestEditarRegion requestRegion = new RequestEditarRegion();
//		requestRegion.setRegion(region);
//		requestRegion.setUsuario(usuario);
//				
//		ResponseEditarRegion responseUnidad = regionEndpoint.editarRegion(requestRegion);
//		if (responseUnidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseUnidad.getRegion().getId();
//		}else{
//			throw new RegionException(responseUnidad.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public RegionDTO obtenerRegionPorId(Long idRegion) throws RegionException {
//		RequestBuscarRegion peticion = new RequestBuscarRegion();
//		FiltroRegion filtro = new FiltroRegion();	
//		filtro.setIdRegion(idRegion);
//		peticion.setFiltroRegion(filtro);
//		ResponseBuscarRegion response = regionEndpoint.buscarRegion(peticion);		
//		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//			if(response.getListRegion().size()>0){
//				return response.getListRegion().get(0);
//			}else{
//				return null;
//			}				
//		}else{
//			throw new RegionException(response.getRespuesta().getMensaje());
//		}
//	}
//
////	@Override
////	public RegionDTO obtenerRegionConUbigeoPorId(Long idRegion)
////			throws RegionException {
////		RegionDTO regionRetorno = null;
////		RequestBuscarRegion peticion = new RequestBuscarRegion();
////		FiltroRegion filtro = new FiltroRegion();	
////		filtro.setIdRegion(idRegion);
////		peticion.setFiltroRegion(filtro);
////		ResponseBuscarRegion response = regionEndpoint.buscarRegion(peticion);		
////		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
////			if(response.getListRegion().size()>0){
////				regionRetorno = response.getListRegion().get(0);
////			}
////			if(regionRetorno!=null && regionRetorno.getDireccion()!=null){
////				
////			}
////		}else{
////			throw new RegionException(response.getRespuesta().getMensaje());
////		}
////	}
//
//	@Override
//	public Map<String, Object> obtenerListadoDistritosPorRegiones(
//			Long idRegion, Integer numeroFilas, Integer indiceInicial) throws RegionException {
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<RegionUbigeoDTO> listaUbigeos = null;
//		Long contador = null;
//		
//		//Se crea el filtro de busqueda de regiones
//		FiltroDistritosDeRegion filtro = new FiltroDistritosDeRegion();
//		filtro.setIdRegion(idRegion);		
//		filtro.setResultsNumber(numeroFilas);
//		filtro.setStartIndex(indiceInicial);		
//		
//		RequestBuscarDistritosDeRegion requestRegion = new RequestBuscarDistritosDeRegion();
//		requestRegion.setFiltroDistritosDeRegion(filtro);
//		
//		//Se consume el webservice de busqueda de regiones
//		ResponseBuscarDistritosDeRegion responseUbigeos = regionEndpoint.buscarDistritosDeRegion(requestRegion);
//				
//		if (responseUbigeos != null && Respuesta.SUCCESS.equals(responseUbigeos.getRespuesta().getResultado())){
//			contador = responseUbigeos.getContador();
//			//Se obtiene la lista de regiones ubigeo
//			listaUbigeos = responseUbigeos.getListDistritos();
//			if(!CollectionUtils.isEmpty(listaUbigeos)){
//				List<UbigeoDTO> listaDistritos = new ArrayList<UbigeoDTO>();
//				UbigeoDTO distrito = null;
//				for (RegionUbigeoDTO regionUbigeo : listaUbigeos){
//					distrito = new UbigeoDTO();
//					distrito.setCodigoDepartamento(regionUbigeo.getCogidoDepartamento());
//					distrito.setCodigoProvincia(regionUbigeo.getCodigoProvincia());
//					distrito.setCodigoDistrito(regionUbigeo.getCodigoDistrito());
//					listaDistritos.add(distrito);
//				}
//				RequestBuscarUbigeosPorDistritos requestUbigeo = new RequestBuscarUbigeosPorDistritos();
//				requestUbigeo.setDistritos(listaDistritos);
//				
//				//Se consume el webservice de busqueda de ubigeos
//				ResponseBuscarUbigeosPorDistritos responseUbigeo = ubigeoEndpoint.buscarUbigeosPorDistritos(requestUbigeo);
//				if (responseUbigeo != null){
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
//						for (RegionUbigeoDTO regionUbigeo : listaUbigeos){
//							//Se obtiene el departamento
//							codigo = new StringBuffer();
//							codigo.append(regionUbigeo.getCogidoDepartamento());
//							codigo.append("0000");
//							ubigeo = mapUbigeo.get(codigo.toString());
//							regionUbigeo.setDepartamento(ubigeo.getDescripcion());
//							//Se obtiene la provincia
//							codigo = new StringBuffer();
//							codigo.append(regionUbigeo.getCogidoDepartamento());
//							codigo.append(regionUbigeo.getCodigoProvincia());
//							codigo.append("00");
//							ubigeo = mapUbigeo.get(codigo.toString());
//							regionUbigeo.setProvincia(ubigeo.getDescripcion());
//							//Se obtiene el distrito
//							codigo = new StringBuffer();
//							codigo.append(regionUbigeo.getCogidoDepartamento());
//							codigo.append(regionUbigeo.getCodigoProvincia());
//							codigo.append(regionUbigeo.getCodigoDistrito());
//							ubigeo = mapUbigeo.get(codigo.toString());
//							regionUbigeo.setDistrito(ubigeo.getDescripcion());
//						}
//					}
//				}				
//			}
//		}else{
//			String mensaje = responseUbigeos!=null?responseUbigeos.getRespuesta().getMensaje():"Error al buscar unidade medida";
//			throw new RegionException(mensaje);
//		}		
//		map.put("listaUbigeos", listaUbigeos);
//		map.put("contador", contador);
//		return map;
//	}
//
//	@Override
//	public RegionDTO agregarDistritosEnRegion(Long idRegion, UbigeoDTO ubigeo, UsuarioDTO usuario )
//			throws RegionException {
//		RequestAgregarDistrito peticion = new RequestAgregarDistrito();
//		peticion.setIdRegion(idRegion);
//		peticion.setCodDepartamento(ubigeo.getCodigoDepartamento());
//		peticion.setCodProvincia(ubigeo.getCodigoProvincia());
//		peticion.setCodDistrito(ubigeo.getCodigoDistrito());		
//		peticion.setUsuarioDTO(usuario);
//		ResponseAgregarDistrito response = regionEndpoint.agregarDistrito(peticion);		
//		if (response.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return response.getRegion();
//		}else{
//			throw new RegionException(response.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public RegionDTO eliminarDistritosEnRegion(Long idRegion,
//			List<UbigeoDTO> listaDistritos, UsuarioDTO usuario)
//			throws RegionException {
//		RequestEliminarDistritos peticion = new RequestEliminarDistritos();
//		peticion.setIdRegion(idRegion);
//		peticion.setListaDistritos(listaDistritos);		
//		peticion.setUsuario(usuario);
//		ResponseEliminarDistritos response = regionEndpoint.eliminarDistritos(peticion);		
//		if (response.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return response.getRegion();
//		}else{
//			throw new RegionException(response.getRespuesta().getMensaje());
//		}
//	}
	

}
