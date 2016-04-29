package gob.osinergmin.siguoweb.service_old.impl;

//import gob.osinergmin.siguocommon.domain.dto.ModuloDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroModulo;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarModulo;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearModulo;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarModulo;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarModulo;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearModulo;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarModulo;
//import gob.osinergmin.siguocommon.domain.ws.ResponseObtenerModulo;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.ModuloEndpoint;
import gob.osinergmin.siguoweb.service_old.ModuloService;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.springframework.stereotype.Repository;


@Repository
public class ModuloServiceImpl  implements ModuloService {
// @Inject
//	private ModuloEndpoint moduloEndpoint;	
// 
// 
// @Override
// public List<ModuloDTO> getAllModulos(){
//           FiltroModulo filtro= new FiltroModulo();
//           RequestBuscarModulo requestBuscarModulo = new RequestBuscarModulo();
//           requestBuscarModulo.setFiltro(filtro);
//            ResponseBuscarModulo responseBuscarModulo;
//            
//            responseBuscarModulo= moduloEndpoint.buscarModulos(requestBuscarModulo);
//           // int cuenta=responseBuscarModulo.getContador().intValue();
//            
//      return     responseBuscarModulo.getListado();
//     
// }  
// 
// @Override
// public ModuloDTO obtenerModulo(FiltroModulo filtro){
//            RequestBuscarModulo  requestBuscarModulo = new RequestBuscarModulo();
//            requestBuscarModulo.setFiltro(filtro);
//            ResponseObtenerModulo responseGetModulo;
//            
//            responseGetModulo= moduloEndpoint.obtenerModulo(requestBuscarModulo);
//           if(!responseGetModulo.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//            return null;
//           }
//           return responseGetModulo.getModulo();   
// }
// @Override
//  public Map<String, Object> buscarModulos(FiltroModulo filtro){
//           Map<String, Object> salida = new HashMap<String, Object>();
//           RequestBuscarModulo requestBuscarModulo = new RequestBuscarModulo();
//           requestBuscarModulo.setFiltro(filtro);
//           ResponseBuscarModulo responseBuscarModulo;
//            
//           responseBuscarModulo= moduloEndpoint.buscarModulos(requestBuscarModulo);
//           if(!responseBuscarModulo.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//              salida.put(ConstantesWeb.VV_CUENTA, 0L);   
//              return salida;
//           }
//           salida.put(ConstantesWeb.VV_LISTADO, responseBuscarModulo.getListado());
//           salida.put(ConstantesWeb.VV_CUENTA, responseBuscarModulo.getContador());
//           // int cuenta=responseBuscarModulo.getContador().intValue();
//            
//      return salida ;
//     
// }  
//  
// @Override
//  public  Map<String, Object> crearModulo( ModuloDTO moduloDTO, UsuarioDTO usuarioDTO ){
//      Map<String, Object> salida = new HashMap<String, Object>();
//      RequestCrearModulo requestCrearModulo = new RequestCrearModulo();
//		requestCrearModulo.setModulo(moduloDTO);
//		requestCrearModulo.setUsuario(usuarioDTO);
//		
//		ResponseCrearModulo responseCrearUnidad ;
//		
//		responseCrearUnidad = moduloEndpoint.crearModulo(requestCrearModulo);
//                
//                 if(!responseCrearUnidad.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//                    salida.put(ConstantesWeb.VV_MENSAJE,responseCrearUnidad.getRespuesta().getMensaje());
//                   return salida;
//                }
//                 salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//         return salida;
//  }
// @Override
// public  Map<String, Object> editarModulo( ModuloDTO moduloDTO, UsuarioDTO usuarioDTO ){
//      Map<String, Object> salida = new HashMap<String, Object>();
//                RequestEditarModulo requestEditarModulo = new RequestEditarModulo();
//		requestEditarModulo.setModulo(moduloDTO);
//		requestEditarModulo.setUsuario(usuarioDTO);
//		
//		ResponseEditarModulo responseEditarModulo;
//		
//		responseEditarModulo = moduloEndpoint.editModulo(requestEditarModulo);
//                
//                 if(!responseEditarModulo.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//                    salida.put(ConstantesWeb.VV_MENSAJE,responseEditarModulo.getRespuesta().getMensaje());
//                     return salida;
//                }
//                 salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//         return salida;
//  }
}
