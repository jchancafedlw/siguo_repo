/**
* Resumen		
* Objeto			: DatosGeneralesController.java
* Descripción		: Clase Controller DatosGeneralesController
* Fecha de Creación	: 08/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 06
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.controller;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Controller
@RequestMapping("/datosGenerales")
public class DatosGeneralesController {
	private static final Logger log = LoggerFactory.getLogger(DatosGeneralesController.class);
	
	@Inject
	private MaestroColumnaService maestroColumnaService;
	@Inject
	private UnidadSupervisadaService unidadSupervisadaService;
	
	@RequestMapping(value = "/abrirDatosGenerales", method = RequestMethod.GET)
	public String abrirDatosGenerales(Long idUnidadSupervisada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirDatosGenerales");
		try {
			List<MaestroColumnaViewDTO> listaEstablecimiento = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_ESTABLECIMIENTO);
			ActividadViewDTO actividad=(ActividadViewDTO) sesion.getAttribute(Constantes.SESION_ACTIVIDAD);
			model.addAttribute(Constantes.SESION_ESTADO_RHO, sesion.getAttribute(Constantes.SESION_ESTADO_RHO));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
			model.addAttribute(Constantes.SESION_ACTIVIDAD, actividad);
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
			model.addAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			if(actividad!=null && actividad.getCodigo()!=null){
				model.addAttribute("codigoActividadSesion", actividad.getCodigo());
			}			
			model.addAttribute("codigoActividadEstacionServicio", Constantes.ACTIVIDAD_ESTACION_SERVICIO_GRIFO);
			model.addAttribute("listaEstablecimiento", listaEstablecimiento);
		} catch (Exception ex) {
			log.error("error abrirDatosGenerales", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_DATOS_GENERALES;
	}
	
	 @RequestMapping(value = "/guardarUnidadOperativa", method = {RequestMethod.GET,RequestMethod.POST})
	 public @ResponseBody Map<String, Object> guardarDatosUnidad(UnidadSupervisadaViewDTO UnidadOperativa, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /guardarUnidadOperativa");
		Map<String, Object> retorno = new HashMap<String, Object>();
		UsuarioViewDTO usuarioViewDTO = new UsuarioViewDTO();
		ActividadViewDTO actividad=new ActividadViewDTO();
		RegistroHidrocarburoViewDTO RHO= new RegistroHidrocarburoViewDTO();
	    try{	   	
	    	usuarioViewDTO.setCodigo(Constantes.getUsuario(request));
	    	usuarioViewDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            if(sesion.getAttribute(Constantes.SESION_TIPO_ACCION).equals(Constantes.ACCION_TIPO_NUEVO)){
            	//Guardar UnidadOrganica
            	UnidadOperativa=unidadSupervisadaService.guardarUnidadSupervisada(UnidadOperativa, new ArrayList<DireccionUnidadSupervisadaViewDTO>(), usuarioViewDTO);   
            	Map<String, Object> datosUnidad=unidadSupervisadaService.getDatosUnidad(UnidadOperativa.getIdUnidadSupervisada());
            	UnidadOperativa=(UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
            	actividad=(ActividadViewDTO)datosUnidad.get("actividad");
				@SuppressWarnings("unchecked")
				List<RegistroHidrocarburoViewDTO> listaRHO=(List<RegistroHidrocarburoViewDTO>) datosUnidad.get("RHO");
				if(listaRHO!=null && listaRHO.size()!=0){
					RHO=listaRHO.get(0);
				}		
				sesion.setAttribute(Constantes.SESION_ESTADO_RHO, RHO); 
				sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, UnidadOperativa.getIdUnidadSupervisada());
				sesion.setAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, UnidadOperativa);
				sesion.setAttribute(Constantes.SESION_TIPO_ACCION, Constantes.ACCION_TIPO_MODIFICAR);
				model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
				model.addAttribute(Constantes.SESION_ACTIVIDAD, actividad);
				retorno.put("actividad", actividad);
				retorno.put("idUnidadSupervisada", UnidadOperativa.getIdUnidadSupervisada());
            } else {
            	//Actualizar UnidadOrganica
            	UnidadSupervisadaViewDTO unidadSup=(UnidadSupervisadaViewDTO) sesion.getAttribute(Constantes.SESION_UNIDAD_SUPERVISADA);
            	unidadSup.setTipoEstablecimiento(UnidadOperativa.getTipoEstablecimiento());
            	unidadSup.setNombreUnidad(UnidadOperativa.getNombreUnidad());
            	unidadSup.setRuc(UnidadOperativa.getRuc());
            	unidadSup.setNombreComercial(UnidadOperativa.getNombreComercial());
            	unidadSup.setIdActividad(UnidadOperativa.getIdActividad());
            	unidadSup.setObservaciones(UnidadOperativa.getObservaciones());
            	UnidadOperativa=unidadSupervisadaService.actualizarUnidadSupervisada(unidadSup, usuarioViewDTO);
            	sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, UnidadOperativa.getIdUnidadSupervisada());
            	sesion.setAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, UnidadOperativa);
            	model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
				model.addAttribute(Constantes.SESION_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ACTIVIDAD));
				retorno.put("actividad", sesion.getAttribute(Constantes.SESION_ACTIVIDAD));
            }            
            retorno.put("codigoOsinergmin", UnidadOperativa.getCodigoOsinergmin());
            retorno.put("unidadOperativa", UnidadOperativa);
            retorno.put("RHO", RHO);
            retorno.put(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	    }catch(Exception e){
	    	log.error("error guardarUnidadOperativa", e);
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
	    }
		return retorno;
	 }
}
