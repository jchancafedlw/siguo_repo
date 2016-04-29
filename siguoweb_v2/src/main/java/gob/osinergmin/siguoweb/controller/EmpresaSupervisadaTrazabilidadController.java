/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.controller;

//import gob.osinergmin.siguocommon.domain.dto.EmpresaSupervisadaDTO;
//import gob.osinergmin.siguoweb.domain_old.dto.EmpresaSupervisadaDTOView;
import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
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
@RequestMapping("/empresaSupervisadaTrazabilidad")
public class EmpresaSupervisadaTrazabilidadController {
    private static final Logger log = LoggerFactory.getLogger(EmpresaSupervisadaTrazabilidadController.class);

//    List<EmpresaSupViewDTO> listaEmpresaSupervisadaHistorico = new ArrayList<EmpresaSupViewDTO>();
//    List<DireccionEmpSupViewDTO> listaDireccionEmpresaHistorico = new ArrayList<DireccionEmpSupViewDTO>();
//    List<EmpresaContactoViewDTO> listaRepresentanteLegalHistorico = new ArrayList<EmpresaContactoViewDTO>();
    
    @Inject
    private TrazabilidadService trazabilidadService;
    
    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada = (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if (idUnidadSupervisada == null) {
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }

    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	log.info("-- initCreacion --");
	
	List<EmpresaSupViewDTO> listaEmpresaSupervisadaHistorico = new ArrayList<EmpresaSupViewDTO>();
	List<DireccionEmpSupViewDTO> listaDireccionEmpresaHistorico = new ArrayList<DireccionEmpSupViewDTO>();
	List<EmpresaContactoViewDTO> listaRepresentanteLegalHistorico = new ArrayList<EmpresaContactoViewDTO>();
	
	
	
	Long idUnidadSupervisada = getIdUnidadSupervisada(session);
	Map<String, Object> datosEmpresa = trazabilidadService.obtenerEmpresaSupervisada(idUnidadSupervisada);
	EmpresaSupViewDTO empresaSupViewDTO = (EmpresaSupViewDTO)datosEmpresa.get("empresa");
	listaEmpresaSupervisadaHistorico.add(empresaSupViewDTO);
	listaDireccionEmpresaHistorico = (List<DireccionEmpSupViewDTO>)datosEmpresa.get("direcciones");
	listaRepresentanteLegalHistorico = (List<EmpresaContactoViewDTO>)datosEmpresa.get("representantes");

	session.setAttribute(Constantes.SESION_LISTA_EMPRESA_TRAZABILIDAD, listaEmpresaSupervisadaHistorico);
	session.setAttribute(Constantes.SESION_LISTA_EMPRESA_DIRECCION_TRAZABILIDAD, listaDireccionEmpresaHistorico);
	session.setAttribute(Constantes.SESION_LISTA_EMPRESA_CONTACTO_TRAZABILIDAD, listaRepresentanteLegalHistorico);
	
	return "unidadSupervisada/historico/modulos/modulo_datos_empresa_historico";
    }

