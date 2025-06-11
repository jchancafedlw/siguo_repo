package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConfigDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpUnidadTransporteDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.TanqueGlpUnidadTransporteService;
import gob.osinergmin.siguoweb.service.business.TanqueGlpUnidadTranConfigBusiness;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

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
@RequestMapping("/tanqueGlpUnidadTran")
public class AlmacenamientoTanquesGlpUnidadTranController extends GenericController {
	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTanquesGlpUnidadTranController.class);
	
    @Inject
    private TanqueGlpUnidadTransporteService tanqueGlpService;
    
    @Inject
    private TanqueGlpUnidadTranConfigBusiness tanqueGlpUnidadTranConfigBusiness;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Value("${ruta.archivos.temporales}")
    private String rutaArchivosTemporales;
    
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
    
	@RequestMapping(value = "/abrirTanqueGlpUnidadTran", method = RequestMethod.GET)
	public String abrirTanqueGlpUnidadTran(Long idUnidadSupervisada,Model model, HttpSession sesion) {
		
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
		           
			            if(nomModuCom.equalsIgnoreCase("Unidad de Carga") || nomModuCom.equalsIgnoreCase("Almacenamiento")) {
			            	if(nomSeccCom.equalsIgnoreCase("Tanques GLP para Unidades de Transporte y Distribución")) {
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
		return ConstantesWeb.Navegacion.PAGE_ABRIR_TANQUE_GLP_UNIDAD_TRANSPORTE;
	}
	
    @RequestMapping(value = "/buscarTanquesGlpUnidadTran", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarTanquesGlpUnidadTran(Long idUnidadSupervisada, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		
			if(idUnidadSupervisada == null) {
				idUnidadSupervisada= (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
			}
    		assertNotNull(idUnidadSupervisada, "La Unidad Supervisada no es valida");

    		TanqueGlpUnidadTransporteDTO criteria = new TanqueGlpUnidadTransporteDTO();
    		criteria.setIdUnidadSupervisada(idUnidadSupervisada);
    		List<TanqueGlpUnidadTransporteDTO> dataList = tanqueGlpService.listarTanques(criteria);
    		
			Long contador = new Long(dataList.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
		    
		    List<TanqueGlpUnidadTransporteDTO> dataPaginada = dataList.subList( indiceInicial, indiceFinal > dataList.size() ? dataList.size() : indiceFinal );
	    	
		    result.put("total", numeroFilas);
		    result.put("pagina", page);
		    result.put("registros", contador);
		    result.put("filas", dataPaginada);
		} catch (Exception e) {
			log.error("Error: buscarTanquesGlpUnidadTran",e);
	    }
    	return result;
    }
    
	@RequestMapping(value = "/abrirMantenimientoTanqueGlpUnidadTran", method = RequestMethod.POST)
	public String abrirMantenimientoTanqueGlpUnidadTran (String accion, TanqueGlpUnidadTransporteDTO criteria, HttpSession sesion, Model model ) {
		try {
	        model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
	        model.addAttribute("estadoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_ESTADO_TANQUE_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoTanqueList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_TANQUE_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));
	        model.addAttribute("tipoCabezalList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_CABEZAL_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));
	        model.addAttribute("ubicacionManholeList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_UBICACION_MONHOLE_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));
	        model.addAttribute("formaMontajeList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_FORMA_MONTAJE_TANQUE_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));

	        if(accion.equals(Constantes.ACCION_NUEVO)){
	        	TanqueGlpUnidadTransporteDTO dto = new TanqueGlpUnidadTransporteDTO();
	        	dto.setNumero(tanqueGlpService.obtenerNuevoNumeroTanque(criteria.getIdUnidadSupervisada()));
	        	model.addAttribute("tanqueDTO", dto);
			}else if(accion.equals(Constantes.ACCION_CONSULTAR)){
	        	model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        }else if(accion.equals(Constantes.ACCION_MODIFICAR)){
	        	model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
	        }
	        model.addAttribute("accion", accion);
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoTanqueGlpUnidadTran",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_TANQUE_GLP_UNIDAD_TRANSPORTE;
	}

	@RequestMapping(value = "/abrirAccesorioTanqueGlpUnidadTran", method = RequestMethod.GET)
	public String abrirAccesorioTanqueGlpUnidadTran(Long idTanqueGlpUnidadTran, Long idUnidadSupervisada, Model model, HttpSession sesion) {
		try {
    		assertNotNull(idTanqueGlpUnidadTran, "El identificador del Tanque es requerido");
    		
			TanqueGlpUnidadTransporteDTO criteria = new TanqueGlpUnidadTransporteDTO();
			criteria.setIdTanqueGlpUnidadTran(idTanqueGlpUnidadTran);
			
			model.addAttribute("tanqueDTO", tanqueGlpService.obtenerTanqueById(criteria));
			model.addAttribute("equipamientoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));  
		} catch (Exception e) {
			log.error("Error: abrirAccesorioTanqueGlpUnidadTran",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_ACCESORIO_TANQUE_GLP_UNIDAD_TRANSPORTE;
	}
    
	@RequestMapping(value = "/guardarMantenimientoTanqueGlpUnidadTran", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarMantenimientoTanqueGlpUnidadTran(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	TanqueGlpUnidadTransporteDTO dto = objectMapper.readValue(json, TanqueGlpUnidadTransporteDTO.class);

        	boolean update = dto.getIdTanqueGlpUnidadTran() != null;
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

	@RequestMapping(value = "/abrirMantenimientoEquipamientoTanqueGlpUnidadTran", method = RequestMethod.GET)
	public String abrirMantenimientoEquipamientoTanqueGlpUnidadTran(String accion, Long idTanqueEquipamiento, Long idTipoEquipamiento, Model model, HttpSession sesion) {
		try {
			TanqueGlpConfigDTO configEquipamiento = null;
			if( accion.equals(Constantes.ACCION_NUEVO ) ){
	    		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");

				configEquipamiento = tanqueGlpUnidadTranConfigBusiness.getConfigByTipoEquipamiento(idTipoEquipamiento);
			}else if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_ELIMINAR) ){
	    		assertNotNull(idTanqueEquipamiento, "El identificador del Tanque de Equipamiento es requerido");

				configEquipamiento = tanqueGlpUnidadTranConfigBusiness.getConfigByTipoEquipamientoForUpdate(idTanqueEquipamiento);
			}

			model.addAttribute("accion", accion);
			model.addAttribute("configEquipamiento", configEquipamiento);
			model.addAttribute("tipoEquipamientoList", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN, Constantes.APLICACION_SIGUO));  
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoEquipamientoTanqueGlpUnidadTran",e);
	    }
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRANSPORTE;
	}
	
	@RequestMapping(value = "/abrirMantenimientoAccesorioTanqueGlpUnidadTran", method = RequestMethod.GET)
	public String abrirMantenimientoAccesorioTanqueGlpUnidadTran(String accion, Long idTanqueEquipamiento, Long idTipoEquipamiento, String combinacionValvula, Model model, HttpSession sesion) {
		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");
		try {
			TanqueGlpConfigDTO configEquipamiento = null;
			if( accion.equals(Constantes.ACCION_NUEVO ) ){
				configEquipamiento = tanqueGlpUnidadTranConfigBusiness.getConfigByTipoEquipamiento(idTipoEquipamiento, combinacionValvula);
			}else if ( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_ELIMINAR) ){
				configEquipamiento = tanqueGlpUnidadTranConfigBusiness.getConfigByTipoEquipamientoForUpdate(idTanqueEquipamiento);
			}

			model.addAttribute("accion", accion);
			model.addAttribute("configEquipamiento", configEquipamiento);
			model.addAttribute("mesFabricacionList", maestroColumnaServiceNeg.findByDominioAplicacionIdOrder(Constantes.DOMINIO_MES_FABRICACION, Constantes.APLICACION_SIGUO));
		} catch (Exception e) {
			log.error("Error: abrirMantenimientoAccesorioTanqueGlpUnidadTran",e);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_ACCESORIO_TANQUE_GLP_UNIDAD_TRANSPORTE;
	}
	
	@RequestMapping(value = "/guardarAccesoriosTanqueGlpUnidadTran", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarAccesoriosTanqueGlpUnidadTran(String accion, String json, HttpServletRequest request, HttpSession session, Model model){
		Map<String, Object> result = new HashMap<String, Object>();
        try {
        	ObjectMapper objectMapper = new ObjectMapper();
        	boolean update = accion.equals(Constantes.ACCION_MODIFICAR);
        	
        	TanqueEquipamientoDTO equipamientoDTO = objectMapper.readValue(json, new TypeReference<TanqueEquipamientoDTO>(){});
			setAuditoria(request, update, equipamientoDTO);
			equipamientoDTO.setTipoEquipamiento(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN);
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
	
    @RequestMapping(value = "/eliminarTanqueGlpUnidadTran", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarTanqueGlpUnidadTran(Long idTanqueGlpUnidadTran, HttpServletRequest request){
    	Map<String,Object> resultado = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueGlpUnidadTran, "El identificador del Tanque es requerido");
    		
        	UsuarioDTO usuarioDto = getUserFromSession(request);
        	tanqueGlpService.eliminarTanque(idTanqueGlpUnidadTran, usuarioDto);
        	
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
    	}catch(Exception ex){
    		resultado.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
    		resultado.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error al eliminar el Tanque de GLP: ", ex);
        }
    	return resultado;
    }
    
    @RequestMapping(value = "/buscarAccesoriosTanquesGlpUnidadTran", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> buscarAccesoriosTanquesGlpUnidadTran(Long idTanqueGlpUnidadTran, int rows, int page, HttpSession sesion, HttpServletRequest request) {
    	Map<String, Object> result = new HashMap<String, Object>();
    	try {
    		assertNotNull(idTanqueGlpUnidadTran, "El Tanque de GLP no es valido");

    		List<TanqueAccesorioDTO> dataList = tanqueGlpService.listarAccesoriosByTanque(idTanqueGlpUnidadTran);
    		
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
			log.error("Error: buscarAccesoriosTanquesGlpUnidadTran",e);
	    }
    	return result;
    }
	
    @RequestMapping(value = "/eliminarAccesorioTanqueGlpUnidadTran", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarAccesorioTanqueGlpUnidadTran(Long idTanqueEquipamiento, HttpServletRequest request){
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
    public @ResponseBody Map<String, Object> permiteAgregarAccesorio(Long idTanqueGlpUnidadTran, Long idTipoEquipamiento, HttpServletRequest request){
    	Map<String,Object> result = new HashMap<String,Object>();
    	try{
    		assertNotNull(idTanqueGlpUnidadTran, "El identificador del Tanque es requerido");
    		assertNotNull(idTipoEquipamiento, "El identificador del Tipo de Equipamiento es requerido");

        	boolean permiteAgregarAccesorio = tanqueGlpUnidadTranConfigBusiness.permiteAgregarAccesorio(idTanqueGlpUnidadTran, idTipoEquipamiento);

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

}
