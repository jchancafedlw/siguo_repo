package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;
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
@RequestMapping("/fotosTrazabilidad")
public class FotosTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(FotosTrazabilidadController.class);

    List<DocumentoAdjuntoViewDTO> listaFotoHistorico = new ArrayList<DocumentoAdjuntoViewDTO>();

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<DocuUnidadSupervisadaViewDTO> listaDocumentoHistorico = new ArrayList<DocuUnidadSupervisadaViewDTO>();
    
    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 406L;
//	}
	return idUnidadSupervisada;
    }

    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	listaFotoHistorico = trazabilidadService.obtenerDocumentosAdjuntos(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_foto_historico";
    }

    @RequestMapping(value = "/findFoto", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findFoto(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findFoto --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findFoto");
		log.info("buscando Foto con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaFotoHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<DocumentoAdjuntoViewDTO> listaFotoHistoricoPaginada = new ArrayList<DocumentoAdjuntoViewDTO>();
		if (loadonce) {
		    listaFotoHistoricoPaginada = listaFotoHistorico;
		} else {
		    listaFotoHistoricoPaginada = listaFotoHistorico.subList(indiceInicial,
			    indiceFinal > listaFotoHistorico.size() ? listaFotoHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaFotoHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countFotoTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countFotoTrazabilidad(Long idFoto, HttpSession session) {
//	log.info("-- countFotoTrazabilidad --");
//	log.info("-- idFoto = " + idFoto);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaFotoTrazabilidad = getFotoTrazabilidad(idFoto);
//	map.put("total", listaFotoTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadFoto", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadFoto(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idDocumentoAdjunto, HttpSession session) {
	log.info("-- findTrazabilidadFoto --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findTrazabilidadFoto");
		log.info("buscando datos trazabilidadFoto con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idDocumentoAdjunto = " + idDocumentoAdjunto);

		List<AudTrazabilidadDTO> listaFotoTrazabilidad = trazabilidadService.obtenerTrazabilidaDocumentosAdjuntos(idDocumentoAdjunto);
		Long contador = new Long(listaFotoTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaFotoTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaFotoTrazabilidadPaginada = listaFotoTrazabilidad;
		} else {
		    listaFotoTrazabilidadPaginada = listaFotoTrazabilidad.subList(
			    indiceInicial,
			    indiceFinal > listaFotoTrazabilidad.size() ? listaFotoTrazabilidad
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
		map.put("filas", listaFotoTrazabilidadPaginada);
		log.info("size = " + listaFotoTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<FotoDTO> getFoto() {
//	List<FotoDTO> listaFotoHistorico = new ArrayList<FotoDTO>();
//
//	FotoDTO foto;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	SimpleDateFormat formatoDeFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    foto = new FotoDTO();
//		    foto.setIdFoto(new Long(100));
//		    foto.setNombreFoto("FOTO PRINCIPAL");
//		    foto.setTitulo("FRONTIS LOCAL DE VENTA");
//		    foto.setFechaCaptura(formatoDeFecha.parse("30/04/2014"));
//		    foto.setProceso("GFHL-REGISTRO DE HIDROCARBUROS");
//		    foto.setDocumento("201400051924");
//		    foto.setFechaCreacion(formatoDeFechaHora.parse("30/04/2014 16:34:24"));
//		    foto.setUsuarioCreacion("EFRISANCHO");
//		    foto.setNumTrazabilidad(0L);
//		    listaFotoHistorico.add(foto);
//		}else if (idUnidadSupervisada == 7L) {
//		    foto = new FotoDTO();
//		    foto.setIdFoto(new Long(101));
//		    foto.setNombreFoto("FOTO TRANSPORTE");
//		    foto.setTitulo("FOTO TRANSPORTE ACTUAL");
//		    foto.setFechaCaptura(formatoDeFecha.parse("10/08/2013"));
//		    foto.setProceso("GFHL - REGISTRO DE HIDROCARBUROS");
//		    foto.setDocumento("201200022786");
//		    foto.setFechaCreacion(formatoDeFechaHora.parse("10/08/2013 16:34:24"));
//		    foto.setUsuarioCreacion("EFRISANCHO");
//		    foto.setNumTrazabilidad(0L);
//		    listaFotoHistorico.add(foto);
//		}
//	    } else {
//		foto = new FotoDTO();
//		foto.setIdFoto(new Long(1));
//		foto.setNombreFoto("Foto principal");
//		foto.setTitulo("Frontis del LocalFrontis del Local");
//		foto.setFechaCaptura(formatoDeFecha.parse("06/06/2014"));
//		foto.setProceso("Operativo");
//		foto.setDocumento("201400002345");
//		foto.setDocumento("201200022786");
//		foto.setFechaCreacion(formatoDeFechaHora.parse("06/06/2014 16:34:24"));
//		listaFotoHistorico.add(foto);
//
//		foto = new FotoDTO();
//		foto.setIdFoto(new Long(2));
//		foto.setNombreFoto("Foto lateral izquierda");
//		foto.setTitulo("Letaral izquierdo");
//		foto.setFechaCaptura(formatoDeFecha.parse("06/06/2014"));
//		foto.setProceso("Operativo");
//		foto.setDocumento("201400002345");
//		foto.setDocumento("201200022786");
//		foto.setFechaCreacion(formatoDeFechaHora.parse("06/06/2014 16:34:24"));
//		listaFotoHistorico.add(foto);
//
//		foto = new FotoDTO();
//		foto.setIdFoto(new Long(3));
//		foto.setNombreFoto("Foto colindante");
//		foto.setTitulo("Lindero con colegio");
//		foto.setFechaCaptura(formatoDeFecha.parse("01/02/2012"));
//		foto.setProceso("Denuncia");
//		foto.setDocumento("201200123466");
//		foto.setDocumento("201200022786");
//		foto.setFechaCreacion(formatoDeFechaHora.parse("01/02/2012 16:34:24"));
//		listaFotoHistorico.add(foto);
//
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaFotoHistorico;
//    }

//    private List<TrazabilidadDTO> getFotoTrazabilidad(Long idFoto) {
//	List<TrazabilidadDTO> listaFotoTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO foto;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idFoto == 1) {
//		foto = new TrazabilidadDTO();
//		foto.setIndex(new Integer(1));
//		foto.setTipoCambio("Cambio de Nombre");
//		foto.setDatoAnterior("Foto principal...");
//		foto.setDatoActual("Foto principal");
//		foto.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		foto.setUsuarioActualizacion("MZENA");
//		listaFotoTrazabilidad.add(foto);
//	    }else if (idFoto == 100L) {
//		foto = new TrazabilidadDTO();
//		foto.setIndex(new Integer(1));
//		foto.setTipoCambio("CAMBIO TITULO");
//		foto.setDatoAnterior("FONT LOAL VENTA");
//		foto.setDatoActual("FRONTIS LOCAL DE VENTA");
//		foto.setFechaActualizacion(formatoDeFecha.parse("30/04/2014 00:04:21"));
//		foto.setUsuarioActualizacion("EFRISANCHO");
//		listaFotoTrazabilidad.add(foto);
//	    }else if (idFoto == 101L) {
//		foto = new TrazabilidadDTO();
//		foto.setIndex(new Integer(1));
//		foto.setTipoCambio("CAMBIO TITULO");
//		foto.setDatoAnterior("FT TRANS ACT");
//		foto.setDatoActual("FOTO TRANSPORTE ACTUAL");
//		foto.setFechaActualizacion(formatoDeFecha.parse("19/08/2013 00:04:21"));
//		foto.setUsuarioActualizacion("EFRISANCHO");
//		listaFotoTrazabilidad.add(foto);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaFotoTrazabilidad;
//    }

}
