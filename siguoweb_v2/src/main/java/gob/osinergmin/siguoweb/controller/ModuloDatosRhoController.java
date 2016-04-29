package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.ArchivoDocumentoViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroSuspenHabiliViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.RhoService;
import gob.osinergmin.siguoweb.service.SigedService;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/unidadSupervisada/moduloDatosRho")
public class ModuloDatosRhoController {

    private static final Logger log = LoggerFactory.getLogger(ModuloDatosRhoController.class);
    
    @Inject
    private MaestroColumnaService maestroColumnaService;
    
    @Inject
    private RhoService service;
    
    @Inject
    private SigedService sigedService;

    @Value("${ruta.descarga.archivo}")
    private String rutaDescargaArchivo;
    
    /**
     * Deveelve el usuario en sesion
     * @param session Sesion Http
     * @return UsuarioViewDTO de sesion
     */
    private UsuarioViewDTO getUsuario(HttpSession session) {
	return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
    }

    /**
     * Devuelve la lista de rhos de empresa supervisada de sesion
     * @param sesion Sesion Http
     * @return Lista de RegistroHidrocarburoDTO en sesion
     */
    @SuppressWarnings("unchecked")
    private List<RegistroHidrocarburoViewDTO> getListRegistroHidrocarburoDTO(HttpSession sesion) {
	return (List<RegistroHidrocarburoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_RHO);
    }

