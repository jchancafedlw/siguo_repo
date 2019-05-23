package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.ExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.NivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.ZonaGeograficaDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroNivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.enums.ListMaestroColumnaSortFieldEnum;
import gob.osinergmin.siguoweb.enums.ListNivelExistenciaCombustibleSortFieldEnum;
import gob.osinergmin.siguoweb.enums.SortOrder;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.NivelExistenciaCombustibleService;
import gob.osinergmin.siguoweb.service.PersonalService;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.service.RegistroInventarioCombustiblesService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.UnidadOrganicaService;
import gob.osinergmin.siguoweb.service.ZonaGeograficaService;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.siguoweb.service.exception.UnidadOrganicaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.CustomJsonUtil;
import gob.osinergmin.siguoweb.util.JsonUtil;
import gob.osinergmin.siguoweb.util.ResponseUtil;
import gob.osinergmin.siguoweb.util.jqgrid.JqGridUtil;

import java.io.File;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("panelControlInventarioCombustiblesController")
@RequestMapping("/panelControlInventarioCombustibles")
public class PanelControlInventarioCombustiblesController {
	
	@Inject
	private RegistroInventarioCombustiblesService registroInventarioCombustiblesService;
	@Inject
	private NivelExistenciaCombustibleService nivelExistenciaCombustibleService;
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaService;
	@Inject
	private UbigeoService ubigeoService;
	@Inject
	private ZonaGeograficaService zonaGeograficaService;
	@Inject
	private ProductoService productoService;
	@Inject
	private PersonalService personalService;
	@Inject
	private UnidadOrganicaService unidadOrganicaService;
	
	private static final Logger LOG = LoggerFactory.getLogger(PanelControlInventarioCombustiblesController.class);
	
