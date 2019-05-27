package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.ConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroConsultaRicDTO;
import gob.osinergmin.siguoweb.enums.ListConsultaRicSortFieldEnum;
import gob.osinergmin.siguoweb.enums.ListMaestroColumnaSortFieldEnum;
import gob.osinergmin.siguoweb.enums.SortOrder;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.NivelExistenciaCombustibleService;
import gob.osinergmin.siguoweb.service.PersonalService;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.service.RegistroInventarioCombustiblesService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.UnidadOrganicaService;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.siguoweb.service.exception.UnidadOrganicaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util.CustomJsonUtil;
import gob.osinergmin.siguoweb.util.DateUtil;
import gob.osinergmin.siguoweb.util.JsonUtil;
import gob.osinergmin.siguoweb.util.ResponseUtil;
import gob.osinergmin.siguoweb.util.jqgrid.JqGridUtil;

import java.io.File;
import java.text.DateFormat;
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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("consultaRicController")
@RequestMapping("/consultaRic")
public class ConsultaRicController {
	
	@Inject
	private RegistroInventarioCombustiblesService registroInventarioCombustiblesService;
	@Inject
	private NivelExistenciaCombustibleService nivelExistenciaCombustibleService;
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaService;
	@Inject
	private UbigeoService ubigeoService;
	@Inject
	private ProductoService productoService;
	@Inject
	private PersonalService personalService;
	@Inject
	private UnidadOrganicaService unidadOrganicaService;
	
	private static final Logger LOG = LoggerFactory.getLogger(ConsultaRicController.class);
	
	@InitBinder
    protected void initBinder(WebDataBinder binder) {
        DateFormat dateFormat = DateUtil.getDateFormatter();
        binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
    }
	
	@RequestMapping(method = RequestMethod.GET)
	public String inicio(Model model, HttpServletRequest request, ServletResponse response, HttpSession session) {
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
				retorno = ConstantesWeb.Navegacion.PAGE_CONSULTA_RIC;
			}else{
				retorno = ConstantesWeb.Navegacion.PAGE_SIGUO_VISTA_DESAUTORIZADA;
			}
	        
