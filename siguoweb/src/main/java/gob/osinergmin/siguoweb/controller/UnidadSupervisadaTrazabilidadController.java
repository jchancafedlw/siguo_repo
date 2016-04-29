package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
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
@RequestMapping("/unidadSupervisadaTrazabilidad")
public class UnidadSupervisadaTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(UnidadSupervisadaTrazabilidadController.class);

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<UnidadSupervisadaViewDTO> listaUnidadSupervisadaHistorico = new ArrayList<UnidadSupervisadaViewDTO>();

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada = (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if (idUnidadSupervisada == null) {
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }

    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	listaUnidadSupervisadaHistorico = trazabilidadService.obtenerUnidadSupervisada(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_datos_unidad_supervisada_historico";
    }

    @RequestMapping(value = "/findUnidadSupervisada", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findUnidadSupervisada(int rows, int page, String sidx, String sord, boolean loadonce, HttpSession session) {
	log.info("-- findUnidadSupervisada --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findUnidadSupervisada");
		log.info("buscando Unidad Supervisada con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaUnidadSupervisadaHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<UnidadSupervisadaViewDTO> listaUnidadSupervisadaHistoricoPaginada = new ArrayList<UnidadSupervisadaViewDTO>();
		if (loadonce) {
		    listaUnidadSupervisadaHistoricoPaginada = listaUnidadSupervisadaHistorico;
		} else {
		    listaUnidadSupervisadaHistoricoPaginada = listaUnidadSupervisadaHistorico.subList(indiceInicial,
			    indiceFinal > listaUnidadSupervisadaHistorico.size() ? listaUnidadSupervisadaHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaUnidadSupervisadaHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countUnidadSupervisadaTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countUnidadSupervisadaTrazabilidad(Long idUnidadSupervisada, HttpSession session) {
//	log.info("-- countUnidadSupervisadaTrazabilidad --");
//	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaUnidadSupervisadaTrazabilidad = getUnidadSupervisadaTrazabilidad(idUnidadSupervisada);
//	map.put("total", listaUnidadSupervisadaTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadUnidadSupervisada", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadUnidadSupervisada(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idUnidadSupervisada, HttpSession session) {
	log.info("-- findTrazabilidadUnidadSupervisada --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadUnidadSupervisada");
		log.info("buscando datos trazabilidadUnidadSupervisada con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idUnidadSupervisada = " + idUnidadSupervisada);

		List<AudTrazabilidadDTO> listaUnidadSupervisadaTrazabilidad = trazabilidadService.obtenerTrazabilidaUnidadSupervisada(idUnidadSupervisada);
		Long contador = new Long(listaUnidadSupervisadaTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaUnidadSupervisadaTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaUnidadSupervisadaTrazabilidadPaginada = listaUnidadSupervisadaTrazabilidad;
		} else {
		    listaUnidadSupervisadaTrazabilidadPaginada = listaUnidadSupervisadaTrazabilidad.subList(indiceInicial,
			    indiceFinal > listaUnidadSupervisadaTrazabilidad.size() ? listaUnidadSupervisadaTrazabilidad.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaUnidadSupervisadaTrazabilidadPaginada);
		log.info("size = " + listaUnidadSupervisadaTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<UnidadSupervisadaDTO> getUnidadSupervisada() {
//	List<UnidadSupervisadaDTO> listaUnidadSupervisadaHistorico = new ArrayList<UnidadSupervisadaDTO>();
//
//	UnidadSupervisadaDTO unidadSupervisada;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    unidadSupervisada = new UnidadSupervisadaDTO();
//		    unidadSupervisada.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
//		    unidadSupervisada.setCodigoOsinergmin("109096");
//		    unidadSupervisada.setNombreActividad("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//		    unidadSupervisada.setEstado("HABILITADA");
//		    unidadSupervisada.setFechaCreacion(formatoDeFecha.parse("29/04/2014 16:34:24"));
//		    unidadSupervisada.setUsuarioCreacion("EFRISANCHO");
//		    unidadSupervisada.setNumTrazabilidad(1L);
//		    listaUnidadSupervisadaHistorico.add(unidadSupervisada);
//		}else if(idUnidadSupervisada == 7L) {
//		    unidadSupervisada = new UnidadSupervisadaDTO();
//		    unidadSupervisada.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
//		    unidadSupervisada.setCodigoOsinergmin("18996");
//		    unidadSupervisada.setNombreActividad("A & M TRANSPORTES S.R.L.");
//		    unidadSupervisada.setEstado("HABILITADA");
//		    unidadSupervisada.setFechaCreacion(formatoDeFecha.parse("04/09/2013 11:14:22"));
//		    unidadSupervisada.setUsuarioCreacion("EFRISANCHO");
//		    unidadSupervisada.setNumTrazabilidad(1L);
//		    listaUnidadSupervisadaHistorico.add(unidadSupervisada);
//		}
//	    } else {
//		unidadSupervisada = new UnidadSupervisadaDTO();
//		unidadSupervisada.setIdUnidadSupervisada(new Long(1));
//		unidadSupervisada.setCodigoOsinergmin("10000");
//		unidadSupervisada.setNombreActividad("Local de Venta");
//		unidadSupervisada.setEstado("Habilitada");
//		unidadSupervisada.setFechaCreacion(formatoDeFecha.parse("02/01/2014 16:34:24"));
//		unidadSupervisada.setUsuarioCreacion("EFRISANCHO");
//		unidadSupervisada.setNumTrazabilidad(1L);
//		listaUnidadSupervisadaHistorico.add(unidadSupervisada);
//
//		unidadSupervisada = new UnidadSupervisadaDTO();
//		unidadSupervisada.setIdUnidadSupervisada(new Long(2));
//		unidadSupervisada.setCodigoOsinergmin("15000");
//		unidadSupervisada.setNombreActividad("Local de Venta Movil");
//		unidadSupervisada.setEstado("Habilitada");
//		unidadSupervisada.setFechaCreacion(formatoDeFecha.parse("12/05/2013 12:30:20"));
//		unidadSupervisada.setUsuarioCreacion("EFRISANCHO");
//		unidadSupervisada.setNumTrazabilidad(0L);
//		listaUnidadSupervisadaHistorico.add(unidadSupervisada);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaUnidadSupervisadaHistorico;
//    }

//    private List<TrazabilidadDTO> getUnidadSupervisadaTrazabilidad(Long idUnidadSupervisada) {
//	List<TrazabilidadDTO> listaUnidadSupervisadaTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO unidadSupervisadaTrazabilidad;// = new
//						      // TrazabilidadDTO();
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada == 1) {
//		unidadSupervisadaTrazabilidad = new TrazabilidadDTO();
//		unidadSupervisadaTrazabilidad.setIndex(new Integer(1));
//		unidadSupervisadaTrazabilidad.setTipoCambio("Cambio de código OSINERGMIN");
//		unidadSupervisadaTrazabilidad.setDatoAnterior("1000");
//		unidadSupervisadaTrazabilidad.setDatoActual("10000");
//		unidadSupervisadaTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		unidadSupervisadaTrazabilidad.setUsuarioActualizacion("MZENA");
//		listaUnidadSupervisadaTrazabilidad.add(unidadSupervisadaTrazabilidad);
//
//		unidadSupervisadaTrazabilidad = new TrazabilidadDTO();
//		unidadSupervisadaTrazabilidad.setIndex(new Integer(2));
//		unidadSupervisadaTrazabilidad.setTipoCambio("Cambio de Estado");
//		unidadSupervisadaTrazabilidad.setDatoAnterior("Registrada");
//		unidadSupervisadaTrazabilidad.setDatoActual("Habilitada");
//		unidadSupervisadaTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 09:34:18"));
//		unidadSupervisadaTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//		listaUnidadSupervisadaTrazabilidad.add(unidadSupervisadaTrazabilidad);
//	    } else if (idUnidadSupervisada == 6) {
//		unidadSupervisadaTrazabilidad = new TrazabilidadDTO();
//		unidadSupervisadaTrazabilidad.setIndex(new Integer(1));
//		unidadSupervisadaTrazabilidad.setTipoCambio("CAMBIO RAZON SOCIAL");
//		unidadSupervisadaTrazabilidad.setDatoAnterior("ERNESTO SANTIVAÑEZ CHUITON");
//		unidadSupervisadaTrazabilidad.setDatoActual("HUGO JESUS SANTIVAÑEZ CHUITON");
//		unidadSupervisadaTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("02/05/2014 00:04:21"));
//		unidadSupervisadaTrazabilidad.setUsuarioActualizacion("MZEÑA");
//		listaUnidadSupervisadaTrazabilidad.add(unidadSupervisadaTrazabilidad);
//
//		unidadSupervisadaTrazabilidad = new TrazabilidadDTO();
//		unidadSupervisadaTrazabilidad.setIndex(new Integer(2));
//		unidadSupervisadaTrazabilidad.setTipoCambio("CAMBIO RAZON SOCIAL");
//		unidadSupervisadaTrazabilidad.setDatoAnterior("OSCAR PALOMINO ALCAZAR");
//		unidadSupervisadaTrazabilidad.setDatoActual("ERNESTO SANTIVAÑEZ CHUITON");
//		unidadSupervisadaTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("30/04/2014 00:04:21"));
//		unidadSupervisadaTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//		listaUnidadSupervisadaTrazabilidad.add(unidadSupervisadaTrazabilidad);
//
//		unidadSupervisadaTrazabilidad = new TrazabilidadDTO();
//		unidadSupervisadaTrazabilidad.setIndex(new Integer(1));
//		unidadSupervisadaTrazabilidad.setTipoCambio("CAMBIO ESTADO ACTIVIDAD");
//		unidadSupervisadaTrazabilidad.setDatoAnterior("REGISTRADO");
//		unidadSupervisadaTrazabilidad.setDatoActual("HABILITADA");
//		unidadSupervisadaTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("29/04/2014 00:04:21"));
//		unidadSupervisadaTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//		listaUnidadSupervisadaTrazabilidad.add(unidadSupervisadaTrazabilidad);
//
//	    }else if (idUnidadSupervisada == 7) {
//		unidadSupervisadaTrazabilidad = new TrazabilidadDTO();
//		unidadSupervisadaTrazabilidad.setIndex(new Integer(1));
//		unidadSupervisadaTrazabilidad.setTipoCambio("CAMBIO RAZON SOCIAL");
//		unidadSupervisadaTrazabilidad.setDatoAnterior("A & MS.R.L.");
//		unidadSupervisadaTrazabilidad.setDatoActual("A & M TRANSPORTES S.R.L.");
//		unidadSupervisadaTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("04/09/2013 10:14:21"));
//		unidadSupervisadaTrazabilidad.setUsuarioActualizacion("MZEÑA");
//		listaUnidadSupervisadaTrazabilidad.add(unidadSupervisadaTrazabilidad);
//
//
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaUnidadSupervisadaTrazabilidad;
//    }
}
