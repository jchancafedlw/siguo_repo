package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.RolDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.siguoweb.dto.ExportarExcelPermisoEvpDTO;
import gob.osinergmin.siguoweb.dto.FiltroPermisoRicMasivo;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.ModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.PermisoRicMasivoDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.PermisoRicMasivoService;
import gob.osinergmin.siguoweb.service.PersonalService;
import gob.osinergmin.siguoweb.service.UnidadOrganicaService;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.siguoweb.service.exception.UnidadOrganicaException;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.JsonUtil;
import gob.osinergmin.siguoweb.util.ResponseUtil;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/permisoSiguo")
public class MantenimentoPermisoRoles {
	private static final Logger log = LoggerFactory.getLogger(UnidadSupervisadaController.class);
	
	@Inject
	private PermisoRicMasivoService permisoRicMasivoService;

	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
	@Inject
	PersonalService personalService;
	
	@Inject
	UnidadOrganicaService unidadOrganicaService;

	
	@RequestMapping(method = RequestMethod.GET)
	public String busqueda(Model model,HttpServletRequest request,ServletResponse response,HttpSession session) {
		String retorno = null;
		try {
		//----------------------------------------------------
	        //----------------------------------------------------
	        //FRAGMENTO DE CÓDIGO TEMPORAL!!!
	        //el siguiente fragmento de código sólo se utiliza para dejar de usar el Módulo de Seguridad de Osinergmin
	        //debe ser comentado cuando se hagan despliegues a los ambientes de Osinergmin, cuando se haga esto también se debe descomentar los filter mappings del SecurityFilter en el web.xml
	        //usar la variable j_username según el usuario con el que se quiera realizar las pruebas (no es necesario el password)
	        /*String j_username = "KSILVAP";
	        session.setAttribute("j_username", j_username);
	        session.setAttribute("xxp", "IN/MO/EL/CO");
	        session.setAttribute("listarParametros", "true");
	        session.setAttribute("modificarParametros", "true");
	        session.setAttribute("subirArchivos", "true");*/
	        //----------------------------------------------------
	        //----------------------------------------------------
			boolean sessionUser = getSesion(model, request, response, session);
			if(sessionUser){
				retorno = ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_PERMISOS_ROLES;
			}else{
				retorno = ConstantesWeb.Navegacion.PAGE_SIGUO_VISTA_DESAUTORIZADA;
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
		return retorno;
	}
	
	public boolean getSesion(Model model,HttpServletRequest request,ServletResponse response,HttpSession session) throws PersonalException, UnidadOrganicaException{
		log.info("Controlador getSesion");
		PersonalDTO personal=null;
		PersonalFilter filtro=new PersonalFilter();
		
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_UNIDAD_SUPERVISADA, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ACTIVIDAD, null);	
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_ACTIVIDAD, null);	
		
        String username=  gob.osinergmin.siguoweb.util.Constantes.getUsuario(request);
        model.addAttribute("usuario", gob.osinergmin.siguoweb.util.Constantes.getUsuario(request));
        model.addAttribute("fecha", gob.osinergmin.siguoweb.util.Constantes.getFechaNew());
        
        List<PersonalDTO> listPersona=personalService.findPersonal(new PersonalFilter(username,null));
        
        if(listPersona.size()>0){
            personal=listPersona.get(0);
        }
        
        if(personal!=null && personal.getRol()!=null && personal.getRol().getIdentificadorRol()!=null){
            request.getSession().setAttribute("idPersonal", personal.getIdPersonal());
            request.getSession().setAttribute("idPersonalSiged", personal.getIdPersonalSiged());
            request.getSession().setAttribute("identificadorRol", personal.getRol().getIdentificadorRol());
            model.addAttribute("nombreRol", personal.getRol().getNombreRol());
            
            filtro.setIdPersonal(personal.getIdPersonal());
            filtro.setFlagDefault(gob.osinergmin.siguoweb.util.Constantes.CONSTANTE_ACTIVO);
            
            List<PersonalDTO> personalList = personalService.findPersonalList();
            List<RolDTO> rolesList = personalService.findRolesList();


            model.addAttribute("listPersonal", personalList);
            model.addAttribute("rolesList", rolesList);


            return true;
        } else {
        	log.info("Usuario no existe");
        	return false;
        }
	}

	
	@RequestMapping(value = "/obtenerModuloSeccion", method = {RequestMethod.POST})
	public @ResponseBody Map<String, Object> findPermisoRicMasivo(@RequestParam("idPersonal") Long idPersonal,
			@RequestParam("idRol") Long idRol,
	        HttpServletRequest request) {

	    Map<String, Object> retorno = new HashMap<String, Object>();
		try {
		    log.info("procesando GET para RequestMapping UnidiadSupervisada/obtenerModuloSeccion");

            List<ModuloSeccionDTO> rolPermisosList = personalService.findRolPermisosList();
            List<PersonalModuloSeccionDTO> personalModuloList = personalService.findPersonalModulo(idPersonal,idRol);
          
            
			retorno.put("filasPermisos", personalModuloList);
			retorno.put("filas", rolPermisosList);
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
		} catch (Exception e) {
		    log.error("error findUnidadSupervisada", e);
		    retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return retorno;
    }
	
	
	 
    @RequestMapping(value = "/actualizarRolUsuario", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> actualizarRolUsuario(
            @RequestParam("idPersonal") Long idPersonal,
            @RequestParam("idRol") Long idRol , HttpServletRequest request,ServletResponse response,HttpSession session) { 
    	
    	Map<String, Object> retorno = new HashMap<String, Object>();

        try{
        		UsuarioDTO usuarioDTO = gob.osinergmin.siguoweb.util.Constantes.getUsuarioDTO(request);
        		personalService.actualizarRol(idPersonal,idRol, usuarioDTO);
        		
        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
                retorno.put(ConstantesWeb.VV_MENSAJE, "Se actualizo correctamente el rol");
        	
        }catch(Exception e){
        	log.error("Error al anular", e);
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
        }
        return retorno;
    }
    

	@RequestMapping(value = "/grabarPermisos", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object>  nuevoPermisoRicMasivo(PersonalModuloSeccionDTO personalModuloSeccionDTO, HttpServletRequest request, HttpServletResponse response, HttpSession session) {
		Map<String, Object> retorno = new HashMap<String, Object>();
	    try{
	    	
	        List<PersonalModuloSeccionDTO> personalModuloList = personalService.findPersonalModuloTrue(personalModuloSeccionDTO);
	        
	        
	        
	    	if(personalModuloList.isEmpty()){
	    		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	    		retorno.put(ConstantesWeb.VV_MENSAJE, "Se agregó correctamente el permiso al usuario");
	    		UsuarioDTO usuarioDTO = gob.osinergmin.siguoweb.util.Constantes.getUsuarioDTO(request);
	    		personalModuloSeccionDTO = personalService.create(personalModuloSeccionDTO, usuarioDTO);

	    	}else{
	    		UsuarioDTO usuarioDTO = gob.osinergmin.siguoweb.util.Constantes.getUsuarioDTO(request);
	    		personalModuloSeccionDTO.setIdPersonalModuloSeccion(personalModuloList.get(0).getIdPersonalModuloSeccion());
	    		personalModuloSeccionDTO = personalService.update(personalModuloSeccionDTO,usuarioDTO);
		    	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
		    	retorno.put(ConstantesWeb.VV_MENSAJE, "Se actualizó correctamente el permiso al usuario");
	    	}
	    }catch(Exception e){
	    	log.error("Error al insertar", e);
	    	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    	retorno.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
	    }
	    return retorno;
	}
	
}
