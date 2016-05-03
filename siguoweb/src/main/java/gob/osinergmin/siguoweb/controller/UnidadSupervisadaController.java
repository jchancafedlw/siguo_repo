package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.common.util.StringUtil;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
//import gob.osinergmin.siguoweb.domain_old.dto.InformeTecnicoDTOview;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.ModuloXActividadViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.ActividadService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
import gob.osinergmin.siguoweb.util_old.Constantes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.http.HttpRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
//@Scope("session")
@RequestMapping("/unidadSupervisada")
public class UnidadSupervisadaController {

	private static final Logger log = LoggerFactory.getLogger(UnidadSupervisadaController.class);

	@Inject
	private MaestroColumnaService maestroColumnaService;

	@Inject
	private ActividadService actividadService;

	@Inject
	private UnidadSupervisadaService unidadSupervisadaService;

	@Inject
	private UbigeoService ubigeoService;
		

	// Cambiar la funcionalidad para obtener los modulos por la actividad
	// seleccionada
//	@Autowired
//	private ActividadService actividadService_old;

	// ////////////////////////////////////////

	@RequestMapping(method = RequestMethod.GET)
	public String busqueda(Integer tipoBusqueda, Model model, HttpSession sesion) {
		try {

			List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService
					.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
			model.addAttribute("listaTiposIdentificacion",
					listaTiposIdentificacion);

			List<MaestroColumnaViewDTO> listaEstadoProcesoRH = maestroColumnaService
					.buscarTodos(Constantes.DOMINIO_ESTADO_RHO);
			model.addAttribute("listaEstadoProcesoRH", listaEstadoProcesoRH);

			List<DepartamentoViewDTO> listaDepartamento = ubigeoService
					.obtenerDepartamentos();
			model.addAttribute("listaDepartamentos", listaDepartamento);

		} catch (Exception ex) {
			log.error("", ex);
		}
		return "unidadSupervisada/mantenimiento/busqueda";
	}
	