    /**
     * Setea la lista de rhos de empresas supervisadas en sesion
     * @param sesion
     * @param listaEmpresas
     */
    private void setListRegistroHidrocarburoDTO(HttpSession sesion, List<RegistroHidrocarburoViewDTO> listaRHO) {
	sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRHO);
    }
    
    private RegistroHidrocarburoViewDTO getRegistroHidrocarburo(HttpSession sesion, Long idRegistroHidrocarburo) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosRegistroHidrocarburoController - getRegistroHidrocarburo --");
	RegistroHidrocarburoViewDTO registroHidrocarburo = null;
	List<RegistroHidrocarburoViewDTO> listaRegistroHidrocarburo = getListRegistroHidrocarburoDTO(sesion);
	if (listaRegistroHidrocarburo != null) {
	    for (RegistroHidrocarburoViewDTO registroHidrocarburoView : listaRegistroHidrocarburo) {
		if (registroHidrocarburoView.getIdRegistroHidrocarburo().equals(idRegistroHidrocarburo)) {
		    registroHidrocarburo = registroHidrocarburoView;
		}
	    }
	}
	return registroHidrocarburo;
    }
    
    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada = (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = new Long(1);
//	}
	return idUnidadSupervisada;
    }

    /************************************************** METODOS RHO **************************************************/
    @RequestMapping(value = "/findEstadosRHO", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> findEstadosRHO() {
	log.info("procesando POST para RequestMapping /findEstadosRHO");
	Map<String, Object> map = new HashMap<String, Object>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	try {
	    List<MaestroColumnaViewDTO> listaEstadosRHO = maestroColumnaService.buscarTodos(Constantes.DOMINIO_ESTADO_RHO);
	    map.put("lista", listaEstadosRHO);
	} catch (MaestroColumnaException e) {
	    log.error(e.getMessage(), e);
	    map.put("error", e.getMessage());
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put("error", e.getMessage());
	}
	return map;
    }

    @RequestMapping(value = "/findRegistrosHidrocarburo", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findRegistrosHidrocarburo(int rows, int page, String sidx, String sord, HttpSession session) {
	Map<String, Object> map = new HashMap<String, Object>();
	List<RegistroHidrocarburoViewDTO> listaRegistrosHidrocarburos = new ArrayList<RegistroHidrocarburoViewDTO>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findRegistrosHidrocarburo");
		log.debug("buscando rho con filtros: " +
			"rows = " + rows + ", " +
			"page = " + page + ", " +
			"sidx = " + sidx + ", " +
			"sord = " + sord);

		Long idUnidadSupervisada = getIdUnidadSupervisada(session);
		if(idUnidadSupervisada != null){
		    listaRegistrosHidrocarburos = service.buscarRegistroHidrocarburo(idUnidadSupervisada);    
		}
		setListRegistroHidrocarburoDTO(session, listaRegistrosHidrocarburos);
		Long contador = new Long(listaRegistrosHidrocarburos.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<RegistroHidrocarburoViewDTO> listaRHOPaginada = listaRegistrosHidrocarburos.subList(indiceInicial,
			indiceFinal > listaRegistrosHidrocarburos.size() ? listaRegistrosHidrocarburos.size() : indiceFinal);
		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaRHOPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/findSuspensiones", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findSuspensiones(Long idRegistroHidrocarburo, int rows, int page, String sidx, String sord, HttpSession session) {
	log.info("-- findSuspensiones --");
	log.info("-- idRegistroHidrocarburo = "+idRegistroHidrocarburo);
	Map<String, Object> map = new HashMap<String, Object>();
	List<RegistroSuspenHabiliViewDTO> listaRegistroSuspenHabili = new ArrayList<RegistroSuspenHabiliViewDTO>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findSuspensiones");
		log.info("buscando rho con filtros: " +
			"rows = " + rows + ", " +
			"page = " + page + ", " +
			"sidx = " + sidx + ", " +
			"sord = " + sord);

		listaRegistroSuspenHabili = service.buscarRegistroSuspencion(idRegistroHidrocarburo);   
		
		Long contador = new Long(listaRegistroSuspenHabili.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<RegistroSuspenHabiliViewDTO> listaRegistroSuspenHabiliPaginada = listaRegistroSuspenHabili.subList(indiceInicial,
			indiceFinal > listaRegistroSuspenHabili.size() ? listaRegistroSuspenHabili.size() : indiceFinal);
		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaRegistroSuspenHabiliPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }
    
    @RequestMapping(value = "/crearRegistroHidrocarburo", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearRegistroHidrocarburo(RegistroHidrocarburoViewDTO registroHidrocarburo, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("procesando GET para RequestMapping /crearRegistroHidrocarburo");
	Map<String, Object> map = new HashMap<String, Object>();
	
	try {
	    Long idUnidadSupervisada = getIdUnidadSupervisada(sesion);
	    UsuarioViewDTO usuario = getUsuario(sesion);
	    registroHidrocarburo.setIdUnidadSupervisada(idUnidadSupervisada);
	    registroHidrocarburo.setEstado(Constantes.CONSTANTE_AFIRMACION);
	    service.crearRho(registroHidrocarburo, usuario);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	    
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/editarRegistroHidrocarburo", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarRegistroHidrocarburo(RegistroHidrocarburoViewDTO registroHidrocarburo, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("procesando GET para RequestMapping /editarRegistroHidrocarburo");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    UsuarioViewDTO ususario = getUsuario(sesion);
	    Long idUnidadSupervisada = getIdUnidadSupervisada(sesion);
	    registroHidrocarburo.setIdUnidadSupervisada(idUnidadSupervisada);
	    service.editarRho(registroHidrocarburo, ususario);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/eliminarRegistroHidrocarburo", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> eliminarRegistroHidrocarburo(Long idRegistroHidrocarburo, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("procesando GET para RequestMapping /idRegistroHidrocarburo");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    UsuarioViewDTO ususario = getUsuario(sesion);
	    service.elminarRho(idRegistroHidrocarburo, ususario);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/findRegistroHidrocarburo", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findRegistroHidrocarburo(Long idRegistroHidrocarburo, HttpSession session) {
	Map<String, Object> map = new HashMap<String, Object>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	try {
	    RegistroHidrocarburoViewDTO registroHidrocarburo = getRegistroHidrocarburo(session, idRegistroHidrocarburo);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	    map.put("registroHidrocarburo", registroHidrocarburo);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/getRegistroSuspencionConfiguracion", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> getRegistroSuspencionConfiguracion(Long idRegistroHidrocarburo, HttpSession session) {
	log.info("ModuloDatosRhoController -- getOpcionRegistroSuspenciones");
	Map<String, Object> map = new HashMap<String, Object>();
	/* UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg"); */
	try {
	    RegistroSuspenHabiliViewDTO registroSuspencion = service.obtenerRegistroSuspencionConfiguracion(idRegistroHidrocarburo);
	    map.put("resgistroSuspencion", registroSuspencion);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    
    @RequestMapping(value = "/iniciarSuspension", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> iniciarSuspension(RegistroSuspenHabiliViewDTO registroSuspencion, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("procesando GET para RequestMapping /iniciarSuspension");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    UsuarioViewDTO usuario = getUsuario(sesion);
	    registroSuspencion.setAccion(Constantes.CONSTANTE_REGISTRO_SUSPENCION_INICIO);
	    registroSuspencion.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	    registroSuspencion.setProceso("SUSPENCION");
	    service.crearInicioRegistroSuspencion(registroSuspencion, usuario);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    @RequestMapping(value = "/finalizarSuspension", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> finalizarSuspension(RegistroSuspenHabiliViewDTO registroSuspencion, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	log.info("procesando GET para RequestMapping /finalizarSuspension");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    UsuarioViewDTO usuario = getUsuario(sesion);
	    registroSuspencion.setAccion(Constantes.CONSTANTE_REGISTRO_SUSPENCION_FIN);
	    registroSuspencion.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	    registroSuspencion.setProceso("SUSPENCION");
	    
	    RegistroHidrocarburoViewDTO registroHidrocarburoView = getRegistroHidrocarburo(sesion, registroSuspencion.getIdRegistroHidrocarburo().getIdRegistroHidrocarburo());
	    service.crearFinRegistroSuspencion(registroSuspencion, registroHidrocarburoView, usuario);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @RequestMapping(value = "/serivicioSiged", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> serivicioSiged(String nroExpediente, HttpSession sesion) {
	log.info("procesando GET para RequestMapping /serivicioSiged");
	Map<String, Object> result = new HashMap<String, Object>();
	try {
	    List<DocumentoViewDTO> listaDocs = sigedService.listarDocumentosPorExpediente(nroExpediente);
	    sesion.setAttribute(Constantes.SESION_DOCUMENTOS_DE_EXPEDIENTE, listaDocs);
	    result.put("lista", listaDocs);
	    result.put("resultado", "0");
	} catch (Exception ex) {
	    result.put("resultado", "1");
	    result.put("mensaje", ex.getMessage());
	    log.error(ex.getMessage(), ex);
	}
	return result;
    }
    
    @RequestMapping(value = "/descargarArchivo", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> descargarArchivo(Integer idDocumento, HttpSession sesion) {
	log.info("procesando GET para RequestMapping /descargarArchivo");
	Map<String, Object> result = new HashMap<String, Object>();
	try {
	    List<DocumentoViewDTO> listaDocs = (List<DocumentoViewDTO>) sesion.getAttribute(Constantes.SESION_DOCUMENTOS_DE_EXPEDIENTE);
	    if (listaDocs != null) {
		DocumentoViewDTO docViewSelect = null;
		for (DocumentoViewDTO docView : listaDocs) {
		    if (docView.getIdDocumento() != null && docView.getIdDocumento().compareTo(idDocumento) == 0) {
			docViewSelect = docView;
			break;
		    }
		}
		if (docViewSelect != null) {
		    result.put("resultado", "0");
		    if (!CollectionUtils.isEmpty(docViewSelect.getListaArchivos())) {
			for (ArchivoDocumentoViewDTO archivoView : docViewSelect.getListaArchivos()) {
			    archivoView.setRutaDescarga(rutaDescargaArchivo + archivoView.getIdArchivo());
			}
			result.put("rutaArchivo", docViewSelect.getListaArchivos().get(0).getRutaDescarga());
			result.put("cantidad", docViewSelect.getListaArchivos().size());
			if (docViewSelect.getListaArchivos().size() > 1) {
			    result.put("listaArchivos", docViewSelect.getListaArchivos());
			}
		    }
		} else {
		    result.put("resultado", "1");
		    result.put("mensaje", "Id de documento no encontrado");
		}
	    } else {
		result.put("resultado", "1");
		result.put("mensaje", "Lista de documentos no encontrada");
	    }
	} catch (Exception ex) {
	    result.put("resultado", "1");
	    result.put("mensaje", ex.getMessage());
	    log.error(ex.getMessage(), ex);
	}
	return result;
    }
   
}
