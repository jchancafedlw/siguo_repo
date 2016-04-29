package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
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
@RequestMapping("/polizaTrazabilidad")
public class PolizaTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(PolizaTrazabilidadController.class);  

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<PolizaViewDTO> listaPolizaHistorico = new ArrayList<PolizaViewDTO>();

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 316L;
//	}
	return idUnidadSupervisada;
    }

    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	
	listaPolizaHistorico = trazabilidadService.obtenerPolizas(idUnidadSupervisada);
//	listaPolizaHistorico = getPoliza(session);
	return "unidadSupervisada/historico/modulos/modulo_poliza_historico";
    }

    @RequestMapping(value = "/findPoliza", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findPoliza(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findPoliza --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findPoliza");
		log.info("buscando Poliza con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaPolizaHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<PolizaViewDTO> listaPolizaHistoricoPaginada = new ArrayList<PolizaViewDTO>();
		if (loadonce) {
		    listaPolizaHistoricoPaginada = listaPolizaHistorico;
		} else {
		    listaPolizaHistoricoPaginada = listaPolizaHistorico.subList(indiceInicial,
			    indiceFinal > listaPolizaHistorico.size() ? listaPolizaHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaPolizaHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/countPolizaTrazabilidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> countPolizaTrazabilidad(Long idPoliza, HttpSession session) {
	log.info("-- countPolizaTrazabilidad --");
	log.info("-- idPoliza = " + idPoliza);
	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaPolizaTrazabilidad = getPolizaTrazabilidad(idPoliza);
	List<AudTrazabilidadDTO> listaPolizaTrazabilidad = trazabilidadService.obtenerTrazabilidaPoliza(idPoliza);
	map.put("total", listaPolizaTrazabilidad.size());
	return map;
    }

    @RequestMapping(value = "/trazabilidadPoliza", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadPoliza(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idPoliza, HttpSession session) {
	log.info("-- findTrazabilidadPoliza --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findTrazabilidadPoliza");
		log.info("buscando datos trazabilidadPoliza con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idPoliza = " + idPoliza);

//		List<TrazabilidadDTO> listaPolizaTrazabilidad = getPolizaTrazabilidad(idPoliza);
		List<AudTrazabilidadDTO> listaPolizaTrazabilidad = trazabilidadService.obtenerTrazabilidaPoliza(idPoliza);
		Long contador = new Long(listaPolizaTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaPolizaTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaPolizaTrazabilidadPaginada = listaPolizaTrazabilidad;
		} else {
		    listaPolizaTrazabilidadPaginada = listaPolizaTrazabilidad.subList(
			    indiceInicial,
			    indiceFinal > listaPolizaTrazabilidad.size() ? listaPolizaTrazabilidad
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
		map.put("filas", listaPolizaTrazabilidadPaginada);
		log.info("size = " + listaPolizaTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<PolizaViewDTO> getPoliza(HttpSession session) {
//	
//	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
//	List<PolizaViewDTO> listaPolizaHistorico = new ArrayList<PolizaViewDTO>();
//
//	PolizaViewDTO poliza;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	SimpleDateFormat formatoDeFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    poliza = new PolizaViewDTO();
//		    poliza.setIdPoliza(new Long(100));
////		    poliza.setNroPoliza("230031962");
////		    poliza.setCertificadoPoliza("");
////		    poliza.setMontoAseguradora(new Long(250));
////		    poliza.setMontoCobertura(new Long(740000));
////		    poliza.setMontoUIT(new Long(200));
////		    poliza.setNombreMoneda("NUEVOS SOLES");
////		    poliza.setNombreAseguradora("LA POSITIVA COMPANIA DE SEGUROS");
////		    poliza.setNombreTipo("POLIZA CIVIL EXTRACONTRACTUAL");
////		    poliza.setFechaInicio(formatoDeFecha.parse("15/04/2014"));
////		    poliza.setFechaFin(formatoDeFecha.parse("12/08/2014"));
////		    poliza.setFechaCreacion(formatoDeFechaHora.parse("15/04/2014 16:34:24"));
////		    poliza.setUsuarioCreacion("EFRISANCHO");
////		    poliza.setNumTrazabilidad(1L);
//		    listaPolizaHistorico.add(poliza);
//		}else if (idUnidadSupervisada == 7L) {
//		    poliza = new PolizaViewDTO();
//		    poliza.setIdPoliza(new Long(101));
////		    poliza.setNroPoliza("230036695");
////		    poliza.setCertificadoPoliza("");
////		    poliza.setMontoAseguradora(new Long(250));
////		    poliza.setMontoCobertura(new Long(370000));
////		    poliza.setMontoUIT(new Long(100));
////		    poliza.setNombreMoneda("NUEVOS SOLES");
////		    poliza.setNombreAseguradora("PACIFICO PERUANO SUIZA CIA. DE SEGUROS Y REASEGUROS");
////		    poliza.setNombreTipo("POLIZA CIVIL EXTRACONTRACTUAL");
////		    poliza.setFechaInicio(formatoDeFecha.parse("31/07/2013"));
////		    poliza.setFechaFin(formatoDeFecha.parse("24/02/2014"));
////		    poliza.setFechaCreacion(formatoDeFechaHora.parse("31/07/2013 16:34:24"));
////		    poliza.setUsuarioCreacion("EFRISANCHO");
////		    poliza.setNumTrazabilidad(1L);
//		    listaPolizaHistorico.add(poliza);
//		}
//	    } else {
//		poliza = new PolizaViewDTO();
//		poliza.setIdPoliza(new Long(1));
////		poliza.setNroPoliza("12345677");
////		poliza.setCertificadoPoliza("2345-RIM");
////		poliza.setMontoAseguradora(new Long(250));
////		poliza.setMontoCobertura(new Long(10000));
////		poliza.setMontoUIT(new Long(5));
////		poliza.setNombreMoneda("NUEVOS SOLES");
////		poliza.setNombreAseguradora("RIMAC");
////		poliza.setNombreTipo("SOAT");
////		poliza.setFechaInicio(formatoDeFecha.parse("01/01/2014"));
////		poliza.setFechaFin(formatoDeFecha.parse("31/12/2014"));
////		poliza.setFechaCreacion(formatoDeFechaHora.parse("01/01/2014 16:34:24"));
////		poliza.setUsuarioCreacion("EFRISANCHO");
//		listaPolizaHistorico.add(poliza);
//
//		poliza = new PolizaViewDTO();
//		poliza.setIdPoliza(new Long(2));
////		poliza.setNroPoliza("38908789");
////		poliza.setCertificadoPoliza("2355555");
////		poliza.setMontoAseguradora(new Long(350));
////		poliza.setMontoCobertura(new Long(10000));
////		poliza.setMontoUIT(new Long(5));
////		poliza.setNombreMoneda("NUEVOS SOLES");
////		poliza.setNombreAseguradora("PACIFICO");
////		poliza.setNombreTipo("SOAT");
////		poliza.setFechaInicio(formatoDeFecha.parse("01/01/2013"));
////		poliza.setFechaFin(formatoDeFecha.parse("31/12/2013"));
////		poliza.setFechaCreacion(formatoDeFechaHora.parse("01/01/2013 16:34:24"));
////		poliza.setUsuarioCreacion("EFRISANCHO");
//		listaPolizaHistorico.add(poliza);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaPolizaHistorico;
//    }

//    private List<TrazabilidadDTO> getPolizaTrazabilidad(Long idPoliza) {
//	List<TrazabilidadDTO> listaPolizaTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO poliza;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idPoliza == 1) {
//		poliza = new TrazabilidadDTO();
//		poliza.setIndex(new Integer(1));
//		poliza.setTipoCambio("Cambio de Número poliza");
//		poliza.setDatoAnterior("18908789");
//		poliza.setDatoActual("38908789");
//		poliza.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		poliza.setUsuarioActualizacion("MZENA");
//		listaPolizaTrazabilidad.add(poliza);
//
//		poliza = new TrazabilidadDTO();
//		poliza.setIndex(new Integer(2));
//		poliza.setTipoCambio("Cambio de Certificado poliza");
//		poliza.setDatoAnterior("2345-RRM");
//		poliza.setDatoActual("2345-RIM");
//		poliza.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 09:34:18"));
//		poliza.setUsuarioActualizacion("EFRISANCHO");
//		listaPolizaTrazabilidad.add(poliza);
//	    }else if (idPoliza == 100) {
//		poliza = new TrazabilidadDTO();
//		poliza.setIndex(new Integer(1));
//		poliza.setTipoCambio("CAMBIO UIT");
//		poliza.setDatoAnterior("100 UIT");
//		poliza.setDatoActual("200 UIT");
//		poliza.setFechaActualizacion(formatoDeFecha.parse("29/04/2014 00:04:21"));
//		poliza.setUsuarioActualizacion("EFRISANCHO");
//		listaPolizaTrazabilidad.add(poliza);
//	    }else if (idPoliza == 101) {
//		poliza = new TrazabilidadDTO();
//		poliza.setIndex(new Integer(2));
//		poliza.setTipoCambio("CAMBIO UIT");
//		poliza.setDatoAnterior("10 UIT");
//		poliza.setDatoActual("100 UIT");
//		poliza.setFechaActualizacion(formatoDeFecha.parse("19/08/2013 00:04:21"));
//		poliza.setUsuarioActualizacion("EFRISANCHO");
//		listaPolizaTrazabilidad.add(poliza);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaPolizaTrazabilidad;
//    }
}