    @RequestMapping(value = "/findEmpresas", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findEmpresas(int rows, int page, String sidx, String sord, boolean loadonce, HttpSession session) {
	log.info("-- findEmpresas --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findEmpresas");
		log.info("buscando empresas con filtros: " + "rows = " + rows + ", " + "page = " + page + ", " + "sidx = " + sidx
			+ ", " + "sord = " + sord);

		List<EmpresaSupViewDTO> listaEmpresaSupervisadaHistorico = (List<EmpresaSupViewDTO>)session.getAttribute(Constantes.SESION_LISTA_EMPRESA_TRAZABILIDAD);
		if(listaEmpresaSupervisadaHistorico == null){
		    listaEmpresaSupervisadaHistorico = new ArrayList<EmpresaSupViewDTO>();
		}
		Long contador = new Long(listaEmpresaSupervisadaHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<EmpresaSupViewDTO> listaEmpresaSupervisadaHistoricoPaginada = new ArrayList<EmpresaSupViewDTO>();
		if (loadonce) {
		    listaEmpresaSupervisadaHistoricoPaginada = listaEmpresaSupervisadaHistorico;
		} else {
		    listaEmpresaSupervisadaHistoricoPaginada = listaEmpresaSupervisadaHistorico
			    .subList(indiceInicial,
				    indiceFinal > listaEmpresaSupervisadaHistorico.size() ? listaEmpresaSupervisadaHistorico
					    .size() : indiceFinal);
		}
		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaEmpresaSupervisadaHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countDatosEmpresaTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countDatosEmpresaTrazabilidad(Long idEmpresa, HttpSession session) {
//	log.info("-- countDatosEmpresaTrazabilidad --");
//	log.info("-- idEmpresa = " + idEmpresa);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaDatosEmpresaTrazabilidad = getDatosEmpresaTrazabilidad(idEmpresa);
//	map.put("total", listaDatosEmpresaTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadDatosEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadDatosEmpresa(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idEmpresa, HttpSession session) {
	log.info("-- findTrazabilidadDatosEmpresa --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadDatosEmpresa");
		log.info("buscando datosTrazabilidadEmpresa con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ "idEmpresa = " + idEmpresa);

		List<AudTrazabilidadDTO> listaDatosEmpresaTrazabilidad = trazabilidadService.obtenerTrazabilidaEmpresaSupervisada(idEmpresa);
		Long contador = new Long(listaDatosEmpresaTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaDatosEmpresaTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaDatosEmpresaTrazabilidadPaginada = listaDatosEmpresaTrazabilidad;
		} else {
		    listaDatosEmpresaTrazabilidadPaginada = listaDatosEmpresaTrazabilidad.subList(indiceInicial,
			    indiceFinal > listaDatosEmpresaTrazabilidad.size() ? listaDatosEmpresaTrazabilidad.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaDatosEmpresaTrazabilidadPaginada);
		log.info("size = " + listaDatosEmpresaTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/findDireccionesEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findDireccionesEmpresa(int rows, int page, String sidx, String sord, boolean loadonce, HttpSession session) {
	log.info("-- findDireccionesEmpresa --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findDireccionesEmpresa");
		log.info("buscando empresas con filtros: " + "rows = " + rows + ", " + "page = " + page + ", " + "sidx = " + sidx
			+ ", " + "sord = " + sord);

		List<DireccionEmpSupViewDTO> listaDireccionEmpresaHistorico = (List<DireccionEmpSupViewDTO>)session.getAttribute(Constantes.SESION_LISTA_EMPRESA_DIRECCION_TRAZABILIDAD);
		if(listaDireccionEmpresaHistorico == null){
		    listaDireccionEmpresaHistorico = new ArrayList<DireccionEmpSupViewDTO>();
		}
		Long contador = new Long(listaDireccionEmpresaHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<DireccionEmpSupViewDTO> listaDireccionEmpresaHistoricoPaginada = new ArrayList<DireccionEmpSupViewDTO>();
		if (loadonce) {
		    listaDireccionEmpresaHistoricoPaginada = listaDireccionEmpresaHistorico;
		} else {
		    listaDireccionEmpresaHistoricoPaginada = listaDireccionEmpresaHistorico.subList(indiceInicial,
			    indiceFinal > listaDireccionEmpresaHistorico.size() ? listaDireccionEmpresaHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaDireccionEmpresaHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countDireccionesTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countDireccionesTrazabilidad(Long idDireccion, HttpSession session) {
//	log.info("-- countDireccionesTrazabilidad --");
//	log.info("-- idDireccion = " + idDireccion);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaDireccionesTrazabilidad = getDatosEmpresaDireccionesTrazabilidad(idDireccion);
//	map.put("total", listaDireccionesTrazabilidad.size());
//	return map;
//    }

    @RequestMapping(value = "/trazabilidadDatosEmpresaDirecciones", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadDatosEmpresaDireccion(int rows, int page, String sidx, String sord, boolean loadonce,
	    Long idDireccion, HttpSession session) {
	log.info("-- findTrazabilidadDatosEmpresaDirecciones --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadDatosEmpresaDirecciones");
		log.info("buscando trazabilidadDatosEmpresaDirecciones con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", " + "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ " idDireccion = " + idDireccion);

		List<AudTrazabilidadDTO> listaDireccionesTrazabilidad = trazabilidadService.obtenerTrazabilidaDireccionEmpresaSupervisada(idDireccion);
		Long contador = new Long(listaDireccionesTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaDireccionesTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaDireccionesTrazabilidadPaginada = listaDireccionesTrazabilidad;
		} else {
		    listaDireccionesTrazabilidadPaginada = listaDireccionesTrazabilidad
			    .subList(indiceInicial,
				    indiceFinal > listaDireccionesTrazabilidad.size() ? listaDireccionesTrazabilidad.size()
					    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaDireccionesTrazabilidadPaginada);
		log.info("size = " + listaDireccionesTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/findRepresentanteLegalEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findRepresentanteLegalEmpresa(int rows, int page, String sidx, String sord, boolean loadonce,
	    HttpSession session) {
	log.info("-- findRepresentanteLegalEmpresa --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /findRepresentanteLegalEmpresa");
		log.info("buscando representante legal con filtros: " + "rows = " + rows + ", " + "page = " + page + ", "
			+ "sidx = " + sidx + ", " + "sord = " + sord);

		List<EmpresaContactoViewDTO> listaRepresentanteLegalHistorico = (List<EmpresaContactoViewDTO>)session.getAttribute(Constantes.SESION_LISTA_EMPRESA_CONTACTO_TRAZABILIDAD);
		if(listaRepresentanteLegalHistorico == null){
		    listaRepresentanteLegalHistorico = new ArrayList<EmpresaContactoViewDTO>();
		}
		Long contador = new Long(listaRepresentanteLegalHistorico.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<EmpresaContactoViewDTO> listaRepresentanteLegalEmpresaHistoricoPaginada = new ArrayList<EmpresaContactoViewDTO>();
		if (loadonce) {
		    listaRepresentanteLegalEmpresaHistoricoPaginada = listaRepresentanteLegalHistorico;
		} else {
		    listaRepresentanteLegalEmpresaHistoricoPaginada = listaRepresentanteLegalHistorico.subList(indiceInicial,
			    indiceFinal > listaRepresentanteLegalHistorico.size() ? listaRepresentanteLegalHistorico.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas",
			listaRepresentanteLegalEmpresaHistoricoPaginada);

	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    @RequestMapping(value = "/trazabilidadDatosEmpresaRepresentanteLegal", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findTrazabilidadDatosEmpresaRepresentanteLegal(int rows, int page, String sidx, String sord,
	    boolean loadonce, Long idEmpresaContacto, HttpSession session) {
	log.info("-- findTrazabilidadDatosEmpresaRepresentanteLegal --");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg)
	 * session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("procesando GET para RequestMapping de /trazabilidadDatosEmpresaRepresentanteLegal");
		log.info("buscando trazabilidadDatosEmpresaRepresentanteLegal con filtros: "
			+ "rows = " + rows + ", " + "page = " + page + ", " + "sidx = " + sidx + ", " + "sord = " + sord + ", "
			+ " idEmpresaContacto = " + idEmpresaContacto);

		List<AudTrazabilidadDTO> listaRepresentanteLegalTrazabilidad = trazabilidadService.obtenerTrazabilidaEmpresaContacto(idEmpresaContacto);
		Long contador = new Long(listaRepresentanteLegalTrazabilidad.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<AudTrazabilidadDTO> listaRepresentanteLegalTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
		if (loadonce) {
		    listaRepresentanteLegalTrazabilidadPaginada = listaRepresentanteLegalTrazabilidad;
		} else {
		    listaRepresentanteLegalTrazabilidadPaginada = listaRepresentanteLegalTrazabilidad.subList(indiceInicial,
			    indiceFinal > listaRepresentanteLegalTrazabilidad.size() ? listaRepresentanteLegalTrazabilidad.size()
				    : indiceFinal);
		}

		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaRepresentanteLegalTrazabilidadPaginada);
		log.info("size = " + listaRepresentanteLegalTrazabilidadPaginada.size());
	    } catch (Exception e) {
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

//    @RequestMapping(value = "/countRepresentanteLegalTrazabilidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> countRepresentanteLegalTrazabilidad(Long idRepresentanteLegal, HttpSession session) {
//	log.info("-- countRepresentanteLegalTrazabilidad --");
//	log.info("-- idRepresentanteLegal = " + idRepresentanteLegal);
//	Map<String, Object> map = new HashMap<String, Object>();
//	List<TrazabilidadDTO> listaRepresentanteLegalTrazabilidad = getDatosEmpresaRepresentanteLegalTrazabilidad(idRepresentanteLegal);
//	map.put("total", listaRepresentanteLegalTrazabilidad.size());
//	return map;
//    }

//    private List<TrazabilidadDTO> getDatosEmpresaTrazabilidad(Long idEmpresa) {
//	List<TrazabilidadDTO> listaDatosEmpresaTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO datosEmpresaTrazabilida;// = new TrazabilidadDTO();
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat(
//		"dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idEmpresa == 1) {
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(1));
//		datosEmpresaTrazabilida.setTipoCambio("Cambio de Documento");
//		datosEmpresaTrazabilida.setDatoAnterior("RUC: 123456799");
//		datosEmpresaTrazabilida.setDatoActual("RUC: 123456791");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("18/12/2013 09:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("EFRISANCHO");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(2));
//		datosEmpresaTrazabilida.setTipoCambio("Cambio de Razon Social");
//		datosEmpresaTrazabilida.setDatoAnterior("ABC: ");
//		datosEmpresaTrazabilida.setDatoActual("ABC.");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("11/11/2013 12:04:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("JQUINCHO");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//	    } else if (idEmpresa == 2) {
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(3));
//		datosEmpresaTrazabilida.setTipoCambio("Cambio de Razon Social");
//		datosEmpresaTrazabilida.setDatoAnterior("XYZ - SA ");
//		datosEmpresaTrazabilida.setDatoActual("XYZ - S.A.C.");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("10/10/2013 08:50:10"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("JQUINCHO");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//	    } else if (idEmpresa == 100) {
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(4));
//		datosEmpresaTrazabilida.setTipoCambio("CAMBIO RAZON SOCIAL");
//		datosEmpresaTrazabilida.setDatoAnterior("ERNESTO SANTIVAÑEZ CHUITON");
//		datosEmpresaTrazabilida.setDatoActual("HUGO JESUS SANTIVAÑEZ CHUITON");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("02/05/2014 09:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("MZEÑA");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(5));
//		datosEmpresaTrazabilida.setTipoCambio("CAMBIO NRO DOCUMENTO");
//		datosEmpresaTrazabilida.setDatoAnterior("10074798018");
//		datosEmpresaTrazabilida.setDatoActual("10074985017");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("02/05/2014 09:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("MZEÑA");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//	    } else if (idEmpresa == 101) {
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(6));
//		datosEmpresaTrazabilida.setTipoCambio("CAMBIO RAZON SOCIAL");
//		datosEmpresaTrazabilida.setDatoAnterior("OSCAR PALOMINO ALCAZAR");
//		datosEmpresaTrazabilida.setDatoActual("ERNESTO SANTIVAÑEZ CHUITON");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("02/05/2014 09:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("MZEÑA");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(7));
//		datosEmpresaTrazabilida.setTipoCambio("CAMBIO NRO DOCUMENTO");
//		datosEmpresaTrazabilida.setDatoAnterior("10079856512");
//		datosEmpresaTrazabilida.setDatoActual("10074798018");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("02/05/2014 09:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("MZEÑA");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//	    } else if (idEmpresa == 102) {
//
//	    } else if (idEmpresa == 103) {
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(8));
//		datosEmpresaTrazabilida.setTipoCambio("CAMBIO RAZON SOCIAL");
//		datosEmpresaTrazabilida.setDatoAnterior("A & MS.R.L.");
//		datosEmpresaTrazabilida.setDatoActual("A & M TRANSPORTES S.R.L.");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("04/09/2013 09:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("MZEÑA");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDatosEmpresaTrazabilidad;
//    }

//    private List<TrazabilidadDTO> getDatosEmpresaDireccionesTrazabilidad(Long idDireccion) {
//	List<TrazabilidadDTO> listaDireccionesTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO direccionTrazabilida;// = new TrazabilidadDTO();
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat(
//		"dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idDireccion == 1) {
//		direccionTrazabilida = new TrazabilidadDTO();
//		direccionTrazabilida.setIndex(new Integer(1));
//		direccionTrazabilida.setTipoCambio("Cambio de distrito");
//		direccionTrazabilida.setDatoAnterior("Lince");
//		direccionTrazabilida.setDatoActual("La Molina");
//		direccionTrazabilida.setFechaActualizacion(formatoDeFecha.parse("18/12/2013 09:34:18"));
//		direccionTrazabilida.setUsuarioActualizacion("EFRISANCHO");
//		listaDireccionesTrazabilidad.add(direccionTrazabilida);
//	    } else if (idDireccion == 101) {
//		// direccionTrazabilida = new TrazabilidadDTO();
//		// direccionTrazabilida.setIndex(new Integer(1));
//		// direccionTrazabilida.setTipoCambio("Cambio de distrito");
//		// direccionTrazabilida.setDatoAnterior("Lince");
//		// direccionTrazabilida.setDatoActual("La Molina");
//		// direccionTrazabilida.setFechaActualizacion(formatoDeFecha.parse("18/12/2013 09:34:18"));
//		// direccionTrazabilida.setUsuarioActualizacion("EFRISANCHO");
//		// listaDireccionesTrazabilidad.add(direccionTrazabilida);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDireccionesTrazabilidad;
//    }

//    private List<TrazabilidadDTO> getDatosEmpresaRepresentanteLegalTrazabilidad(Long idRepresentanteLegal) {
//	List<TrazabilidadDTO> listaDatosEmpresaTrazabilidad = new ArrayList<TrazabilidadDTO>();
//	TrazabilidadDTO datosEmpresaTrazabilida;// = new TrazabilidadDTO();
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat(
//		"dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idRepresentanteLegal == 2) {
//		datosEmpresaTrazabilida = new TrazabilidadDTO();
//		datosEmpresaTrazabilida.setIndex(new Integer(1));
//		datosEmpresaTrazabilida.setTipoCambio("Cambio de nombre");
//		datosEmpresaTrazabilida.setDatoAnterior("Mariia Belaunde Sosa");
//		datosEmpresaTrazabilida.setDatoActual("María Belaunde Sosa");
//		datosEmpresaTrazabilida.setFechaActualizacion(formatoDeFecha.parse("20/12/2011 05:34:18"));
//		datosEmpresaTrazabilida.setUsuarioActualizacion("JQUINCHO");
//		listaDatosEmpresaTrazabilidad.add(datosEmpresaTrazabilida);
//	    }
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDatosEmpresaTrazabilidad;
//    }

//    private List<EmpresaSupervisadaDTOView> getEmpresasSupervisadas() {
//	List<EmpresaSupervisadaDTOView> listaEmpresaSupervisadaHistorico = new ArrayList<EmpresaSupervisadaDTOView>();
//
//	EmpresaSupervisadaDTOView empresaSupervisada = new EmpresaSupervisadaDTOView();
//	EmpresaSupervisadaDTO empresa = new EmpresaSupervisadaDTO();

	// for(int x = 0; x<=20;x++){
	// empresaSupervisada = new EmpresaSupervisadaDTOView();
	// empresa = new EmpresaSupervisadaDTO();
	// empresa.setRazonSocial("Empresa 0"+x);
	// empresa.setNumeroIdentificacion("104521250"+x);
	//
	// empresaSupervisada.setIndex(x);
	// empresaSupervisada.setCodigoTipoIdentificacion("0"+x);
	// empresaSupervisada.setDescripcionTipoEmpresa("Juridica");
	// empresaSupervisada.setEmpresa(empresa);
	// empresaSupervisada.setFechaRegistro(new Date());
	// listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
	// }
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat(
//		"dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    empresaSupervisada = new EmpresaSupervisadaDTOView();
//		    empresaSupervisada.setNumTrazabilidad(1L);
////		    empresa = new EmpresaSupervisadaDTO();
////		    empresa.setRazonSocial("HUGO JESUS SANTIVAÑEZ CHUITON");
////		    empresa.setNumeroIdentificacion("10074985017");
//		    empresaSupervisada.setIndex(100);
//		    empresaSupervisada.setCodigoTipoIdentificacion("RUC");
//		    empresaSupervisada.setDescripcionTipoEmpresa("PERSONA NATURAL");
////		    empresaSupervisada.setEmpresa(empresa);
//		    empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("02/05/2014 09:34:18"));
//		    empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//
//		    empresaSupervisada = new EmpresaSupervisadaDTOView();
//		    empresaSupervisada.setNumTrazabilidad(1L);
////		    empresa = new EmpresaSupervisadaDTO();
////		    empresa.setRazonSocial("ERNESTO SANTIVAÑEZ CHUITON");
////		    empresa.setNumeroIdentificacion("10074798018");
//		    empresaSupervisada.setIndex(101);
//		    empresaSupervisada.setCodigoTipoIdentificacion("RUC");
//		    empresaSupervisada.setDescripcionTipoEmpresa("PERSONA NATURAL");
////		    empresaSupervisada.setEmpresa(empresa);
//		    empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("30/04/2014 10:17:42"));
//		    empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//
//		    empresaSupervisada = new EmpresaSupervisadaDTOView();
//		    empresaSupervisada.setNumTrazabilidad(0L);
////		    empresa = new EmpresaSupervisadaDTO();
////		    empresa.setRazonSocial("OSCAR PALOMINO ALCAZAR");
////		    empresa.setNumeroIdentificacion("48456781");
//		    empresaSupervisada.setIndex(102);
//		    empresaSupervisada.setCodigoTipoIdentificacion("RUC");
//		    empresaSupervisada.setDescripcionTipoEmpresa("PERSONA NATURAL");
////		    empresaSupervisada.setEmpresa(empresa);
//		    empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("29/04/2014 09:15:42"));
//		    empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//		} else if (idUnidadSupervisada == 7L) {
//		    empresaSupervisada = new EmpresaSupervisadaDTOView();
//		    empresaSupervisada.setNumTrazabilidad(1L);
////		    empresa = new EmpresaSupervisadaDTO();
////		    empresa.setRazonSocial("A & M TRANSPORTES S.R.L.");
////		    empresa.setNumeroIdentificacion("20275751619");
//		    empresaSupervisada.setIndex(103);
//		    empresaSupervisada.setCodigoTipoIdentificacion("RUC");
//		    empresaSupervisada.setDescripcionTipoEmpresa("JURIDICA");
////		    empresaSupervisada.setEmpresa(empresa);
//		    empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("04/09/2013 11:14:08"));
//		    empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//
//		    empresaSupervisada = new EmpresaSupervisadaDTOView();
//		    empresaSupervisada.setNumTrazabilidad(0L);
////		    empresa = new EmpresaSupervisadaDTO();
////		    empresa.setRazonSocial("A & MS.R.L.");
////		    empresa.setNumeroIdentificacion("20275751619");
//		    empresaSupervisada.setIndex(104);
//		    empresaSupervisada.setCodigoTipoIdentificacion("RUC");
//		    empresaSupervisada.setDescripcionTipoEmpresa("JURIDICA");
////		    empresaSupervisada.setEmpresa(empresa);
//		    empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("04/09/2013 10:17:42"));
//		    empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//		}
//	    } else {
//		empresaSupervisada = new EmpresaSupervisadaDTOView();
//		empresaSupervisada.setNumTrazabilidad(1L);
////		empresa = new EmpresaSupervisadaDTO();
////		empresa.setRazonSocial("ABC");
////		empresa.setNumeroIdentificacion("1234567892");
//		empresaSupervisada.setIndex(1);
//		empresaSupervisada.setCodigoTipoIdentificacion("RUC");
//		empresaSupervisada.setDescripcionTipoEmpresa("Jurídica");
////		empresaSupervisada.setEmpresa(empresa);
//		empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("18/10/2013 09:34:18"));
//		empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//
//		empresaSupervisada = new EmpresaSupervisadaDTOView();
//		empresaSupervisada.setNumTrazabilidad(0L);
////		empresa = new EmpresaSupervisadaDTO();
////		empresa.setRazonSocial("XYZ");
////		empresa.setNumeroIdentificacion("40456781");
//		empresaSupervisada.setIndex(2);
//		empresaSupervisada.setCodigoTipoIdentificacion("DNI");
//		empresaSupervisada.setDescripcionTipoEmpresa("Natural");
////		empresaSupervisada.setEmpresa(empresa);
//		empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("25/09/2012 10:17:42"));
//		empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//
//		empresaSupervisada = new EmpresaSupervisadaDTOView();
//		empresaSupervisada.setNumTrazabilidad(0L);
////		empresa = new EmpresaSupervisadaDTO();
////		empresa.setRazonSocial("DEFG");
////		empresa.setNumeroIdentificacion("48456781");
//		empresaSupervisada.setIndex(3);
//		empresaSupervisada.setCodigoTipoIdentificacion("DNI");
//		empresaSupervisada.setDescripcionTipoEmpresa("Natural");
////		empresaSupervisada.setEmpresa(empresa);
//		empresaSupervisada.setFechaCreacion(formatoDeFecha.parse("20/06/2012 09:15:42"));
//		empresaSupervisada.setUsuarioCreacion("MZEÑA");
//		listaEmpresaSupervisadaHistorico.add(empresaSupervisada);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaEmpresaSupervisadaHistorico;
//    }

//    private List<DireccionViewDTO> getDireccionesEmpresaSupervisada() {
//	List<DireccionViewDTO> listaDireccionesEmpresaSupervisadaHistorico = new ArrayList<DireccionViewDTO>();
//
//	DireccionViewDTO direccionEmpresaSupervisada;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//		    direccionEmpresaSupervisada = new DireccionViewDTO();
//		    direccionEmpresaSupervisada.setIndex(101);
////		    direccionEmpresaSupervisada.setDireccion("CALLE 22 MZ. B2, LOTE 24 JR. LOS TOPACIOS COOP. SANTA AURELIA");
////		    direccionEmpresaSupervisada.setNombreDepartamento("LIMA");
////		    direccionEmpresaSupervisada.setNombreProvincia("LIMA");
////		    direccionEmpresaSupervisada.setNombreDistrito("SANTA ANITA");
////		    direccionEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("29/04/2014 09:34:18"));
////		    direccionEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
////		    direccionEmpresaSupervisada.setNumTrazabilidad(0L);
//		    listaDireccionesEmpresaSupervisadaHistorico.add(direccionEmpresaSupervisada);
//		} else if (idUnidadSupervisada == 7L) {
//		    direccionEmpresaSupervisada = new DireccionViewDTO();
//		    direccionEmpresaSupervisada.setIndex(102);
////		    direccionEmpresaSupervisada.setDireccion("CAL. LOS CEDROS MZA. A LOTE. 9-10 URB. HUERTOS DE VILLENA (2DA. CALLE PASANDO PUENTE LURIN)");
////		    direccionEmpresaSupervisada.setNombreDepartamento("LIMA");
////		    direccionEmpresaSupervisada.setNombreProvincia("LIMA");
////		    direccionEmpresaSupervisada.setNombreDistrito("LURIN");
////		    direccionEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("04/09/2013 09:34:18"));
////		    direccionEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
////		    direccionEmpresaSupervisada.setNumTrazabilidad(0L);
//		    listaDireccionesEmpresaSupervisadaHistorico.add(direccionEmpresaSupervisada);
//		}
//	    } else {
//		direccionEmpresaSupervisada = new DireccionViewDTO();
//		direccionEmpresaSupervisada.setIndex(1);
////		direccionEmpresaSupervisada.setDireccion("Av. La Molina 1657");
////		direccionEmpresaSupervisada.setNombreDepartamento("Lima");
////		direccionEmpresaSupervisada.setNombreProvincia("Lima");
////		direccionEmpresaSupervisada.setNombreDistrito("La Molina");
////		direccionEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("18/10/2013 09:34:18"));
////		direccionEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
////		direccionEmpresaSupervisada.setNumTrazabilidad(0L);
//		listaDireccionesEmpresaSupervisadaHistorico.add(direccionEmpresaSupervisada);
//
//		direccionEmpresaSupervisada = new DireccionViewDTO();
//		direccionEmpresaSupervisada.setIndex(2);
////		direccionEmpresaSupervisada.setDireccion("Av. La Marina 5677");
////		direccionEmpresaSupervisada.setNombreDepartamento("Lima");
////		direccionEmpresaSupervisada.setNombreProvincia("Lima");
////		direccionEmpresaSupervisada.setNombreDistrito("San Miguel");
////		direccionEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("10/06/2013 07:30:18"));
////		direccionEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
////		direccionEmpresaSupervisada.setNumTrazabilidad(0L);
//		listaDireccionesEmpresaSupervisadaHistorico.add(direccionEmpresaSupervisada);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaDireccionesEmpresaSupervisadaHistorico;
//    }

//    private List<RepresentanteLegalDTO> getRepresentanteLegalEmpresaSupervisada() {
//	List<RepresentanteLegalDTO> listaRepresentanteLegalHistorico = new ArrayList<RepresentanteLegalDTO>();
//
//	RepresentanteLegalDTO representanteLegalEmpresaSupervisada;
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	try {
//	    if (idUnidadSupervisada != null) {
//		if (idUnidadSupervisada == 6L) {
//
//		}
//		if (idUnidadSupervisada == 7L) {
//		    representanteLegalEmpresaSupervisada = new RepresentanteLegalDTO();
//		    representanteLegalEmpresaSupervisada.setIndex(102);
//		    representanteLegalEmpresaSupervisada.setNombre("CARLOS ALBERTO");
//		    representanteLegalEmpresaSupervisada.setApellidoPaterno("ANTICONA");
//		    representanteLegalEmpresaSupervisada.setApellidoMaterno("FLORES");
//		    representanteLegalEmpresaSupervisada.setCodigoTipoIdentificacion("DNI");
//		    representanteLegalEmpresaSupervisada.setNumeroIdentificacion("17815094");
//		    representanteLegalEmpresaSupervisada.setTelefono("987564654");
//		    representanteLegalEmpresaSupervisada.setCorreo("AFLORES@GMAIL.COM");
//		    representanteLegalEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("04/09/2013 09:34:18"));
//		    representanteLegalEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    representanteLegalEmpresaSupervisada.setNumTrazabilidad(0L);
//		    listaRepresentanteLegalHistorico.add(representanteLegalEmpresaSupervisada);
//
//		    representanteLegalEmpresaSupervisada = new RepresentanteLegalDTO();
//		    representanteLegalEmpresaSupervisada.setIndex(103);
//		    representanteLegalEmpresaSupervisada.setNombre("CARLOS ARTURO");
//		    representanteLegalEmpresaSupervisada.setApellidoPaterno("ANTICONA");
//		    representanteLegalEmpresaSupervisada.setApellidoMaterno("MORALES");
//		    representanteLegalEmpresaSupervisada.setCodigoTipoIdentificacion("DNI");
//		    representanteLegalEmpresaSupervisada.setNumeroIdentificacion("18010660");
//		    representanteLegalEmpresaSupervisada.setTelefono("998754645");
//		    representanteLegalEmpresaSupervisada.setCorreo("AMRTURO@GMAIL.COM");
//		    representanteLegalEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("04/09/2013 09:34:18"));
//		    representanteLegalEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
//		    representanteLegalEmpresaSupervisada.setNumTrazabilidad(0L);
//		    listaRepresentanteLegalHistorico.add(representanteLegalEmpresaSupervisada);
//		}
//	    } else {
//		representanteLegalEmpresaSupervisada = new RepresentanteLegalDTO();
//		representanteLegalEmpresaSupervisada.setIndex(1);
//		representanteLegalEmpresaSupervisada.setNombre("Luis");
//		representanteLegalEmpresaSupervisada.setApellidoPaterno("Balazar");
//		representanteLegalEmpresaSupervisada.setApellidoMaterno("García");
//		representanteLegalEmpresaSupervisada.setCodigoTipoIdentificacion("DNI");
//		representanteLegalEmpresaSupervisada.setNumeroIdentificacion("12345678");
//		representanteLegalEmpresaSupervisada.setTelefono("3456718");
//		representanteLegalEmpresaSupervisada.setCorreo("representante2@gmail.com");
//		representanteLegalEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("18/10/2013 09:34:18"));
//		representanteLegalEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
//		representanteLegalEmpresaSupervisada.setNumTrazabilidad(0L);
//		listaRepresentanteLegalHistorico.add(representanteLegalEmpresaSupervisada);
//
//		representanteLegalEmpresaSupervisada = new RepresentanteLegalDTO();
//		representanteLegalEmpresaSupervisada.setIndex(2);
//		representanteLegalEmpresaSupervisada.setNombre("María");
//		representanteLegalEmpresaSupervisada.setApellidoPaterno("Belaunde");
//		representanteLegalEmpresaSupervisada.setApellidoMaterno("Sosa");
//		representanteLegalEmpresaSupervisada.setCodigoTipoIdentificacion("DNI");
//		representanteLegalEmpresaSupervisada.setNumeroIdentificacion("23783526");
//		representanteLegalEmpresaSupervisada.setTelefono("967342516");
//		representanteLegalEmpresaSupervisada.setCorreo("representante1@gmail.com");
//		representanteLegalEmpresaSupervisada.setFechaCreacion(formatoDeFecha.parse("16/12/2011 16:34:24"));
//		representanteLegalEmpresaSupervisada.setUsuarioCreacion("MZEÑA");
//		representanteLegalEmpresaSupervisada.setNumTrazabilidad(0L);
//		listaRepresentanteLegalHistorico.add(representanteLegalEmpresaSupervisada);
//	    }
//
//	} catch (Exception e) {
//	    log.error(e.getMessage(), e);
//	}
//	return listaRepresentanteLegalHistorico;
//    }

}