			session.removeAttribute("filtrosConsultaRic");
		}catch(Exception ex){
			LOG.error("Ocurrió un error al intentar ingresar al Formulario de consulta del RIC", ex);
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
	
	@RequestMapping(value = "/listarTiposReporteRicBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarTiposReporteRicBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_REPORTE_RIC, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.CODIGO_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarTiposReporteRicBean", ex);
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
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarDepartamentosBean", ex);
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
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarProvinciasBean", ex);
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
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarDistritosBean", ex);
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
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarProductosBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarProductosByUnidadSupervisadaBean/{idUnidadSupervisada}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarProductosBean(@PathVariable Long idUnidadSupervisada, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
            result = nivelExistenciaCombustibleService.listarProductosUnidadSupervisadaBean(idUnidadSupervisada, soloActivos.booleanValue());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarProductosByUnidadSupervisadaBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarCompartimientosUnidadSupervisadaProductoBean/{idUnidadSupervisada}/{idProducto}/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarCompartimientosProductoUnidadSupervisadaBean(@PathVariable Long idUnidadSupervisada, @PathVariable Long idProducto, @PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
    	try{
    		result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoBean(idUnidadSupervisada, idProducto, soloActivos.booleanValue());
    	}catch(Exception ex){
    		LOG.error("Ocurró un error al procesar el RequestMapping /consultaRic/listarCompartimientosProductoUnidadSupervisadaBean", ex);
    	}
		return result;
    }
    
    @RequestMapping(value = "/listarTiposCanalRicBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarTiposCanalRicBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_CANALES_REGISTRO_INVENTARIO_COMBUSTIBLES, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.ID_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarTiposCanalRicBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarTiposOperacionRicBean/{soloActivos}")
    public @ResponseBody List<GenericBeanDTO> listarTiposOperacionRicBean(@PathVariable Boolean soloActivos){
    	List<GenericBeanDTO> result = null;
        try{
        	String estadoDatoGenerico = Constantes.ESTADO_TODOS;
        	if(soloActivos != null && soloActivos.booleanValue()){
        		estadoDatoGenerico = Constantes.ESTADO_ACTIVO;
        	}
            result = maestroColumnaService.listarDatosGenericosBean(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_OPERACION_INVENTARIO_COMBUSTIBLES, estadoDatoGenerico, ListMaestroColumnaSortFieldEnum.ID_MAESTRO_COLUMNA.getSortField());
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarTiposOperacionRicBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarTiposOperacionModificacionCapacidadCompraScopBean")
    public @ResponseBody List<GenericBeanDTO> listarTiposOperacionModificacionCapacidadCompraScopBean(){
    	List<GenericBeanDTO> result = null;
        try{
        	result = maestroColumnaService.listarDatosGenericosScopBean(Constantes.DOMINIO_TIPOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarTiposOperacionModificacionCapacidadCompraScopBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarEstadosOperacionModificacionCapacidadCompraScopBean")
    public @ResponseBody List<GenericBeanDTO> listarEstadosOperacionModificacionCapacidadCompraScopBean(){
    	List<GenericBeanDTO> result = null;
        try{
        	result = maestroColumnaService.listarDatosGenericosScopBean(Constantes.DOMINIO_ESTADOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarEstadosOperacionModificacionCapacidadCompraScopBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/listarEstadosCausalBloqueoCapacidadCompraScopBean")
    public @ResponseBody List<GenericBeanDTO> listarEstadosCausalBloqueoCapacidadCompraScopBean(){
    	List<GenericBeanDTO> result = null;
        try{
        	result = maestroColumnaService.listarDatosGenericosScopBean(Constantes.DOMINIO_ESTADOS_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO);
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/listarEstadosCausalBloqueoCapacidadCompraScopBean", ex);
        }
        return result;
    }
    
    @RequestMapping(value = "/obtenerIdUnidadSupervisada/{codigoOsinergminUnidadSupervisada}", method = RequestMethod.GET)
    public @ResponseBody Map<String, String> obtenerIdUnidadSupervisada(@PathVariable String codigoOsinergminUnidadSupervisada) throws Exception {
        LOG.info("Procesando GET para RequestMapping /consultaRic/obtenerIdUnidadSupervisada");
        Map<String, String> datos = new HashMap<String, String>();
        String idUnidadSupervisada = null;
        MdiUnidadSupervisada unidadSupervisada = nivelExistenciaCombustibleService.obtenerUnidadSupervisadaByCodigoOsinergmin(codigoOsinergminUnidadSupervisada);
        if(unidadSupervisada != null){
        	idUnidadSupervisada = unidadSupervisada.getIdUnidadSupervisada().toString();
        }
        datos.put("idUnidadSupervisada", idUnidadSupervisada);
        return datos;
    }
    
    @RequestMapping(value = "/productosJSON", method = RequestMethod.GET)
    public void productosJSON(HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "idUnidadSupervisada", required = false)	Long	idUnidadSupervisada,
    		@RequestParam(value = "estadoProducto", required = true)		String	estadoProducto,
    		@RequestParam(value = "term", required = true)					String	nombreProducto
    		){
    	LOG.info("Procesando GET para RequestMapping /consultaRic/productosJSON");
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
        	LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/productosJSON", ex);
        	try{
        		result = new ArrayList<GenericBeanDTO>();
        		ResponseUtil.escribirEnResponse(response, JsonUtil.convertListToJSON(result), true);
        	}catch(Exception ex2){}
        }
    }
    
    @RequestMapping(value = "/buscar", method = RequestMethod.GET)
    public void buscar(Model model, HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "idTipoReporteRicMaestro", required = true)									Long		idTipoReporteRicMaestro,
    		@RequestParam(value = "idDepartamento", required = false)											String		idDepartamento,
            @RequestParam(value = "idProvincia", required = false)												String		idProvincia,
            @RequestParam(value = "idDistrito", required = false)												String		idDistrito,
            @RequestParam(value = "idZonaGeografica", required = false)											Long		idZonaGeografica,
            @RequestParam(value = "idUnidadSupervisada", required = false)										Long		idUnidadSupervisada,
            @RequestParam(value = "codigoOsinergminUnidadSupervisada", required = false)						String		codigoOsinergminUnidadSupervisada,
            @RequestParam(value = "idProducto", required = false)												Long		idProducto,
            @RequestParam(value = "idCompartimiento", required = false)											Long		idCompartimiento,
            @RequestParam(value = "periodoRegistroDiarioInventarioCombustiblesDesde", required = false)			String		periodoRegistroDiarioInventarioCombustiblesDesde,
            @RequestParam(value = "periodoRegistroDiarioInventarioCombustiblesHasta", required = false)			String		periodoRegistroDiarioInventarioCombustiblesHasta,
            @RequestParam(value = "fechaCorteRegistroDiarioInventarioCombustiblesDesde", required = false)		Date		fechaCorteRegistroDiarioInventarioCombustiblesDesde,
            @RequestParam(value = "fechaCorteRegistroDiarioInventarioCombustiblesHasta", required = false)		Date		fechaCorteRegistroDiarioInventarioCombustiblesHasta,
            @RequestParam(value = "fechaRegistroRegistroDiarioInventarioCombustiblesDesde", required = false)	Date		fechaRegistroRegistroDiarioInventarioCombustiblesDesde,
            @RequestParam(value = "fechaRegistroRegistroDiarioInventarioCombustiblesHasta", required = false)	Date		fechaRegistroRegistroDiarioInventarioCombustiblesHasta,
            @RequestParam(value = "usuarioRegistroDiarioInventarioCombustibles", required = false)				String		usuarioRegistroDiarioInventarioCombustibles,
            @RequestParam(value = "idTipoCanalMaestro", required = false)										Long		idTipoCanalMaestro,
            @RequestParam(value = "idTipoOperacionMaestro", required = false)									Long		idTipoOperacionMaestro,
            @RequestParam(value = "vigenteHistorialRegistroDiarioInventarioCombustibles", required = false)		String		vigenteHistorialRegistroDiarioInventarioCombustibles,
            @RequestParam(value = "filtrarPorProductoRankingModificacionesRic", required = false)				String		filtrarPorProductoRankingModificacionesRic,
            @RequestParam(value = "fechaOperacionModificacionCapacidadCompraScopDesde", required = false)		Date		fechaOperacionModificacionCapacidadCompraScopDesde,
            @RequestParam(value = "tipoOperacionModificacionCapacidadCompraScop", required = false)				String		tipoOperacionModificacionCapacidadCompraScop,
            @RequestParam(value = "fechaOperacionModificacionCapacidadCompraScopHasta", required = false)		Date		fechaOperacionModificacionCapacidadCompraScopHasta,
            @RequestParam(value = "estadoCausalBloqueoCapacidadCompraScop", required = false)					String      estadoCausalBloqueoCapacidadCompraScop,
            @RequestParam(value = "estadoOperacionModificacionCapacidadCompraScop", required = false)			String      estadoOperacionModificacionCapacidadCompraScop,
            @RequestParam(value = "busquedaRealizada", required = false)										String      busquedaRealizada,
            @RequestParam(value = "page", required = true)														Integer     page,
            @RequestParam(value = "rows", required = true)														Integer     recordsPerPage,
            @RequestParam(value = "sidx", required = false)														String      sortCriteria,
            @RequestParam(value = "sord", required = false)														String      sortType
            ) {

        LOG.info("procesando GET para RequestMapping de /consultaRic/buscar");
        
        String json = null;
        try{
        	FiltroConsultaRicDTO filtros = new FiltroConsultaRicDTO();
            filtros.setIdTipoReporteRicMaestro(idTipoReporteRicMaestro);
        	filtros.setIdDepartamento(idDepartamento);
            filtros.setIdProvincia(idProvincia);
            filtros.setIdDistrito(idDistrito);
            filtros.setIdZonaGeografica(idZonaGeografica);
            filtros.setIdUnidadSupervisada(idUnidadSupervisada);
            filtros.setCodigoOsinergminUnidadSupervisada(codigoOsinergminUnidadSupervisada);
            filtros.setIdProducto(idProducto);
            filtros.setIdCompartimiento(idCompartimiento);
            filtros.setPeriodoRegistroDiarioInventarioCombustiblesDesde(periodoRegistroDiarioInventarioCombustiblesDesde);
            filtros.setPeriodoRegistroDiarioInventarioCombustiblesHasta(periodoRegistroDiarioInventarioCombustiblesHasta);
            filtros.setFechaCorteRegistroDiarioInventarioCombustiblesDesde(fechaCorteRegistroDiarioInventarioCombustiblesDesde);
            filtros.setFechaCorteRegistroDiarioInventarioCombustiblesHasta(fechaCorteRegistroDiarioInventarioCombustiblesHasta);
            filtros.setFechaRegistroRegistroDiarioInventarioCombustiblesDesde(fechaRegistroRegistroDiarioInventarioCombustiblesDesde);
            filtros.setFechaRegistroRegistroDiarioInventarioCombustiblesHasta(fechaRegistroRegistroDiarioInventarioCombustiblesHasta);
            filtros.setUsuarioRegistroDiarioInventarioCombustibles(usuarioRegistroDiarioInventarioCombustibles);
            filtros.setIdTipoCanalMaestro(idTipoCanalMaestro);
            filtros.setIdTipoOperacionMaestro(idTipoOperacionMaestro);
            filtros.setVigenteHistorialRegistroDiarioInventarioCombustibles(vigenteHistorialRegistroDiarioInventarioCombustibles);
            filtros.setFiltrarPorProductoRankingModificacionesRic(filtrarPorProductoRankingModificacionesRic);
            filtros.setFechaOperacionModificacionCapacidadCompraScopDesde(fechaOperacionModificacionCapacidadCompraScopDesde);
            filtros.setTipoOperacionModificacionCapacidadCompraScop(tipoOperacionModificacionCapacidadCompraScop);
            filtros.setFechaOperacionModificacionCapacidadCompraScopHasta(fechaOperacionModificacionCapacidadCompraScopHasta);
            filtros.setEstadoCausalBloqueoCapacidadCompraScop(estadoCausalBloqueoCapacidadCompraScop);
            filtros.setEstadoOperacionModificacionCapacidadCompraScop(estadoOperacionModificacionCapacidadCompraScop);
            filtros.setUsuario(Constantes.getUsuario(request));
            filtros.setBusquedaRealizada(busquedaRealizada);
            filtros.setStartPage(page);
            filtros.setRowsPerPage(recordsPerPage);
    
            filtros.setSortField(ListConsultaRicSortFieldEnum.fromKey(sortCriteria));
            filtros.setSortOrder(SortOrder.fromValue(sortType));
            
            LOG.debug("buscando con filtros: " + filtros.toString());
            request.getSession().setAttribute("filtrosConsultaRic", filtros);

            Long totalRecords = new Long(0);
            MaestroColumnaDTO maestroColumnaDTO = maestroColumnaService.obtenerDatoGenerico(idTipoReporteRicMaestro);
            if(maestroColumnaDTO != null && maestroColumnaDTO.getCodigo() != null){
            	if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS)){
            		totalRecords = registroInventarioCombustiblesService.getCantidadHistorialRegistrosDiariosInventarioCombustibles(filtros);
            	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO)){
            		totalRecords = registroInventarioCombustiblesService.getCantidadRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(filtros);
            	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC)){
            		List<MaestroColumnaDTO> listMaestroColumna = maestroColumnaService.buscarByDominioByAplicacionByCodigo(Constantes.DOMINIO_TIPOS_OPERACION_INVENTARIO_COMBUSTIBLES, Constantes.APLICACION_SIGUO, Constantes.CODIGO_TIPO_OPERACION_INVENTARIO_COMBUSTIBLES_MODIFICACION);
            		if(listMaestroColumna != null && listMaestroColumna.size() > 0){
            			filtros.setIdTipoOperacionMaestro(listMaestroColumna.get(0).getIdMaestroColumna());
            		}
            		totalRecords = registroInventarioCombustiblesService.getCantidadRankingModificacionesRic(filtros);
            	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC)){
            		totalRecords = registroInventarioCombustiblesService.getCantidadRankingMensajesConfirmacionHoraCorteRic(filtros);
            	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP)){
            		totalRecords = registroInventarioCombustiblesService.getCantidadModificacionesCapacidadCompraScop(filtros);
            	}
            }
            
            if(totalRecords.longValue() > 0){
            	if(maestroColumnaDTO != null && maestroColumnaDTO.getCodigo() != null){
            		List<ConsultaRicDTO> resultado = null;
                	if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS)){
                		resultado = registroInventarioCombustiblesService.listarHistorialRegistrosDiariosInventarioCombustibles(filtros);
                        json = CustomJsonUtil.buildJSONConsultaRegistrosDiarios(resultado, totalRecords, page, recordsPerPage);
                	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO)){
                		resultado = registroInventarioCombustiblesService.listarRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(filtros);
                		json = CustomJsonUtil.buildJSONRegistrosHoraCorteFueraRango(resultado, totalRecords, page, recordsPerPage);
                	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC)){
                		resultado = registroInventarioCombustiblesService.listarRankingModificacionesRic(filtros);
                		json = CustomJsonUtil.buildJSONRankingModificacionesRic(resultado, totalRecords, page, recordsPerPage);
                	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC)){
                		resultado = registroInventarioCombustiblesService.listarRankingMensajesConfirmacionHoraCorteRic(filtros);
                		json = CustomJsonUtil.buildJSONRankingMensajesConfirmacionHoraCorteRic(resultado, totalRecords, page, recordsPerPage);
                	}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP)){
                		resultado = registroInventarioCombustiblesService.listarModificacionesCapacidadCompraScop(filtros);
                		json = CustomJsonUtil.buildJSONModificacionesCapacidadCompraScop(resultado, totalRecords, page, recordsPerPage);
                	}else{
                		json = CustomJsonUtil.emptyJSONForJqGrid();
                	}
                }
            }else{
                json = CustomJsonUtil.emptyJSONForJqGrid();
            }
        }catch(Exception ex){
            LOG.error("Ocurrió un error al procesar el RequestMapping /consultaRic/buscar", ex);
            json = CustomJsonUtil.emptyJSONForJqGrid();
        }
        JqGridUtil.printJSONOnGrid(response, json);
    }
    
    @RequestMapping(value = "/listarHistorialRegistrosDiarios", method = RequestMethod.GET)
    public void listarRegistrosDiarios(Model model, HttpServletRequest request, HttpServletResponse response,
    		@RequestParam(value = "idUnidadSupervisada", required = true)							Long		idUnidadSupervisada,
    		@RequestParam(value = "idProducto", required = true)									Long		idProducto,
    		@RequestParam(value = "page", required = true)											Integer		page,
            @RequestParam(value = "rows", required = true)											Integer		recordsPerPage,
            @RequestParam(value = "sidx", required = false)											String		sortCriteria,
            @RequestParam(value = "sord", required = false)											String		sortType
            ) {

        LOG.info("procesando GET para RequestMapping de /registroInventarioCombustibles/listarRegistrosDiarios");

        FiltroConsultaRicDTO filtros = new FiltroConsultaRicDTO();
    	filtros.setIdUnidadSupervisada(idUnidadSupervisada);
    	filtros.setIdProducto(idProducto);
    	
    	HttpSession session = request.getSession();
        if(session.getAttribute("filtrosConsultaRic") != null){
        	FiltroConsultaRicDTO filtros2 = (FiltroConsultaRicDTO)session.getAttribute("filtrosConsultaRic");
        	filtros.setPeriodoRegistroDiarioInventarioCombustiblesDesde(filtros2.getPeriodoRegistroDiarioInventarioCombustiblesDesde());
        	filtros.setPeriodoRegistroDiarioInventarioCombustiblesHasta(filtros2.getPeriodoRegistroDiarioInventarioCombustiblesHasta());
        	filtros.setFechaCorteRegistroDiarioInventarioCombustiblesDesde(filtros2.getFechaCorteRegistroDiarioInventarioCombustiblesDesde());
        	filtros.setFechaCorteRegistroDiarioInventarioCombustiblesHasta(filtros2.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
        }
        List<MaestroColumnaDTO> listMaestroColumna = maestroColumnaService.buscarByDominioByAplicacionByCodigo(Constantes.DOMINIO_TIPOS_OPERACION_INVENTARIO_COMBUSTIBLES, Constantes.APLICACION_SIGUO, Constantes.CODIGO_TIPO_OPERACION_INVENTARIO_COMBUSTIBLES_MODIFICACION);
		if(listMaestroColumna != null && listMaestroColumna.size() > 0){
			filtros.setIdTipoOperacionMaestro(listMaestroColumna.get(0).getIdMaestroColumna());
		}
        filtros.setStartPage(page);
        filtros.setRowsPerPage(recordsPerPage);

        filtros.setSortField(ListConsultaRicSortFieldEnum.fromKey(sortCriteria));
        filtros.setSortOrder(SortOrder.fromValue(sortType));
        
        String json = null;
        try{
        	Long totalRecords = registroInventarioCombustiblesService.getCantidadHistorialRegistrosDiariosInventarioCombustibles(filtros);
	        if(totalRecords.longValue() > 0){
	        	List<ConsultaRicDTO> resultado = registroInventarioCombustiblesService.listarHistorialRegistrosDiariosInventarioCombustibles(filtros);
	            json = CustomJsonUtil.buildJSONRegistrosDiariosInventarioCombustiblesRankingModificacionesRic(resultado, totalRecords, page, recordsPerPage);
	        }else{
	        	json = CustomJsonUtil.emptyJSONForJqGrid();
	        }
        }catch(Exception ex){
        	LOG.error("Ocurrió un error al procesar el RequestMapping /registroInventarioCombustibles/listarRegistrosDiarios", ex);
        	json = CustomJsonUtil.emptyJSONForJqGrid();
        }
        JqGridUtil.printJSONOnGrid(response, json);
    }
    
    @RequestMapping(value = "/exportar", method = RequestMethod.GET)
    public void exportar(HttpServletRequest request, HttpServletResponse response) {
        LOG.info("Procesando GET para RequestMapping /consultaRic/exportarConsultaRegistrosDiarios");
        
        try{
            HttpSession session = request.getSession();
            FiltroConsultaRicDTO filtros = new FiltroConsultaRicDTO();
            if(session.getAttribute("filtrosConsultaRic") != null){
                filtros = (FiltroConsultaRicDTO)session.getAttribute("filtrosConsultaRic");
            }
            
            File archivoConsultaRic = null;
        	String nombreArchivo = "";
            if(filtros.getIdTipoReporteRicMaestro() != null){
            	MaestroColumnaDTO maestroColumnaDTO = maestroColumnaService.obtenerDatoGenerico(filtros.getIdTipoReporteRicMaestro());
            	if(maestroColumnaDTO != null && maestroColumnaDTO.getCodigo() != null){
            		if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS)){
            			archivoConsultaRic = registroInventarioCombustiblesService.generarListadoHistorialRegistrosDiariosInventarioCombustibles(filtros);
            			nombreArchivo = "Consulta de Registros diarios" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
            		}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO)){
            			archivoConsultaRic = registroInventarioCombustiblesService.generarListadoRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(filtros);
            			nombreArchivo = "Registros realizados con hora de corte fuera de rango" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
            		}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC)){
            			archivoConsultaRic = registroInventarioCombustiblesService.generarListadoRankingModificacionesRic(filtros);
            			nombreArchivo = "Ranking de modificaciones en el RIC" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
            		}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC)){
            			archivoConsultaRic = registroInventarioCombustiblesService.generarListadoRankingMensajesConfirmacionHoraCorteRic(filtros);
            			nombreArchivo = "Ranking de mensajes de confirmación por hora de corte en el RIC" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
            		}else if(maestroColumnaDTO.getCodigo().equals(Constantes.CODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP)){
            			archivoConsultaRic = registroInventarioCombustiblesService.generarListadoModificacionesCapacidadCompraScop(filtros);
            			nombreArchivo = "Aumento/disminución de capacidad de compra en el SCOP" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
            		}
            	}
            }else{
            	nombreArchivo = "Consulta RIC" + "." + Constantes.EXTENSION_ARCHIVO_XLSX;
            }

            ResponseUtil.escribirArchivoEnResponse(response, archivoConsultaRic, nombreArchivo);
        }catch(Exception ex){
            LOG.error("No se pudo descargar el archivo de Consulta RIC", ex);
        }
    }
    
}