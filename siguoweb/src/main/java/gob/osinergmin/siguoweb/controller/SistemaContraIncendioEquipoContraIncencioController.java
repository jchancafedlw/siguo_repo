/**
* Resumen		
* Objeto			: SistemaContraIncendioEquipoContraIncencioController.js
* Descripción		: Clase Controller SistemaContraIncendioEquipoContraIncencioController.java
* Fecha de Creación	: 30/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS xx
* Autor				: vubaldo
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
import gob.osinergmin.mdicommon.domain.dto.EquipoContraIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.EquipoContraIncendioFilter;
import gob.osinergmin.siguoweb.service.EquipoContraIncendioService;
import gob.osinergmin.siguoweb.service.exception.EquipoContraIncendioException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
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
@RequestMapping("/equipoContraIncendio")
public class SistemaContraIncendioEquipoContraIncencioController {

	private static final Logger log = LoggerFactory.getLogger(SistemaContraIncendioEquipoContraIncencioController.class);
	
	@Inject
	private EquipoContraIncendioService equipoContraIncendioService;
    String mensajeError="";

	@RequestMapping(value="/abrirEquipoContraIncendio", method = RequestMethod.GET)
	public String abrirEquipoContraIncendio( Long idUnidadSupervisada, Model model , HttpSession session )throws EquipoContraIncendioException{
		log.info("Procesando GET para RequestMapping /abrirEquipoContraIncendio");		
		try {	
			List<EquipoContraIncendioDTO> listaEquipoContraIncendioDTO = new ArrayList<EquipoContraIncendioDTO>();
			model.addAttribute("idUnidadSupervisada",idUnidadSupervisada);

			EquipoContraIncendioFilter filtro=new EquipoContraIncendioFilter();
			filtro.setIdUnidadSupervisada(idUnidadSupervisada);			
			listaEquipoContraIncendioDTO  = equipoContraIncendioService.findEquipoContraIncendio(filtro);
		    if(listaEquipoContraIncendioDTO!=null && listaEquipoContraIncendioDTO.size()>0){
		    	model.addAttribute("equipo", listaEquipoContraIncendioDTO.get(0));
		    }	
		} catch (Exception e) {
			log.error("Error al abrir la abrirEquipoContraIncendio ", e);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_EQUIPO_CONTRA_INCENDIO;
	}
	
  @RequestMapping(value = "/guardarEquipoContraIncendio", method = RequestMethod.POST)
  public @ResponseBody Map<String, Object>  guardarEquipoContraIncendio(String accion, EquipoContraIncendioDTO equipo, HttpServletRequest request, HttpSession sesion, Model model) throws EquipoContraIncendioException{
        log.info("procesando guardarEquipoContraIncendio");
        Map<String, Object> salida = new HashMap<String, Object>();
        List<EquipoContraIncendioDTO> listaEquipoContraIncendioDTO = new ArrayList<EquipoContraIncendioDTO>();
        try {	       	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
           
            if( accion.equals(Constantes.ACCION_NUEVO)){
            	log.info("procesando ACCION_NUEVO");
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	equipo.setEstado(Constantes.CONSTANTE_ACTIVO);
            	equipo=equipoContraIncendioService.guardarEquipoContraIncendio(equipo, usuarioDTO);
            	
            	salida.put("equipo", equipo);
            	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
				salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
            	
            } else  if (accion.equals(Constantes.ACCION_MODIFICAR)) {
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
            	
            	EquipoContraIncendioFilter filtro=new EquipoContraIncendioFilter();
    			filtro.setIdEquipoContraIncendio(equipo.getIdEquipoContraIncendio());			
    			listaEquipoContraIncendioDTO  = equipoContraIncendioService.findEquipoContraIncendio(filtro);
    			if(listaEquipoContraIncendioDTO!=null && listaEquipoContraIncendioDTO.size()>0){
    				EquipoContraIncendioDTO registro=listaEquipoContraIncendioDTO.get(0);
    				//Validar que exista cambios a modificar
    				if(!(registro.getGabineteManguerasClaseI().equals(equipo.getGabineteManguerasClaseI()) &&
    						registro.getGabineteManguerasClaseIi().equals(equipo.getGabineteManguerasClaseIi())	&&
    						registro.getGabineteManguerasClaseIii().equals(equipo.getGabineteManguerasClaseIii()) &&
    						registro.getHidrantesPlanta().equals(equipo.getHidrantesPlanta()) &&
    						registro.getConexionBomberos().equals(equipo.getConexionBomberos()) &&
    						registro.getMonitoresAgua().equals(equipo.getMonitoresAgua()))){
    					
    					registro.setGabineteManguerasClaseI(equipo.getGabineteManguerasClaseI());
        				registro.setGabineteManguerasClaseIi(equipo.getGabineteManguerasClaseIi());
        				registro.setGabineteManguerasClaseIii(equipo.getGabineteManguerasClaseIii());
        				registro.setHidrantesPlanta(equipo.getHidrantesPlanta());
        				registro.setConexionBomberos(equipo.getConexionBomberos());
        				registro.setMonitoresAgua(equipo.getMonitoresAgua());
        				equipo=equipoContraIncendioService.actualizarEquipoContraIncendio(registro, usuarioDTO);
        				
        				salida.put("equipo", equipo);
        				salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
        				salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
    				
    				}else{
    					salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
        				salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
    				}
    				
    		    } 
            }
            model.addAttribute("accionMantenimientoEquipo", accion);	            
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarElemento,",e);
        }
        return salida;
    }
}
