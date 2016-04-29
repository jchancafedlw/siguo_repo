/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service_old.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
//import gob.osinergmin.siguocommon.domain.dto.UnidadMedidaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarUnidadMedida;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.UnidadMedidaEndpoint;
import gob.osinergmin.siguoweb.service_old.UnidadMedidaService;
import gob.osinergmin.siguoweb.service_old.exception.UnidadMedidaException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
//@Service
public class UnidadMedidaServiceImpl implements UnidadMedidaService{
//		
//	@Autowired
//	private UnidadMedidaEndpoint unidadMedidaEndpoint;
//
//	@Override
//	public List<UnidadMedidaDTO> listarUnidadesMedida()
//			throws UnidadMedidaException {											
//		RequestBuscarUnidadMedida peticion = new RequestBuscarUnidadMedida();
//		FiltroUnidadMedida filtro = new FiltroUnidadMedida();		
//		peticion.setFiltroUnidad(filtro);
//		ResponseBuscarUnidadMedida response = unidadMedidaEndpoint.buscarUnidadMedida(peticion);		
//		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//			return response.getListUnidadMedida();		
//		}else{
//			throw new UnidadMedidaException(response.getRespuesta().getMensaje());
//		}						
//	}
//
//	@Override
//	public Map<String, Object> obtenerListadoUnidadesMedida(String codigo, String nombreCorto,
//			String nombreLargo, Integer numeroFilas, Integer indiceInicial) throws UnidadMedidaException {
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<UnidadMedidaDTO> listaUnidades = null;
//		Long contador = null;
//		
//		//Se crea el filtro de busqueda de unidades de medida
//		FiltroUnidadMedida filtro = new FiltroUnidadMedida();
//		filtro.setCodigo(codigo);
//		filtro.setNombreCorto(nombreCorto);
//		filtro.setNombreLargo(nombreLargo);
//		filtro.setResultsNumber(numeroFilas);
//		filtro.setStartIndex(indiceInicial);		
//		
//		RequestBuscarUnidadMedida requestUnidad = new RequestBuscarUnidadMedida();
//		requestUnidad.setFiltroUnidad(filtro);		
//		
//		//Se consume el webservice de busqueda de uniades medida
//		ResponseBuscarUnidadMedida responseUnidad = unidadMedidaEndpoint.buscarUnidadMedida(requestUnidad);
//				
//		if (responseUnidad != null && Respuesta.SUCCESS.equals(responseUnidad.getRespuesta().getResultado())){
//			contador = responseUnidad.getContador();
//			//Se obtiene la lista de localidades
//			listaUnidades = responseUnidad.getListUnidadMedida();			
//		}else{
//			String mensaje = responseUnidad!=null?responseUnidad.getRespuesta().getMensaje():"Error al buscar unidade medida";
//			throw new UnidadMedidaException(mensaje);
//		}		
//		map.put("listaUnidad", listaUnidades);
//		map.put("contador", contador);
//		return map;
//	}
//
//	@Override
//	public Long crearUnidadMedida(UnidadMedidaDTO unidadMedida,
//			UsuarioDTO usuario) throws UnidadMedidaException {
//		RequestCrearUnidadMedida requestUnidad = new RequestCrearUnidadMedida();
//		requestUnidad.setUnidadMedida(unidadMedida);		
//		requestUnidad.setUsuario(usuario);		
//		ResponseCrearUnidadMedida responseUnidad = unidadMedidaEndpoint.crearUnidadMedida(requestUnidad);		
//		if (responseUnidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseUnidad.getId();
//		}else{
//			throw new UnidadMedidaException(responseUnidad.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public Long editarUnidadMedida(UnidadMedidaDTO unidadMedida,
//			UsuarioDTO usuario) throws UnidadMedidaException {
//		RequestEditarUnidadMedida requestUnidad = new RequestEditarUnidadMedida();
//		requestUnidad.setUnidadMedida(unidadMedida);
//		requestUnidad.setUsuario(usuario);
//				
//		ResponseEditarUnidadMedida responseUnidad = unidadMedidaEndpoint.editarUnidadMedida(requestUnidad);
//		if (responseUnidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//			return responseUnidad.getUnidad().getId();
//		}else{
//			throw new UnidadMedidaException(responseUnidad.getRespuesta().getMensaje());
//		}
//	}
//
//	@Override
//	public UnidadMedidaDTO obtenerUnidadMedidaPorId(Long idUnidadMedida)
//			throws UnidadMedidaException {
//		RequestBuscarUnidadMedida peticion = new RequestBuscarUnidadMedida();
//		FiltroUnidadMedida filtro = new FiltroUnidadMedida();	
//		filtro.setIdUnidadMedida(idUnidadMedida);
//		peticion.setFiltroUnidad(filtro);
//		ResponseBuscarUnidadMedida response = unidadMedidaEndpoint.buscarUnidadMedida(peticion);		
//		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//			if(response.getListUnidadMedida().size()>0){
//				return response.getListUnidadMedida().get(0);
//			}else{
//				return null;
//			}				
//		}else{
//			throw new UnidadMedidaException(response.getRespuesta().getMensaje());
//		}	
//	}
		
}