    @RequestMapping(value = "/findUnidadSupervisada", method = {RequestMethod.GET,RequestMethod.POST})
    public @ResponseBody
    Map<String, Object> buscarUnidadSupervisada(FiltroUnidadSupervisada filtro, HttpSession session, Model model) {
	Map<String, Object> map = new HashMap<String, Object>();
	List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
	try {
	    log.info("procesando GET para RequestMapping UnidiadSupervisada/findUnidadSupervisada");

	    List<PlacaViewDTO> listaPlacaDTO = new ArrayList<PlacaViewDTO>();
	    List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisada = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
//	    List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTOPaginada = new ArrayList<BusquedaUnidadSupervisadaDTO>();
	    List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisada = new ArrayList<DocuUnidadSupervisadaViewDTO>();
	    List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
	    String cadIdUnidadSupervisada = "";

	    if (!StringUtil.isEmpty(filtro.getNroITF())) {
		log.info("Busqueda DetalleUnidadSupervisada");

		listaDetalleUnidadSupervisada = unidadSupervisadaService
			.buscarDetalleUnidadSupervisada(filtro);

		for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO : listaDetalleUnidadSupervisada) {

		    cadIdUnidadSupervisada += detalleUnidadSupervisadaDTO
			    .getIdUnidadSupervisada() + ",";
		}

		if (!cadIdUnidadSupervisada.isEmpty()) {

		    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
			    cadIdUnidadSupervisada.length() - 1);
		    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
		    listaUnidadSupervisada = unidadSupervisadaService
			    .buscarUnidadSupervisada(filtro);
		}

	    } else if (!StringUtil.isEmpty(filtro.getExpediente())) {

		log.info("Busqueda buscarDocxUnidadSupervisada");

		listaDocuUnidadSupervisada = unidadSupervisadaService
			.buscarDocxUnidadSupervisada(filtro);

		for (DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO : listaDocuUnidadSupervisada) {

		    cadIdUnidadSupervisada += docuUnidadSupervisadaDTO
			    .getIdUnidadSupervisada() + ",";
		}

		if (!cadIdUnidadSupervisada.isEmpty()) {

		    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
			    cadIdUnidadSupervisada.length() - 1);
		    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
		    listaUnidadSupervisada = unidadSupervisadaService
			    .buscarUnidadSupervisada(filtro);
		}
	    }

	    else if (!StringUtil.isEmpty(filtro.getNroPlaca())) {

		log.info("Busqueda buscarPlacaxUnidadSupervisada");

		listaPlacaDTO = unidadSupervisadaService
			.buscarPlacaxUnidadSupervisada(filtro);

		for (PlacaViewDTO placaDTO : listaPlacaDTO) {

		    cadIdUnidadSupervisada += placaDTO.getIdUnidadSupervisada()
			    + ",";

		}

		if (!cadIdUnidadSupervisada.isEmpty()) {

		    String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
			    cadIdUnidadSupervisada.length() - 1);
		    filtro.setCadIdUnidadSupervisada(cadenaIdUS);
		    listaUnidadSupervisada = unidadSupervisadaService
			    .buscarUnidadSupervisada(filtro);
		}

	    } else {
		log.info("Busqueda buscarUnidadSupervisada");

		listaUnidadSupervisada = unidadSupervisadaService
			.buscarUnidadSupervisada(filtro);

		for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaDTO : listaUnidadSupervisada) {
		    cadIdUnidadSupervisada += unidadSupervisadaDTO
			    .getIdUnidadSupervisada() + ",";
		}

		if (!cadIdUnidadSupervisada.isEmpty()) {
		    filtro.setCadIdUnidadSupervisada(cadIdUnidadSupervisada
			    .substring(0, cadIdUnidadSupervisada.length() - 1));
		    listaPlacaDTO = unidadSupervisadaService
			    .buscarPlacaxUnidadSupervisada(filtro);
		}

	    }

	    listaResultadoUnidadSupervisadaDTO = unidadSupervisadaService.obtenerDatosUnidadSupervisada(listaUnidadSupervisada, listaPlacaDTO);
	    setListUnidadSupervisadaViewDTO(session, listaResultadoUnidadSupervisadaDTO);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    e.printStackTrace();
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    @SuppressWarnings("unchecked")
    private List<BusquedaUnidadSupervisadaDTO> getListUnidadSupervisadaViewDTO(HttpSession sesion) {
	return (List<BusquedaUnidadSupervisadaDTO>) sesion.getAttribute(Constantes.SESION_LISTA_UNIDAD_SUPERVISADA);
    }
    
    private void setListUnidadSupervisadaViewDTO(HttpSession sesion, List<BusquedaUnidadSupervisadaDTO> listaUnidadSupervisada) {
	sesion.setAttribute(Constantes.SESION_LISTA_UNIDAD_SUPERVISADA, listaUnidadSupervisada);
    }

	@RequestMapping(value = "/find", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> list(int rows,
			int page,String sidx, String sord, HttpSession session, Model model) {
		Map<String, Object> listaResultado = new HashMap<String, Object>();

		try {

//			List<PlacaViewDTO> listaPlacaDTO = new ArrayList<PlacaViewDTO>();
//			List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisada = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
//			List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//			List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTOPaginada = new ArrayList<BusquedaUnidadSupervisadaDTO>();
//			List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisada = new ArrayList<DocuUnidadSupervisadaViewDTO>();
//			List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
//			String cadIdUnidadSupervisada = "";
//
//			log.info("procesando GET para RequestMapping UnidiadSupervisada2/find");
//
//			if (!StringUtil.isEmpty(filtro.getNroITF())) {
//				log.info("Busqueda DetalleUnidadSupervisada");
//
//				listaDetalleUnidadSupervisada = unidadSupervisadaService
//						.buscarDetalleUnidadSupervisada(filtro);
//
//				for (DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO : listaDetalleUnidadSupervisada) {
//
//					cadIdUnidadSupervisada += detalleUnidadSupervisadaDTO
//							.getIdUnidadSupervisada() + ",";
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//
//					String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//							cadIdUnidadSupervisada.length() - 1);
//					filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//					listaUnidadSupervisada = unidadSupervisadaService
//							.buscarUnidadSupervisada(filtro);
//				}
//
//			} else if (!StringUtil.isEmpty(filtro.getExpediente())) {
//
//				log.info("Busqueda buscarDocxUnidadSupervisada");
//
//				listaDocuUnidadSupervisada = unidadSupervisadaService
//						.buscarDocxUnidadSupervisada(filtro);
//
//				for (DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO : listaDocuUnidadSupervisada) {
//
//					cadIdUnidadSupervisada += docuUnidadSupervisadaDTO
//							.getIdUnidadSupervisada() + ",";
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//
//					String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//							cadIdUnidadSupervisada.length() - 1);
//					filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//					listaUnidadSupervisada = unidadSupervisadaService
//							.buscarUnidadSupervisada(filtro);
//				}
//			}
//
//			else if (!StringUtil.isEmpty(filtro.getNroPlaca())) {
//
//				log.info("Busqueda buscarPlacaxUnidadSupervisada");
//
//				listaPlacaDTO = unidadSupervisadaService
//						.buscarPlacaxUnidadSupervisada(filtro);
//
//				for (PlacaViewDTO placaDTO : listaPlacaDTO) {
//
//					cadIdUnidadSupervisada += placaDTO.getIdUnidadSupervisada()
//							+ ",";
//
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//
//					String cadenaIdUS = cadIdUnidadSupervisada.substring(0,
//							cadIdUnidadSupervisada.length() - 1);
//					filtro.setCadIdUnidadSupervisada(cadenaIdUS);
//					listaUnidadSupervisada = unidadSupervisadaService
//							.buscarUnidadSupervisada(filtro);
//				}
//
//			} else {
//				log.info("Busqueda buscarUnidadSupervisada");
//
//				listaUnidadSupervisada = unidadSupervisadaService
//						.buscarUnidadSupervisada(filtro);
//
//				for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaDTO : listaUnidadSupervisada) {
//					cadIdUnidadSupervisada += unidadSupervisadaDTO
//							.getIdUnidadSupervisada() + ",";
//				}
//
//				if (!cadIdUnidadSupervisada.isEmpty()) {
//					filtro.setCadIdUnidadSupervisada(cadIdUnidadSupervisada
//							.substring(0, cadIdUnidadSupervisada.length() - 1));
//					listaPlacaDTO = unidadSupervisadaService
//							.buscarPlacaxUnidadSupervisada(filtro);
//				}
//
//			}
			
		    List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTOPaginada = new ArrayList<BusquedaUnidadSupervisadaDTO>();
		    List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = getListUnidadSupervisadaViewDTO(session);
		    if(listaResultadoUnidadSupervisadaDTO == null){
			FiltroUnidadSupervisada filtro = new FiltroUnidadSupervisada();
			buscarUnidadSupervisada(filtro, session, model); 
			listaResultadoUnidadSupervisadaDTO = getListUnidadSupervisadaViewDTO(session);
		    }

//			listaResultadoUnidadSupervisadaDTO = unidadSupervisadaService
//					.obtenerDatosUnidadSupervisada(listaUnidadSupervisada,
//							listaPlacaDTO);
			
			log.info("buscando  unidad con filtros: " +
				"rows = " + rows + ", " +
				"page = " + page + ", " +
				"sidx = " + sidx + ", " +
				"sord = " + sord);
			
			Long contador = new Long(listaResultadoUnidadSupervisadaDTO.size());
			int indiceInicial = 0;
			int indiceFinal = 0;
			if(contador > rows){
			    indiceInicial = (page - 1) * rows;    
			}else{
			    indiceInicial = 0;
			}
			indiceFinal = indiceInicial + rows;

			listaResultadoUnidadSupervisadaDTOPaginada = listaResultadoUnidadSupervisadaDTO
					.subList(
							indiceInicial,
							indiceFinal > listaResultadoUnidadSupervisadaDTO
									.size() ? listaResultadoUnidadSupervisadaDTO
									.size() : indiceFinal);

			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
				numeroFilas = numeroFilas + 1L;
			}
			listaResultado.put("total", numeroFilas);
			listaResultado.put("pagina", page);
			listaResultado.put("registros", contador);
			listaResultado.put("filas",listaResultadoUnidadSupervisadaDTOPaginada);

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return listaResultado;
	}

	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
	public @ResponseBody
	List<ProvinciaViewDTO> obtenerListadoProvincias(String idDepartamento) {
		log.info("procesando GET para RequestMapping UnidiadSupervisada2/findProvincias");

		List<ProvinciaViewDTO> listaProvincias = ubigeoService
				.obtenerProvincias(idDepartamento);
		return listaProvincias;
	}

	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
	public @ResponseBody
	List<DistritoViewDTO> obtenerListadoDistritos(String idDepartamento,
			String idProvincia) {
		log.info("procesando GET para RequestMapping /findDistritos");

		List<DistritoViewDTO> listaDistrito = ubigeoService.obtenerDistritos(
				idDepartamento, idProvincia);
		return listaDistrito;
	}

	@RequestMapping(value = "/busquedaSeleccionActividad", method = RequestMethod.GET)
	public String dialogSeleccionarBusquedaActividad(HttpSession session,
			Model model) {

		List<ActividadViewDTO> listaActividadPadreDTO = new ArrayList<ActividadViewDTO>();
		List<ActividadViewDTO> listaActividadHijoDTO = new ArrayList<ActividadViewDTO>();

		listaActividadPadreDTO = actividadService.listarActividadPadre();
		listaActividadHijoDTO = actividadService.listarActividadHijo();

		log.info("procesando GET para RequestMapping UnidiadSupervisada2/busquedaSeleccionActividad");

		String arbolActividades = "<li id='0' class='folder'>ACTIVIDADES"
				+ "<ul>";

		for (ActividadViewDTO actividadPadre : listaActividadPadreDTO) {
			arbolActividades += "<li id='" + actividadPadre.getIdActividad()
					+ "' class='folder'>" + actividadPadre.getNombre() + "<ul>";
			for (ActividadViewDTO actividadHijo : listaActividadHijoDTO) {
				if (actividadPadre.getIdActividad() == actividadHijo
						.getIdActividadPadre()) {

					arbolActividades += "<li id='"
							+ actividadHijo.getIdActividad() + "'>"
							+ actividadHijo.getNombre() + "</li>";
				}
			}
			arbolActividades += "</ul>";
		}
		arbolActividades += "</li>";

		model.addAttribute("arbolActividades", arbolActividades);
		return "unidadSupervisada/mantenimiento/dialogBusquedaActividad";
	}

	@RequestMapping(value = "/nuevaUnidadSupervisada", method = RequestMethod.GET)
	public String dialogCreacionUnidadSupervisada(HttpSession session,
			Model model) {
		List<ActividadViewDTO> listaActividadPadreDTO = new ArrayList<ActividadViewDTO>();
		List<ActividadViewDTO> listaActividadHijoDTO = new ArrayList<ActividadViewDTO>();

		listaActividadPadreDTO = actividadService.listarActividadPadre();
		listaActividadHijoDTO = actividadService.listarActividadHijo();

		String arbolActividades = "<li id='0' class='folder'>ACTIVIDADES"
				+ "<ul>";

		for (ActividadViewDTO actividadPadre : listaActividadPadreDTO) {
			arbolActividades += "<li id='" + actividadPadre.getIdActividad()
					+ "' class='folder'>" + actividadPadre.getNombre() + "<ul>";
			for (ActividadViewDTO actividadHijo : listaActividadHijoDTO) {
				if (actividadPadre.getIdActividad() == actividadHijo
						.getIdActividadPadre()) {

					arbolActividades += "<li id='"
							+ actividadHijo.getIdActividad() + "'>"
							+ actividadHijo.getNombre() + "</li>";
				}
			}
			arbolActividades += "</ul>";
		}
		arbolActividades += "</li>";

		model.addAttribute("arbolActividades", arbolActividades);
		return "unidadSupervisada/mantenimiento/dialogCreacionUnidadSupervisada";
	}

	@RequestMapping(value = "/nuevo", method = RequestMethod.GET)
    public String unidadSupervisada(Long idActividad, Model model, HttpSession sesion) {
		log.info("ModuloActividadController - unidadSupervisada - nuevo");
		log.info("-- idActividad = " + idActividad);
		try {
		    initCreacionUnidadSup(sesion);
		    ActividadViewDTO actividadViewDTO = actividadService.getActividad(idActividad);
		    sesion.removeAttribute("unidadSupervisada");
		    /////////////////////////////////////////////////////////////////////
		    sesion.removeAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
		    sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, idActividad);
		    /////////////////////////////////////////////////////////////////////	    
		    ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(sesion, idActividad);		    
		    // //////////////////////////////////////////////////////////////////////////////////////
		    List<ModuloXActividadViewDTO> listaModulosPorActividad = actividadService.listarModulosActividad(idActividad, "C");// actividadService_old.listarModulosPorActividad(idActividad, "C");
		    log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
		    //////////////////////////////////////////////////////////////////////////
		    model.addAttribute("claseModulosUnidad", "moduloNuevo");
		    model.addAttribute("actividad", actividadViewDTO);
		    model.addAttribute("actividadConfiguracion", actividadConfiguracion);
		    model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
		    model.addAttribute("modo", "0");
		    // ////////////////////////////////////////////////////////////////////////////////////	
//		    Map<String, Object> parametros = new HashMap<String, Object>();
//		    parametros.put("idActividad", idActividad);
//		    parametros.put("tipoOperacion", "C");
		} catch (Exception ex) {
		    log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_NUEVO;
    }
	
	@RequestMapping(value = "/editar", method = RequestMethod.GET)
	public String editar(Long unidadSupervisada, Model model, HttpSession sesion) {
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, getUsuario());				
		log.info("procesando GET para RequestMapping /editar");
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidad = null;
		List<ProductoViewDTO> listaProductos = null;
		List<CertificadoConformidadViewDTO> listaCertificados = null;
		List<RegistroHidrocarburoViewDTO> listaRho = null;
		List<DocuUnidadSupervisadaViewDTO> listaDocumentos = null;
		List<PlacaViewDTO> listaPlacas = null;
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
		List<PolizaViewDTO> listaPoliza = null;
		EmpresaSupViewDTO empresa = null;
		UnidadSupervisadaViewDTO unidadSup=null;
		ActividadViewDTO actividad = null;					
		try {				
			Map<String, Object> datosUnidad = unidadSupervisadaService.getDatosUnidad(unidadSupervisada);
			unidadSup = (UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
			actividad = (ActividadViewDTO)datosUnidad.get("actividad");
			empresa = (EmpresaSupViewDTO)datosUnidad.get("empresaSupervisada");
			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>)datosUnidad.get("direccionesEmpresa");
			listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>)datosUnidad.get("representantes");
			listaDireccionesUnidad = (List<DireccionUnidadSupervisadaViewDTO>)datosUnidad.get("direccionesUnidad");
			listaRho = (List<RegistroHidrocarburoViewDTO>)datosUnidad.get("rhos");
			listaDocumentos = (List<DocuUnidadSupervisadaViewDTO>)datosUnidad.get("documentos");
			listaPlacas = (List<PlacaViewDTO>)datosUnidad.get("placas");
			listaAlmacenamiento = (List<AlmacenamientoViewDTO>)datosUnidad.get("almacenamientos");
			listaPoliza = (List<PolizaViewDTO>)datosUnidad.get("polizas");
			
			listaEmpresasSupervisadas = new ArrayList<EmpresaSupViewDTO>();			
			if(empresa!=null){
				listaEmpresasSupervisadas.add(empresa);
				empresa.setIndex(0);
			}			
			if(CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada)){
				listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpSupViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)){
				listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<EmpresaContactoViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaDireccionesUnidad)){
				listaDireccionesUnidad = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaRho)){
				listaRho = new ArrayList<RegistroHidrocarburoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaDocumentos)){
				listaDocumentos = new ArrayList<DocuUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPlacas)){
				listaPlacas = new ArrayList<PlacaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaAlmacenamiento)){
				listaAlmacenamiento = new ArrayList<AlmacenamientoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPoliza)){
				listaPoliza = new ArrayList<PolizaViewDTO>();
			}
			
			Long idActividad = actividad.getIdActividad();
			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(sesion, idActividad);
			
			//trayendo los modulos
			List<ModuloXActividadViewDTO> listaModulosPorActividad = actividadService.listarModulosActividad(actividad.getIdActividad(), "E");
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividadBuscarModulo,"E");
			//eog hasta aqui vale todo
						
