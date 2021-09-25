package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.siguoweb.dto.ExportarExcelPermisoEvpDTO;
import gob.osinergmin.siguoweb.dto.FiltroPermisoRicMasivo;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.PermisoRicMasivoDTO;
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
@RequestMapping("/permisoRicMasivo")
public class PermisoRicMasivoController {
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
				retorno = ConstantesWeb.Navegacion.PAGE_PERMISO_RIC_MASIVO_BUSQUEDA;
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
        model.addAttribute("fecha", gob.osinergmin.siguoweb.util.Constantes.getFecha());
        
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
            List<PersonalDTO> personalUnidOrgDefault = personalService.findPersonal(filtro);
            if(personalUnidOrgDefault!=null && personalUnidOrgDefault.size()>0 
                    && personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault()!=null 
                    && personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault().getUnidadOrganica()!=null){
                
                List<UnidadOrganicaDTO> unidadUO=unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault().getUnidadOrganica().getIdUnidadOrganica(),null));
                List<UnidadOrganicaDTO> subDivUO=unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(unidadUO.get(0).getIdUnidadOrganicaSuperior(),null));
                List<UnidadOrganicaDTO> divUO=unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(subDivUO.get(0).getIdUnidadOrganicaSuperior(),null));

                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getIdUnidadOrganica());
                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_SIGLA_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getSigla());
                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_DESCRIPCION_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getDescripcion());
                request.getSession().setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_DESCRIPCION_UNIDAD_ORGANICA, unidadUO.get(0).getDescripcion());
            }
            return true;
        } else {
        	log.info("Usuario no existe");
        	return false;
        }
	}

	@RequestMapping(value = "/findPermisoRicMasivo", method = {RequestMethod.POST})
    public @ResponseBody Map<String, Object> findPermisoRicMasivo(FiltroPermisoRicMasivo filtro, int rows, int page, HttpSession session, Model model, HttpServletRequest request) {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
		    log.info("procesando GET para RequestMapping UnidiadSupervisada/findPermisoRicMasivo");

			int indiceInicial = -1;
            int indiceFinal = -1;
            
            List<PermisoRicMasivoDTO> listadoPaginado = null;
            List<PermisoRicMasivoDTO> listado = permisoRicMasivoService.obtenerDatosPermisoRicMasivo(filtro);

			Long contador = (long) listado.size();
            Long numeroFilas = (contador / rows);
            if((contador % rows) > 0){
                numeroFilas = numeroFilas + 1L;
            }
            if(numeroFilas < page){
                page = numeroFilas.intValue();
            }
            if(page == 0){
                rows = 0;
            }
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
            listadoPaginado = listado.subList(indiceInicial > listado.size() ? listado.size() : indiceInicial, indiceFinal > listado.size() ? listado.size() : indiceFinal);
            
		    retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listadoPaginado);
		    
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
		} catch (Exception e) {
		    log.error("error findUnidadSupervisada", e);
		    retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return retorno;
    }
	
	@RequestMapping(value = "/abrirDialogJustificacion", method = RequestMethod.POST)
	public String abrirDialogJustificacion (Long idPermisoRicMasivo, String metodo, Long idUnidadSupervisada, HttpSession sesion, Model model ) {
		model.addAttribute("idPermisoRicMasivo", idPermisoRicMasivo);
		model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
		model.addAttribute("metodo", StringEscapeUtils.escapeHtml(metodo));
		return ConstantesWeb.Navegacion.PAGE_ABRIR_DIALOG_JUSTIFICACION_PERMISO_EVP;
	}
	 
    @RequestMapping(value = "/inactivar", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object>  inactivarPermisoRicMasivo(PermisoRicMasivoDTO permisoRicMasivoDTO, HttpServletRequest request, HttpServletResponse response, HttpSession session) {
    	Map<String, Object> retorno = new HashMap<String, Object>();
    	
        try{
        	if(esNuloBlancoJustificacion("I",permisoRicMasivoDTO)){
        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        		retorno.put(ConstantesWeb.VV_MENSAJE, "Ingrese Justificaci&oacuten");
        	}else{
        		UsuarioDTO usuarioDTO = gob.osinergmin.siguoweb.util.Constantes.getUsuarioDTO(request);
                permisoRicMasivoService.inactivar(permisoRicMasivoDTO, usuarioDTO);
        		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
                retorno.put(ConstantesWeb.VV_MENSAJE, "Se Inactiv&oacute; correctamente el permiso");
        	}
        }catch(Exception e){
        	log.error("Error al anular", e);
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
        }
        return retorno;
    }
    
	@RequestMapping(value = "/abrirDialogoNuevoPermiso", method = RequestMethod.POST)
	public String abrirDialogoNuevoPermiso(HttpServletRequest request, HttpSession session,Model model) throws Exception {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_DIALOG_BUSCAR_UNIDAD_SUPERVISADA;		
	}
	
	@RequestMapping(value = "/nuevo", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object>  nuevoPermisoRicMasivo(PermisoRicMasivoDTO permisoRicMasivoDTO, HttpServletRequest request, HttpServletResponse response, HttpSession session) {
		Map<String, Object> retorno = new HashMap<String, Object>();
	    try{
	    	if(esNuloBlancoJustificacion("N",permisoRicMasivoDTO)){
	    		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    		retorno.put(ConstantesWeb.VV_MENSAJE, "Ingrese Justificaci&oacuten");
	    	}else{
	    		UsuarioDTO usuarioDTO = gob.osinergmin.siguoweb.util.Constantes.getUsuarioDTO(request);
		    	permisoRicMasivoDTO = permisoRicMasivoService.nuevo(permisoRicMasivoDTO, usuarioDTO);
		    	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
		    	retorno.put(ConstantesWeb.VV_MENSAJE, "Se Inactiv&oacute; correctamente el permiso");
	    	}
	    }catch(Exception e){
	    	log.error("Error al insertar", e);
	    	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    	retorno.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
	    }
	    return retorno;
	}
	 
	@RequestMapping(value = "/findUnidadSupervisada", method = {RequestMethod.POST})
    public @ResponseBody Map<String, Object> findUnidadSupervisada(FiltroPermisoRicMasivo filtro, int rows, int page, HttpSession session, Model model, HttpServletRequest request) {
		Map<String, Object> retorno = new HashMap<String, Object>();
		try {
		    log.info("procesando GET para RequestMapping UnidiadSupervisada/findUnidadSupervisada");

			int indiceInicial = -1;
            int indiceFinal = -1;
            
            List<UnidadSupervisadaDTO> listadoPaginado = null;
            List<UnidadSupervisadaDTO> listado = permisoRicMasivoService.listarUnidadSupervisada(filtro);

			Long contador = (long) listado.size();
            Long numeroFilas = (contador / rows);
            if((contador % rows) > 0){
                numeroFilas = numeroFilas + 1L;
            }
            if(numeroFilas < page){
                page = numeroFilas.intValue();
            }
            if(page == 0){
                rows = 0;
            }
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
            listadoPaginado = listado.subList(indiceInicial > listado.size() ? listado.size() : indiceInicial, indiceFinal > listado.size() ? listado.size() : indiceFinal);
            
		    retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listadoPaginado);
		    
			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
		} catch (Exception e) {
		    log.error("error findUnidadSupervisada", e);
		    retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return retorno;
    }
		
    @RequestMapping(value = "/unidadSupervisadaJSON", method = RequestMethod.GET)
    public void listarUnidadSupervisadaJSON(HttpServletRequest request, HttpServletResponse response,
    							@RequestParam(value = "term", required = true)	String	nombreUnidadSupervisadaLike
    							){
    	log.info("Procesando GET para RequestMapping /permisoRicMasivo/unidadSupervisadaJSON");
    	List<GenericBeanDTO> result = null;
    	response.setContentType("application/json; charset=UTF-8");
        try{
        	result = permisoRicMasivoService.listarUnidadSupervisadaPermiso(nombreUnidadSupervisadaLike);
        	ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        }catch(Exception ex){
        	log.error("Ocurrió un error al procesar el RequestMapping /permisoRicMasivo/unidadSupervisadaJSON", ex);
        	try{
        		result = new ArrayList<GenericBeanDTO>();
        		ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        	}catch(Exception ex2){}
        }
    }
   
	@RequestMapping(value = "/abrirDialogExportarExcel", method = RequestMethod.POST)
	public String abrirDialogExportarExcel (String accion, HttpSession sesion, Model model ) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_DIALOG_EXPORTAR_EXCEL;
	}
	
	@RequestMapping(value = "/busquedaExportarExcel", method =RequestMethod.GET)
	public @ResponseBody void busquedaExportarExcel(FiltroPermisoRicMasivo filtro, HttpServletResponse response) throws Exception{
		ExportarExcelPermisoEvpDTO exportarExcelDto;
		String FILE_NAME_EXTENSION = ".xlsx";
		String FILE_NAME = "ReportePermisosEvp";
	    
		DateFormat dateFormat1 = new SimpleDateFormat("ddMMyyyyHHmm");
		Date date = new Date();
		String dateTimeFmt = dateFormat1.format(date);
		
		exportarExcelDto = permisoRicMasivoService.busquedaExportarExcel(filtro);

		byte[] byteArr = exportarExcelDto.getOutArray();
		String fileName = FILE_NAME + "-" + dateTimeFmt + FILE_NAME_EXTENSION;
		String contentType = "application/vnd.ms-excel";
		String headerKey = "Content-Disposition";

		try {
			File file = new File(fileName);
			FileUtils.writeByteArrayToFile(file, byteArr);
			InputStream inputStream = FileUtils.openInputStream(file);
			response.setContentType(contentType);
			response.setHeader(headerKey, "attachment; filename=" + file.getName());
			response.setContentLength((int)file.length());
			FileCopyUtils.copy(inputStream, response.getOutputStream());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private boolean esNuloBlancoJustificacion(String metodo, PermisoRicMasivoDTO permisoRicMasivoDTO){
		boolean resultado = true;
		if(metodo.equals("I")){
			if(permisoRicMasivoDTO.getJustificacionAnulacion() != null && !permisoRicMasivoDTO.getJustificacionAnulacion().trim().equals("")){
				resultado = false;
			}
		}else if(metodo.equals("N")){
			if(permisoRicMasivoDTO.getJustificacionRegistro() != null && !permisoRicMasivoDTO.getJustificacionRegistro().trim().equals("")){
				resultado = false;
			}
		}
		return resultado;
	}
	
}
