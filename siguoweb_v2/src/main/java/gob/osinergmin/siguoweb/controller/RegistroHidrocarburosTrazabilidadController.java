package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.TrazabilidadDTO;
import gob.osinergmin.siguoweb.service.TrazabilidadService;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.text.SimpleDateFormat;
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
@RequestMapping("/registroHidrocarburosTrazabilidad")
public class RegistroHidrocarburosTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(RegistroHidrocarburosTrazabilidadController.class);

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<RegistroHidrocarburoViewDTO> listaRegistroHidrocarburosHistorico = new ArrayList<RegistroHidrocarburoViewDTO>();

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
	if(idUnidadSupervisada == null){
	    idUnidadSupervisada = 426L;
	}
	return idUnidadSupervisada;
    }
    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	listaRegistroHidrocarburosHistorico = trazabilidadService.obtenerRegistroHidrocarburos(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_registro_hidrocarburos_historico";
    }

    @RequestMapping(value = "/findRegistroHidrocaburos", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findRegistroHidrocaburos(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findRegistroHidrocaburos --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findRegistroHidrocaburos");
		log.info("buscando Registro Hidrocargburos con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaRegistroHidrocarburosHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<RegistroHidrocarburoViewDTO> listaRegistroHidrocarburosHistoricoPaginada = new ArrayList<RegistroHidrocarburoViewDTO>();
		if (loadonce) {
		    listaRegistroHidrocarburosHistoricoPaginada = listaRegistroHidrocarburosHistorico;
		} else {
		    listaRegistroHidrocarburosHistoricoPaginada = listaRegistroHidrocarburosHistorico.subList(indiceInicial,
			    indiceFinal > listaRegistroHidrocarburosHistorico.size() ? listaRegistroHidrocarburosHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaRegistroHidrocarburosHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countRegistroHidrocaburosTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countRegistroHidrocaburosTrazabilidad(Long idRegistroHidrocarburo, HttpSession session) {
//	log.info("-- countRegistroHidrocaburosTrazabilidad --");
//	log.info("-- idRegistroHidrocarburo = " + idRegistroHidrocarburo);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaRegistroHidcrocarburoTrazabilidad = getRegistroHidrocarburoTrazabilidad(idRegistroHidrocarburo);
//	map.put("total", listaRegistroHidcrocarburoTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadRegistroHidrocaburos", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadRegistroHidrocaburos(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idRegistroHidrocarburo, HttpSession session) {
	log.info("-- findTrazabilidadRegistroHidrocaburos --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findTrazabilidadRegistroHidrocaburos");
		log.info("buscando datos trazabilidadRegistroHidrocaburos con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idRegistroHidrocarburo = " + idRegistroHidrocarburo);

		List<AudTrazabilidadDTO> listaRegistroHidcrocarburoTrazabilidad = trazabilidadService.obtenerTrazabilidaRegistroHidrocarburo(idRegistroHidrocarburo);
		Long contador = new Long(listaRegistroHidcrocarburoTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaRegistroHidcrocarburoTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaRegistroHidcrocarburoTrazabilidadPaginada = listaRegistroHidcrocarburoTrazabilidad;
		} else {
		    listaRegistroHidcrocarburoTrazabilidadPaginada = listaRegistroHidcrocarburoTrazabilidad.subList(
			    indiceInicial,
			    indiceFinal > listaRegistroHidcrocarburoTrazabilidad.size() ? listaRegistroHidcrocarburoTrazabilidad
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
		map.put("filas", listaRegistroHidcrocarburoTrazabilidadPaginada);
		log.info("size = " + listaRegistroHidcrocarburoTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<RegistroHidrocarburoViewDTO> getRegistroHidrocarburos() {
//	List<RegistroHidrocarburoViewDTO> listaRegistroHidrocarburoHistorico = new ArrayList<RegistroHidrocarburoViewDTO>();

//	RegistroHidrocarburoViewDTO registroHidrocarburo;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    registroHidrocarburo = new RegistroHidrocarburoViewDTO();
//		    registroHidrocarburo.setIdRegistroHidrocarburo(new Long(100));
//		    registroHidrocarburo.setNumeroRegistroHidrocarburo("109096-074-240414");
//		    registroHidrocarburo.setNumeroExpediente("201400051924");
//		    registroHidrocarburo.setFechaEmision(formatoDeFecha.parse("24/04/2014 06:00:00"));
//		    registroHidrocarburo.setFechaAprobacion(formatoDeFecha.parse("24/04/2014 04:34:24"));
//		    registroHidrocarburo.setEstado("REGISTRO VIGENTE");
//		    registroHidrocarburo.setFechaCreacion(formatoDeFecha.parse("24/04/2014 06:00:00"));
//		    registroHidrocarburo.setUsuarioCreacion("MZEÑA");
//		    registroHidrocarburo.setNumTrazabilidad(1L);
//		    listaRegistroHidrocarburoHistorico.add(registroHidrocarburo);
//		}else if (idUnidadSupervisada == 7L) {
//		    registroHidrocarburo = new RegistroHidrocarburoViewDTO();
//		    registroHidrocarburo.setIdRegistroHidrocarburo(new Long(101));
//		    registroHidrocarburo.setNumeroRegistroHidrocarburo("18996-060-190813");
//		    registroHidrocarburo.setNumeroExpediente("201200022786");
//		    registroHidrocarburo.setFechaEmision(formatoDeFecha.parse("19/08/2013 06:00:00"));
//		    registroHidrocarburo.setFechaAprobacion(formatoDeFecha.parse("19/08/2013 04:34:24"));
//		    registroHidrocarburo.setEstado("REGISTRO VIGENTE");
//		    registroHidrocarburo.setFechaCreacion(formatoDeFecha.parse("19/08/2013 06:00:00"));
//		    registroHidrocarburo.setUsuarioCreacion("MZEÑA");
//		    registroHidrocarburo.setNumTrazabilidad(0L);
//		    listaRegistroHidrocarburoHistorico.add(registroHidrocarburo);
//		}
//	    } else {
//		registroHidrocarburo = new RegistroHidrocarburoViewDTO();
//		registroHidrocarburo.setIdRegistroHidrocarburo(new Long(1));
//		registroHidrocarburo.setNumeroRegistroHidrocarburo("10000-074-02012014");
//		registroHidrocarburo.setNumeroExpediente("201300012345");
//		registroHidrocarburo.setFechaEmision(formatoDeFecha.parse("27/12/2013 06:00:00"));
//		registroHidrocarburo.setFechaAprobacion(formatoDeFecha.parse("02/01/2014 04:34:24"));
//		registroHidrocarburo.setEstado("REGISTRO VIGENTE");
//		registroHidrocarburo.setFechaCreacion(formatoDeFecha.parse("27/12/2013 06:00:00"));
//		registroHidrocarburo.setUsuarioCreacion("MZEÑA");
//		listaRegistroHidrocarburoHistorico.add(registroHidrocarburo);
//
//		registroHidrocarburo = new RegistroHidrocarburoViewDTO();
//		registroHidrocarburo.setIdRegistroHidrocarburo(new Long(2));
//		registroHidrocarburo.setNumeroRegistroHidrocarburo("10000-074-23122012");
//		registroHidrocarburo.setNumeroExpediente("201300004567");
//		registroHidrocarburo.setFechaEmision(formatoDeFecha.parse("18/12/2012 02:12:34"));
//		registroHidrocarburo.setFechaAprobacion(formatoDeFecha.parse("23/12/2012 11:11:00"));
//		registroHidrocarburo.setEstado("REGISTRO VIGENTE");
//		registroHidrocarburo.setFechaCreacion(formatoDeFecha.parse("18/12/2012 02:12:34"));
//		registroHidrocarburo.setUsuarioCreacion("MZEÑA");
//		listaRegistroHidrocarburoHistorico.add(registroHidrocarburo);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaRegistroHidrocarburoHistorico;
//    }

//    private List<TrazabilidadDTO> getRegistroHidrocarburoTrazabilidad(Long idRegistroHidrocarburo) {
//	List<TrazabilidadDTO> listaRegistroHidrocaburoTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO registroHidrocaburo;// = new TrazabilidadDTO();
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idRegistroHidrocarburo == 2L) {
//		registroHidrocaburo = new TrazabilidadDTO();
//		registroHidrocaburo.setIndex(new Integer(1));
//		registroHidrocaburo.setTipoCambio("Cambio de Numero de Registro");
//		registroHidrocaburo.setDatoAnterior("10000-077-23122012");
//		registroHidrocaburo.setDatoActual("10000-074-23122012");
//		registroHidrocaburo.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		registroHidrocaburo.setUsuarioActualizacion("MZEÑA");
//		listaRegistroHidrocaburoTrazabilidad.add(registroHidrocaburo);
//
//		registroHidrocaburo = new TrazabilidadDTO();
//		registroHidrocaburo.setIndex(new Integer(2));
//		registroHidrocaburo.setTipoCambio("Cambio de Numero de Expediente");
//		registroHidrocaburo.setDatoAnterior("201305004567");
//		registroHidrocaburo.setDatoActual("201300004567");
//		registroHidrocaburo.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 09:34:18"));
//		registroHidrocaburo.setUsuarioActualizacion("EFRISANCHO");
//		listaRegistroHidrocaburoTrazabilidad.add(registroHidrocaburo);
//	    }else if (idRegistroHidrocarburo == 100L){
//		registroHidrocaburo = new TrazabilidadDTO();
//		registroHidrocaburo.setIndex(new Integer(1));
//		registroHidrocaburo.setTipoCambio("CAMBIO NUMERO EXPEDIENTE");
//		registroHidrocaburo.setDatoAnterior("201400051922");
//		registroHidrocaburo.setDatoActual("201400051924");
//		registroHidrocaburo.setFechaActualizacion(formatoDeFecha.parse("24/04/2014 00:04:21"));
//		registroHidrocaburo.setUsuarioActualizacion("EFRISANCHO");
//		listaRegistroHidrocaburoTrazabilidad.add(registroHidrocaburo);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaRegistroHidrocaburoTrazabilidad;
//    }
}
