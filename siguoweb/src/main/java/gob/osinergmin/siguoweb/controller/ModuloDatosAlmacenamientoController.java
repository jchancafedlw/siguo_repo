package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.ActividadService;
import gob.osinergmin.siguoweb.service.AlmacenamientoService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.util.UtilComunes;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.beans.PropertyEditorSupport;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.beans.factory.annotation.Value;

@Controller
@RequestMapping("/unidadSupervisada/moduloAlmacenamiento")
public class ModuloDatosAlmacenamientoController {

	private static final Logger log = LoggerFactory.getLogger(ModuloDatosAlmacenamientoController.class);
	
	@Value("${modulo.almacenamiento.tipo.almacenamiento.codigo}")
    private String codigoTipoAlmacenamiento;
	@Value("${modulo.almacenamiento.unidad.medida.abreviatura}")
	private String codigoUnidadMedidaAlmacenamiento;	
	@Inject
	private MaestroColumnaService maestroService;
	@Inject
	private UnidadMedidaService unidadMedidaService;
	@Inject
	private AlmacenamientoService almacenamientoService;
	@Inject
	private ActividadService actividadService;
	
//	private List<AlmacenamientoDTO> listaAlmacenamiento = gerAlmacenamiento();
//	private List<CompartimientoDTO> listaCompartimiento = getCompartimiento();

	/**
     * Develve el usuario en sesion
     * @param session Sesion Http
     * @return UsuarioViewDTO de sesion
     */
    private UsuarioViewDTO getUsuario(HttpSession session) {
    	return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
    }
	
	/**
	 * Devuelve la lista de almacenamiento de la empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de AlmacenamientoDTO en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<AlmacenamientoViewDTO> getListAlmacenamientoViewDTO(HttpSession sesion) {
		return (List<AlmacenamientoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO);
	}

	/**
	 * Setea la lista de almacenamiento en sesion
	 * @param sesion
	 * @param listaExpedientes
	 */
	private void setListAlmacenamientoDTO(HttpSession sesion, List<AlmacenamientoViewDTO> listaAlmacenamiento) {
		sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, listaAlmacenamiento);
	}
	