	@RequestMapping(method = RequestMethod.GET)
	public String busqueda(Model model, HttpServletRequest request, ServletResponse response, HttpSession session) {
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
			
			boolean sessionUser = this.getSesion(model, request, response, session);
			if(sessionUser){
				retorno = ConstantesWeb.Navegacion.PAGE_PANEL_CONTROL_INVENTARIO_COMBUSTIBLES;
			}else{
				retorno = ConstantesWeb.Navegacion.PAGE_SIGUO_VISTA_DESAUTORIZADA;
			}
			
			session.removeAttribute("filtrosNivelesExistenciaCombustibles");
			session.removeAttribute("filtrosExistenciasCombustibles");
		}catch(Exception ex){
			LOG.error("Ocurrió un error al intentar ingresar al Panel de Control de Inventario de Combustibles", ex);
		}
		return retorno;
	}
	
	private boolean getSesion(Model model, HttpServletRequest request, ServletResponse response, HttpSession session) throws PersonalException, UnidadOrganicaException{
		LOG.info("Controlador getSesion");
		PersonalDTO personal = null;
		PersonalFilter filtro = new PersonalFilter();
		
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_UNIDAD_SUPERVISADA, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_UNIDAD_SUPERVISADA, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_TIPO_ACCION, null);
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ACTIVIDAD, null);	
		session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.SESION_ID_ACTIVIDAD, null);
		
        String username = Constantes.getUsuario(request);
        model.addAttribute("usuario", gob.osinergmin.siguoweb.util.Constantes.getUsuario(request));
        model.addAttribute("fecha", gob.osinergmin.siguoweb.util.Constantes.getFecha());
        
        List<PersonalDTO> listPersona = personalService.findPersonal(new PersonalFilter(username, null));
        if(listPersona.size() > 0){
            personal = listPersona.get(0);
        }
        
        if(personal != null && personal.getRol() != null && personal.getRol().getIdentificadorRol() != null){
            session.setAttribute("idPersonal", personal.getIdPersonal());
            session.setAttribute("idPersonalSiged", personal.getIdPersonalSiged());
            session.setAttribute("identificadorRol", personal.getRol().getIdentificadorRol());
            model.addAttribute("nombreRol", personal.getRol().getNombreRol());
            
            filtro.setIdPersonal(personal.getIdPersonal());
            filtro.setFlagDefault(Constantes.CONSTANTE_ACTIVO);
            List<PersonalDTO> personalUnidOrgDefault = personalService.findPersonal(filtro);
            if(personalUnidOrgDefault != null && personalUnidOrgDefault.size() > 0 
                    && personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault() != null 
                    && personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault().getUnidadOrganica() != null
                    ){
                List<UnidadOrganicaDTO> unidadUO = unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(personalUnidOrgDefault.get(0).getPersonalUnidadOrganicaDefault().getUnidadOrganica().getIdUnidadOrganica(), null));
                List<UnidadOrganicaDTO> subDivUO = unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(unidadUO.get(0).getIdUnidadOrganicaSuperior(), null));
                List<UnidadOrganicaDTO> divUO = unidadOrganicaService.findUnidadOrganica(new UnidadOrganicaFilter(subDivUO.get(0).getIdUnidadOrganicaSuperior(), null));

                session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getIdUnidadOrganica());
                session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_SIGLA_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getSigla());
                session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_DESCRIPCION_UNIDAD_ORGANICA_DIVISION, divUO.get(0).getDescripcion());
                session.setAttribute(gob.osinergmin.siguoweb.util.Constantes.PERSONAL_DESCRIPCION_UNIDAD_ORGANICA, unidadUO.get(0).getDescripcion());
            }
            return true;
        }else{
        	LOG.info("Usuario no existe");
        	return false;
        }
	}
	
	@RequestMapping(value = "/listarTiposNivelExistenciaCombustibleBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarTiposNivelExistenciaCombustibleBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.CODIGO_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarTiposNivelExistenciaCombustibleBean", ex);
        }
        return result;
    }
	
	@RequestMapping(value = "/listarDepartamentosBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarDepartamentosBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoUbigeo = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoUbigeo = Constantes.ESTADO_ACTIVO;
        	}
            result = ubigeoService.listarDepartamentosBean(estadoUbigeo);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarDepartamentosBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarProvinciasBean/{codigoDepartamentoUbigeo}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarProvinciasBean(@PathVariable String codigoDepartamentoUbigeo, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoUbigeo = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoUbigeo = Constantes.ESTADO_ACTIVO;
        	}
            result = ubigeoService.listarProvinciasBean(codigoDepartamentoUbigeo, estadoUbigeo);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarProvinciasBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarDistritosBean/{codigoProvinciaUbigeo}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarDistritosBean(@PathVariable String codigoProvinciaUbigeo, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoUbigeo = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoUbigeo = Constantes.ESTADO_ACTIVO;
        	}
            result = ubigeoService.listarDistritosBean(codigoProvinciaUbigeo, estadoUbigeo);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarDistritosBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarZonasGeograficasBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarZonasGeograficasBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoZonaGeografica = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoZonaGeografica = Constantes.ESTADO_ACTIVO;
        	}
            result = zonaGeograficaService.listarZonasGeograficasBean(null, estadoZonaGeografica);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarZonasGeograficasBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarProductosBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarProductosBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoProducto = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoProducto = Constantes.ESTADO_ACTIVO;
        	}
            result = productoService.listarProductosBean(estadoProducto);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarProductosBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarProductosByUnidadSupervisadaBean/{idUnidadSupervisada}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarProductosBean(@PathVariable Long idUnidadSupervisada, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
            result = nivelExistenciaCombustibleService.listarProductosUnidadSupervisadaBean(idUnidadSupervisada, soloActivos.booleanValue());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarProductosByUnidadSupervisadaBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarCompartimientosUnidadSupervisadaProductoBean/{idUnidadSupervisada}/{idProducto}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarCompartimientosProductoUnidadSupervisadaBean(@PathVariable Long idUnidadSupervisada, @PathVariable Long idProducto, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
    	try{
    		result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoBean(idUnidadSupervisada, idProducto, soloActivos.booleanValue());
    	}catch(Exception ex){
    		LOG.error("Ocurró un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarCompartimientosProductoUnidadSupervisadaBean", ex);
    	}
		return result;
    }
    
    @RequestMapping(value = "/listarTiposUmbralAlertasNivelExistenciaCombustibleBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarTiposUmbralAlertasNivelExistenciaCombustibleBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.CODIGO_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarTiposUmbralAlertasNivelExistenciaCombustibleBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustibleBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustibleBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_FRECUENCIAS_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.CODIGO_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustibleBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarRiesgosNivelExistenciaCombustibleBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarRiesgosNivelExistenciaCombustibleBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_RIESGOS_NIVEL_EXISTENCIA_COMBUSTIBLE, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.CODIGO_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarRiesgosNivelExistenciaCombustibleBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/entidadesJSON", method = RequestMethod.GET)
    public void listarEntidadesJSON(HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "tipoNivelExistencia", required = true)	String	tipoNivelExistencia,
    		@RequestParam(value = "estadoEntidad", required = true)			String	estadoEntidad,
    		@RequestParam(value = "term", required = true)					String	nombreEntidad
    		){
		LOG.info("Procesando GET para RequestMapping /solicitudOpinion/proyectosIniciativasContratosJSON");
    	List<GenericBeanDTO> result = null;
    	response.setContentType("application/json; charset=UTF-8");
        try{
        	result = nivelExistenciaCombustibleService.listarEntidadesBean(nombreEntidad, tipoNivelExistencia, estadoEntidad);
        	ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /proyecto/proyectosIniciativasContratosJSON", ex);
        	try{
        		result = new ArrayList<GenericBeanDTO>();
        		ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        	}catch(Exception ex2){}
        }
    }
    
    @RequestMapping(value = "/zonasGeograficasJSON", method = RequestMethod.GET)
    public void listarZonasGeograficasJSON(HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "estadoZonaGeografica", required = true)	String	estadoZonaGeografica,
    		@RequestParam(value = "term", required = true)					String	nombreZonaGeografica
    		){
    	LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/listarZonasGeograficasJSON");
    	List<GenericBeanDTO> result = null;
    	response.setContentType("application/json; charset=UTF-8");
        try{
        	result = zonaGeograficaService.listarZonasGeograficasBean(nombreZonaGeografica, estadoZonaGeografica);
        	ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarZonasGeograficasJSON", ex);
        	try{
        		result = new ArrayList<GenericBeanDTO>();
        		ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        	}catch(Exception ex2){}
        }
    }
    
    @RequestMapping(value = "/productosJSON", method = RequestMethod.GET)
    public void productosJSON(HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "idUnidadSupervisada", required = false)	Long	idUnidadSupervisada,
    		@RequestParam(value = "estadoProducto", required = true)		String	estadoProducto,
    		@RequestParam(value = "term", required = true)					String	nombreProducto
    		){
    	LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/productosJSON");
    	List<GenericBeanDTO> result = null;
    	response.setContentType("application/json; charset=UTF-8");
        try{
        	boolean soloActivos = false;
        	if(estadoProducto != null && estadoProducto.equals(Constantes.ESTADO_ACTIVO)){
        		soloActivos = true;
        	}
        	result = nivelExistenciaCombustibleService.listarProductosUnidadSupervisadaBean(idUnidadSupervisada, nombreProducto, soloActivos);
        	ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/productosJSON", ex);
        	try{
        		result = new ArrayList<GenericBeanDTO>();
        		ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        	}catch(Exception ex2){}
        }
    }
    
    @RequestMapping(value = "/obtenerZonaGeografica/{idZonaGeografica}", method = RequestMethod.GET)
    public @ResponseBody ZonaGeograficaDTO obtenerZonaGeografica(@PathVariable Long idZonaGeografica) throws Exception {
        LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/obtenerZonaGeografica");
        ZonaGeograficaDTO zonaGeograficaDTO = null;
        try{
        	zonaGeograficaDTO = zonaGeograficaService.obtenerZonaGeografica(idZonaGeografica, false);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/obtenerZonaGeografica", ex);
        	zonaGeograficaDTO = new ZonaGeograficaDTO();
        }
        return zonaGeograficaDTO;
    }
    
    @RequestMapping(value = "/obtenerIdUnidadSupervisada/{codigoOsinergminUnidadSupervisada}", method = RequestMethod.GET)
    public @ResponseBody Map<String, String> obtenerIdUnidadSupervisada(@PathVariable String codigoOsinergminUnidadSupervisada) throws Exception {
        LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/obtenerIdUnidadSupervisada");
        Map<String, String> datos = new HashMap<String, String>();
        String idUnidadSupervisada = null;
        MdiUnidadSupervisada unidadSupervisada = nivelExistenciaCombustibleService.obtenerUnidadSupervisadaByCodigoOsinergmin(codigoOsinergminUnidadSupervisada);
        if(unidadSupervisada != null){
        	idUnidadSupervisada = unidadSupervisada.getIdUnidadSupervisada().toString();
        }
        datos.put("idUnidadSupervisada", idUnidadSupervisada);
        return datos;
    }
    
    @RequestMapping(value = "/obtenerColorPorDefectoProducto", method = RequestMethod.GET)
    public @ResponseBody Map<String, String> obtenerColorPorDefectoProducto() throws Exception {
        LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/obtenerColorPorDefectoProducto");
        Map<String, String> datos = new HashMap<String, String>();
        String colorPorDefectoProducto = null;
        MaestroColumnaDTO maestroColumnaDTO = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_COLOR_POR_DEFECTO_PRODUCTO, Constantes.CODIDO_COLOR_POR_DEFECTO_PRODUCTO);
        if(maestroColumnaDTO != null){
        	colorPorDefectoProducto = maestroColumnaDTO.getDescripcion();
        }
        datos.put("colorPorDefectoProducto", colorPorDefectoProducto);
        return datos;
    }
        
    @RequestMapping(value = "/listarNivelesExistenciaCombustible", method = RequestMethod.GET)
    public void listarNivelesExistenciaCombustible(Model model, HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "idTipoNivelExistenciaCombustibleMaestro", required = false)		Long		idTipoNivelExistenciaCombustibleMaestro,
    		@RequestParam(value = "idDepartamento", required = false)								String		idDepartamento,
            @RequestParam(value = "idProvincia", required = false)									String		idProvincia,
            @RequestParam(value = "idDistrito", required = false)									String		idDistrito,
            @RequestParam(value = "idZonaGeografica", required = false)								Long		idZonaGeografica,
            @RequestParam(value = "idUnidadSupervisada", required = false)							Long		idUnidadSupervisada,
            @RequestParam(value = "idProducto", required = false)									Long		idProducto,
            @RequestParam(value = "idCompartimiento", required = false)								Long		idCompartimiento,
            @RequestParam(value = "estadoNivelExistenciaCombustible", required = false)				String		estadoNivelExistenciaCombustible,
    		@RequestParam(value = "page", required = true)											Integer		page,
            @RequestParam(value = "rows", required = true)											Integer		recordsPerPage,
            @RequestParam(value = "sidx", required = false)											String		sortCriteria,
            @RequestParam(value = "sord", required = false)											String		sortType
    		) {

        LOG.info("procesando GET para RequestMapping de /panelControlInventarioCombustibles/listarNivelesExistenciaCombustible");
        
    	FiltroNivelExistenciaCombustibleDTO filtros = new FiltroNivelExistenciaCombustibleDTO();
    	filtros.setIdTipoNivelExistenciaCombustibleMaestro(idTipoNivelExistenciaCombustibleMaestro);
    	filtros.setIdDepartamento(idDepartamento);
        filtros.setIdProvincia(idProvincia);
        filtros.setIdDistrito(idDistrito);
        filtros.setIdZonaGeografica(idZonaGeografica);
        filtros.setIdUnidadSupervisada(idUnidadSupervisada);
    	filtros.setIdProducto(idProducto);
    	filtros.setIdCompartimiento(idCompartimiento);
    	filtros.setEstadoNivelExistenciaCombustible(estadoNivelExistenciaCombustible);
    	
    	filtros.setSortField(ListNivelExistenciaCombustibleSortFieldEnum.fromKey(sortCriteria));
        filtros.setSortOrder(SortOrder.fromValue(sortType));
        
        filtros.setStartPage(page);
        filtros.setRowsPerPage(recordsPerPage);
        
        LOG.debug("buscando con filtros: " + filtros.toString());
        request.getSession().setAttribute("filtrosNivelesExistenciaCombustibles", filtros);

        String json = null;
        try{
        	Long totalRecords = nivelExistenciaCombustibleService.getCantidadNivelesExistenciaCombustibles(filtros);
	        if(totalRecords.longValue() > 0){
	        	List<NivelExistenciaCombustibleDTO> resultado = nivelExistenciaCombustibleService.listarNivelesExistenciaCombustibles(filtros);
	            json = CustomJsonUtil.buildJSONNivelesExistenciaCombustibles(resultado, totalRecords, page, recordsPerPage);
	        }else{
	        	json = CustomJsonUtil.emptyJSONForJqGrid();
	        }
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/listarNivelesExistenciaCombustible", ex);
        	json = CustomJsonUtil.emptyJSONForJqGrid();
        }
        JqGridUtil.printJSONOnGrid(response, json);
    }
    
    @RequestMapping(value = "/registrarNivelExistencia", method = RequestMethod.POST)
    public @ResponseBody Map<String, ? extends Object> registrarNivelExistencia(@RequestBody NivelExistenciaCombustibleDTO nivelExistenciaCombustible, Model model, HttpServletRequest request) {
        LOG.info("Procesando POST para RequestMapping /panelControlInventarioCombustibles/registrarNivelExistencia");
        
        try{
        	//para completar datos del DTO a enviar
        	nivelExistenciaCombustible.setUsuario(Constantes.getUsuario(request));
        	nivelExistenciaCombustible.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
        	//para registrar la solicitud
        	nivelExistenciaCombustible = nivelExistenciaCombustibleService.registrarNivelExistenciaCombustible(nivelExistenciaCombustible);
        
        	return Collections.singletonMap("idNivelExistenciaCombustible", nivelExistenciaCombustible.getIdNivelExistenciaCombustible());
        }catch(BusinessException bex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /registroSolicitudConversion/registrarNivelExistencia: " + bex.getMessage());
        	return Collections.singletonMap("error", ("El registro del Nivel de Existencias de Combustible no fue satisfactorio") + " " + bex.getMessage());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /registroSolicitudConversion/registrarNivelExistencia", ex);
        	return Collections.singletonMap("error", "El registro del Nivel de Existencias de Combustible no fue satisfactorio");
        }
    }
    
    @RequestMapping(value = "/obtenerNivelExistenciaCombustible/{idNivelExistenciaCombustible}", method = RequestMethod.GET)
    public @ResponseBody NivelExistenciaCombustibleDTO obtenerNivelExistenciaCombustible(@PathVariable Long idNivelExistenciaCombustible) throws Exception {
        LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/obtenerNivelExistenciaCombustible");
        NivelExistenciaCombustibleDTO nivelExistenciaCombustibleDTO = null;
        try{
        	nivelExistenciaCombustibleDTO = nivelExistenciaCombustibleService.obtenerNivelExistenciaCombustible(idNivelExistenciaCombustible, false);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/obtenerNivelExistenciaCombustible", ex);
        	nivelExistenciaCombustibleDTO = new NivelExistenciaCombustibleDTO();
        }
        return nivelExistenciaCombustibleDTO;
    }
	
    @RequestMapping(value = "/anularNivelExistencia", method = RequestMethod.POST)
    public @ResponseBody Map<String, ? extends Object> anularNivelExistencia(@RequestBody NivelExistenciaCombustibleDTO nivelExistenciaCombustible, Model model, HttpServletRequest request) {
        LOG.info("Procesando POST para RequestMapping /panelControlInventarioCombustibles/anularNivelExistencia");
        
        try{
        	//para completar datos del DTO a enviar
        	nivelExistenciaCombustible.setUsuario(Constantes.getUsuario(request));
        	nivelExistenciaCombustible.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	nivelExistenciaCombustible.setAnular(true);
        	
        	nivelExistenciaCombustible = nivelExistenciaCombustibleService.registrarNivelExistenciaCombustible(nivelExistenciaCombustible);
        
        	return Collections.singletonMap("idNivelExistenciaCombustible", nivelExistenciaCombustible.getIdNivelExistenciaCombustible());
        }catch(BusinessException bex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/anularNivelExistencia: " + bex.getMessage());
        	return Collections.singletonMap("error", "La anulaci\u00f3n de la Conguraci\u00f3n del Nivel de Existencia no fue satisfactoria." + " " + bex.getMessage());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/anularNivelExistencia", ex);
        	return Collections.singletonMap("error", "La anulaci\u00f3n de la Conguraci\u00f3n del Nivel de Existencia no fue satisfactoria.");
        }
    }
    
    @RequestMapping(value = "/exportarNivelesExistencia", method = RequestMethod.GET)
    public void exportarNivelesExistencia(HttpServletRequest request, HttpServletResponse response) {
        LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/exportarNivelesExistencia");
        
        try{
        	HttpSession session = request.getSession();
        	FiltroNivelExistenciaCombustibleDTO filtros = new FiltroNivelExistenciaCombustibleDTO();
        	if(session.getAttribute("filtrosNivelesExistenciaCombustibles") != null){
        		filtros = (FiltroNivelExistenciaCombustibleDTO)session.getAttribute("filtrosNivelesExistenciaCombustibles");
        	}
        	
    		File archivoEmpresas = nivelExistenciaCombustibleService.generarListadoNivelesExistenciaCombustiblesParaDescarga(filtros);
    		String nombreArchivo = "Niveles de Existencia" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
    		ResponseUtil.escribirArchivoEnResponse(response, archivoEmpresas, nombreArchivo);
        }catch(Exception ex){
        	LOG.error("No se pudo descargar el archivo de Niveles de Existencia", ex);
        }
    }
    
    @RequestMapping(value = "/buscarExistencias", method = RequestMethod.GET)
    public void buscarExistencias(Model model, HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "codigoTipoNivelExistenciaCombustibleMaestro", required = true)		String		codigoTipoNivelExistenciaCombustibleMaestro,
    		@RequestParam(value = "idDepartamento", required = false)									String		idDepartamento,
            @RequestParam(value = "idProvincia", required = false)										String		idProvincia,
            @RequestParam(value = "idDistrito", required = false)										String		idDistrito,
            @RequestParam(value = "idZonaGeografica", required = false)									Long		idZonaGeografica,
            @RequestParam(value = "codigoOsinergminUnidadSupervisada", required = false)				String		codigoOsinergminUnidadSupervisada,
            @RequestParam(value = "idProducto", required = true)										Long		idProducto,
            @RequestParam(value = "idCompartimiento", required = false)									Long		idCompartimiento,
            @RequestParam(value = "codigoRiesgoNivelExistenciaCombustibleMaestro", required = false)	String		codigoRiesgoNivelExistenciaCombustibleMaestro,
    		@RequestParam(value = "page", required = true)												Integer		page,
            @RequestParam(value = "rows", required = true)												Integer		recordsPerPage,
            @RequestParam(value = "sidx", required = false)												String		sortCriteria,
            @RequestParam(value = "sord", required = false)												String		sortType
    		) {

        LOG.info("procesando GET para RequestMapping de /panelControlInventarioCombustibles/buscarExistencias");
        
    	FiltroExistenciaCombustibleDTO filtros = new FiltroExistenciaCombustibleDTO();
    	filtros.setCodigoTipoNivelExistenciaCombustibleMaestro(codigoTipoNivelExistenciaCombustibleMaestro);
    	filtros.setIdDepartamento(idDepartamento);
        filtros.setIdProvincia(idProvincia);
        filtros.setIdDistrito(idDistrito);
        filtros.setIdZonaGeografica(idZonaGeografica);
        filtros.setCodigoOsinergminUnidadSupervisada(codigoOsinergminUnidadSupervisada);
    	filtros.setIdProducto(idProducto);
    	filtros.setIdCompartimiento(idCompartimiento);
    	filtros.setCodigoRiesgoNivelExistenciaCombustibleMaestro(codigoRiesgoNivelExistenciaCombustibleMaestro);
    	filtros.setUsuario(Constantes.getUsuario(request));
    	
        filtros.setStartPage(page);
        filtros.setRowsPerPage(recordsPerPage);
        
        LOG.debug("buscando con filtros: " + filtros.toString());
        request.getSession().setAttribute("filtrosExistenciasCombustibles", filtros);

        String json = null;
        try{
        	Long totalRecords = registroInventarioCombustiblesService.getCantidadExistenciasCombustible(filtros);
	        if(totalRecords.longValue() > 0){
	        	List<ExistenciaCombustibleDTO> resultado = registroInventarioCombustiblesService.listarExistenciasCombustible(filtros);
	            json = CustomJsonUtil.buildJSONExistenciasCombustible(resultado, totalRecords, page, recordsPerPage);
	        }else{
	        	json = CustomJsonUtil.emptyJSONForJqGrid();
	        }
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /panelControlInventarioCombustibles/buscarExistencias", ex);
        	json = CustomJsonUtil.emptyJSONForJqGrid();
        }
        JqGridUtil.printJSONOnGrid(response, json);
    }
    
    @RequestMapping(value = "/exportarExistencias", method = RequestMethod.GET)
    public void exportarExistencias(HttpServletRequest request, HttpServletResponse response) {
        LOG.info("Procesando GET para RequestMapping /panelControlInventarioCombustibles/exportarExistencias");
        
        try{
        	HttpSession session = request.getSession();
        	FiltroExistenciaCombustibleDTO filtros = new FiltroExistenciaCombustibleDTO();
        	if(session.getAttribute("filtrosExistenciasCombustibles") != null){
        		filtros = (FiltroExistenciaCombustibleDTO)session.getAttribute("filtrosExistenciasCombustibles");
        	}
        	
    		File archivoEmpresas = registroInventarioCombustiblesService.generarListadoExistenciasCombustible(filtros);
    		String nombreArchivo = "Existencias" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
    		ResponseUtil.escribirArchivoEnResponse(response, archivoEmpresas, nombreArchivo);
        }catch(Exception ex){
        	LOG.error("No se pudo descargar el archivo de Existencias de combustible", ex);
        }
    }
    
}