//		    Long actividad = null;
//			String codigoActividad = "";
//			log.info("-- listadoUnidadSupervisada = "+listadoUnidadSupervisada.size());	
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.getIdUnidadSupervisada().equals(unidadSupervisada) ){
//					actividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//					codigoActividad = unidadSupervisadaDTO.getActividad().getCodigo();
//			    }			    
//			}
//			ActividadConfiguracionDTO actividadConfiguracion = new ActividadConfiguracionDTO();
//			log.info("-- codigoActividad = "+codigoActividad);
//			if(!listadoUnidadSupervisada.isEmpty()){
//			    actividadConfiguracion = obtenerActividadConfiguracion(codigoActividad);
////			    idActividad = new Long(actividadConfiguracion.getTipoActividad());    
//			}
//			log.info("idActividad" + idActividad);
//			
//			Long actividadBuscarModulo = idActividad;
//			if(idActividad.equals(3L)){
//				actividadBuscarModulo = 1L;
//			}
//			sesion.setAttribute("unidadSupervisada", unidadSupervisada);
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividadBuscarModulo,"E");
//										
//			//dummy for ITF
//			ConfiguracionDTO configuracion = new ConfiguracionDTO();
//			configuracion.setIdUnidadMedida(2L);
//			configuracion.setMaximaCapacidad(new BigDecimal("500"));
//			configuracion.setMinimaCapacidad(new BigDecimal("0"));
//			UnidadMedidaDTO unidadMedida = new UnidadMedidaDTO();
//			ActividadDTO actividadDto = new ActividadDTO();			
//			String codigoOsinergmin = null;
//			String nombreComercial = null;
//			String Observaciones = null;
//			if(actividad.equals(1L)){
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("GAL");			
//				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("640");
//				actividadDto.setNombre("TRANPORTES DE COMBUSTIBLES LIQUIDOS Y/U OTROS PRODUCTOS DERIVADOS DE LOS HIDROCARBUROS EN CILINDROS");
//				codigoOsinergmin="39856";
//				nombreComercial="NOMBRE COMERCIAL";
//			}else if(actividad.equals(3L)){
////				unidadMedida.setId(2L);
////				unidadMedida.setNombreCorto("GAL");			
////				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("060");
//				actividadDto.setNombre("CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLE LIQUIDOS Y OPDH");
//				codigoOsinergmin="18996";
//				nombreComercial="A & M TRANSPORTES S.R.L.";
//				Observaciones = "Con fecha 04/09/2013 se notificó al administrado la ficha de registro de hidrocarburos 18996-060-190813";
//			}else{
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("KG.");			
//				unidadMedida.setNombreLargo("KILOGRAMOS");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("074");
//				actividadDto.setNombre("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//				codigoOsinergmin="1002380";
//				nombreComercial="DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC";
//			}						
//			List<ProductoDTO> listaProductosxActividad = obtenerListaProductosxActividad();
//			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductosxActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
//			model.addAttribute("actividadDto", actividadDto);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
//			model.addAttribute("codigoOsinergmin",codigoOsinergmin);
//			model.addAttribute("nombreComercial",nombreComercial);
//			model.addAttribute("observaciones",Observaciones);
//			//chancando las listas
//			Map<String,Object> unidad = unidadSupervisadaService.getUnidadSupervisada(unidadSupervisada);
//			//TODO corregir
//			//listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) unidad.get("listaEmpresasSupervisadas");
//			//listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) unidad.get("listaDireccionesEmpresaSupervisada");
//			//listaRepresentantesLegalesEmpresaSupervisada =  (List<RepresentanteLegalDTOView>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//			listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
//			listaDireccionesEmpresaSupervisada  = (List<DireccionEmpSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
//			listaRepresentantesLegalesEmpresaSupervisada  = (List<EmpresaContactoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
//			
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) sesion.getAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS);
//			
//			
//			listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) unidad.get("listaEmpresasSupervisadas");
//			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) unidad.get("listaDireccionesEmpresaSupervisada");
//			listaRepresentantesLegalesEmpresaSupervisada =  (List<EmpresaContactoViewDTO>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//						
//			
//			listaDireccionesUnidadSupervisada = (List<DireccionUnidadSupDTOView>) unidad.get("listaDireccionesUnidadSupervisada");
//			for (DireccionUnidadSupDTOView direccionUnidadSupDTO : listaDireccionesUnidadSupervisada) {
//			    if(idActividad.equals(new Long(1))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("01");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("PECNOCTACION");
//			    }else if(idActividad.equals(new Long(2))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("02");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			    }
//			}
//			listaPolizas = (List<PolizaViewDTO>) unidad.get("listaPolizas");				
//			listaExpedientes = (List<ExpedienteDTO>) unidad.get("listaExpedientes");
//			listaCertificados = (List<CertificadoConformidadDTO>) unidad.get("listaCertificados");
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) unidad.get("listaInformesTecnicos");
//			//listaInformeTecnicoTransporte = listaInformesTecnicos; 
//			listaRegistrosHidrocarburos = (List<RegistroHidrocarburoDTO>) unidad.get("listaRho");//
//			listaPlacas= (List<PlacaDTO>) unidad.get("listaPlacas");
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
//			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
//			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, listaInformesTecnicos);
//			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRegistrosHidrocarburos);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPolizas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaExpedientes);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, ModuloDatosAlmacenamientoController.gerAlmacenamiento());
//			sesion.setAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO, ModuloDatosAlmacenamientoController.getCompartimiento());
//			
//			log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
//			log.info("unidadSupervisada" + unidadSupervisada);
//			
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.equals(unidadSupervisada)){
//			    	idActividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//			    }
//			}
//			log.info("idActividad" + idActividad);//	
			
			
			
			//eog desde aqui vale todo
			//seteamos las colecciones en sesion
			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDireccionesUnidad);
			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductos);
			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaDocumentos);
			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRho);
			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, listaAlmacenamiento);
			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPoliza);
			sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, unidadSupervisada);									
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
			sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
			model.addAttribute("actividad", actividad);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
			model.addAttribute("codigoOsinergmin",unidadSup.getCodigoOsinergmin());
			model.addAttribute("nombreComercial",unidadSup.getNombreUnidad());
			model.addAttribute("observaciones",""); //TODO corregir
			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
			model.addAttribute("claseModulosUnidad", "moduloEditar");
