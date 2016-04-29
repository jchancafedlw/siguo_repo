package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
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
@RequestMapping("/datosTecnicosTransporteTrazabilidad")
public class DatosTecnicosTransporteTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(DatosTecnicosTransporteTrazabilidadController.class);

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<DetalleUnidadSupervisadaDTO> listaInformeTecnicoTransporteHistorico = new ArrayList<DetalleUnidadSupervisadaDTO>();

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }

    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	listaInformeTecnicoTransporteHistorico = trazabilidadService.obtenerDatosTecnicosTransporte(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_datos_tecnicos_transporte_historico";
    }

    @RequestMapping(value = "/findInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findInformeTecnicoTransporte(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findInformeTecnicoTransporte");
		log.info("buscando findInformeTecnicoTransporte con filtros: " + "rows = " + rows + ", " + "page = " + page
			+ ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaInformeTecnicoTransporteHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<DetalleUnidadSupervisadaDTO> listaInformeTecnicoTransporteHistoricoPaginado = new ArrayList<DetalleUnidadSupervisadaDTO>();
		if (loadonce) {
		    listaInformeTecnicoTransporteHistoricoPaginado = listaInformeTecnicoTransporteHistorico;
		} else {
		    listaInformeTecnicoTransporteHistoricoPaginado = listaInformeTecnicoTransporteHistorico.subList(
			    indiceInicial,
			    indiceFinal > listaInformeTecnicoTransporteHistorico.size() ? listaInformeTecnicoTransporteHistorico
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
		map.put("filas", listaInformeTecnicoTransporteHistoricoPaginado);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countInformeTecnicoTransporteTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countInformeTecnicoTransporteTrazabilidad(Long idInformeTecnicoTransporte, HttpSession session) {
//	log.info("-- countInformeTecnicoTransporteTrazabilidad --");
//	log.info("-- idInformeTecnicoTransporte = " + idInformeTecnicoTransporte);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaDatosTecnicosTrazabilidad = getDatoTecnicoTrazabilidad(idInformeTecnicoTransporte);
//	map.put("total", listaDatosTecnicosTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadInformeTecnicoTransporte", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadInformeTecnicoTransporte(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idDetalleUnidadSupervisada, HttpSession session) {
	log.info("-- findTrazabilidadInformeTecnicoTransporte --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadInformeTecnicoTransporte");
		log.info("buscando findTrazabilidadInformeTecnicoTransporte con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idDetalleUnidadSupervisada = " + idDetalleUnidadSupervisada);

		List<AudTrazabilidadDTO> listaInformeTecnicoTransporteTrazabilidad = trazabilidadService.obtenerTrazabilidaDatosTecnicosTransporte(idDetalleUnidadSupervisada);
		Long contador = new Long(listaInformeTecnicoTransporteTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaInformeTecnicoTransporteTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaInformeTecnicoTransporteTrazabilidadPaginada = listaInformeTecnicoTransporteTrazabilidad;
		} else {
		    listaInformeTecnicoTransporteTrazabilidadPaginada = listaInformeTecnicoTransporteTrazabilidad
			    .subList(
				    indiceInicial,
				    indiceFinal > listaInformeTecnicoTransporteTrazabilidad.size() ? listaInformeTecnicoTransporteTrazabilidad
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
		map.put("filas", listaInformeTecnicoTransporteTrazabilidadPaginada);
		log.info("size = " + listaInformeTecnicoTransporteTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<InformeTecnicoTransporteDTO> getInformeTecnicoTransporte() {
//	List<InformeTecnicoTransporteDTO> listaInformeTecnicoTransporte = new ArrayList<InformeTecnicoTransporteDTO>();
//
//	InformeTecnicoTransporteDTO informeTecnico;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	SimpleDateFormat formatoDeFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 7L) {
//		    informeTecnico = new InformeTecnicoTransporteDTO();
//		    informeTecnico.setIdInformeTecnicoTransporte(new Long(100));
//		    informeTecnico.setNumeroInformeTecnico("103344");
//		    informeTecnico.setFechaInformeTecnico(formatoDeFecha.parse("16/08/2013"));
////		    informeTecnico.setCapacidad(2000);
////		    informeTecnico.setNombreUnidadMedida("GALONES");
//		    informeTecnico.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 16:34:24"));
//		    informeTecnico.setUsuarioCreacion("EFRISANCHO");
//		    informeTecnico.setNumTrazabilidad(0L);
//		    listaInformeTecnicoTransporte.add(informeTecnico);
//		}
//	    } else {
//		informeTecnico = new InformeTecnicoTransporteDTO();
//		informeTecnico.setIdInformeTecnicoTransporte(new Long(1));
//		informeTecnico.setNumeroInformeTecnico("OSI-RR456");
//		informeTecnico.setFechaInformeTecnico(formatoDeFecha.parse("20/12/2013"));
//		informeTecnico.setCapacidad(2000);
//		informeTecnico.setNombreUnidadMedida("GALONES");
//		informeTecnico.setFechaCreacion(formatoDeFechaHora.parse("20/12/2014 12:34:24"));
//		informeTecnico.setUsuarioCreacion("EFRISANCHO");
//		informeTecnico.setNumTrazabilidad(0L);
//		listaInformeTecnicoTransporte.add(informeTecnico);
//
//		informeTecnico = new InformeTecnicoTransporteDTO();
//		informeTecnico.setIdInformeTecnicoTransporte(new Long(2));
//		informeTecnico.setNumeroInformeTecnico("SIG-980");
//		informeTecnico.setFechaInformeTecnico(formatoDeFecha.parse("20/12/2012"));
//		informeTecnico.setCapacidad(500);
//		informeTecnico.setNombreUnidadMedida("GALONES");
//		informeTecnico.setFechaCreacion(formatoDeFechaHora.parse("20/12/2013 10:11:24"));
//		informeTecnico.setUsuarioCreacion("EFRISANCHO");
//		informeTecnico.setNumTrazabilidad(0L);
//		listaInformeTecnicoTransporte.add(informeTecnico);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaInformeTecnicoTransporte;
//    }

//    private List<TrazabilidadDTO> getDatoTecnicoTrazabilidad(Long idInformeTecnicoTransporte) {
//	List<TrazabilidadDTO> listaDatoTecnicoTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO datoTecnicoTrazabilidad;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idInformeTecnicoTransporte.equals(new Long(1))) {
//		datoTecnicoTrazabilidad = new TrazabilidadDTO();
//		datoTecnicoTrazabilidad.setIndex(new Integer(1));
//		datoTecnicoTrazabilidad.setTipoCambio("Cambio de Número Técnico");
//		datoTecnicoTrazabilidad.setDatoAnterior("SIG-1233");
//		datoTecnicoTrazabilidad.setDatoActual("SIG-123");
//		datoTecnicoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		datoTecnicoTrazabilidad.setUsuarioActualizacion("MZENA");
//		listaDatoTecnicoTrazabilidad.add(datoTecnicoTrazabilidad);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDatoTecnicoTrazabilidad;
//    }

}
