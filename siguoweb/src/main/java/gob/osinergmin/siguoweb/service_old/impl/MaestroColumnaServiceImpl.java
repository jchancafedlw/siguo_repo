/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service_old.impl;

import java.util.List;

//import gob.osinergmin.siguocommon.domain.dto.MaestroColumnaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.ResponseObtenerMaestroColumna;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.MaestroColumnaEndpoint;
import gob.osinergmin.siguoweb.service_old.MaestroColumnaService;
import gob.osinergmin.siguoweb.service_old.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.service_old.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Erick Ortiz Gil
 * @version 1.0 07/01/2014	
 * @see
 */
@Repository("MaestroColumnaServiceImplOld")
public class MaestroColumnaServiceImpl implements MaestroColumnaService {

//	@Autowired
//	private MaestroColumnaEndpoint maestroColumnaEndpoint;
//	
//	@Override
//	public List<MaestroColumnaDTO> buscarTodos(String dominio)
//			throws MaestroColumnaException {
//		RequestBuscarMaestroColumna peticion = new RequestBuscarMaestroColumna();
//		FiltroMaestroColumna filtro = new FiltroMaestroColumna();
//		filtro.setDominio(dominio);		
//		peticion.setFiltro(filtro);
//		ResponseBuscarMaestroColumna response = maestroColumnaEndpoint.buscarMaestroColumna(peticion);
//		if(Respuesta.SUCCESS.equals(response.getRespuesta().getResultado())){
//		    List<MaestroColumnaDTO> listaMaestroColumna = response.getListado();
//		    MaestroColumnaDTO tempMaestroColumnaDTO = null;
//		    for (MaestroColumnaDTO maestroColumnaDTO : listaMaestroColumna) {
//			if(maestroColumnaDTO.getIdMaestroColumna().equals(new Long(78))){
//			    tempMaestroColumnaDTO = maestroColumnaDTO;
//			}
//		    }
//		    if(tempMaestroColumnaDTO != null){
//			listaMaestroColumna.remove(tempMaestroColumnaDTO);
//		    }
//		    return listaMaestroColumna;		
//		}else{
//			throw new MaestroColumnaException(response.getRespuesta().getMensaje());
//		}			
//	}
//        @Override
//     public Map<String, Object> editarColumna( MaestroColumnaDTO maestroColumnaDTO,UsuarioDTO usuarioDTO){
//         Map<String, Object> salida = new HashMap<String, Object>();
//          RequestEditarMaestroColumna requestEditarMaestroColumna = new RequestEditarMaestroColumna();
//		requestEditarMaestroColumna.setMaestroColumna(maestroColumnaDTO);
//		requestEditarMaestroColumna.setUsuario(usuarioDTO);
//		
//		ResponseEditarMaestroColumna responseEditarMaestroTabla = null;
//		
//		responseEditarMaestroTabla = maestroColumnaEndpoint.editMaestroColumna(requestEditarMaestroColumna);
//             
//                if(!responseEditarMaestroTabla.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//                    salida.put(ConstantesWeb.VV_MENSAJE,responseEditarMaestroTabla.getRespuesta().getMensaje());
//                     return salida;
//                }
//                    salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//                    return salida;
//     }
//     
//        @Override
//    public Map<String, Object> crearColumna( MaestroColumnaDTO maestroColumnaDTO,UsuarioDTO usuarioDTO){
//         Map<String, Object> salida = new HashMap<String, Object>();
//        
//         RequestCrearMaestroColumna requestCrearMaestroColumna = new RequestCrearMaestroColumna();
//		requestCrearMaestroColumna.setMaestroColumna(maestroColumnaDTO);
//		requestCrearMaestroColumna.setUsuario(usuarioDTO);
//		
//		ResponseCrearMaestroColumna responseCrearMaestroColumna ;
//		
//		responseCrearMaestroColumna= maestroColumnaEndpoint.crearMaestroColumna(requestCrearMaestroColumna);
//                if(!responseCrearMaestroColumna.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//                    salida.put(ConstantesWeb.VV_MENSAJE,responseCrearMaestroColumna.getRespuesta().getMensaje());
//                     return salida;
//                }
//              
//                salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//                return salida;
//    }
//        @Override
//    public Map<String, Object> buscarColumna(FiltroMaestroColumna filtro){
//          Map<String, Object> salida = new HashMap<String, Object>();
//           RequestBuscarMaestroColumna  requestBuscarMaestroColumna = new RequestBuscarMaestroColumna();
//            requestBuscarMaestroColumna.setFiltro(filtro);
//            ResponseBuscarMaestroColumna responseBuscarMaestroColumna;
//            
//            responseBuscarMaestroColumna= maestroColumnaEndpoint.buscarMaestroColumna(requestBuscarMaestroColumna);
//              
//           if(!responseBuscarMaestroColumna.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//              salida.put(ConstantesWeb.VV_CUENTA, 0L); 
//              return salida;
//           }
//           salida.put(ConstantesWeb.VV_LISTADO, responseBuscarMaestroColumna.getListado());
//           salida.put(ConstantesWeb.VV_CUENTA, responseBuscarMaestroColumna.getContador());
//   return salida; 
//    }
//        @Override
//     public MaestroColumnaDTO obtenerColumna(FiltroMaestroColumna filtro){
//            RequestBuscarMaestroColumna  requestBuscarMaestroColumna = new RequestBuscarMaestroColumna();
//            requestBuscarMaestroColumna.setFiltro(filtro);
//            ResponseObtenerMaestroColumna responseGetMaestroColumna;
//            
//            responseGetMaestroColumna= maestroColumnaEndpoint.getMaestroColumna(requestBuscarMaestroColumna);
//            if(!responseGetMaestroColumna.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                return  null;
//           }
//           return responseGetMaestroColumna.getMaestroColumna();
//     }
//        
//        
//        @Override
//        public MaestroColumnaDTO obtenerColumnaByCodigo(FiltroMaestroColumna filtro){
//               RequestBuscarMaestroColumna  requestBuscarMaestroColumna = new RequestBuscarMaestroColumna();
//               requestBuscarMaestroColumna.setFiltro(filtro);
//               ResponseObtenerMaestroColumna responseGetMaestroColumna;
//               
//               responseGetMaestroColumna= maestroColumnaEndpoint.getMaestroColumnaByCodigo(requestBuscarMaestroColumna);
//               if(!responseGetMaestroColumna.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                   return  null;
//              }
//              return responseGetMaestroColumna.getMaestroColumna();
//        }
//        
//		@Override
//		public Map<Long, MaestroColumnaDTO> buscarTodosMap(String dominio) throws MaestroColumnaException {
//			Map<Long, MaestroColumnaDTO> map = new HashMap<Long, MaestroColumnaDTO>();
//			List<MaestroColumnaDTO> listaMaestro = buscarTodos(dominio);
//			for(MaestroColumnaDTO columna : listaMaestro){
//				map.put(columna.getIdMaestroColumna(), columna);
//			}
//			return map;
//		}    
}
