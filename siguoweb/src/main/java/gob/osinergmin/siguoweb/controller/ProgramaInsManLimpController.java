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
import java.util.List;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Controller
@RequestMapping("/programaInsManLimp")
public class ProgramaInsManLimpController {
	private static final Logger log = LoggerFactory.getLogger(ProgramaInsManLimpController.class);
	
	@Inject
	private MaestroColumnaService maestroColumnaService;
 
	
	@RequestMapping(value = "/abrirProgramaInsManLimp", method = RequestMethod.GET)
	public String abrirProgramaInsManLimp(Long idUnidadSupervisada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirProgramaInsManLimp");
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
			log.error("error abrirProgramaInsManLimp", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_INSPECCION_MANTENIMIENTO_LIMPIEZA;
	}
	 
}
