package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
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
@RequestMapping("/almacenamientoTrazabilidad")
public class AlmacenamientoTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(AlmacenamientoTrazabilidadController.class);

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<AlmacenamientoViewDTO> listaAlmacenamientoHistorico = new ArrayList<AlmacenamientoViewDTO>();
    List<CompartimientoViewDTO> listaCompartimientoHistorico = new ArrayList<CompartimientoViewDTO>();

    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }
    
    private Long getIdActividad(HttpSession sesion) {
	Long idActividad =  (Long) sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD);
	return idActividad;
    }

    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
//	idUnidadSupervisada = (Long) session.getAttribute("unidadSupervisada");
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
	listaAlmacenamientoHistorico = trazabilidadService.obtenerAlmacenamiento(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_almacenamiento_historico";
    }

    @RequestMapping(value = "/findAlmacenamiento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findAlmacenamiento(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findAlmacenamiento --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findAlmacenamiento");
		log.info("buscando datosAlmacenamiento con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord);

		Long contador = new Long(listaAlmacenamientoHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AlmacenamientoViewDTO> listaAlmacenamientoPaginada = new ArrayList<AlmacenamientoViewDTO>();
		if (loadonce) {
		    listaAlmacenamientoPaginada = listaAlmacenamientoHistorico;
		} else {
		    listaAlmacenamientoPaginada = listaAlmacenamientoHistorico.subList(indiceInicial,
			    indiceFinal > listaAlmacenamientoHistorico.size() ? listaAlmacenamientoHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaAlmacenamientoPaginada);
		log.info("size = " + listaAlmacenamientoPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/trazabilidadAlmacenamiento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadAlmacenamiento(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idAlmacenamiento, HttpSession session) {
	log.info("-- findTrazabilidadAlmacenamiento --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findTrazabilidadAlmacenamiento");
		log.info("buscando datosTrazabilidadAlmacenamiento con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idEmpresa = " + idAlmacenamiento);

		List<AudTrazabilidadDTO> listaAlmacenamientoTrazabilidad = trazabilidadService.obtenerTrazabilidaAlmacenamiento(idAlmacenamiento);
		Long contador = new Long(listaAlmacenamientoTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaAlmacenamientoTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaAlmacenamientoTrazabilidadPaginada = listaAlmacenamientoTrazabilidad;
		} else {
		    listaAlmacenamientoTrazabilidadPaginada = listaAlmacenamientoTrazabilidad.subList(indiceInicial,
			    indiceFinal > listaAlmacenamientoTrazabilidad.size() ? listaAlmacenamientoTrazabilidad.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaAlmacenamientoTrazabilidadPaginada);
		log.info("size = " + listaAlmacenamientoTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/findCompartimiento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findCompartimiento(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idAlmacenamiento, HttpSession session) {
	log.info("-- findCompartimiento --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findCompartimiento");
		log.info("buscando datosCompatimiento con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idAlmacenamiento = " + idAlmacenamiento);

		Long idActividad = getIdActividad(session);
		log.info("-- idActividad = " + idActividad);
		List<CompartimientoViewDTO> listaCompartimientoHistorico = trazabilidadService.obtenerCompartimientos(idAlmacenamiento, idActividad);
		Long contador = new Long(listaCompartimientoHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<CompartimientoViewDTO> listaCompartimientoPaginada = new ArrayList<CompartimientoViewDTO>();
		if (loadonce) {
		    listaCompartimientoPaginada = listaCompartimientoHistorico;
		} else {
		    listaCompartimientoPaginada = listaCompartimientoHistorico.subList(indiceInicial,
			    indiceFinal > listaCompartimientoHistorico.size() ? listaCompartimientoHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaCompartimientoPaginada);
		log.info("size = " + listaCompartimientoPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countCompartimientoTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countCompartimientoTrazabilidad(Long idCompartimiento, HttpSession session) {
//	log.info("-- countCompartimientoTrazabilidad --");
//	log.info("-- idCompartimiento = " + idCompartimiento);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaCompartimientoTrazabilidad = getCompartimientoTrazabilidad(idCompartimiento);
//	map.put("total", listaCompartimientoTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadCompartimiento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadCompartimiento(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idCompartimiento, HttpSession session) {
	log.info("-- trazabilidadCompartimiento --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadCompartimiento");
		log.info("buscando datosTrazabilidadCompartimientocon filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idCompartimiento = " + idCompartimiento);

		List<AudTrazabilidadDTO> listaCompartimientoTrazabilidad = trazabilidadService.obtenerTrazabilidaCompartimiento(idCompartimiento);
		Long contador = new Long(listaCompartimientoTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaCompartimientoTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaCompartimientoTrazabilidadPaginada = listaCompartimientoTrazabilidad;
		} else {
		    listaCompartimientoTrazabilidadPaginada = listaCompartimientoTrazabilidad.subList(indiceInicial,
			    indiceFinal > listaCompartimientoTrazabilidad.size() ? listaCompartimientoTrazabilidad.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaCompartimientoTrazabilidadPaginada);
		log.info("size = " + listaCompartimientoTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<AlmacenamientoViewDTO> getAlmacenamiento() {
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	SimpleDateFormat formatoDeFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	List<AlmacenamientoViewDTO> listaAlmacenamiento = new ArrayList<AlmacenamientoViewDTO>();
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 7L) {
//		    AlmacenamientoViewDTO almancenamiento = new AlmacenamientoViewDTO();
//		    almancenamiento.setIdAlmacenamiento(new Long(101));
//		    almancenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		    almancenamiento.setCapacidadTotal(new Long(4000));
//		    almancenamiento.setNombreUnidadMedidad("GALONES");
//		    almancenamiento.setFechaFabricacion(formatoDeFecha.parse("24/04/2010"));
//		    almancenamiento.setNumeroSerie("4569897");
//		    almancenamiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		    almancenamiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 11:14:04"));
//		    almancenamiento.setUsuarioCreacion("EFRISANCHO");
//		    almancenamiento.setNumTrazabilidad(1L);
//		    
//		    listaAlmacenamiento.add(almancenamiento);
//
////		    almancenamiento = new AlmacenamientoDTO();
////		    almancenamiento.setIdAlmacenamiento(new Long(102));
////		    almancenamiento.setNombreTipoAlmacenamiento("TANQUE");
////		    almancenamiento.setCapacidadTotal(new Long(7985));
////		    almancenamiento.setNombreUnidadMedidad("GALONES");
////		    almancenamiento.setFechaFabricacion(formatoDeFecha.parse("24/04/2009"));
////		    almancenamiento.setNumeroSerie("9874565");
////		    almancenamiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
////		    almancenamiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 10:12:02"));
////		    almancenamiento.setUsuarioCreacion("EFRISANCHO");
////		    almancenamiento.setNumTrazabilidad(1L);
////		    listaAlmacenamiento.add(almancenamiento);
////
////		    almancenamiento = new AlmacenamientoDTO();
////		    almancenamiento.setIdAlmacenamiento(new Long(103));
////		    almancenamiento.setNombreTipoAlmacenamiento("TANQUE");
////		    almancenamiento.setCapacidadTotal(new Long(7985));
////		    almancenamiento.setNombreUnidadMedidad("GALONES");
////		    almancenamiento.setFechaFabricacion(formatoDeFecha.parse("24/04/2011"));
////		    almancenamiento.setNumeroSerie("4587698");
////		    almancenamiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
////		    almancenamiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 09:14:24"));
////		    almancenamiento.setUsuarioCreacion("EFRISANCHO");
////		    almancenamiento.setNumTrazabilidad(1L);
////		    listaAlmacenamiento.add(almancenamiento);
////
////		    almancenamiento = new AlmacenamientoDTO();
////		    almancenamiento.setIdAlmacenamiento(new Long(104));
////		    almancenamiento.setNombreTipoAlmacenamiento("TANQUE");
////		    almancenamiento.setCapacidadTotal(new Long(7985));
////		    almancenamiento.setNombreUnidadMedidad("GALONES");
////		    almancenamiento.setFechaFabricacion(formatoDeFecha.parse("24/04/2005"));
////		    almancenamiento.setNumeroSerie("1254654");
////		    almancenamiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
////		    almancenamiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 09:05:11"));
////		    almancenamiento.setUsuarioCreacion("EFRISANCHO");
////		    almancenamiento.setNumTrazabilidad(1L);
////		    listaAlmacenamiento.add(almancenamiento);
////
////		    almancenamiento = new AlmacenamientoDTO();
////		    almancenamiento.setIdAlmacenamiento(new Long(105));
////		    almancenamiento.setNombreTipoAlmacenamiento("TANQUE");
////		    almancenamiento.setCapacidadTotal(new Long(7985));
////		    almancenamiento.setNombreUnidadMedidad("GALONES");
////		    almancenamiento.setFechaFabricacion(formatoDeFecha.parse("24/04/2000"));
////		    almancenamiento.setNumeroSerie("666985");
////		    almancenamiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
////		    almancenamiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
////		    almancenamiento.setUsuarioCreacion("EFRISANCHO");
////		    almancenamiento.setNumTrazabilidad(1L);
////		    listaAlmacenamiento.add(almancenamiento);
//		}
//	    } else {
//		AlmacenamientoViewDTO almancenamiento = new AlmacenamientoViewDTO();
//		almancenamiento.setIdAlmacenamiento(new Long(1));
//		almancenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		almancenamiento.setCapacidadTotal(new Long(700));
//		almancenamiento.setNombreUnidadMedidad("GALONES");
//		almancenamiento.setFechaFabricacion(formatoDeFecha.parse("27/12/2013"));
//		almancenamiento.setNumeroSerie("8787874");
//		almancenamiento.setFechaRegistro(formatoDeFecha.parse("27/12/2013"));
//		almancenamiento.setFechaCreacion(formatoDeFechaHora.parse("27/12/2013 08:25:14"));
//		almancenamiento.setUsuarioCreacion("EFRISANCHO");
//		almancenamiento.setNumTrazabilidad(0L);
//		listaAlmacenamiento.add(almancenamiento);
//	    }
//	} catch (Exception e) {
//	    e.printStackTrace();
//	}
//	return listaAlmacenamiento;
//    }

//    private List<CompartimientoDTO> getCompartimiento(Long idAlmacenamiento) {
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	SimpleDateFormat formatoDeFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	List<CompartimientoDTO> listaCompartimiento = new ArrayList<CompartimientoDTO>();
//	CompartimientoDTO compartimiento;
//	try {
//	    if (idAlmacenamiento.equals(new Long(1))) {
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(1));
//		compartimiento.setProductos("GASOHOL 86");
//		compartimiento.setCapacidad(500);
//		compartimiento.setNombreUnidadMedidad("Galones");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("SI");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("27/12/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("27/12/2013 10:25:04"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		compartimiento.setNumTrazabilidad(0L);
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(2));
//		compartimiento.setProductos("GASOHOL 90");
//		compartimiento.setCapacidad(100);
//		compartimiento.setNombreUnidadMedidad("Galones");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("SI");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("27/12/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("27/12/2013 09:15:12"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		compartimiento.setNumTrazabilidad(0L);
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(3));
//		compartimiento.setProductos("GASOHOL 86, GASOHOL 90");
//		compartimiento.setCapacidad(100);
//		compartimiento.setNombreUnidadMedidad("Galones");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("SI");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("27/12/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("27/12/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		compartimiento.setNumTrazabilidad(0L);
//		listaCompartimiento.add(compartimiento);
//
//	    } else if (idAlmacenamiento.equals(new Long(101))) {
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(200));
//		compartimiento.setProductos("DIESEL B2, GASOHOL 98");
//		compartimiento.setCapacidad(1000);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		compartimiento.setNumTrazabilidad(0L);
//		listaCompartimiento.add(compartimiento);
//		
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(205));
//		compartimiento.setProductos("GASOHOL 95");
//		compartimiento.setCapacidad(2000);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("SI");
//		compartimiento.setSrv("SI");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		compartimiento.setNumTrazabilidad(0L);
//		listaCompartimiento.add(compartimiento);
//		
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(206));
//		compartimiento.setProductos("ASFALTO");
//		compartimiento.setCapacidad(1000);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		compartimiento.setNumTrazabilidad(0L);
//		listaCompartimiento.add(compartimiento);
//
//	    } else if (idAlmacenamiento.equals(new Long(102))) {
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(201));
//		compartimiento.setProductos("BREA");
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		listaCompartimiento.add(compartimiento);
//
//	    } else if (idAlmacenamiento.equals(new Long(103))) {
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(202));
//		compartimiento.setProductos("CEMENTO ASFALTICO");
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		listaCompartimiento.add(compartimiento);
//
//	    } else if (idAlmacenamiento.equals(new Long(104))) {
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(203));
//		compartimiento.setProductos("ASFALTO SOLIDO");
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		listaCompartimiento.add(compartimiento);
//
//	    } else if (idAlmacenamiento.equals(new Long(105))) {
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(new Long(204));
//		compartimiento.setProductos("PETRÓLEOS INDUSTRIALES");
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setUnProducto("SI");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		compartimiento.setFechaRegistro(formatoDeFecha.parse("04/09/2013"));
//		compartimiento.setFechaCreacion(formatoDeFechaHora.parse("04/09/2013 08:25:14"));
//		compartimiento.setUsuarioCreacion("EFRISANCHO");
//		listaCompartimiento.add(compartimiento);
//
//	    }
//
//	} catch (Exception e) {
//	    e.printStackTrace();
//	}
//	return listaCompartimiento;
//    }

//    private List<TrazabilidadDTO> getAlmacenamientoTrazabilidad(Long idAlmacenamiento) {
//	List<TrazabilidadDTO> listaAlmacenamientoTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	TrazabilidadDTO almacenamientoTrazabilida;
//	try {
//	    if (idAlmacenamiento == 1L) {
//		almacenamientoTrazabilida = new TrazabilidadDTO();
//		almacenamientoTrazabilida.setIndex(new Integer(1));
//		almacenamientoTrazabilida.setTipoCambio("Cambio de capacidad");
//		almacenamientoTrazabilida.setDatoAnterior("300");
//		almacenamientoTrazabilida.setDatoActual("700");
//		almacenamientoTrazabilida.setFechaActualizacion(formatoDeFecha.parse("18/12/2013 09:34:18"));
//		almacenamientoTrazabilida.setUsuarioActualizacion("EFRISANCHO");
//		listaAlmacenamientoTrazabilidad.add(almacenamientoTrazabilida);
//
//		almacenamientoTrazabilida = new TrazabilidadDTO();
//		almacenamientoTrazabilida.setIndex(new Integer(2));
//		almacenamientoTrazabilida.setTipoCambio("Cambio de capacidad");
//		almacenamientoTrazabilida.setDatoAnterior("200");
//		almacenamientoTrazabilida.setDatoActual("300");
//		almacenamientoTrazabilida.setFechaActualizacion(formatoDeFecha.parse("11/11/2013 12:04:05"));
//		almacenamientoTrazabilida.setUsuarioActualizacion("JQUINCHO");
//		listaAlmacenamientoTrazabilidad.add(almacenamientoTrazabilida);
//	    }
//	} catch (Exception e) {
//	    e.printStackTrace();
//	}
//
//	return listaAlmacenamientoTrazabilidad;
//    }

    private List<TrazabilidadDTO> getCompartimientoTrazabilidad(Long idCompartimiento) {
	List<TrazabilidadDTO> listaCompartimientoTrazabilidad = new ArrayList<TrazabilidadDTO>();
	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	TrazabilidadDTO compartimientoTrazabilidad;
	try {
	    if (idCompartimiento.equals(new Long(1))) {
		compartimientoTrazabilidad = new TrazabilidadDTO();
		compartimientoTrazabilidad.setIndex(new Integer(1));
		compartimientoTrazabilidad.setTipoCambio("Cambio de capacidad");
		compartimientoTrazabilidad.setDatoAnterior("300");
		compartimientoTrazabilidad.setDatoActual("500");
		compartimientoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("18/12/2013 09:34:18"));
		compartimientoTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
		listaCompartimientoTrazabilidad.add(compartimientoTrazabilidad);

		compartimientoTrazabilidad = new TrazabilidadDTO();
		compartimientoTrazabilidad.setIndex(new Integer(1));
		compartimientoTrazabilidad.setTipoCambio("Cambio de capacidad");
		compartimientoTrazabilidad.setDatoAnterior("200");
		compartimientoTrazabilidad.setDatoActual("300");
		compartimientoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("11/11/2013 12:04:05"));
		compartimientoTrazabilidad.setUsuarioActualizacion("JQUINCHO");
		listaCompartimientoTrazabilidad.add(compartimientoTrazabilidad);
	    }

	    if (idCompartimiento.equals(new Long(3))) {
		compartimientoTrazabilidad = new TrazabilidadDTO();
		compartimientoTrazabilidad.setIndex(new Integer(1));
		compartimientoTrazabilidad.setTipoCambio("Cambio de capacidad");
		compartimientoTrazabilidad.setDatoAnterior("50");
		compartimientoTrazabilidad.setDatoActual("100");
		compartimientoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("18/12/2013 09:34:18"));
		compartimientoTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
		listaCompartimientoTrazabilidad.add(compartimientoTrazabilidad);

		compartimientoTrazabilidad = new TrazabilidadDTO();
		compartimientoTrazabilidad.setIndex(new Integer(1));
		compartimientoTrazabilidad.setTipoCambio("Cambio de capacidad");
		compartimientoTrazabilidad.setDatoAnterior("100");
		compartimientoTrazabilidad.setDatoActual("50");
		compartimientoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("11/11/2013 12:04:05"));
		compartimientoTrazabilidad.setUsuarioActualizacion("JQUINCHO");
		listaCompartimientoTrazabilidad.add(compartimientoTrazabilidad);
	    }

	} catch (Exception e) {
	    e.printStackTrace();
	}

	return listaCompartimientoTrazabilidad;
    }
}