//	/**
//	 * Devuelve la lista de compartimientos de la empresa supervisada de sesion
//	 * @param sesion Sesion Http
//	 * @return Lista de CompartimientoDTO en sesion
//	 */
//	@SuppressWarnings("unchecked")
//	private List<CompartimientoViewDTO> getListCompartimientoDTO(HttpSession sesion) {
//		return (List<CompartimientoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO);
//	}

	/**
	 * Setea la lista de compartimientos en sesion
	 * @param sesion
	 * @param listaExpedientes
	 */
	private void setListCompartimientoDTO(HttpSession sesion, List<CompartimientoViewDTO> listaCompartimiento) {
		sesion.setAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO, listaCompartimiento);
	}
	
	private Long getIdUnidadSupervisada(HttpSession sesion) {
		Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//		if(idUnidadSupervisada == null){
//		    idUnidadSupervisada = 1L;
//		}
		return idUnidadSupervisada;
	    }

	@RequestMapping(value = "/findAlmacenamientos", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findAlmacenamientos(int rows, int page, String sidx,
			String sord, HttpSession session) {
		log.info("-- findAlmacenamientos --");
		Map<String, Object> map = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
		/*
		 * UsuarioOsinerg user = (UsuarioOsinerg)
		 * session.getAttribute("usuarioOsinerg");
		 */
		if (true) {// user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findAlmacenamiento");
				log.info("buscando polizas con filtros: " + "rows = " + rows
						+ ", " + "page = " + page + ", " + "sidx = " + sidx
						+ ", " + "sord = " + sord);
				listaAlmacenamiento = getListAlmacenamientoViewDTO(session);
				Long contador = new Long(listaAlmacenamiento.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal = indiceInicial + rows;
				List<AlmacenamientoViewDTO> listalistaAlmacenamientoPaginada = listaAlmacenamiento.subList(
								indiceInicial,
								indiceFinal > listaAlmacenamiento.size() ? listaAlmacenamiento.size() : indiceFinal);
				Long numeroFilas = (contador / rows);
				if ((contador % rows) > 0) {
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listalistaAlmacenamientoPaginada);

			} catch (Exception e) {
				log.error(e.getMessage(), e);
			}
		}
		return map;
	}
	
	@RequestMapping(value = "/findAlmacenamiento", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findAlmacenamiento(int index, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamientos = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			listaAlmacenamientos = getListAlmacenamientoViewDTO(session);
			AlmacenamientoViewDTO almacenamiento = listaAlmacenamientos.get(index);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
			map.put("almacenamiento", almacenamiento);			
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}

	@RequestMapping(value = "/countCompartimientos", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> countCompartimientos(Integer indexAlmacenamiento,
			HttpSession session) {
		log.info("-- countCompartimientos --");
		log.info("-- indexAlmacenamiento = " + indexAlmacenamiento);
		Map<String, Object> map = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamientos = getListAlmacenamientoViewDTO(session);		
		map.put("total", listaAlmacenamientos.get(indexAlmacenamiento.intValue()).getListaCompartimientos().size()); //listaCompartimiento.size());
		return map;
	}

	@RequestMapping(value = "/findCompartimientos", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findCompartimientos(int rows, int page, String sidx,
			String sord, boolean loadonce, Integer indexAlmacenamiento,
			HttpSession session) {
		log.info("-- findCompartimientos --");
		Map<String, Object> map = new HashMap<String, Object>();
		/*
		 * UsuarioOsinerg user = (UsuarioOsinerg)
		 * session.getAttribute("usuarioOsinerg");
		 */
		if (true) {// user != null) {
			try {
				log.info("procesando GET para RequestMapping de /trazabilidadProductosComercializacion");
				log.info("buscando trazabilidadProductosComercializacion con filtros: "
						+ "rows = "
						+ rows
						+ ", "
						+ "page = "
						+ page
						+ ", "
						+ "sidx = "
						+ sidx
						+ ", "
						+ "sord = "
						+ sord
						+ ", "
						+ "indexAlmacenamiento = " + indexAlmacenamiento);

				List<AlmacenamientoViewDTO> listaAlmacenamientos = getListAlmacenamientoViewDTO(session);
				List<CompartimientoViewDTO> listaCompartimiento = listaAlmacenamientos.get(indexAlmacenamiento).getListaCompartimientos();// getCompartimiento(idAlmacenamiento,session);
				Long contador = new Long(listaCompartimiento.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal = indiceInicial + rows;
				List<CompartimientoViewDTO> listaCompartimientoPaginada = new ArrayList<CompartimientoViewDTO>();
				if (loadonce) {
					listaCompartimientoPaginada = listaCompartimiento;
				} else {
					listaCompartimientoPaginada = listaCompartimiento.subList(
							indiceInicial, indiceFinal > listaCompartimiento
									.size() ? listaCompartimiento.size()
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

	@RequestMapping(value = "/addAlmacenamiento", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> addAlmacenamiento(AlmacenamientoViewDTO almacenamiento,
			HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("-- addAlmacenamiento --");
		Map<String, Object> salida = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;		
		try {
			listaAlmacenamiento = getListAlmacenamientoViewDTO(sesion);					
			almacenamiento.setEstado(Constantes.CONSTANTE_AFIRMACION);
			Long idUnidad = getIdUnidadSupervisada(sesion);
			if(idUnidad!=null){
				almacenamiento.setIdUnidadSupervisada(idUnidad);
				almacenamiento.setCapacidadTotal(new BigDecimal("0"));
				Long idAlmacenamiento = almacenamientoService.guardarAlmacenamiento(almacenamiento, getUsuario(sesion));
				if(idAlmacenamiento!=null){
					almacenamiento.setIdAlmacenamiento(idAlmacenamiento);
					listaAlmacenamiento.add(almacenamiento);
					int index = 0;
					for(AlmacenamientoViewDTO almView : listaAlmacenamiento){
						almView.setIndex(index);
						index++;
					}
					setListAlmacenamientoDTO(sesion, listaAlmacenamiento);
					salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);					
				}else{
					salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				}				
			}else{
				salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				salida.put("mensaje", "no se ha registrado unidad supervisada");
			}			
			salida.put("resultado", ConstantesWeb.VV_EXITO);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			salida.put("resultado", ConstantesWeb.VV_ERROR);
		}
		return salida;
	}

//	@RequestMapping(value = "/deleteAlmacenamiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> eliminarAlmacenamiento(
//			AlmacenamientoViewDTO almacenamiento, HttpServletRequest request,
//			HttpSession sesion, Model model) {
//		log.info("-- eliminarAlmacenamiento --");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
//		try {
//			AlmacenamientoViewDTO almTemp = null;
//			listaAlmacenamiento = getListAlmacenamientoViewDTO(sesion);
//			for (AlmacenamientoViewDTO alm : listaAlmacenamiento) {
//				if (alm.getIdAlmacenamiento().equals(
//						almacenamiento.getIdAlmacenamiento())) {
//					almTemp = alm;
//					break;
//				}
//			}
//			if (almTemp != null) {
//				listaAlmacenamiento.remove(almTemp);
//			}
//			setListAlmacenamientoDTO(sesion, listaAlmacenamiento);
//			salida.put("resultado", 0);
//			log.info("size:" + listaAlmacenamiento.size());
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}

	@RequestMapping(value = "/addCompartimiento", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> addCompartimiento(CompartimientoViewDTO compartimiento, String stringCapacidad,String prodIds, String prodLabels, Integer indexAlmacenamiento, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("-- addCompartimiento --");
		Map<String, Object> salida = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamientos = null;			
		try {			
			listaAlmacenamientos = getListAlmacenamientoViewDTO(sesion);
			AlmacenamientoViewDTO almView = listaAlmacenamientos.get(indexAlmacenamiento.intValue());
			
			compartimiento.setCapacidad(new BigDecimal(stringCapacidad));
			
			//preparamos el compartimiento
			compartimiento.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			compartimiento.setIdAlmacenamiento(almView.getIdAlmacenamiento());
			if(compartimiento.getExclusivo()==null){
				compartimiento.setExclusivo("0");				
			}else{
				compartimiento.setExclusivo("1");
			}
			if(compartimiento.getSrv()==null){
				compartimiento.setSrv("0");				
			}else{
				compartimiento.setSrv("1");
			}
			//preparamos la lista de productos
			List<ProductoCompartimientoViewDTO> listaProds = new ArrayList<ProductoCompartimientoViewDTO>();
			compartimiento.setListaProductos(new ArrayList<ProductoCompartimientoViewDTO>());
			ProductoCompartimientoViewDTO prodCompView = null;
			ProductoViewDTO prodViewDTO = null;
			String prodLabel = null;
			String[] listaProdIds = prodIds.split(",");
			String[] listaProdLabels = prodLabels.split(",");
			int i=0;
			for(String prodId : listaProdIds){
				prodLabel = listaProdLabels[i];
				prodCompView = new ProductoCompartimientoViewDTO();
				prodViewDTO = new ProductoViewDTO();
				prodViewDTO.setIdProducto(new Long(prodId));
				prodViewDTO.setNombreCorto(prodLabel);
				prodViewDTO.setEstado("1");
				prodCompView.setProducto(prodViewDTO);
				listaProds.add(prodCompView);
				//compartimiento.getListaProductos().add(prodCompView);
				i++;
			}	
			compartimiento.setListaProductos(listaProds);
			
			//call guardar compartimientos y productos
						
			compartimiento = almacenamientoService.guardarCompartimiento(compartimiento, getUsuario(sesion));
			
			compartimiento.setUnidadMedida(almView.getUnidadMedida());
			compartimiento.setListaProductos(listaProds);
			if(CollectionUtils.isEmpty(almView.getListaCompartimientos())){
				almView.setListaCompartimientos(new ArrayList<CompartimientoViewDTO>());
			}
			compartimiento.setIndex(almView.getListaCompartimientos().size());
			compartimiento.setIndexAlmacenamiento(almView.getIndex());
			almView.getListaCompartimientos().add(compartimiento);		
			recalcularCapacidadAlmacenamiento(almView);						
			log.info("size:" + almView.getListaCompartimientos().size());
			setListAlmacenamientoDTO(sesion, listaAlmacenamientos);
			salida.put("resultado", ConstantesWeb.VV_EXITO);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			salida.put("resultado", ConstantesWeb.VV_ERROR);
		}
		return salida;
	}
	
	@RequestMapping(value = "/editarCompartimiento", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> editarCompartimiento(CompartimientoViewDTO compartimiento, String stringCapacidad,String prodIds, String prodLabels, Integer indexAlmacenamiento, Integer indexCompartimiento, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("-- editarCompartimiento --");
		Map<String, Object> salida = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamientos = null;
		List<CompartimientoViewDTO> listaCompartimiento = null;		
		try {			
			listaAlmacenamientos = getListAlmacenamientoViewDTO(sesion);
			AlmacenamientoViewDTO almView = listaAlmacenamientos.get(indexAlmacenamiento.intValue());
			
			//preparamos el compartimiento
			compartimiento.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			compartimiento.setIdAlmacenamiento(almView.getIdAlmacenamiento());
			compartimiento.setCapacidad(new BigDecimal(stringCapacidad));
			if(compartimiento.getExclusivo()==null){
				compartimiento.setExclusivo("0");				
			}else{
				compartimiento.setExclusivo("1");
			}
			if(compartimiento.getSrv()==null){
				compartimiento.setSrv("0");				
			}else{
				compartimiento.setSrv("1");
			}
			//preparamos la lista de productos
			List<ProductoCompartimientoViewDTO> listaProds = new ArrayList<ProductoCompartimientoViewDTO>();
			compartimiento.setListaProductos(new ArrayList<ProductoCompartimientoViewDTO>());
			ProductoCompartimientoViewDTO prodCompView = null;
			ProductoViewDTO prodViewDTO = null;
			String prodLabel = null;
			String[] listaProdIds = prodIds.split(",");
			String[] listaProdLabels = prodLabels.split(",");
			int i=0;
			for(String prodId : listaProdIds){
				prodLabel = listaProdLabels[i];
				prodCompView = new ProductoCompartimientoViewDTO();
				prodViewDTO = new ProductoViewDTO();
				prodViewDTO.setIdProducto(new Long(prodId));
				prodViewDTO.setNombreCorto(prodLabel);
				prodViewDTO.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
				prodCompView.setProducto(prodViewDTO);
				listaProds.add(prodCompView);
				//compartimiento.getListaProductos().add(prodCompView);
				i++;
			}	
			compartimiento.setListaProductos(listaProds);
			compartimiento.setIdCompartimiento(almView.getListaCompartimientos().get(indexCompartimiento).getIdCompartimiento());			
			//call guardar compartimientos y productos
						
			compartimiento = almacenamientoService.editarCompartimiento(compartimiento, getUsuario(sesion));
			
			compartimiento.setUnidadMedida(almView.getUnidadMedida());
			compartimiento.setListaProductos(listaProds);
			if(CollectionUtils.isEmpty(almView.getListaCompartimientos())){
				almView.setListaCompartimientos(new ArrayList<CompartimientoViewDTO>());
			}
			compartimiento.setIndex(indexCompartimiento);
			compartimiento.setIndexAlmacenamiento(almView.getIndex());
			almView.getListaCompartimientos().set(indexCompartimiento, compartimiento);
			//almView.getListaCompartimientos().add(compartimiento);		
			recalcularCapacidadAlmacenamiento(almView);						
			log.info("size:" + almView.getListaCompartimientos().size());
			setListAlmacenamientoDTO(sesion, listaAlmacenamientos);
			salida.put("resultado", ConstantesWeb.VV_EXITO);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			salida.put("resultado", ConstantesWeb.VV_ERROR);
		}
		return salida;
	}

//	public static List<AlmacenamientoViewDTO> gerAlmacenamiento() {
//		List<AlmacenamientoViewDTO> listaAlmacenamiento = new ArrayList<AlmacenamientoViewDTO>();
//		AlmacenamientoViewDTO almacenamiento = new AlmacenamientoViewDTO();
//		almacenamiento.setIdAlmacenamiento(new Long(100));
//		almacenamiento.setIndice(1);
//		almacenamiento.setNumeroCompartimientos(3);
//		almacenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		almacenamiento.setCapacidadTotal(new Long(4000));
//		almacenamiento.setNombreUnidadMedidad("GALONES");
//		almacenamiento.setNumCompartimiento(1L);
//		listaAlmacenamiento.add(almacenamiento);
//		// ////////////////////////////////////////////////////////////
//
//		// almacenamiento = new AlmacenamientoDTO();
//		// almacenamiento.setIdAlmacenamiento(new Long(1));
//		// almacenamiento.setIndice(1);
//		// almacenamiento.setNumeroCompartimientos(1);
//		// almacenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		// almacenamiento.setCapacidadTotal(new Long(7985));
//		// almacenamiento.setNombreUnidadMedidad("GALONES");
//		// almacenamiento.setNumCompartimiento(0L);
//		// listaAlmacenamiento.add(almacenamiento);
//		//
//		// almacenamiento = new AlmacenamientoDTO();
//		// almacenamiento.setIdAlmacenamiento(new Long(2));
//		// almacenamiento.setIndice(2);
//		// almacenamiento.setNumeroCompartimientos(1);
//		// almacenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		// almacenamiento.setCapacidadTotal(new Long(7985));
//		// almacenamiento.setNombreUnidadMedidad("GALONES");
//		// almacenamiento.setNumCompartimiento(1L);
//		// listaAlmacenamiento.add(almacenamiento);
//		//
//		// almacenamiento = new AlmacenamientoDTO();
//		// almacenamiento.setIdAlmacenamiento(new Long(3));
//		// almacenamiento.setIndice(3);
//		// almacenamiento.setNumeroCompartimientos(1);
//		// almacenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		// almacenamiento.setCapacidadTotal(new Long(7985));
//		// almacenamiento.setNombreUnidadMedidad("GALONES");
//		// almacenamiento.setNumCompartimiento(0L);
//		// listaAlmacenamiento.add(almacenamiento);
//		//
//		// almacenamiento = new AlmacenamientoDTO();
//		// almacenamiento.setIdAlmacenamiento(new Long(4));
//		// almacenamiento.setIndice(4);
//		// almacenamiento.setNumeroCompartimientos(1);
//		// almacenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		// almacenamiento.setCapacidadTotal(new Long(7985));
//		// almacenamiento.setNombreUnidadMedidad("GALONES");
//		// almacenamiento.setNumCompartimiento(2L);
//		// listaAlmacenamiento.add(almacenamiento);
//		//
//		// almacenamiento = new AlmacenamientoDTO();
//		// almacenamiento.setIdAlmacenamiento(new Long(5));
//		// almacenamiento.setIndice(5);
//		// almacenamiento.setNumeroCompartimientos(1);
//		// almacenamiento.setNombreTipoAlmacenamiento("TANQUE");
//		// almacenamiento.setCapacidadTotal(new Long(7985));
//		// almacenamiento.setNombreUnidadMedidad("GALONES");
//		// almacenamiento.setNumCompartimiento(0L);
//		// listaAlmacenamiento.add(almacenamiento);
//
//		return listaAlmacenamiento;
//	}

//	private List<CompartimientoViewDTO> getCompartimiento(Long idAlmacenamiento,HttpSession sesion) {
//		List<CompartimientoViewDTO> listaCompartimiento = getListCompartimientoDTO(sesion);
//		List<CompartimientoViewDTO> listaCompartimientoResultado = new ArrayList<CompartimientoViewDTO>();			
//		for (CompartimientoViewDTO compartimiento : listaCompartimiento) {
//			if (compartimiento.getIdAlmacenamiento().equals(idAlmacenamiento)) {
//				listaCompartimientoResultado.add(compartimiento);
//			}
//
//		}
//		return listaCompartimientoResultado;
//	}

//	public static List<CompartimientoDTO> getCompartimiento() {
//		List<CompartimientoDTO> listaCompartimiento = new ArrayList<CompartimientoDTO>();
//
//		CompartimientoDTO compartimiento;
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(1L);
//		compartimiento.setIdAlmacenamiento(1L);
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("ASFALTO LIQUIDO");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(2L);
//		compartimiento.setIdAlmacenamiento(2L);
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("BREA");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(3L);
//		compartimiento.setIdAlmacenamiento(3L);
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("CEMENTO ASFALTICO");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(4L);
//		compartimiento.setIdAlmacenamiento(4L);
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("ASFALTO SOLIDO");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(5L);
//		compartimiento.setIdAlmacenamiento(5L);
//		compartimiento.setCapacidad(7985);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("PETROLEOS INDUSTRIALES");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		// /////////////////////////////////////////////
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(100L);
//		compartimiento.setIdAlmacenamiento(100L);
//		compartimiento.setIndice(1);
//		compartimiento.setCapacidad(1000);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("DIESEL B2, GASOHOL 98");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(101L);
//		compartimiento.setIdAlmacenamiento(100L);
//		compartimiento.setIndice(2);
//		compartimiento.setCapacidad(2000);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("GASOHOL 95");
//		compartimiento.setExclusivo("SI");
//		compartimiento.setSrv("SI");
//		listaCompartimiento.add(compartimiento);
//
//		compartimiento = new CompartimientoDTO();
//		compartimiento.setIdCompartimiento(102L);
//		compartimiento.setIdAlmacenamiento(100L);
//		compartimiento.setIndice(3);
//		compartimiento.setCapacidad(1000);
//		compartimiento.setNombreUnidadMedidad("GALONES");
//		compartimiento.setProductos("ASFALTO");
//		compartimiento.setExclusivo("NO");
//		compartimiento.setSrv("NO");
//		listaCompartimiento.add(compartimiento);
//
//		return listaCompartimiento;
//	}

//	private void recalcularCapacidadAlmacenamiento(HttpSession sesion) {
//		List<AlmacenamientoViewDTO> listaAlmacenamiento = getListAlmacenamientoViewDTO(sesion);
//		List<CompartimientoViewDTO> listaCompartimiento = getListCompartimientoDTO(sesion);
//		for (AlmacenamientoViewDTO almacenamiento : listaAlmacenamiento) {
//			int capacidadTotal = 0;
//			for (CompartimientoViewDTO compartimiento : listaCompartimiento) {
//				if (almacenamiento.getIdAlmacenamiento().equals(
//						compartimiento.getIdAlmacenamiento())) {
//					capacidadTotal += compartimiento.getCapacidad().intValue();
//				}
//			}
//			if (capacidadTotal != 0) {
//				//almacenamiento.setCapacidadTotal(new Long(capacidadTotal));
//			}
//		}
//	}
	
	/**
	 * Recalcula la capacidad de almacenamiento segun los compartimientos añadidos
	 * @param almView
	 */
	private void recalcularCapacidadAlmacenamiento(AlmacenamientoViewDTO almView) {		
		BigDecimal capacidadTotal = new BigDecimal("0");
		if(!CollectionUtils.isEmpty(almView.getListaCompartimientos())){
			for(CompartimientoViewDTO compView : almView.getListaCompartimientos()){
				capacidadTotal = capacidadTotal.add(compView.getCapacidad()); // += compView.getCapacidad().intValue();
			}
			almView.setCapacidadTotal(capacidadTotal);
		}else{
			almView.setCapacidadTotal(new BigDecimal(0));
		}	
	}
	
	
	@RequestMapping(value = "/cargaDatosGenerales", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> cargaDatosGenerales() {
		Map<String, Object> result = new HashMap<String, Object>();
		try{
			MaestroColumnaViewDTO tipoAlmacenamiento = maestroService.buscarCodigo(Constantes.DOMINIO_TIPO_ALMACENAMIENTO, codigoTipoAlmacenamiento);
			UnidadMedidaViewDTO unidad = unidadMedidaService.buscarUnidadMedidaPorAbbr(codigoUnidadMedidaAlmacenamiento);
			result.put("tipo", tipoAlmacenamiento);
			result.put("um", unidad);
			result.put("resultado", "0");
		}catch(Exception ex){
			log.error("error cargaDatosGenerales", ex);
			result.put("resultado", "1");
		}
		return result;
	}
	
	@RequestMapping(value = "/cargarDatosCompartimiento", method = RequestMethod.POST)
	public @ResponseBody
	Map<String, Object> cargarDatosCompartimiento(HttpSession sesion) {
		Map<String, Object> result = new HashMap<String, Object>();
		try{			
			UnidadMedidaViewDTO unidad = unidadMedidaService.buscarUnidadMedidaPorAbbr(codigoUnidadMedidaAlmacenamiento);
			Long idActividad = (Long)sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD);
			List<ProductoViewDTO> lp = actividadService.buscarProductosCompartimiento(idActividad, "0");
			if(CollectionUtils.isEmpty(lp))
				lp = new ArrayList<ProductoViewDTO>();
			result.put("lp", lp);
			result.put("um", unidad);
			result.put("resultado", "0");
		}catch(Exception ex){
			log.error("error cargaDatosGenerales", ex);
			result.put("resultado", "1");
		}
		return result;
	}

	@RequestMapping ( value = "/eliminarAlmacenamiento" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarAlmacenamiento(Integer indice,HttpSession sesion, Model model, HttpSession session) {
		log.info("inicio eliminarAlmacenamiento");
		Map<String, Object> map = new HashMap<String, Object>();
		try{
			List<AlmacenamientoViewDTO> listaAlmacenamientos = getListAlmacenamientoViewDTO(sesion);
			AlmacenamientoViewDTO almacenamientoView = listaAlmacenamientos.get(indice.intValue());			
			Long idAlmacenamiento = almacenamientoService.eliminarAlmacenamiento(almacenamientoView.getIdAlmacenamiento(), getUsuario(sesion));  //.eliminarPlaca(almacenamientoView.getIdPlaca(), getUsuario(sesion));			
			if(idAlmacenamiento!=null){
				listaAlmacenamientos.remove(indice.intValue());
				//recalcular indices
				int index = 0;				
				for(AlmacenamientoViewDTO AlmaVw : listaAlmacenamientos){
					AlmaVw.setIndex(index);					
					for(CompartimientoViewDTO compVIew : AlmaVw.getListaCompartimientos()){
						compVIew.setIndexAlmacenamiento(index);
					}			
					index++;
				}		
				setListAlmacenamientoDTO(sesion, listaAlmacenamientos);
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar almacenamiento idAlmacenamiento="+idAlmacenamiento);
			}	
			log.info("fin eliminarAlmacenamiento");
		}catch(Exception ex){
			log.error("error eliminarAlmacenamiento", ex);
			map.put("resultado", 1);		
		}		
        return map; 
	}
	
	@RequestMapping(value = "/editarAlmacenamiento", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarAlmacenamiento");
		Map<String, Object> map = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamiento = null;
		try {
			listaAlmacenamiento = getListAlmacenamientoViewDTO(sesion);
			almacenamiento.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			Long idUnidad = getIdUnidadSupervisada(sesion);
			if(idUnidad!=null){
				almacenamiento.setIdUnidadSupervisada(idUnidad);
				Long idAlmacenamiento = almacenamientoService.editarAlmacenamiento(almacenamiento, getUsuario(sesion)); //placaService.editarPlaca(placa, getUsuario(sesion));
				if(idAlmacenamiento!=null){
					AlmacenamientoViewDTO almStored = listaAlmacenamiento.get(almacenamiento.getIndex().intValue());
					almStored.setTipo(almacenamiento.getTipo());
					almStored.setUnidadMedida(almacenamiento.getUnidadMedida());
					almStored.setAnioFabricacion(almacenamiento.getAnioFabricacion());
					almStored.setNumeroSerie(almacenamiento.getNumeroSerie());
					almStored.setObservacion(almacenamiento.getObservacion());
					listaAlmacenamiento.set(almacenamiento.getIndex().intValue(), almStored);								
					setListAlmacenamientoDTO(sesion, listaAlmacenamiento);
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
				}else{
					map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				}
			}else{
				map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_ERROR);
				map.put("mensaje", "no se ha registrado unidad supervisada");
			}					
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping ( value = "/eliminarCompartimiento" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarCompartimiento(Integer indiceAlm, Integer indiceCom,HttpSession sesion, Model model, HttpSession session) {
		log.info("inicio eliminarCompartimiento");
		Map<String, Object> map = new HashMap<String, Object>();
		try{
			List<AlmacenamientoViewDTO> listaAlmacenamientos = getListAlmacenamientoViewDTO(sesion);
			AlmacenamientoViewDTO almacenamientoView = listaAlmacenamientos.get(indiceAlm.intValue());	
			
			CompartimientoViewDTO compEliminar = almacenamientoView.getListaCompartimientos().get(indiceCom.intValue());
			
			Long idCompartimiento = almacenamientoService.eliminarCompartimiento(compEliminar.getIdCompartimiento(), getUsuario(session));			
			if(idCompartimiento!=null){
				almacenamientoView.getListaCompartimientos().remove(indiceCom.intValue());
				recalcularCapacidadAlmacenamiento(almacenamientoView);
				//recalcular indices
				int index = 0;
				for(CompartimientoViewDTO compView : almacenamientoView.getListaCompartimientos()){
					compView.setIndex(index);
					index++;
				}
				setListAlmacenamientoDTO(sesion, listaAlmacenamientos);
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar almacenamiento idCompartimiento="+idCompartimiento);
			}	
			log.info("fin eliminarAlmacenamiento");
		}catch(Exception ex){
			log.error("error eliminarAlmacenamiento", ex);
			map.put("resultado", 1);		
		}		
        return map; 
	}
	
	@RequestMapping(value = "/findCompartimiento", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findCompartimiento(int indexAlmacenamiento,int indexCompartimiento, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<AlmacenamientoViewDTO> listaAlmacenamientos = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {
			
			listaAlmacenamientos = getListAlmacenamientoViewDTO(session);
			AlmacenamientoViewDTO almView = listaAlmacenamientos.get(indexAlmacenamiento);
			CompartimientoViewDTO compView = almView.getListaCompartimientos().get(indexCompartimiento);
			
			UnidadMedidaViewDTO unidad = unidadMedidaService.buscarUnidadMedidaPorAbbr(codigoUnidadMedidaAlmacenamiento);
			Long idActividad = (Long)session.getAttribute(Constantes.SESION_ID_ACTIVIDAD);
			//buscar productos psibles a signar dentro de comaprtimiento
			List<ProductoViewDTO> lp = actividadService.buscarProductosCompartimiento(idActividad, "0");
			if(CollectionUtils.isEmpty(lp))
				lp = new ArrayList<ProductoViewDTO>();						
			List<ProductoViewDTO> listaProductosIzquierda = new ArrayList<ProductoViewDTO>();
			List<ProductoViewDTO> listaProductosDerecha = new ArrayList<ProductoViewDTO>();
			Map<Long, ProductoViewDTO> mapaProductos = UtilComunes.getAsMapProd(lp);
			if(!CollectionUtils.isEmpty(mapaProductos)){
				//productos de izquierda
				for(ProductoCompartimientoViewDTO pcv : compView.getListaProductos()){
					//si se encuentra el producto en la lista de productos traidos, lo quitamos
					if(mapaProductos.containsKey(pcv.getProducto().getIdProducto())){
					    ProductoViewDTO productoView = mapaProductos.get(pcv.getProducto().getIdProducto());
					    listaProductosDerecha.add(productoView);
					    mapaProductos.remove(pcv.getProducto().getIdProducto());
					}
				}				
				listaProductosIzquierda = new ArrayList<ProductoViewDTO>(mapaProductos.values());				
			}
//			for(ProductoCompartimientoViewDTO pcv : compView.getListaProductos()){
//				listaProductosDerecha.add(pcv.getProducto());
//			}					
			if(CollectionUtils.isEmpty(listaProductosDerecha))
				listaProductosDerecha = new ArrayList<ProductoViewDTO>();
						
			map.put("um", unidad);
			map.put("lpi", listaProductosIzquierda);
			map.put("lpd", listaProductosDerecha);
			map.put("compartimiento", compView);	
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);				
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put("mensaje", "error al traer datos");
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
}
