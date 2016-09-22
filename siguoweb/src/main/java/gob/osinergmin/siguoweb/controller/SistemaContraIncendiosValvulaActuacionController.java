/**
* Resumen                        
* Objeto              : ValvulaActuacionController.java
* Descripción         : Clase controladora de la entidad ValvulaActiacion
* Fecha de Creación   : 22/07/2016
* PR de Creación      : RSIS26
* Autor               : Kevin Pérez Marcelo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   25/07/2016      Kevin Pérez Marcelo              
*
*/

package gob.osinergmin.siguoweb.controller;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.service.DetalleValvulaActuacionService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.ValvulaActuacionService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.mdicommon.domain.dto.DetalleValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaSistemaAperturaDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleValvulaActuacionFilter;
import gob.osinergmin.mdicommon.domain.ui.ValvulaActuacionFilter;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/valvulaActuacion")
public class SistemaContraIncendiosValvulaActuacionController {

	private static final Logger log = LoggerFactory.getLogger(SistemaContraIncendiosValvulaActuacionController.class);

	@Inject
	private ValvulaActuacionService valvulaActuacionService;
	
	@Inject
	private DetalleValvulaActuacionService detalleValvulaActuacionService;
	
	@Inject
	private MaestroColumnaService maestroColumnaService;
	
