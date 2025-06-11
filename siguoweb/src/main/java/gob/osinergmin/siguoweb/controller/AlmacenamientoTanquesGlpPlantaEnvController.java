package gob.osinergmin.siguoweb.controller;

import static gob.osinergmin.siguoweb.util.UtilComunes.isAnyOf;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConfigDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpPlantaEnvasadoraDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.ResultadoPruebaDocumentoService;
import gob.osinergmin.siguoweb.service.SolicitudPruebaRepruebaService;
import gob.osinergmin.siguoweb.service.TanqueGlpPlantaEnvasadoraService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaVService;
import gob.osinergmin.siguoweb.service.business.TanqueGlpPlantaEnvConfigBusiness;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import groovy.ui.Console;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/tanqueGlpPlantaEnv")
public class AlmacenamientoTanquesGlpPlantaEnvController extends GenericController {
	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTanquesGlpPlantaEnvController.class);
	
	
    @Inject
    private SolicitudPruebaRepruebaService solicitudPruebaRepruebaService;
	
    @Inject
    private TanqueGlpPlantaEnvasadoraService tanqueGlpService;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private TanqueGlpPlantaEnvConfigBusiness tanqueGlpPlantaEnvConfigBusiness;
    
    @Inject
    ResultadoPruebaDocumentoService resultadoPruebaDocumentoService;
    
    @Inject
    private UnidadSupervisadaVService unidadsupervisadaVService;
    
    @Value("${ruta.archivos.temporales}")
    private String rutaArchivosTemporales;
    
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
	@RequestMapping(value = "/abrirTanqueGlpPlantaEnv", method = RequestMethod.GET)
	public String abrirTanqueGlpPlantaEnv(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		try {
		ActividadViewDTO actividad=(ActividadViewDTO) sesion.getAttribute(Constantes.SESION_ACTIVIDAD);


		 List<PersonalModuloSeccionDTO> personalModuloList = null;
		 
		 Object obj = sesion.getAttribute("personalModuloList");
		 if (obj instanceof List) {
			 personalModuloList = (List<PersonalModuloSeccionDTO>) obj;
		 }
		 
		 
		if(actividad!=null && actividad.getCodigo()!=null){
			model.addAttribute("codigoActividadSesion", actividad.getCodigo());
		}			
		
		
		OrgaActiModuSeccFilter orgaActiModuSeccFilter = new OrgaActiModuSeccFilter();
		orgaActiModuSeccFilter.setIdActividad(actividad.getIdActividad());

		
	    List<OrgaActiModuSeccDTO> listaComponentes= orgaActiModuSeccService.listarModulosSeccion(orgaActiModuSeccFilter);
		
	    for (OrgaActiModuSeccDTO componente : listaComponentes) {
	        Long idModuloComp = componente.getIdModulo().getIdModulo();
	        Long idSeccionComp = componente.getIdSeccion().getIdSeccion();
	        String nomModuCom = componente.getIdModulo().getDescripcion();
	        String nomSeccCom = componente.getIdSeccion().getDescripcion();
	        
	        for (PersonalModuloSeccionDTO permiso : personalModuloList) {
	            Long idModuloPerm = permiso.getIdModulo();
	            Long idSeccionPerm = permiso.getIdSeccion();

	            if (idModuloComp.equals(idModuloPerm) && idSeccionComp.equals(idSeccionPerm)) {
	           
		            if(nomModuCom.equalsIgnoreCase("Almacenamiento")) {
		            	if(nomSeccCom.equalsIgnoreCase("Tanques GLP para Plantas Envasadoras")) {
			             String tipoPermiso = permiso.getTipoPermiso(); // "R", "W", etc.
			 			 model.addAttribute("tipoPermiso", tipoPermiso);

		            	}
		            }
	            } 	
	        }
	    }
		}
		catch (Exception e) {
			log.error("error en tiempo de ejecucion", e);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_TANQUE_GLP_PLANTA_ENVASADORA;
	}
	
    @RequestMapping(value = "/buscarTanquesGlpPlantaEnv", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarTanquesGlpPlantaEnv(Long idUnidadSupervisada, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		
			if(idUnidadSupervisada == null) {
				idUnidadSupervisada= (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			}
			
    		assertNotNull(idUnidadSupervisada, "La Unidad Supervisada no es valida");

    		TanqueGlpPlantaEnvasadoraDTO criteria = new TanqueGlpPlantaEnvasadoraDTO();
    		criteria.setIdUnidadSupervisada(idUnidadSupervisada);
    		List<TanqueGlpPlantaEnvasadoraDTO> dataList = tanqueGlpService.listarTanques(criteria);
    		
			Long contador = new Long(dataList.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
		    
		    List<TanqueGlpPlantaEnvasadoraDTO> dataPaginada = dataList.subList( indiceInicial, indiceFinal > dataList.size() ? dataList.size() : indiceFinal );
	    	
		    result.put("total", numeroFilas);
		    result.put("pagina", page);
		    result.put("registros", contador);
		    result.put("filas", dataPaginada);
		} catch (Exception e) {
			log.error("Error: buscarTanquesGlpPlantaEnv",e);
	    }
    	return result;
    }
    
    //AFC
    @RequestMapping(value = "/buscarInspeccionTanquesGlpPlantaEnv", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> listarSolicitudPruebaReprueba(SolicitudPruebaRepruebaFilter filtro, String codOsi, int rows, int page, HttpSession session, HttpServletRequest request) {

        log.info("AlmacenamientoTanquesGlpPlantaEnvController - listarSolicitudPruebaReprueba - Inicio");
        List<SolicitudPruebaRepruebaDTO> listado = null;
        Map<String, Object> retorno = new HashMap<String, Object>();
        
        UnidadSupervisadaFilter filter = new UnidadSupervisadaFilter();
    	filter.setIdUnidadSupervisada(filtro.getIdUnidadSupervisadaGLP());
    	
    	List<UnidadSupervisadaVDTO> listadoSu;
    	listadoSu = unidadsupervisadaVService.ListarUnidadSupervisada(filter);
    	
        try {
        	
        	for (UnidadSupervisadaVDTO unidad : listadoSu) {
 	            if (unidad.getCodigo().equals("070") ) { // Reemplaza "getPropiedad()" con el método que obtiene la propiedad que deseas verificar
        		listado = solicitudPruebaRepruebaService.listarSolicitudPruebaRepruebaParaTanqueGLP2(filtro);
 	            	break;
 	            } else if (unidad.getCodigo().equals("072") || unidad.getCodigo().equals("038") ){
 	            	listado = solicitudPruebaRepruebaService.listarSolicitudPruebaRepruebaUT(filtro);
 	            	break;
 	            } else {
 	            	listado = solicitudPruebaRepruebaService.listarSolicitudPruebaReprueba(filtro);
 	            	break;
 	            }

        	}
        	
        	for (UnidadSupervisadaVDTO unidad : listadoSu) {
        		
        		if (!unidad.getCodigo().equals("070") ) { 
        			
        	for (int i = listado.size() - 1; i >= 0; i--) {
                SolicitudPruebaRepruebaDTO item = listado.get(i);
                String cod = item.getNroSolicitudUnidadSupervisa();
                String[] parts = cod.split("-");

                if (parts.length > 1) {
                    String numero = parts[1];
                    if (!numero.equalsIgnoreCase(codOsi)) {
                        listado.remove(i);
                    }
                }

            }
        	
        	
        	for (int i = listado.size() - 1; i >= 0; i--) {
                SolicitudPruebaRepruebaDTO item = listado.get(i);
		                if(item.getEstadoTanqueGLP()!= null) {
                if(item.getEstadoTanqueGLP().equalsIgnoreCase("0")) {
                    listado.remove(i);
                }
		                }

            }
	            }
            }

        	
//        	if(filtro.getIdUnidadSupervisadaGLP() == 168979) {
//        		listado = solicitudPruebaRepruebaService.listarSolicitudPruebaRepruebaParaTanqueGLP2(filtro);
//        	}else {
//        		listado = solicitudPruebaRepruebaService.listarSolicitudPruebaReprueba(filtro);	
//        	}
            Long contador = (long) listado.size();
            int indiceInicial = (page - 1) * rows;
            int indiceFinal = indiceInicial + rows;
            List<SolicitudPruebaRepruebaDTO> listadoPaginado = listado.subList(indiceInicial, indiceFinal > listado.size() ? listado.size() : indiceFinal);
            Long numeroFilas = (contador / rows);
            if ((contador % rows) > 0) {
                numeroFilas = numeroFilas + 1L;
            }

            retorno.put("total", numeroFilas);
            retorno.put("pagina", page);
            retorno.put("registros", contador);
            retorno.put("filas", listadoPaginado);
            log.info("AlmacenamientoTanquesGlpPlantaEnvController - listarSolicitudPruebaReprueba - Fin");
        } catch (Exception ex) {
            log.error("AlmacenamientoTanquesGlpPlantaEnvController - listarSolicitudPruebaReprueba - Ocurrio un error", ex);
        }
        return retorno;
    }
    
    @RequestMapping(value = "/abrirInspeccionTanqueGlpPlantaEnv", method = RequestMethod.POST)
	public String abrirInspeccionTanqueGlpPlantaEnv (String accion, ResultadoPruebaRepruebaDTO criteria, HttpSession sesion, Model model ) {
		try {
	        
			long idsolicitud = criteria.getIdSolicitudPruebaReprueba();
			List<ResultadoPruebaRepruebaDTO> lista = solicitudPruebaRepruebaService.obtenerPruebaRepruebaParaTanqueGLPById(criteria);
			ObjectMapper objectMapper = new ObjectMapper();
	        String tanqueDTOJson = objectMapper.writeValueAsString(lista);
	        
	        List<SolicitudPruebaRepruebaDTO> lista2 = null;
	        
	        UnidadSupervisadaFilter filter = new UnidadSupervisadaFilter();
        	filter.setIdUnidadSupervisada(criteria.getIdUnidadSupervisadaGLP());
        	
        	List<UnidadSupervisadaVDTO> listadoSu;
        	listadoSu = unidadsupervisadaVService.ListarUnidadSupervisada(filter);
        	
        	for (UnidadSupervisadaVDTO unidad : listadoSu) {
	 	            if (!unidad.getCodigo().equals("070") ) { // Reemplaza "getPropiedad()" con el método que obtiene la propiedad que deseas verificar
	    	
	            	lista2 = solicitudPruebaRepruebaService.obtenerSolicitudRepruebaParaTanqueGLPById2(idsolicitud);
      
	 	            } else {
	 	            	lista2 = solicitudPruebaRepruebaService.obtenerSolicitudRepruebaParaTanqueGLPById(idsolicitud);
	            }

	        }
	        
			ObjectMapper objectMapper2 = new ObjectMapper();
	        String solicitudDTOJson = objectMapper2.writeValueAsString(lista2);
	        
	        model.addAttribute("tanqueDTO", solicitudPruebaRepruebaService.obtenerPruebaRepruebaParaTanqueGLPById(criteria));
	        model.addAttribute("tanqueDTOJson", tanqueDTOJson);
	        model.addAttribute("solicitudDTO", solicitudPruebaRepruebaService.obtenerSolicitudRepruebaParaTanqueGLPById(idsolicitud));
	        model.addAttribute("solicitudDTOJson", solicitudDTOJson);
	        model.addAttribute("accion", accion);
	        
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoTanqueGlpPlantaEnv",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_DIALOG_INSPECCION_TANQUE_GLP_PLANTA_ENVASADORA;
	}
    
    @RequestMapping(value = "/listarDocumentosArray", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> listarDocumentosArray(ResultadoPruebaDocumentoFilter filtro) {
        log.info("AlmacenamientoTanquesGlpPlantaEnvController - listarDocumentosArray - Inicio");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
            List<ResultadoPruebaDocumentoVDTO> listado;
            listado = resultadoPruebaDocumentoService.listarResultadoPruebaDocumento(filtro);
            retorno.put("filas", listado);
            log.info("AlmacenamientoTanquesGlpPlantaEnvController - listarDocumentosArray - fin");
        } catch (Exception ex) {
            log.error("AlmacenamientoTanquesGlpPlantaEnvController - listarDocumentosArray - Ocurrio un error " + ex.getMessage());
        }
        return retorno;
    }
    
    //AFC
    
	@RequestMapping(value = "/abrirMantenimientoTanqueGlpPlantaEnv", method = RequestMethod.POST)
	public String abrirMantenimientoTanqueGlpPlantaEnv (String accion, TanqueGlpPlantaEnvasadoraDTO criteria, HttpSession sesion, Model model ) {
		try {
	        model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
	        model.addAttribute("estadoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ESTADO_TANQUE_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCabezalList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CABEZAL_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("formaMontajeList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_FORMA_MONTAJE_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("normaDisenoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_NORMA_DISENO_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("radiografiadoLongList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_RADIAGRAFIADO_LONG_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("radiagrafiadoCircList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_RADIAGRAFIADO_CIRC_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("certificadorList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_CERTIFICADOR_TANQUE_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoDiametroList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.TIPOS_DIAMETRO_TANQUES_GLP_PLANTAS_ENVASADORAS, Constantes.APLICACION_SIGUO)); //AFC
	        model.addAttribute("unidadSuperficieList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.UNIDAD_MEDIDA_SUPERFICIE_TANQUES_GLP_PLANTAS_ENVASADORAS, Constantes.APLICACION_SIGUO)); //AFC
 
	        if(accion.equals(Constantes.ACCION_NUEVO)){
	        	TanqueGlpPlantaEnvasadoraDTO dto = new TanqueGlpPlantaEnvasadoraDTO();
	        	dto.setNumero(tanqueGlpService.obtenerNuevoNumeroTanque(criteria.getIdUnidadSupervisada()));
	        	model.addAttribute("tanqueDTO", dto);
			}else if(accion.equals(Constantes.ACCION_CONSULTAR)){
	        	model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        }else if(accion.equals(Constantes.ACCION_MODIFICAR)){
	        	model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        }
	        model.addAttribute("accion", accion);
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoTanqueGlpPlantaEnv",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUE_GLP_PLANTA_ENVASADORA;
	}

	@RequestMapping(value = "/abrirAccesorioTanqueGlpPlantaEnv", method = RequestMethod.GET)
	public String abrirAccesorioTanqueGlpPlantaEnv(Long idTanqueGlpPlantaEnv, Long idUnidadSupervisada, Model model, HttpSession sesion) {
		try {
    		assertNotNull(idTanqueGlpPlantaEnv, "El identificador del Tanque es requerido");
    		
			TanqueGlpPlantaEnvasadoraDTO criteria = new TanqueGlpPlantaEnvasadoraDTO();
			criteria.setIdTanqueGlpPlantaEnv(idTanqueGlpPlantaEnv);
			
			model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        model.addAttribute("equipamientoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));  
		} catch (Exception e) {
			log.error("Error: abrirAccesorioTanqueGlpPlantaEnv",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_ACCESORIO_TANQUE_GLP_PLANTA_ENVASADORA;
	}
    
	@RequestMapping(value = "/guardarMantenimientoTanqueGlpPlantaEnv", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoTanqueGlpPlantaEnv(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	TanqueGlpPlantaEnvasadoraDTO dto = objectMapper.readValue(json, TanqueGlpPlantaEnvasadoraDTO.class);

        	boolean update = dto.getIdTanqueGlpPlantaEnv() != null;
			setAuditoria(request, update, dto);
			dto.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
			tanqueGlpService.guardarTanque(dto);
			responseSaveSucess(result, update);
		} catch (Exception e) {
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			log.error("Error al guardar el Tanque de GLP", e);
		}
		return result;
	}

	@RequestMapping(value = "/abrirMantenimientoEquipamientoTanqueGlpPlantaEnv", method = RequestMethod.GET)
	public String abrirMantenimientoEquipamientoTanqueGlpPlantaEnv(String accion, Long idTanqueEquipamiento, Long idTipoEquipamiento, Model model, HttpSession sesion) {
		try {
			TanqueGlpConfigDTO configEquipamiento = null;
			if( accion.equals(Constantes.ACCION_NUEVO ) ){
	    		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");

				configEquipamiento = tanqueGlpPlantaEnvConfigBusiness.getConfigByTipoEquipamiento(idTipoEquipamiento);
			}else if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_ELIMINAR) ){
	    		assertNotNull(idTanqueEquipamiento, "El identificador del Tanque de Equipamiento es requerido");

				configEquipamiento = tanqueGlpPlantaEnvConfigBusiness.getConfigByTipoEquipamientoForUpdate(idTanqueEquipamiento);
			}

			model.addAttribute("accion", accion);
			model.addAttribute("configEquipamiento", configEquipamiento);
			model.addAttribute("tipoEquipamientoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_PLANT_ENV, Constantes.APLICACION_SIGUO));  
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoEquipamientoTanqueGlpPlantaEnv",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENVASADORA;
			}
			
	@RequestMapping(value = "/abrirMantenimientoAccesorioTanqueGlpPlantaEnv", method = RequestMethod.GET)
	public String abrirMantenimientoAccesorioTanqueGlpPlantaEnv(String accion, Long idTanqueEquipamiento, Long idTipoEquipamiento, String combinacionValvula, Model model, HttpSession sesion) {
		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");
		try {
			TanqueGlpConfigDTO configEquipamiento = null;
			if( accion.equals(Constantes.ACCION_NUEVO ) ){
				configEquipamiento = tanqueGlpPlantaEnvConfigBusiness.getConfigByTipoEquipamiento(idTipoEquipamiento, combinacionValvula);
			}else if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_ELIMINAR) ){
				configEquipamiento = tanqueGlpPlantaEnvConfigBusiness.getConfigByTipoEquipamientoForUpdate(idTanqueEquipamiento);
			}

			model.addAttribute("accion", accion);
			model.addAttribute("configEquipamiento", configEquipamiento);
			model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoAccesorioTanqueGlpPlantaEnv",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_ACCESORIO_TANQUE_GLP_PLANTA_ENVASADORA;
	}
    
	@RequestMapping(value = "/guardarAccesoriosTanqueGlpPlantaEnv", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarAccesoriosTanqueGlpPlantaEnv(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	boolean update = accion.equals(Constantes.ACCION_MODIFICAR);
        	
        	TanqueEquipamientoDTO equipamientoDTO = objectMapper.readValue(json, new TypeReference<TanqueEquipamientoDTO>(){});
			setAuditoria(request, update, equipamientoDTO);
			equipamientoDTO.setTipoEquipamiento(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_PLANT_ENV);
			equipamientoDTO.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
        	
			List<TanqueAccesorioDTO> accesoriosDTO = equipamientoDTO.getAccesorios();
			for( TanqueAccesorioDTO accesorioDTO: accesoriosDTO ){
				setAuditoria(request, update, accesorioDTO);
	
				DocumentoAdjuntoDTO documentoAdjuntoDTO = accesorioDTO.getDocumentoAdjunto();
				if( documentoAdjuntoDTO == null || StringUtils.isBlank(documentoAdjuntoDTO.getNombreTemporalDocumento()) ){
					continue;
				}
				
				String path = rutaArchivosTemporales + documentoAdjuntoDTO.getNombreTemporalDocumento();
    			File file = new File(path);
    			documentoAdjuntoDTO.setArchivoAdjunto(FileUtils.readFileToByteArray(file));
			}
//        	boolean existeEquipamiento = tanqueGlpService.existeEquipamiento(accesorios);
//        	assertFalse(existeEquipamiento, ConstantesWeb.mensajes.MSG_VALIDACION_ACCESORIO_TANQUE_EXISTE);

			tanqueGlpService.guardarEquipamiento(equipamientoDTO);
			
			responseSaveSucess(result, update);
		} catch (BusinessException e) {
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			result.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
		} catch (Exception e) {
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
			log.error("Error al guardar el Tanque de GLP", e);
		}
		return result;
	}
	
    @RequestMapping(value = "/eliminarTanqueGlpPlantaEnv", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarTanqueGlpPlantaEnv(Long idTanqueGlpPlantaEnv, HttpServletRequest request){
    	Map<String,Object> resultado = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueGlpPlantaEnv, "El identificador del Tanque es requerido");
    		
        	UsuarioDTO usuarioDto = getUserFromSession(request);
        	tanqueGlpService.eliminarTanque(idTanqueGlpPlantaEnv, usuarioDto);
        	
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
    	}catch(Exception ex){
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error al eliminar el Tanque de GLP: ", ex);
        }
    	return resultado;
    }
    
//	@RequestMapping(value = "/obtenerAccesoriosByEquipamiento", method = RequestMethod.GET)
//	public @ResponseBody Map<String, Object> getAccesoriosByEquipamiento(String equipamiento, HttpServletRequest request, HttpSession session, Model model){
//		Map<String, Object> result = new HashMap<String, Object>();
//		try {
//	  		assertNotBlank(equipamiento, "El identificador del Equipamiento es requerido");
//    		
//			List<MaestroColumnaDTO> accesoriosList =
//				maestroColumnaServiceNeg.findByDominioAplicacionCodigo(
//					Constantes.DOMINIO_ACCESORIOS_TANQUE_GLP_PLANT_ENV,
//					Constantes.APPLICACION, equipamiento);
//			
//			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
//			result.put("accesoriosList", accesoriosList);
//		} catch (Exception e) {
//			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
//			result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
//			log.error("Error en getTipoMaterialCilindroLst,",e);
//		}
//		return result;
//	}
	
    @RequestMapping(value = "/buscarAccesoriosTanquesGlpPlantaEnv", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarAccesoriosTanquesGlpPlantaEnv(Long idTanqueGlpPlantaEnv, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		assertNotNull(idTanqueGlpPlantaEnv, "El Tanque de GLP no es valido");

    		List<TanqueAccesorioDTO> dataList = tanqueGlpService.listarAccesoriosByTanque(idTanqueGlpPlantaEnv);
    		
			Long contador = new Long(dataList.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
		    
		    List<TanqueAccesorioDTO> dataPaginada = dataList.subList( indiceInicial, indiceFinal > dataList.size() ? dataList.size() : indiceFinal );
	    	
		    result.put("total", numeroFilas);
		    result.put("pagina", page);
		    result.put("registros", contador);
		    result.put("filas", dataPaginada);
		} catch (Exception e) {
			log.error("Error: buscarAccesoriosTanquesGlpPlantaEnv",e);
	    }
    	return result;
    }
    
    @RequestMapping(value = "/eliminarAccesorioTanqueGlpPlantaEnv", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarAccesorioTanqueGlpPlantaEnv(Long idTanqueEquipamiento, HttpServletRequest request){
    	Map<String,Object> result = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueEquipamiento, "El identificador del Equipamiento es requerido");
    		
        	UsuarioDTO usuarioDto = getUserFromSession(request);
        	tanqueGlpService.eliminarEquipamiento(idTanqueEquipamiento, usuarioDto);
        	
        	result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
    		result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
		} catch (BusinessException e) {
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			result.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
    	}catch(Exception ex){
    		result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
    		result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error al eliminar el equipamiento del Tanque de GLP: ", ex);
        }
    	return result;
    }
    
    @RequestMapping(value = "/permiteAgregarAccesorio", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> permiteAgregarAccesorio(Long idTanqueGlpPlantaEnv, Long idTipoEquipamiento, HttpServletRequest request){
    	Map<String,Object> result = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueGlpPlantaEnv, "El identificador del Tanque es requerido");
    		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");

        	boolean permiteAgregarAccesorio = tanqueGlpPlantaEnvConfigBusiness.permiteAgregarAccesorio(idTanqueGlpPlantaEnv, idTipoEquipamiento);

        	result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
    		result.put("permitido", permiteAgregarAccesorio);
		} catch (BusinessException e) {
			result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			result.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
    	}catch(Exception ex){
    		result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
    		result.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error al eliminar el equipamiento del Tanque de GLP: ", ex);
        }
    	return result;
    }
    
    @RequestMapping(value = "/subirDocumentoAdjunto", method= RequestMethod.POST)
    public @ResponseBody Map<String,Object> subirDocumentoAdjunto(@RequestParam("accesorioUploadDocumentoAdjunto") MultipartFile multipartFile, HttpSession session,HttpServletRequest request){
    	Map<String,Object> result = new HashMap<String,Object>();
        try{
        	log.info("Subiendo documento adjunto ...");
        	
            if (multipartFile != null) {
            	log.info("Archivo subido - Archivo: [{}], Tamano: [{}] ", multipartFile.getOriginalFilename(), multipartFile.getBytes().length);
            	
            	String nombreTemporal = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(multipartFile.getOriginalFilename()).toLowerCase();
            	String path = rutaArchivosTemporales + nombreTemporal;
            	
            	File target = new File(path);

            	FileUtils.writeByteArrayToFile(target, multipartFile.getBytes());
            	
            	DocumentoAdjuntoDTO documentoAdjuntoDTO = new DocumentoAdjuntoDTO();
                documentoAdjuntoDTO.setNombreDocumento(multipartFile.getOriginalFilename());
                documentoAdjuntoDTO.setNombreTemporalDocumento(nombreTemporal);

                result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
                result.put("archivo", documentoAdjuntoDTO);
            }

            log.debug("Archivo subido correctamente");     
        }catch(Exception e){ 
            result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            result.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
            
            log.error("Ocurrio un error al subir el documento", e);
        }        
        return result;
    }
    
    @RequestMapping(value="/descargarDocumentoAdjunto", method = RequestMethod.GET, produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public @ResponseBody byte[] descargarDocumentoAdjunto(HttpSession session, HttpServletRequest request, HttpServletResponse response){
    	try{
    		String idDocumentoAdjunto = request.getParameter("idDocumentoAdjunto"); 
    		String nombreDocumento = request.getParameter("nombreDocumento");
    		String nombreTemporalDocumento = request.getParameter("nombreTemporalDocumento");
    		if( StringUtils.isNotBlank(idDocumentoAdjunto) ){
    			DocumentoAdjuntoDTO documentoAdjunto = tanqueGlpService.obtenerDocumentoAdjuntoById(Long.valueOf(idDocumentoAdjunto));
                response.setHeader("Content-disposition", "attachment; filename=" + nombreDocumento);
                return documentoAdjunto.getArchivoAdjunto();
    		}
    		if( StringUtils.isNotBlank(nombreTemporalDocumento) ){
    			String path = rutaArchivosTemporales + nombreTemporalDocumento;
                response.setHeader("Content-disposition", "attachment; filename=" + nombreDocumento);
    			InputStream input = new FileInputStream(path);
    			return IOUtils.toByteArray(input);
    		}
    	}catch(Exception e){
    		log.error("Error al descargar el documento adjunto", e);
    	}
		return null;
    }
    
//    private List<TanqueEquipamientoDTO> obtenerTipoEquipamientos(String accion, Long idTanqueGlpPlantaEnv, Long idTipoEquipamiento) throws Exception{
//		MaestroColumnaDTO equipamientoPadre = maestroColumnaServiceNeg.obtenerDatoGenerico(idTipoEquipamiento);
//		List<TanqueEquipamientoDTO> tiposEquipamientoList = tanqueGlpService.listarTipoEquipamientos(idTanqueGlpPlantaEnv, idTipoEquipamiento);
//		if( accion.equals(Constantes.ACCION_MODIFICAR) ){
//			return tiposEquipamientoList;
//		}
//		
//		boolean flagNuevoEquipamiento = false;
//		if( tiposEquipamientoList.isEmpty() ){
//			flagNuevoEquipamiento = true;
//		}else if( !isAnyOf(equipamientoPadre.getCodigo(), Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_VAPOR, Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_SALIDA_VAPOR, Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_LIQUIDO, Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_SALIDA_LIQUIDO) ){
//			flagNuevoEquipamiento = true;
//		}
//		
//		if( flagNuevoEquipamiento ){
//			Integer nuevoNumero = tanqueGlpService.obtenerNumeroEquipamientoByTanqueGlpPlantaEnv(idTanqueGlpPlantaEnv, idTipoEquipamiento);;
//			
//			TanqueEquipamientoDTO equipamientoPadreDefault = new TanqueEquipamientoDTO();
//			equipamientoPadreDefault.setEquipamiento(equipamientoPadre.getDescripcion());
//			equipamientoPadreDefault.setNumeroEquipamiento(nuevoNumero);
//			tiposEquipamientoList.add(equipamientoPadreDefault);
//		}
//		return tiposEquipamientoList;
//    }
//    
//    private boolean permiteAgregarServicio(List<TanqueEquipamientoDTO> equipamientosPadresList){
//    	boolean permiteAgregarServicio = true;
//		for( TanqueEquipamientoDTO e: equipamientosPadresList ){
//			if( e.getIdTanqueEquipamiento() == null ){
//				permiteAgregarServicio = false; 
//				break;
//			}
//		}
//		return permiteAgregarServicio;
//    }
    //AFC
    @RequestMapping(value = "/abrirInspTanqueGlpPlantaEnv", method = RequestMethod.GET)
	public String abrirInspTanqueGlpPlantaEnv(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_INSPECCION_TANQUE_GLP_PLANTA_ENVASADORA;
	}
	
  //AFC

}
