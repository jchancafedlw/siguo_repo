package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaVService;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConfigDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConsumidorDirectoDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.TanqueGlpConsumidorDirectoService;
import gob.osinergmin.siguoweb.service.business.TanqueGlpConsumidorDirConfigBusiness;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Arrays;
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
@RequestMapping("/tanqueGlpConsumidorDir")
public class AlmacenamientoTanquesGlpConsumidorDirController extends GenericController {
	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTanquesGlpConsumidorDirController.class);
	
    @Inject
    private TanqueGlpConsumidorDirectoService tanqueGlpService;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private TanqueGlpConsumidorDirConfigBusiness tanqueGlpConsumidorDirConfigBusiness;
    
    @Inject
    private UnidadSupervisadaVService unidadsupervisadaVService;
    
    @Inject
    private MaestroColumnaService maestroColumnaTipoService;

	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
    
    @Value("${ruta.archivos.temporales}")
    private String rutaArchivosTemporales;
    
	@RequestMapping(value = "/abrirTanqueGlpConsumidorDir", method = RequestMethod.GET)
	public String abrirTanqueGlpConsumidorDir(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		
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
			            	if(nomSeccCom.equalsIgnoreCase("Tanques de GLP para Gasocentros") || nomSeccCom.equalsIgnoreCase("Tanques de GLP para CD y RD")) {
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
		
		return ConstantesWeb.Navegacion.PAGE_ABRIR_TANQUE_GLP_CONSUMIDOR_DIRECTO;
	}
	
    @RequestMapping(value = "/buscarTanquesGlpConsumidorDir", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarTanquesGlpConsumidorDir(Long idUnidadSupervisada, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		
			if(idUnidadSupervisada == null) {
				idUnidadSupervisada= (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			}
			
    		assertNotNull(idUnidadSupervisada, "La Unidad Supervisada no es valida");

    		TanqueGlpConsumidorDirectoDTO criteria = new TanqueGlpConsumidorDirectoDTO();
    		criteria.setIdUnidadSupervisada(idUnidadSupervisada);
    		List<TanqueGlpConsumidorDirectoDTO> dataList = tanqueGlpService.listarTanques(criteria);
    		
			Long contador = new Long(dataList.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
		    
		    List<TanqueGlpConsumidorDirectoDTO> dataPaginada = dataList.subList( indiceInicial, indiceFinal > dataList.size() ? dataList.size() : indiceFinal );
	    	
		    result.put("total", numeroFilas);
		    result.put("pagina", page);
		    result.put("registros", contador);
		    result.put("filas", dataPaginada);
		} catch (Exception e) {
			log.error("Error: buscarTanquesGlpConsumidorDir",e);
	    }
    	return result;
    }
    
	@RequestMapping(value = "/abrirMantenimientoTanqueGlpConsumidorDir", method = RequestMethod.POST)
	public String abrirMantenimientoTanqueGlpConsumidorDir (String accion, TanqueGlpConsumidorDirectoDTO criteria, HttpSession sesion, Model model ) {
		try {
	        
	        
	        List<MaestroColumnaDTO> listados = null;
            String tipoTanque = "";
            	List<MaestroColumnaDTO> formaMontajeList = null;
            	UnidadSupervisadaFilter filter = new UnidadSupervisadaFilter();
            	filter.setIdUnidadSupervisada(criteria.getIdUnidadSupervisada());
            	List<UnidadSupervisadaVDTO> listadoSu;
            	listadoSu = unidadsupervisadaVService.ListarUnidadSupervisada(filter);
            	List<String> codigosGasocentros = Arrays.asList("071", "056", "320", "106", "107");
            	List<String> codigosUniTrans = Arrays.asList("038", "072");
            	
    	    	

            	for (UnidadSupervisadaVDTO unidad : listadoSu) {
            		if (codigosGasocentros.contains(unidad.getCodigo())) {
                        listados = maestroColumnaServiceNeg.buscarTodos("GASOCENTROS");
    	    		}else if (codigosUniTrans.contains(unidad.getCodigo())) {
    	    			 listados = maestroColumnaServiceNeg.buscarTodos("TRANS DISTRIBUIDORES");
    		        	
    	    		}else {
    		        	listados = maestroColumnaServiceNeg.buscarTodos("CONSUMIDOR DIRECTO");
            		}
    	    		
            	}
            	
            	
            	for (MaestroColumnaDTO tipo : listados) {              
            		tipoTanque = tipo.getDominio();
            	}
            	
            	if (tipoTanque.equalsIgnoreCase("GASOCENTROS")) {
            		formaMontajeList= maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_FORMA_MONTAJE_TANQUE_GLP_CONSUMIDOR_DIR, Constantes.APLICACION_SIGUO);
            		formaMontajeList.remove(4);
            		formaMontajeList.remove(3);
            	}else {
            		formaMontajeList= maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_FORMA_MONTAJE_TANQUE_GLP_CONSUMIDOR_DIR, Constantes.APLICACION_SIGUO);

            	}
            	
    			model.addAttribute("tipoTanque", tipoTanque);
	        model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
	        model.addAttribute("estadoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ESTADO_TANQUE_GLP_CONSUMIDOR_DIR, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_GLP_CONSUMIDOR_DIR, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCabezalList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CABEZAL_TANQUE_GLP_CONSUMIDOR_DIR, Constantes.APLICACION_SIGUO));
    	        model.addAttribute("propietarioTanque", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_PROPIETARIO_TANQUE_GLP_CONSUMIDOR_DIR,Constantes.APLICACION_SIGUO));
    	        model.addAttribute("formaMontajeList", formaMontajeList);

	        if(accion.equals(Constantes.ACCION_NUEVO)){
	        	TanqueGlpConsumidorDirectoDTO dto = new TanqueGlpConsumidorDirectoDTO();
	        	dto.setNumero(tanqueGlpService.obtenerNuevoNumeroTanque(criteria.getIdUnidadSupervisada()));
	        	model.addAttribute("tanqueDTO", dto);
			}else if(accion.equals(Constantes.ACCION_CONSULTAR)){
	        	model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        }else if(accion.equals(Constantes.ACCION_MODIFICAR)){
	        	model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        }
	        model.addAttribute("accion", accion);
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoTanqueGlpConsumidorDir",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUE_GLP_CONSUMIDOR_DIRECTO;
	}

	@RequestMapping(value = "/guardarMantenimientoTanqueGlpConsumidorDir", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoTanqueGlpConsumidorDir(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	TanqueGlpConsumidorDirectoDTO dto = objectMapper.readValue(json, TanqueGlpConsumidorDirectoDTO.class);

        	boolean update = dto.getIdTanqueGlpConsumidorDir() != null;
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

	@RequestMapping(value = "/abrirAccesorioTanqueGlpConsumidorDir", method = RequestMethod.GET)
	public String abrirAccesorioTanqueGlpConsumidorDir(Long idTanqueGlpConsumidorDir, Long idUnidadSupervisada, Model model, HttpSession sesion) {
		try {
			List<MaestroColumnaDTO> listados = null;
            String tipoTanque = "";
            	List<MaestroColumnaDTO> equipamientoList = null;
            	UnidadSupervisadaFilter filter = new UnidadSupervisadaFilter();
            	filter.setIdUnidadSupervisada(idUnidadSupervisada);
            	List<UnidadSupervisadaVDTO> listadoSu;
            	listadoSu = unidadsupervisadaVService.ListarUnidadSupervisada(filter);
            	List<String> codigosGasocentros = Arrays.asList("071", "056", "320", "106", "107");
            	List<String> codigosUniTrans = Arrays.asList("038", "072");
            	List<MaestroColumnaDTO> accesorioList = null;

            	

            	for (UnidadSupervisadaVDTO unidad : listadoSu) {
            		if (codigosGasocentros.contains(unidad.getCodigo())) {
                        listados = maestroColumnaServiceNeg.buscarTodos("GASOCENTROS");
    	    		}else if (codigosUniTrans.contains(unidad.getCodigo())) {
    	    			 listados = maestroColumnaServiceNeg.buscarTodos("TRANS DISTRIBUIDORES");
    		        	
            		}else {
            			 listados = maestroColumnaServiceNeg.buscarTodos("CONSUMIDOR DIRECTO");
            		}
    	    		
            	}
            	for (MaestroColumnaDTO tipo : listados) {              
            		tipoTanque = tipo.getDominio();
            	}
            	
            	if (tipoTanque.equalsIgnoreCase("GASOCENTROS")) {
            		accesorioList = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ACCESORIO_TANQUE_GLP_GASOCENTRO,Constantes.APLICACION_SIGUO); 

            		equipamientoList = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO, Constantes.APLICACION_SIGUO);
            		//equipamientoList = maestroColumnaServiceNeg.buscarTodos("TIPO_INSPEC_GASOCEN");
            		//equipamientoList = obtenerMaestroColumna(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO);
                   // retorno.put("filas", listado);
            	}else {
            		equipamientoList = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR, Constantes.APLICACION_SIGUO);
            		accesorioList = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ACCESORIO_TANQUE_GLP_CONSUMIDOR_DIR,Constantes.APLICACION_SIGUO);

                   // retorno.put("filas", listado);
            	}
    		assertNotNull(idTanqueGlpConsumidorDir, "El identificador del Tanque es requerido");
    		
			TanqueGlpConsumidorDirectoDTO criteria = new TanqueGlpConsumidorDirectoDTO();
			criteria.setIdTanqueGlpConsumidorDir(idTanqueGlpConsumidorDir);
			model.addAttribute("accesorioList", accesorioList);  

			model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        model.addAttribute("equipamientoList",   equipamientoList);
		} catch (Exception e) {
			log.error("Error: abrirAccesorioTanqueGlpConsumidorDir",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_ACCESORIO_TANQUE_GLP_CONSUMIDOR_DIRECTO;
	}
    
	@RequestMapping(value = "/abrirMantenimientoEquipamientoTanqueGlpConsumidorDir", method = RequestMethod.GET)
	public String abrirMantenimientoEquipamientoTanqueGlpConsumidorDir(String accion, Long idTanqueEquipamiento, Long idTipoEquipamiento, Model model, HttpSession sesion) {
		try {
			TanqueGlpConfigDTO configEquipamiento = null;
			List<MaestroColumnaDTO> tipoEquipamientoList = null;
			if( accion.equals(Constantes.ACCION_NUEVO ) ){
	    		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");

				configEquipamiento = tanqueGlpConsumidorDirConfigBusiness.getConfigByTipoEquipamiento(idTipoEquipamiento);
			}else if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_ELIMINAR) ){
	    		assertNotNull(idTanqueEquipamiento, "El identificador del Tanque de Equipamiento es requerido");

				configEquipamiento = tanqueGlpConsumidorDirConfigBusiness.getConfigByTipoEquipamientoForUpdate(idTanqueEquipamiento);
			}

			String gasocentro = configEquipamiento.getCodigoTipoEquipamiento().split("-")[0]; 
			if(gasocentro.equalsIgnoreCase("EQUIPTAGLPGC")) {
				tipoEquipamientoList = maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO, Constantes.APLICACION_SIGUO);
			}else {
				tipoEquipamientoList= maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR ,Constantes.APLICACION_SIGUO);
			}
			
			model.addAttribute("accion", accion);
			model.addAttribute("configEquipamiento", configEquipamiento);
			  
			
			model.addAttribute("tipoEquipamientoList", tipoEquipamientoList);  
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoEquipamientoTanqueGlpConsumidorDir",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIRECTO;
	}
	
	@RequestMapping(value = "/abrirMantenimientoAccesorioTanqueGlpConsumidorDir", method = RequestMethod.GET)
	public String abrirMantenimientoAccesorioTanqueGlpConsumidorDir(String accion, Long idTanqueEquipamiento, Long idTipoEquipamiento, String combinacionValvula, Model model, HttpSession sesion) {
		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");
		try {
			TanqueGlpConfigDTO configEquipamiento = null;
			if( accion.equals(Constantes.ACCION_NUEVO ) ){
				configEquipamiento = tanqueGlpConsumidorDirConfigBusiness.getConfigByTipoEquipamiento(idTipoEquipamiento, combinacionValvula);
			}else if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_ELIMINAR) ){
				configEquipamiento = tanqueGlpConsumidorDirConfigBusiness.getConfigByTipoEquipamientoForUpdate(idTanqueEquipamiento);
			}

			model.addAttribute("accion", accion);
			model.addAttribute("configEquipamiento", configEquipamiento);
			model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoAccesorioTanqueGlpConsumidorDir",e);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_ACCESORIO_TANQUE_GLP_CONSUMIDOR_DIRECTO;
	}
	
	@RequestMapping(value = "/guardarAccesoriosTanqueGlpConsumidorDir", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarAccesoriosTanqueGlpConsumidorDir(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	boolean update = accion.equals(Constantes.ACCION_MODIFICAR);
        	
        	TanqueEquipamientoDTO equipamientoDTO = objectMapper.readValue(json, new TypeReference<TanqueEquipamientoDTO>(){});
			setAuditoria(request, update, equipamientoDTO);
			equipamientoDTO.setTipoEquipamiento(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR);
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
	
    @RequestMapping(value = "/eliminarTanqueGlpConsumidorDir", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarTanqueGlpConsumidorDir(Long idTanqueGlpConsumidorDir, HttpServletRequest request){
    	Map<String,Object> resultado = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueGlpConsumidorDir, "El identificador del Tanque es requerido");
    		
        	UsuarioDTO usuarioDto = getUserFromSession(request);
        	tanqueGlpService.eliminarTanque(idTanqueGlpConsumidorDir, usuarioDto);
        	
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
//	
    @RequestMapping(value = "/buscarAccesoriosTanquesGlpConsumidorDir", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarAccesoriosTanquesGlpConsumidorDir(Long idTanqueGlpConsumidorDir, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		assertNotNull(idTanqueGlpConsumidorDir, "El Tanque de GLP no es valido");

    		List<TanqueAccesorioDTO> dataList = tanqueGlpService.listarAccesoriosByTanque(idTanqueGlpConsumidorDir);
    		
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
			log.error("Error: buscarAccesoriosTanquesGlpConsumidorDir",e);
	    }
    	return result;
    }
    
    @RequestMapping(value = "/eliminarAccesorioTanqueGlpConsumidorDir", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarAccesorioTanqueGlpConsumidorDir(Long idTanqueEquipamiento, HttpServletRequest request){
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
    public @ResponseBody Map<String, Object> permiteAgregarAccesorio(Long idTanqueGlpConsumidorDir, Long idTipoEquipamiento, HttpServletRequest request){
    	Map<String,Object> result = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueGlpConsumidorDir, "El identificador del Tanque es requerido");
    		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");

        	boolean permiteAgregarAccesorio = tanqueGlpConsumidorDirConfigBusiness.permiteAgregarAccesorio(idTanqueGlpConsumidorDir, idTipoEquipamiento);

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
    
//    
//    @RequestMapping(value = "/subirDocumentoAdjunto", method= RequestMethod.POST)
//    public @ResponseBody Map<String,Object> subirDocumentoAdjunto(@RequestParam("accesorioUploadDocumentoAdjunto") MultipartFile multipartFile, HttpSession session,HttpServletRequest request){
//    	Map<String,Object> result = new HashMap<String,Object>();
//        try{
//        	log.info("Subiendo documento adjunto ...");
//        	
//            if (multipartFile != null) {
//            	log.info("Archivo subido - Archivo: [{}], Tamano: [{}] ", multipartFile.getOriginalFilename(), multipartFile.getBytes().length);
//            	
//            	String nombreTemporal = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(multipartFile.getOriginalFilename()).toLowerCase();
//            	String path = rutaArchivosTemporales + nombreTemporal;
//            	
//            	File target = new File(path);
//
//            	FileUtils.writeByteArrayToFile(target, multipartFile.getBytes());
//            	
//            	DocumentoAdjuntoDTO documentoAdjuntoDTO = new DocumentoAdjuntoDTO();
//                documentoAdjuntoDTO.setNombreDocumento(multipartFile.getOriginalFilename());
//                documentoAdjuntoDTO.setNombreTemporalDocumento(nombreTemporal);
//
//                result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
//                result.put("archivo", documentoAdjuntoDTO);
//            }
//
//            log.debug("Archivo subido correctamente");     
//        }catch(Exception e){ 
//            result.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
//            result.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//            
//            log.error("Ocurrio un error al subir el documento", e);
//        }        
//        return result;
//    }
//    
//    @RequestMapping(value="/descargarDocumentoAdjunto", method = RequestMethod.GET, produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
//    public @ResponseBody byte[] descargarDocumentoAdjunto(HttpSession session, HttpServletRequest request, HttpServletResponse response){
//    	try{
//    		String idDocumentoAdjunto = request.getParameter("idDocumentoAdjunto"); 
//    		String nombreDocumento = request.getParameter("nombreDocumento");
//    		String nombreTemporalDocumento = request.getParameter("nombreTemporalDocumento");
//    		if( StringUtils.isNotBlank(idDocumentoAdjunto) ){
//    			DocumentoAdjuntoDTO documentoAdjunto = tanqueGlpService.obtenerDocumentoAdjuntoById(Long.valueOf(idDocumentoAdjunto));
//                response.setHeader("Content-disposition", "attachment; filename=" + nombreDocumento);
//                return documentoAdjunto.getArchivoAdjunto();
//    		}
//    		if( StringUtils.isNotBlank(nombreTemporalDocumento) ){
//    			String path = rutaArchivosTemporales + nombreTemporalDocumento;
//                response.setHeader("Content-disposition", "attachment; filename=" + nombreDocumento);
//    			InputStream input = new FileInputStream(path);
//    			return IOUtils.toByteArray(input);
//    		}
//    	}catch(Exception e){
//    		log.error("Error al descargar el documento adjunto", e);
//    	}
//		return null;
//    }
//    
//    private List<TanqueEquipamientoDTO> obtenerTipoEquipamientos(String accion, Long idTanqueGlpConsumidorDir, Long idTipoEquipamiento) throws Exception{
//		MaestroColumnaDTO equipamientoPadre = maestroColumnaServiceNeg.obtenerDatoGenerico(idTipoEquipamiento);
//		List<TanqueEquipamientoDTO> tiposEquipamientoList = tanqueGlpService.listarTipoEquipamientos(idTanqueGlpConsumidorDir, idTipoEquipamiento);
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
//			Integer nuevoNumero = tanqueGlpService.obtenerNumeroEquipamientoTanqueGlpConsumidorDir(idTanqueGlpConsumidorDir, idTipoEquipamiento);;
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

}