	@RequestMapping(value = "/abrirValvulaAccion", method = RequestMethod.GET)
	public String abrirEmpresaBandera(Long idUnidadSupervisada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirValvulaAccion");
		try {			
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
			model.addAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
			model.addAttribute(Constantes.SESION_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ACTIVIDAD));
		} catch (Exception ex) {
			log.error("error ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_VALVULA_ACTUACION;
	}

	@RequestMapping(value = "/abrirMantenimientoValvulaAccion", method = RequestMethod.GET)
	public String abrirDetalleValvulaAccion(ValvulaActuacionFilter filtro, String accion, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirMantenimientoValvulaAccion");
		List<ValvulaSistemaAperturaDTO> sistemasAperturaList=new ArrayList<ValvulaSistemaAperturaDTO>();;
		ValvulaActuacionDTO valvulaActuacionDTO=new ValvulaActuacionDTO();
		try {			
			List<MaestroColumnaViewDTO> listaSistemaApertura = maestroColumnaService.buscarTodos(Constantes.DOMINIO_APERTURA_VALVULA);
			model.addAttribute("listaSistemaApertura", listaSistemaApertura);
			
			List<MaestroColumnaViewDTO> listaSistemaActivacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_SISTEMA_ACTIVACION);
			model.addAttribute("listaSistemaActivacion", listaSistemaActivacion);
			
			List<MaestroColumnaViewDTO> listaColorBulvo = maestroColumnaService.buscarTodos(Constantes.DOMINIO_COLOR);
			model.addAttribute("listaColorBulvo", listaColorBulvo);
			
			if(!accion.equals(Constantes.ACCION_NUEVO) && filtro!=null && filtro.getIdValvulaActuacion()!=null){
				List<ValvulaActuacionDTO> listaValvulaActuacion = new ArrayList<ValvulaActuacionDTO>();
				listaValvulaActuacion=valvulaActuacionService.findValvulaActuacion(filtro);
				if(listaValvulaActuacion!=null && listaValvulaActuacion.size()!=0){
					valvulaActuacionDTO=listaValvulaActuacion.get(0);
					valvulaActuacionDTO.setContador(filtro.getContador());
					if(valvulaActuacionDTO.getSistemasAperturaList()!=null){
						for(ValvulaSistemaAperturaDTO registroSistema:valvulaActuacionDTO.getSistemasAperturaList()){
							if(registroSistema.getEstado().equals(Constantes.CONSTANTE_ACTIVO)){
								sistemasAperturaList.add(registroSistema);
							}						
						}
					}
					valvulaActuacionDTO.setSistemasAperturaList(sistemasAperturaList);
				}
			}
			model.addAttribute("valvulaActuacion", valvulaActuacionDTO);
			model.addAttribute("idValvulaActuacion", filtro.getIdValvulaActuacion());
			model.addAttribute("accionValvulaActuacion", accion);
			model.addAttribute("codigoRadiadorPiloto",Constantes.CODIGO_SISTEMA_ACTIVACION_RADIADOR_PILOTO);
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
		} catch (Exception ex) {
			log.error("error ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_DETALLE_VALVULA_ACTUACION;
	}
	
	@RequestMapping(value = "/listarValvulaActuacion", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarValvulaActuacion(Long idUnidadSupervisada, int rows, int page, HttpSession session,HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /listarValvulaActuacion");
    	Map<String, Object> retorno = new HashMap<String, Object>();    	
		try {
			log.info("procesando POST para RequestMapping de /listarValvulaActuacion");			
			List<ValvulaActuacionDTO> listaValvulaActuacion = new ArrayList<ValvulaActuacionDTO>();
			ValvulaActuacionFilter filtro=new ValvulaActuacionFilter();
			filtro.setIdUnidadSupervisada(idUnidadSupervisada);
			listaValvulaActuacion = valvulaActuacionService.findValvulaActuacion(filtro);
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaValvulaActuacion!=null && listaValvulaActuacion.size()!=0)
				contador = (long)listaValvulaActuacion.size();
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<ValvulaActuacionDTO> listaValvulaActuacionPaginada = listaValvulaActuacion.subList(indiceInicial > listaValvulaActuacion.size() ? listaValvulaActuacion.size() : indiceInicial, indiceFinal > listaValvulaActuacion.size() ? listaValvulaActuacion.size() : indiceFinal);
			
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaValvulaActuacionPaginada);
		} catch (Exception e) {
			log.error("error ", e);
	    }
	    return retorno;
	}
	
	@RequestMapping(value = "/verificarEliminarValvulaActuacion", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> verificarEliminarValvulaActuacion(Long IdvalvulaAccion, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /verificarEliminarValvulaActuacion");
        Map<String, Object> retorno = new HashMap<String, Object>();
        List<DetalleValvulaActuacionDTO> listaDetalle=new ArrayList<DetalleValvulaActuacionDTO>();
		try{           
            DetalleValvulaActuacionFilter filtro=new DetalleValvulaActuacionFilter();
            filtro.setIdValvulaActuacion(IdvalvulaAccion);
            listaDetalle=detalleValvulaActuacionService.findDetalleValvulaActuacion(filtro);
            if(listaDetalle!=null && listaDetalle.size()!=0){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ASSOCIATED);
            } 
            else {
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            }
		}catch(Exception e){
			log.error("Error en verificarEliminarValvulaActuacion ",e);
		}
		return retorno;
	}
	
	@RequestMapping(value = "/eliminarValvulaActuacion", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> eliminarValvulaActuacion(Long IdvalvulaAccion, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /eliminarValvulaActuacion");
        Map<String, Object> retorno = new HashMap<String, Object>();
        List<DetalleValvulaActuacionDTO> listaDetalle=new ArrayList<DetalleValvulaActuacionDTO>();
        boolean valor=false;
		try{
			UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            DetalleValvulaActuacionFilter filtro=new DetalleValvulaActuacionFilter();
            filtro.setIdValvulaActuacion(IdvalvulaAccion);
            listaDetalle=detalleValvulaActuacionService.findDetalleValvulaActuacion(filtro);
            if(listaDetalle!=null && listaDetalle.size()!=0){
            	for(DetalleValvulaActuacionDTO detalle: listaDetalle){
            		detalleValvulaActuacionService.eliminarDetalleValvulaActuacion(detalle.getIdDetalleValvulaActuacion(), usuarioDTO);
            	}
            } 
        	valor=valvulaActuacionService.eliminarValvulaActuacion(IdvalvulaAccion, usuarioDTO);
        	if(valor){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
            } else {
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            }	
		}catch(Exception e){
			log.error("Error en eliminarValvulaActuacion ",e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
		}
		return retorno;
	}
	
	@RequestMapping(value = "/actualizarValvulaActuacion", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> actualizarValvulaActuacion(String accion, ValvulaActuacionDTO valvulaDTO, DetalleValvulaActuacionDTO detalleValvula, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /actualizarValvulaActuacion");
        Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            if(accion.equals(Constantes.ACCION_NUEVO)){
            	//insert Valvula Actuacion
            	valvulaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
            	valvulaDTO=valvulaActuacionService.actualizarCabeceraDetalleValvulaActuacion(accion, valvulaDTO, usuarioDTO);
            	retorno.put("valvula", valvulaDTO);
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
            } else { 
            	valvulaDTO=valvulaActuacionService.actualizarCabeceraDetalleValvulaActuacion(accion, valvulaDTO, usuarioDTO);
            	retorno.put("valvula", valvulaDTO);
	 			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	 			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
            }
		}catch(Exception e){
			log.error("Error en actualizarValvulaActuacion ", e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            if(accion.equals(Constantes.ACCION_NUEVO)){
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            } else {
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            }
		}
		return retorno;
	}
	
	@RequestMapping(value = "/listarDetalleValvulaActuacion", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarDetalleValvulaActuacion(DetalleValvulaActuacionFilter filtro, int rows, int page, HttpSession session,HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /listarDetalleValvulaActuacion");
    	Map<String, Object> retorno = new HashMap<String, Object>();    	
		try {
			log.info("procesando POST para RequestMapping de /listarDetalleValvulaActuacion");			
			List<DetalleValvulaActuacionDTO> listaDetalleValvulaActuacion = new ArrayList<DetalleValvulaActuacionDTO>();
			listaDetalleValvulaActuacion=detalleValvulaActuacionService.findTanqueDetalleValvulaActuacion(filtro);
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaDetalleValvulaActuacion!=null && listaDetalleValvulaActuacion.size()!=0)
				contador = (long)listaDetalleValvulaActuacion.size();
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<DetalleValvulaActuacionDTO> listaDetalleValvulaActuacionPaginada = listaDetalleValvulaActuacion.subList(indiceInicial > listaDetalleValvulaActuacion.size() ? listaDetalleValvulaActuacion.size() : indiceInicial, indiceFinal > listaDetalleValvulaActuacion.size() ? listaDetalleValvulaActuacion.size() : indiceFinal);
			
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaDetalleValvulaActuacionPaginada);
		} catch (Exception e) {
			log.error("error ", e);
	    }
	    return retorno;
	}
}