//            model.addAttribute("actividadConfiguracion", actividadConfiguracion);
			//model.addAttribute("idUnidadSupervisadaMant", unidadSupervisada);
			model.addAttribute("actividadConfiguracion", actividadConfiguracion);
			model.addAttribute("modo", "1");
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_EDITAR;
	}
	
	@RequestMapping(value = "/detalle", method = RequestMethod.GET)
	public String detalle(Long unidadSupervisada, Model model, HttpSession sesion) {
		log.info("procesando GET para RequestMapping /detalle");
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidad = null;
		List<ProductoViewDTO> listaProductos = null;
		List<CertificadoConformidadViewDTO> listaCertificados = null;
		List<RegistroHidrocarburoViewDTO> listaRho = null;
		List<DocuUnidadSupervisadaViewDTO> listaDocumentos = null;
		List<PlacaViewDTO> listaPlacas = null;
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
		List<PolizaViewDTO> listaPoliza = null;
		EmpresaSupViewDTO empresa = null;
		UnidadSupervisadaViewDTO unidadSup=null;
		ActividadViewDTO actividad = null;						
		try {				
			Map<String, Object> datosUnidad = unidadSupervisadaService.getDatosUnidad(unidadSupervisada);
			unidadSup = (UnidadSupervisadaViewDTO)datosUnidad.get("unidadSupervisada");
			actividad = (ActividadViewDTO)datosUnidad.get("actividad");
			empresa = (EmpresaSupViewDTO)datosUnidad.get("empresaSupervisada");
			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>)datosUnidad.get("direccionesEmpresa");
			listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>)datosUnidad.get("representantes");
			listaDireccionesUnidad = (List<DireccionUnidadSupervisadaViewDTO>)datosUnidad.get("direccionesUnidad");
			listaRho = (List<RegistroHidrocarburoViewDTO>)datosUnidad.get("rhos");
			listaDocumentos = (List<DocuUnidadSupervisadaViewDTO>)datosUnidad.get("documentos");
			listaPlacas = (List<PlacaViewDTO>)datosUnidad.get("placas");
			listaAlmacenamiento = (List<AlmacenamientoViewDTO>)datosUnidad.get("almacenamientos");
			listaPoliza = (List<PolizaViewDTO>)datosUnidad.get("polizas");
			
			listaEmpresasSupervisadas = new ArrayList<EmpresaSupViewDTO>();			
			if(empresa!=null){
				listaEmpresasSupervisadas.add(empresa);
				empresa.setIndex(0);
			}			
			if(CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada)){
				listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpSupViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)){
				listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<EmpresaContactoViewDTO>();				
			}
			if(CollectionUtils.isEmpty(listaDireccionesUnidad)){
				listaDireccionesUnidad = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaRho)){
				listaRho = new ArrayList<RegistroHidrocarburoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaDocumentos)){
				listaDocumentos = new ArrayList<DocuUnidadSupervisadaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPlacas)){
				listaPlacas = new ArrayList<PlacaViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaAlmacenamiento)){
				listaAlmacenamiento = new ArrayList<AlmacenamientoViewDTO>();
			}
			if(CollectionUtils.isEmpty(listaPoliza)){
				listaPoliza = new ArrayList<PolizaViewDTO>();
			}
			
			
			//trayendo los modulos
			List<ModuloXActividadViewDTO> listaModulosPorActividad = actividadService.listarModulosActividad(actividad.getIdActividad(), "E");
			
			//eog desde aqui vale todo
			//seteamos las colecciones en sesion
			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDireccionesUnidad);
			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductos);
			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaDocumentos);
			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRho);
			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, listaAlmacenamiento);
			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPoliza);
			sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, unidadSupervisada);
			sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
			
			Long idActividad = actividad.getIdActividad();
			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(sesion, idActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
			sesion.setAttribute(Constantes.SESION_ID_ACTIVIDAD, actividad.getIdActividad());
			model.addAttribute("actividad", actividad);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
			model.addAttribute("codigoOsinergmin",unidadSup.getCodigoOsinergmin());
			model.addAttribute("nombreComercial",unidadSup.getNombreUnidad());
			model.addAttribute("observaciones",""); //TODO corregir
			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
			model.addAttribute("claseModulosUnidad", "moduloDetalle");
            model.addAttribute("actividadConfiguracion", actividadConfiguracion);
            model.addAttribute("idUnidadSupervisadaMant", unidadSupervisada);
            model.addAttribute("modo", "2");
		} catch (Exception ex) {
			log.error("", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_EDITAR;
	}

	/**
	 * Devuelve el usuario de sesion
	 * @return
	 */
	private UsuarioViewDTO getUsuario(){
		UsuarioViewDTO usuarioView = new UsuarioViewDTO();
		usuarioView.setCodigo("USU01");
		usuarioView.setTerminal("terminal");
		return usuarioView;
	}
	
    /**
     * Iniciar las listas en sesion
     * @param sesion Session Http
     */
    private void initCreacionUnidadSup(HttpSession sesion) {    	
		log.info("inicio initCreacionUnidadSup");		
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, getUsuario());
		// modulo datos empresa
		sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, new ArrayList<EmpresaSupViewDTO>());
		sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, new ArrayList<DireccionEmpSupViewDTO>());
		sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, new ArrayList<EmpresaContactoViewDTO>());
		//modulo direcciones unidad supervisada	
				sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, new ArrayList<DireccionUnidadSupervisadaViewDTO>());
		// modulo datos tecnicos local de venta
		sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, new ArrayList<ProductoViewDTO>());
		sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, new ArrayList<CertificadoConformidadViewDTO>());
		// modulo datos tecnicos transporte
		//sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, new ArrayList<InformeTecnicoDTOview>());	
		//modulo datos documentos
		sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, new ArrayList<DocuUnidadSupervisadaViewDTO>());
		//modulo datos rho
		sesion.setAttribute(Constantes.SESION_LISTA_RHO, new ArrayList<RegistroHidrocarburoViewDTO>());
		//modulo datos placas
		sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, new ArrayList<PlacaViewDTO>());
		//modulo datos almacenamiento
		sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, new ArrayList<AlmacenamientoViewDTO>());	
		//modulo datos poliza
		sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, new ArrayList<PolizaViewDTO>());
		log.info("fin initCreacionUnidadSup");
    }

    private ActividadConfiguracionDTO obtenerActividadConfiguracion(HttpSession sesion, Long idActividad) {
	System.out.println("-- inicio - obtenerActividadConfiguracion --");
	System.out.println("-- idActividad = "+idActividad);	
	ActividadConfiguracionDTO actividadConfiguracion = null;
	try{
	    actividadConfiguracion = unidadSupervisadaService.obtenerActividadConfiguracion(idActividad);
	    if(actividadConfiguracion == null){
		actividadConfiguracion = new ActividadConfiguracionDTO();
		actividadConfiguracion.setGuardarDireccion(true);
		actividadConfiguracion.setIdActividad(idActividad);
		actividadConfiguracion.setNameTipoDireccion("Dirección");
		actividadConfiguracion.setTieneDireccion(true);
		actividadConfiguracion.setTipoActividad("LOCAL");
	    }
	    
	}catch(Exception ex){
	    ex.printStackTrace();
	}
	System.out.println("-- fin - obtenerActividadConfiguracion --");
//		if (idActividad.equals(1701L)) {
//		    actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
//		    actividadConfiguracion.setTieneDireccion(true);
//		    actividadConfiguracion.setIdActividad(idActividad);
//		    actividadConfiguracion.setGuardarDireccion(true);
//		    actividadConfiguracion.setTipoActividad("LOCAL");
//		} else if (idActividad.equals(1816L)) {
//			actividadConfiguracion.setNameTipoDireccion("");
//		    actividadConfiguracion.setTieneDireccion(false);
//		    actividadConfiguracion.setIdActividad(idActividad);
//		    actividadConfiguracion.setGuardarDireccion(false);
//		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
//		} 
		/*else if (idActividad.equals(XXXXL)) {
			// AQUI LA LOGICA PARA ACTIVIDADES CON DIRECCION DE PERNOCTACION			
			actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} */		
		/* LOGICA ANTIGUA
		if (idActividad.equals(2L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(true);
		    actividadConfiguracion.setTipoActividad("LOCAL");
		} else if (idActividad.equals(3L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(true);
		    actividadConfiguracion.setTipoActividad("LOCAL");
		} else if (idActividad.equals(7L)) {
		    actividadConfiguracion.setNameTipoDireccion("");
		    actividadConfiguracion.setTieneDireccion(false);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} else if (idActividad.equals(9L)) {
		    actividadConfiguracion.setNameTipoDireccion("");
		    actividadConfiguracion.setTieneDireccion(false);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} else if (idActividad.equals(5L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} else if (idActividad.equals(6L)) {
		    actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
		    actividadConfiguracion.setTieneDireccion(true);
		    actividadConfiguracion.setIdActividad(idActividad);
		    actividadConfiguracion.setGuardarDireccion(false);
		    actividadConfiguracion.setTipoActividad("TRANSPORTE");
		} */		
		sesion.setAttribute(Constantes.SESION_ACTIVIDAD_CONFIGURACION, actividadConfiguracion);
		return actividadConfiguracion;
    }
    
	/**
	 * verifica si la empresa es valida
	 * @param sesion
	 * @param model
	 * @param session
	 * @return
	 */
	@RequestMapping ( value = "/isEmpresaValida" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> isEmpresaValida(Model model, HttpSession session){
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) session.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>) session.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
		if(!CollectionUtils.isEmpty(listaEmpresasSupervisadas) && !CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada) && !CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)) {			
			map.put("resultado", 0);
		}else {
			map.put("resultado", 1);
		}				
		return map;
	}
	
//	/**
//	 * Retorna constantes javascript para la aplicacion
//	 * @param sesion
//	 * @param model
//	 * @param request
//	 * @param response
//	 */
//	@RequestMapping ( value = "/constantes.js" , method = RequestMethod.GET )//, produces=MediaType.TEXT_HTML_VALUE)
//	public void getConstantes(HttpSession sesion, Model model, HttpServletRequest request, HttpServletResponse response){
//		response.setContentType("html=text/html");
//	    response.setCharacterEncoding("UTF-8");
//	    
//	    String contenido = "var aplicationBase = '"+request.getContextPath()+"';";
//	    //response.
//	    //return 					
//	}
}
