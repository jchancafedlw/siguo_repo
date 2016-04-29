package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.ArchivoDocumentoViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroAutocompleteViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.DocumentoService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.SigedService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;
import java.beans.PropertyEditorSupport;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/unidadSupervisada/moduloDatosDocumento")
public class ModuloDatosDocumentoController {
	private static final Logger log = LoggerFactory.getLogger(ModuloDatosDocumentoController.class);

	@Inject
	private MaestroColumnaService maestroColumnaService;
	
	@Inject
	private DocumentoService documentoService;
	
	@Inject
	private SigedService sigedService;
	
	@Value("${ruta.descarga.archivo}")
	private String rutaDescargaArchivo;
	
	@Value("${ruta.siged.busqueda.expediente.por.numero}")
	private String rutaValidarExpediente;
	
	/**
     * Deveelve el usuario en sesion
     * @param session Sesion Http
     * @return UsuarioViewDTO de sesion
     */
    private UsuarioViewDTO getUsuario(HttpSession session) {
    	return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
    }
	
	@InitBinder
	public void binder(WebDataBinder binder) {
		log.info("-- WebDataBinder --");
		binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
			public void setAsText(String value) {
				try {
					setValue(new SimpleDateFormat("dd/MM/yyyy").parse(value));
				} catch (ParseException e) {
					setValue(null);
				}
			}

			public String getAsText() {
				return new SimpleDateFormat("dd/MM/yyyy")
						.format((Date) getValue());
			}
		});
	}

	/**
	 * Devuelve la lista de expedientes de la empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de ExpedienteDTO en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<DocuUnidadSupervisadaViewDTO> getListExpedienteDTO(HttpSession sesion) {
		return (List<DocuUnidadSupervisadaViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_EXPEDIENTES);
	}

	/**
	 * Setea la lista de expedientes en sesion
	 * @param sesion
	 * @param listaExpedientes
	 */
	private void setListExpedienteDTO(HttpSession sesion, List<DocuUnidadSupervisadaViewDTO> listaExpedientes) {
		sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaExpedientes);
	}
	
	
	private Long getIdUnidadSupervisada(HttpSession sesion) {
	    Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	    if(idUnidadSupervisada == null){
//		idUnidadSupervisada = 1L;
//	    }
	    return idUnidadSupervisada;
	}
	
	/************************************************** METODOS EXPEDIENTE **************************************************/
	@RequestMapping(value = "/findProcesosExpediente", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> findProcesosExpediente(String term){
		log.info("procesando GET para RequestMapping /findProcesosExpediente");
		Map<String, Object> result = new HashMap<String, Object>();		
		List<MaestroAutocompleteViewDTO> nombresProcesos = new ArrayList<MaestroAutocompleteViewDTO>();
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			List<MaestroColumnaViewDTO> listaProcesos = maestroColumnaService.buscarTodos(Constantes.DOMINIO_PROCESO_EXPEDIENTE);
			MaestroAutocompleteViewDTO procesoAutoView = null;
			for(MaestroColumnaViewDTO columnaView : listaProcesos){
				procesoAutoView = new MaestroAutocompleteViewDTO();
				procesoAutoView.setIdMaestroColumna(columnaView.getIdMaestroColumna());
				procesoAutoView.setLabel(columnaView.getDescripcion());
				procesoAutoView.setValue(columnaView.getDescripcion());	
				nombresProcesos.add(procesoAutoView);
			}	
			result.put("resultado", "0");
			result.put("lista", nombresProcesos);
		} catch (Exception e){
			log.error( e.getMessage() , e);
		}				
		return result;
	}
	
	@RequestMapping(value = "/findExpedientes", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findExpedientes(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<DocuUnidadSupervisadaViewDTO> listaExpedientes = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findExpedientes");
				log.debug("buscando expedientes con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				listaExpedientes = getListExpedienteDTO(session);
				Long contador = new Long(listaExpedientes.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<DocuUnidadSupervisadaViewDTO> listaExpedientesPaginado = listaExpedientes.subList(indiceInicial , indiceFinal > listaExpedientes.size() ? listaExpedientes.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaExpedientesPaginado);
				
			} catch (Exception e){
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
	
	@RequestMapping(value = "/crearExpediente", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearExpediente(DocuUnidadSupervisadaViewDTO expediente, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /crearExpediente");
		Map<String, Object> map = new HashMap<String, Object>();
		List<DocuUnidadSupervisadaViewDTO> listaExpedientes = null;
		try {
			listaExpedientes = getListExpedienteDTO(sesion);			
			expediente.setEstado(Constantes.CONSTANTE_AFIRMACION);
			if(expediente.getProceso()!=null && expediente.getProceso().getIdMaestroColumna()==null)
				expediente.setProceso(null);
			Long idUnidad = getIdUnidadSupervisada(sesion);
			//validamos el numero de expediente
			boolean expedientevalido = false;
//			try{
//				expedientevalido = sigedService.validarExpediente(expediente.getNumero());
//			}catch(Exception ex){
//				//do nothing
//			}
//			if(expedientevalido){
				if(idUnidad!=null){
					expediente.setIdUnidadSupervisada(idUnidad);				
					Long idExpediente = documentoService.guardarDocumento(expediente, getUsuario(sesion));				
					if(idExpediente!=null){
						expediente.setIdDocuUnidadSup(idExpediente);
						listaExpedientes.add(expediente);
						int index = 0;
						for(DocuUnidadSupervisadaViewDTO expDto : listaExpedientes){
							expDto.setIndex(index);
							index++;
						}
						setListExpedienteDTO(sesion, listaExpedientes);
						map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
					}else{
						map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
					}										
				}else{
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
					map.put("mensaje", "no se ha registrado unidad supervisada");
				}
//			}else{
//				map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
//				map.put("mensaje", "El número de expediente ingresado no es válido");
//			}							          
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
			if(!map.containsKey("mensaje"))
				map.put("mensaje", "Error al guardar expediente");
        }
        return map;
	}
	
	@RequestMapping(value = "/editarExpediente", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarExpediente(DocuUnidadSupervisadaViewDTO expediente, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarExpediente");
		Map<String, Object> map = new HashMap<String, Object>();
		List<DocuUnidadSupervisadaViewDTO> listaExpedientes = null;
		try {
			listaExpedientes = getListExpedienteDTO(sesion);	
			expediente.setEstado(Constantes.CONSTANTE_AFIRMACION);
			if(expediente.getProceso()!=null && expediente.getProceso().getIdMaestroColumna()==null)
				expediente.setProceso(null);
//			boolean expedientevalido = false;
//			try{
//				expedientevalido = sigedService.validarExpediente(expediente.getNumero());
//			}catch(Exception ex){
//				//do nothing
//			}
//			if(expedientevalido){
				Long idUnidad = (Long)sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
				if(idUnidad!=null){
					expediente.setIdUnidadSupervisada(idUnidad);
					Long idExpediente = documentoService.editarDocumento(expediente, getUsuario(sesion));
					if(idExpediente!=null){
						listaExpedientes.set(expediente.getIndex().intValue(), expediente);
						setListExpedienteDTO(sesion, listaExpedientes);
						map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
					}else{
						map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
					}
				}else{
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
					map.put("mensaje", "no se ha registrado unidad supervisada");
				}
//			}else{
//				map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
//				map.put("mensaje", "El número de expediente ingresado no es válido");
//			}												          
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/**
	 * Elimina direccion de empresa
	 * @param indice
	 * @param sesion
	 * @param model
	 * @param session
	 * @return
	 */
	@RequestMapping ( value = "/eliminarExpediente" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarExpediente(Integer indice,HttpSession sesion, Model model, HttpSession session) {
		log.info("inicio eliminarExpediente");
		Map<String, Object> map = new HashMap<String, Object>();
		try{
			List<DocuUnidadSupervisadaViewDTO> listaExpedientes = getListExpedienteDTO(sesion);
			DocuUnidadSupervisadaViewDTO expedienteView = listaExpedientes.get(indice.intValue());			
			Long idExpediente = documentoService.eliminarDocumento(expedienteView.getIdDocuUnidadSup(), getUsuario(sesion));			
			if(idExpediente!=null){
				listaExpedientes.remove(indice.intValue());
				//recalcular indices
				int index = 0;
				for(DocuUnidadSupervisadaViewDTO expedienteVw : listaExpedientes){
					expedienteVw.setIndex(index);
					index++;
				}		
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar expediente idDocuUnidadSup="+idExpediente);
			}					
		}catch(Exception ex){
			log.error("error eliminarExpediente", ex);
			map.put("resultado", 1);		
		}		
        return map; 
	}
	
	@RequestMapping(value = "/findExpediente", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findExpediente(int index, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<DocuUnidadSupervisadaViewDTO> listaExpedientes = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			listaExpedientes = getListExpedienteDTO(session);
			DocuUnidadSupervisadaViewDTO expediente = listaExpedientes.get(index);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
			map.put("expediente", expediente);
			map.put("rutaValidarExpediente", rutaValidarExpediente);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
	
	
	@RequestMapping(value = "/serivicioSiged", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> serivicioSiged(Integer index, HttpSession sesion){
		log.info("procesando GET para RequestMapping /serivicioSiged");
		Map<String, Object> result = new HashMap<String, Object>();
		try{
			List<DocuUnidadSupervisadaViewDTO> listaExpedientes = getListExpedienteDTO(sesion);
			DocuUnidadSupervisadaViewDTO expeView = listaExpedientes.get(index.intValue());
			List<DocumentoViewDTO> listaDocs = sigedService.listarDocumentosPorExpediente(expeView.getNumero());
			sesion.setAttribute(Constantes.SESION_DOCUMENTOS_DE_EXPEDIENTE, listaDocs);
			result.put("lista", listaDocs);
			result.put("resultado", "0");		
		}catch(Exception ex){
			result.put("resultado", "1");
			result.put("mensaje", ex.getMessage());
			log.error( ex.getMessage() , ex);
		}		
		return result;		
	}
	
	@RequestMapping(value = "/descargarArchivo", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> descargarArchivo(Integer idDocumento, HttpSession sesion){
		log.info("procesando GET para RequestMapping /descargarArchivo");
		Map<String, Object> result = new HashMap<String, Object>();
		try{
			List<DocumentoViewDTO> listaDocs = (List<DocumentoViewDTO>) sesion.getAttribute(Constantes.SESION_DOCUMENTOS_DE_EXPEDIENTE);
			if(listaDocs!=null){
				DocumentoViewDTO docViewSelect = null;
				for(DocumentoViewDTO docView : listaDocs){
					if(docView.getIdDocumento()!= null && docView.getIdDocumento().compareTo(idDocumento) == 0){
						docViewSelect = docView;
						break;
					}
				}
				if(docViewSelect!=null){
					result.put("resultado", "0");
					if(!CollectionUtils.isEmpty(docViewSelect.getListaArchivos())){	
						for(ArchivoDocumentoViewDTO archivoView : docViewSelect.getListaArchivos()){
							archivoView.setRutaDescarga(rutaDescargaArchivo+archivoView.getIdArchivo());
						}
						result.put("rutaArchivo", docViewSelect.getListaArchivos().get(0).getRutaDescarga());						
						result.put("cantidad", docViewSelect.getListaArchivos().size());
						if(docViewSelect.getListaArchivos().size()>1){
							result.put("listaArchivos", docViewSelect.getListaArchivos());
						}
					}					
				}else{
					result.put("resultado", "1");
					result.put("mensaje", "Id de documento no encontrado");
				}
			}else{
				result.put("resultado", "1");
				result.put("mensaje", "Lista de documentos no encontrada");
			}
		}catch(Exception ex){
			result.put("resultado", "1");
			result.put("mensaje", ex.getMessage());
			log.error( ex.getMessage() , ex);
		}		
		return result;		
	}
	/************************************************** FIN METODOS EXPEDIENTE **************************************************/
}
