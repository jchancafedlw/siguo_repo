/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service_old.impl;

//import gob.osinergmin.siguocommon.domain.dto.MaestroTablaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.RequestCrearMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.RequestEditarMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.ResponseCrearMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.ResponseEditarMaestroTabla;
//import gob.osinergmin.siguocommon.domain.ws.Respuesta;
//import gob.osinergmin.siguocommon.remote.MaestroTablaEndpoint;
import gob.osinergmin.siguoweb.service_old.MaestroTablaService;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import org.springframework.stereotype.Repository;

@Repository
public class MaestroTablaServiceImpl implements MaestroTablaService{
//      @Inject
//      private MaestroTablaEndpoint maestroEndpoint;
//      public Map<String, Object> editarTabla( MaestroTablaDTO maestroTablaDTO,UsuarioDTO usuarioDTO){
//        Map<String, Object> salida = new HashMap<String, Object>();
//       RequestEditarMaestroTabla requestEditarMaestroTabla = new RequestEditarMaestroTabla();
//		requestEditarMaestroTabla.setMaestroTabla(maestroTablaDTO);
//		requestEditarMaestroTabla.setUsuario(usuarioDTO);
//		
//		ResponseEditarMaestroTabla responseEditarMaestroTabla ;
//		
//		responseEditarMaestroTabla= maestroEndpoint.editMaestroTabla(requestEditarMaestroTabla);
//                
//                if(!responseEditarMaestroTabla.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//                    salida.put(ConstantesWeb.VV_MENSAJE,responseEditarMaestroTabla.getRespuesta().getMensaje());
//                }
//              
//
//          salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//          return salida;
//   }
//   
//     public Map<String, Object> crearTabla( MaestroTablaDTO maestroTablaDTO,UsuarioDTO usuarioDTO){
//        Map<String, Object> salida = new HashMap<String, Object>();
//      RequestCrearMaestroTabla requestCrearMaestroTabla = new RequestCrearMaestroTabla();
//		requestCrearMaestroTabla.setMaestroTabla(maestroTablaDTO);
//		requestCrearMaestroTabla.setUsuario(usuarioDTO);
//		
//		ResponseCrearMaestroTabla responseCrearMaestroTabla ;
//		
//		responseCrearMaestroTabla= maestroEndpoint.crearMaestroTabla(requestCrearMaestroTabla);
//                
//                if(!responseCrearMaestroTabla.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//                    salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//                    salida.put(ConstantesWeb.VV_MENSAJE,responseCrearMaestroTabla.getRespuesta().getMensaje());
//                    return salida;
//                }
//              
//                salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//                 return salida;
//   }
//   public Map<String, Object> buscarTablas(FiltroMaestroTabla filtro){
//          Map<String, Object> salida = new HashMap<String, Object>();
//            RequestBuscarMaestroTabla  requestBuscarMaestroTabla = new RequestBuscarMaestroTabla();
//            requestBuscarMaestroTabla.setFiltro(filtro);
//            ResponseBuscarMaestroTabla responseBuscarMaestroTabla;
//            
//           responseBuscarMaestroTabla= maestroEndpoint.buscarMaestroTabla(requestBuscarMaestroTabla);
//           if(!responseBuscarMaestroTabla.getRespuesta().getResultado().equals(Respuesta.SUCCESS)){
//              salida.put(ConstantesWeb.VV_CUENTA, 0L); 
//              return salida;
//           }
//           salida.put(ConstantesWeb.VV_LISTADO, responseBuscarMaestroTabla.getListado());
//           salida.put(ConstantesWeb.VV_CUENTA, responseBuscarMaestroTabla.getContador());
//           
//           return salida;
//   }
}
