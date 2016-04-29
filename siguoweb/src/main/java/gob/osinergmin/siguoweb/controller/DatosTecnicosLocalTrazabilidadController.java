package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoComercializacionDTO;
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
@RequestMapping("/datosTecnicosLocalTrazabilidad")
public class DatosTecnicosLocalTrazabilidadController {

    private static final Logger log = LoggerFactory.getLogger(DatosTecnicosLocalTrazabilidadController.class);

    @Inject
    private TrazabilidadService trazabilidadService;
    
    List<ProductoComercializacionDTO> listaProductoComercializacionHistorico = new ArrayList<ProductoComercializacionDTO>();
    List<CertificadoConformidadViewDTO> listaCertificadoConformidadHistorico = new ArrayList<CertificadoConformidadViewDTO>();
        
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
	listaProductoComercializacionHistorico = trazabilidadService.obtenerProductosUnidadSupervisada(idUnidadSupervisada);
	listaCertificadoConformidadHistorico = trazabilidadService.obtenerCertificadosConformidad(idUnidadSupervisada);
	return "unidadSupervisada/historico/modulos/modulo_datos_tecnicos_historico";
    }

    @RequestMapping(value = "/findProductosComercializacion", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findProductosComercializacion(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findProductosComercializacion --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findProductosComercializacion");
		log.info("buscando Productos Comercializacion con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaProductoComercializacionHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<ProductoComercializacionDTO> listaProductoComercializacionHistoricoPaginada = new ArrayList<ProductoComercializacionDTO>();
		if (loadonce) {
		    listaProductoComercializacionHistoricoPaginada = listaProductoComercializacionHistorico;
		} else {
		    listaProductoComercializacionHistoricoPaginada = listaProductoComercializacionHistorico.subList(
			    indiceInicial,
			    indiceFinal > listaProductoComercializacionHistorico.size() ? listaProductoComercializacionHistorico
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
		map.put("filas", listaProductoComercializacionHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countProductosComercializacionTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countProductosComercializacionTrazabilidad(Long idProducto, HttpSession session) {
//	log.info("-- countProductosComercializacionTrazabilidad --");
//	log.info("-- idProducto = " + idProducto);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaProductoComercializacionTrazabilidad = getProductoComercializacionTrazabilidad(idProducto);
//	map.put("total", listaProductoComercializacionTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadProductosComercializacion", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadProductoComercializacion(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findTrazabilidadProductoComercializacion --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadProductosComercializacion");
		log.info("buscando trazabilidadProductosComercializacion con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord );

		Long idUnidadSupervisada = getIdUnidadSupervisada(session);
		List<AudTrazabilidadDTO> listaProductoComercializacionTrazabilidad = trazabilidadService.obtenerTrazabilidaProductosUnidadSupervisada(idUnidadSupervisada);
		Long contador = new Long(listaProductoComercializacionTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaProductoComercializacionTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaProductoComercializacionTrazabilidadPaginada = listaProductoComercializacionTrazabilidad;
		} else {
		    listaProductoComercializacionTrazabilidadPaginada = listaProductoComercializacionTrazabilidad
			    .subList(
				    indiceInicial,
				    indiceFinal > listaProductoComercializacionTrazabilidad.size() ? listaProductoComercializacionTrazabilidad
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
		map.put("filas", listaProductoComercializacionTrazabilidadPaginada);
		log.info("size = " + listaProductoComercializacionTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/findCertificadoConformidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findCertificadoConformidad(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findCertificadoConformidad --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findCertificadoConformidad");
		log.info("buscando CertificadoConformidad con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx
			+ ", " + "sord = " + sord);

		Long contador = new Long(listaCertificadoConformidadHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<CertificadoConformidadViewDTO> listaCertificadoConformidadHistoricoPaginada = new ArrayList<CertificadoConformidadViewDTO>();
		if (loadonce) {
		    listaCertificadoConformidadHistoricoPaginada = listaCertificadoConformidadHistorico;
		} else {
		    listaCertificadoConformidadHistoricoPaginada = listaCertificadoConformidadHistorico.subList(
			    indiceInicial,
			    indiceFinal > listaCertificadoConformidadHistorico.size() ? listaCertificadoConformidadHistorico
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
		map.put("filas", listaCertificadoConformidadHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countCertificadoConformidadTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countCertificadoConformidadTrazabilidad(Long idCertificadoConformidad, HttpSession session) {
//	log.info("-- countCertificadoConformidadTrazabilidad --");
//	log.info("-- idCertificadoConformidad = " + idCertificadoConformidad);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaCertificadoConformidadTrazabilidad = getCertificadoConformidadTrazabilidad(idCertificadoConformidad);
//	map.put("total", listaCertificadoConformidadTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadCertificadoConformidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadCertificadoConformidad(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idCertificadoConformidad, HttpSession session) {
	log.info("-- findTrazabilidadCertificadoConformidad --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadCertificadoConformidad");
		log.info("buscando trazabilidadCertificadoConformidad con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idCertificadoConformidad = " + idCertificadoConformidad);

		List<AudTrazabilidadDTO> listaCertificadoConformidadTrazabilidad = trazabilidadService.obtenerTrazabilidaCertificadoConformidad(idCertificadoConformidad);
		Long contador = new Long(listaCertificadoConformidadTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaCertificadoConformidadTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaCertificadoConformidadTrazabilidadPaginada = listaCertificadoConformidadTrazabilidad;
		} else {
		    listaCertificadoConformidadTrazabilidadPaginada = listaCertificadoConformidadTrazabilidad
			    .subList(
				    indiceInicial,
				    indiceFinal > listaCertificadoConformidadTrazabilidad.size() ? listaCertificadoConformidadTrazabilidad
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
		map.put("filas", listaCertificadoConformidadTrazabilidadPaginada);
		log.info("size = " + listaCertificadoConformidadTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    private List<ProductoComercializacionDTO> getProductoComercializacion() {
//	List<ProductoComercializacionDTO> listaProductoComercializacionHistorico = new ArrayList<ProductoComercializacionDTO>();
//
//	ProductoComercializacionDTO productoComercializacion;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    productoComercializacion = new ProductoComercializacionDTO();
//		    productoComercializacion.setIndex(100);
//		    productoComercializacion.setNombreProductos("GLP 5KG, GPL 10 KG");
//		    productoComercializacion.setCapacidadTotal(new Long(300));
//		    productoComercializacion.setFechaCreacion(formatoDeFecha.parse("30/04/2014 16:34:24"));
//		    productoComercializacion.setUsuarioCreacion("EFRISANCHO");
//		    productoComercializacion.setNumTrazabilidad(1L);
//		    listaProductoComercializacionHistorico.add(productoComercializacion);
//		}
//	    } else {
//		productoComercializacion = new ProductoComercializacionDTO();
//		productoComercializacion.setIndex(1);
//		productoComercializacion.setNombreProductos("GLP 5 KG, GLP 15 KG, GLP 30 KG, GLP 45 KG");
//		productoComercializacion.setCapacidadTotal(new Long(140));
//		productoComercializacion.setFechaCreacion(formatoDeFecha.parse("02/01/2014 16:34:24"));
//		productoComercializacion.setUsuarioCreacion("EFRISANCHO");
//		productoComercializacion.setNumTrazabilidad(0L);
//		listaProductoComercializacionHistorico.add(productoComercializacion);
//
//		productoComercializacion = new ProductoComercializacionDTO();
//		productoComercializacion.setIndex(2);
//		productoComercializacion.setNombreProductos("GLP 15 KG, GLP 30 KG");
//		productoComercializacion.setCapacidadTotal(new Long(80));
//		productoComercializacion.setFechaCreacion(formatoDeFecha.parse("01/01/2014 10:11:00"));
//		productoComercializacion.setUsuarioCreacion("MZENA");
//		productoComercializacion.setNumTrazabilidad(0L);
//		listaProductoComercializacionHistorico.add(productoComercializacion);
//
//		productoComercializacion = new ProductoComercializacionDTO();
//		productoComercializacion.setIndex(3);
//		productoComercializacion.setNombreProductos("15 Kg, 30 Kg, 45 Kg");
//		productoComercializacion.setCapacidadTotal(new Long(100));
//		productoComercializacion.setFechaCreacion(formatoDeFecha.parse("23/12/2013 11:11:00"));
//		productoComercializacion.setUsuarioCreacion("HROJAS");
//		productoComercializacion.setNumTrazabilidad(0L);
//		listaProductoComercializacionHistorico.add(productoComercializacion);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaProductoComercializacionHistorico;
//    }

//    private List<TrazabilidadDTO> getProductoComercializacionTrazabilidad(Long idProducto) {
//	List<TrazabilidadDTO> listaProductoTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO productoTrazabilidad;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idProducto == 2) {
//		productoTrazabilidad = new TrazabilidadDTO();
//		productoTrazabilidad.setIndex(new Integer(1));
//		productoTrazabilidad.setTipoCambio("Cambio de Producto");
//		productoTrazabilidad.setDatoAnterior("15 Kg, 30 Kg, 30 Kg");
//		productoTrazabilidad.setDatoActual("15 Kg, 30 Kg");
//		productoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		productoTrazabilidad.setUsuarioActualizacion("MZENA");
//		listaProductoTrazabilidad.add(productoTrazabilidad);
//	    } else if (idProducto == 100) {
//		productoTrazabilidad = new TrazabilidadDTO();
//		productoTrazabilidad.setIndex(new Integer(1));
//		productoTrazabilidad.setTipoCambio("CAMBIO PRODUCTO");
//		productoTrazabilidad.setDatoAnterior("5 KG");
//		productoTrazabilidad.setDatoActual("5 KG, 10 KG");
//		productoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("30/04/2014 00:04:21"));
//		productoTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//		listaProductoTrazabilidad.add(productoTrazabilidad);
//
//		productoTrazabilidad = new TrazabilidadDTO();
//		productoTrazabilidad.setIndex(new Integer(1));
//		productoTrazabilidad.setTipoCambio("CAMBIO CAPACIDAD");
//		productoTrazabilidad.setDatoAnterior("100 KG");
//		productoTrazabilidad.setDatoActual("300 KG");
//		productoTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("30/04/2014 00:04:21"));
//		productoTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//		listaProductoTrazabilidad.add(productoTrazabilidad);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaProductoTrazabilidad;
//    }

//    private List<CertificadoConformidadDTO> getCertificadoConformidad() {
//	List<CertificadoConformidadDTO> listaCertificadoConformidadHistorico = new ArrayList<CertificadoConformidadDTO>();
//
//	CertificadoConformidadDTO certificadoConformidad;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	SimpleDateFormat formatoDeFechaCreacion = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    certificadoConformidad = new CertificadoConformidadDTO();
//		    certificadoConformidad.setIdCertificadoConformidad(new Long(100));
//		    certificadoConformidad.setNombrePlanta("TU GAS S.A.");
//		    certificadoConformidad.setCapacidadTotal(new Long(300));
//		    certificadoConformidad.setNombreFirmante("TATIANA MIRIAM ORTEGA PERALTA");
//		    certificadoConformidad.setFechaEmision(formatoDeFecha.parse("15/04/2014"));
//		    certificadoConformidad.setFechaVencimiento(formatoDeFecha.parse("15/04/2017"));
//		    certificadoConformidad.setFechaCreacion(formatoDeFechaCreacion.parse("15/04/2014 11:14:22"));
//		    certificadoConformidad.setUsuarioCreacion("EFRISANCHO");
//		    certificadoConformidad.setNumTrazabilidad(0L);
//		    listaCertificadoConformidadHistorico.add(certificadoConformidad);
//
//		}
//	    } else {
//		certificadoConformidad = new CertificadoConformidadDTO();
//		certificadoConformidad.setIdCertificadoConformidad(new Long(1));
//		certificadoConformidad.setNombrePlanta("Solgas");
//		certificadoConformidad.setCapacidadTotal(new Long(140));
//		certificadoConformidad.setNombreFirmante("Juan Perez Solís");
//		certificadoConformidad.setFechaEmision(formatoDeFecha.parse("20/12/2013"));
//		certificadoConformidad.setFechaVencimiento(formatoDeFecha.parse("28/09/2014"));
//		certificadoConformidad.setFechaCreacion(formatoDeFechaCreacion.parse("20/12/2013 11:14:22"));
//		certificadoConformidad.setUsuarioCreacion("EFRISANCHO");
//		certificadoConformidad.setNumTrazabilidad(0L);
//		listaCertificadoConformidadHistorico.add(certificadoConformidad);
//
//		certificadoConformidad = new CertificadoConformidadDTO();
//		certificadoConformidad.setIdCertificadoConformidad(new Long(2));
//		certificadoConformidad.setNombrePlanta("Repsol");
//		certificadoConformidad.setCapacidadTotal(new Long(80));
//		certificadoConformidad.setNombreFirmante("José Rios Pedrería");
//		certificadoConformidad.setFechaEmision(formatoDeFecha.parse("28/04/2010"));
//		certificadoConformidad.setFechaVencimiento(formatoDeFecha.parse("15/12/2013"));
//		certificadoConformidad.setFechaCreacion(formatoDeFechaCreacion.parse("28/04/2010 10:14:22"));
//		certificadoConformidad.setUsuarioCreacion("EFRISANCHO");
//		certificadoConformidad.setNumTrazabilidad(0L);
//		listaCertificadoConformidadHistorico.add(certificadoConformidad);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaCertificadoConformidadHistorico;
//    }

//    private List<TrazabilidadDTO> getCertificadoConformidadTrazabilidad(Long idCertificadoConformidad) {
//	List<TrazabilidadDTO> listaCertificadoConformidadTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO certificadoConformidadTrazabilidad;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idCertificadoConformidad == 1) {
//		certificadoConformidadTrazabilidad = new TrazabilidadDTO();
//		certificadoConformidadTrazabilidad.setIndex(new Integer(1));
//		certificadoConformidadTrazabilidad.setTipoCambio("Cambio de Firmante");
//		certificadoConformidadTrazabilidad.setDatoAnterior("Juan Perez");
//		certificadoConformidadTrazabilidad.setDatoActual("Juan Perez Solís");
//		certificadoConformidadTrazabilidad.setFechaActualizacion(formatoDeFecha.parse("08/02/2014 00:04:21"));
//		certificadoConformidadTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//		listaCertificadoConformidadTrazabilidad.add(certificadoConformidadTrazabilidad);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaCertificadoConformidadTrazabilidad;
//    }

}
