package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.TrazabilidadDTO;
import gob.osinergmin.siguoweb.service.TrazabilidadService;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Scope("session")
@Controller
@RequestMapping("/documentosTrazabilidad")
public class DocumentosTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(DocumentosTrazabilidadController.class);

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<DocuUnidadSupervisadaViewDTO> listaDocumentoHistorico = new ArrayList<DocuUnidadSupervisadaViewDTO>();
    
    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 428L;
//	}
	return idUnidadSupervisada;
    }
    
    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	listaDocumentoHistorico = trazabilidadService.obtenerDocumentos(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_documento_historico";
    }

    @RequestMapping(value = "/findDocumento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findDocumento(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findDocumento --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findDocumento");
		log.info("buscando Documento con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", "
			+ "sord = " + sord);

		Long contador = new Long(listaDocumentoHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<DocuUnidadSupervisadaViewDTO> listaDocumentoHistoricoPaginada = new ArrayList<DocuUnidadSupervisadaViewDTO>();
		if (loadonce) {
		    listaDocumentoHistoricoPaginada = listaDocumentoHistorico;
		} else {
		    listaDocumentoHistoricoPaginada = listaDocumentoHistorico.subList(indiceInicial,
			    indiceFinal > listaDocumentoHistorico.size() ? listaDocumentoHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaDocumentoHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countDocumentoTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countDocumentoTrazabilidad(Long idDocumento, HttpSession session) {
//	log.info("-- countDocumentoTrazabilidad --");
//	log.info("-- idDocumento = " + idDocumento);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaDocumentoTrazabilidad = getDocumentoTrazabilidad(idDocumento);
//	map.put("total", listaDocumentoTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadDocumento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadDocumento(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idDocuUnidadSup, HttpSession session) {
	log.info("-- findTrazabilidadDocumento --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findTrazabilidadDocumento");
		log.info("buscando datos trazabilidadDocumento con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idDocuUnidadSup = " + idDocuUnidadSup);

		List<AudTrazabilidadDTO> listaDocumentoTrazabilidad = trazabilidadService.obtenerTrazabilidaDocumentos(idDocuUnidadSup);
		Long contador = new Long(listaDocumentoTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaDocumentoTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaDocumentoTrazabilidadPaginada = listaDocumentoTrazabilidad;
		} else {
		    listaDocumentoTrazabilidadPaginada = listaDocumentoTrazabilidad.subList(
			    indiceInicial,
			    indiceFinal > listaDocumentoTrazabilidad.size() ? listaDocumentoTrazabilidad
				    .size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaDocumentoTrazabilidadPaginada);
		log.info("size = " + listaDocumentoTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<DocumentoDTO> getDocumento() {
//	List<DocumentoDTO> listaDocumentoHistorico = new ArrayList<DocumentoDTO>();
//
//	DocumentoDTO documento;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    documento = new DocumentoDTO();
//		    documento.setIdDocumento(new Long(100));
//		    documento.setNumeroExpediente("201400051924");
//		    documento.setProceso("GFHL-REGISTRO DE HIDROCARBUROS");
//		    documento.setFechaCreacion(formatoDeFecha.parse("24/04/2014 11:14:04"));
//		    documento.setUsuarioCreacion("EFRISANCHO");
//		    documento.setNumTrazabilidad(0L);
//		    listaDocumentoHistorico.add(documento);
//		}else if (idUnidadSupervisada == 7L) {
//		    documento = new DocumentoDTO();
//		    documento.setIdDocumento(new Long(101));
//		    documento.setNumeroExpediente("201200022786");
//		    documento.setProceso("GFHL - REGISTRO DE HIDROCARBURO");
//		    documento.setFechaCreacion(formatoDeFecha.parse("19/08/2013 12:04:20"));
//		    documento.setUsuarioCreacion("EFRISANCHO");
//		    documento.setNumTrazabilidad(0L);
//		    listaDocumentoHistorico.add(documento);
//		    
//		    documento = new DocumentoDTO();
//		    documento.setIdDocumento(new Long(102));
//		    documento.setNumeroExpediente("201300056129");
//		    documento.setProceso("GFHL - REGISTRO DE HIDROCARBURO");
//		    documento.setFechaCreacion(formatoDeFecha.parse("19/08/2013 16:34:24"));
//		    documento.setUsuarioCreacion("EFRISANCHO");
//		    documento.setNumTrazabilidad(0L);
//		    listaDocumentoHistorico.add(documento);
//		}
//	    } else {
//		documento = new DocumentoDTO();
//		documento.setIdDocumento(new Long(1));
//		documento.setNumeroExpediente("201300012345");
//		documento.setProceso("GFHL-REGISTRO DE HIDROCARBUROS");
//		documento.setFechaCreacion(formatoDeFecha.parse("12/12/2013 12:13:14"));
//		documento.setUsuarioCreacion("EFRISANCHO");
//		documento.setNumTrazabilidad(0L);
//		listaDocumentoHistorico.add(documento);
//
//		documento = new DocumentoDTO();
//		documento.setIdDocumento(new Long(2));
//		documento.setNumeroExpediente("452155882");
//		documento.setProceso("HISTORIAL HIDROCARBUROS");
//		documento.setFechaCreacion(formatoDeFecha.parse("10/11/2013 12:12:24"));
//		documento.setUsuarioCreacion("EFRISANCHO");
//		documento.setNumTrazabilidad(0L);
//		listaDocumentoHistorico.add(documento);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDocumentoHistorico;
//    }

//    private List<TrazabilidadDTO> getDocumentoTrazabilidad(Long idDocumento) {
//	List<TrazabilidadDTO> listaDocumentoTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO documento;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idDocumento == 1) {
//		documento = new TrazabilidadDTO();
//		documento.setIndex(new Integer(1));
//		documento.setTipoCambio("CAMBIO DE PROCESO");
//		documento.setDatoAnterior("REGISTRO");
//		documento.setDatoActual("GFHL-REGISTRO DE HIDROCARBUROS");
//		documento.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		documento.setUsuarioActualizacion("MZEÑA");
//		listaDocumentoTrazabilidad.add(documento);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDocumentoTrazabilidad;
//    }

}
