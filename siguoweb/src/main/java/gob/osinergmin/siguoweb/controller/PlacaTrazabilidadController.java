package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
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
@RequestMapping("/placaTrazabilidad")
public class PlacaTrazabilidadController {

	private static final Logger log = LoggerFactory.getLogger(PlacaTrazabilidadController.class);

	List<PlacaViewDTO> listaPlacaHistorico = new ArrayList<PlacaViewDTO>();

	@Inject
	private TrazabilidadService trazabilidadService;
	
	private Long getIdUnidadSupervisada(HttpSession sesion) {
	    Long idUnidadSupervisada = (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	    if(idUnidadSupervisada == null){
//	     idUnidadSupervisada = 406L;
//	    }
	    return idUnidadSupervisada;
	}

	@RequestMapping(value = "/initFieldSet", method = RequestMethod.GET)
	public String initCreacion(Model model, HttpServletRequest request,
			HttpSession session) {
		log.info("-- initCreacion --");
		Long idUnidadSupervisada = getIdUnidadSupervisada(session);
		log.info("-- idUnidadSupervisada = " + idUnidadSupervisada);
		listaPlacaHistorico = trazabilidadService.obtenerPlaca(idUnidadSupervisada);
		return "unidadSupervisada/historico/modulos/modulo_placa_historico";
	}

	@RequestMapping(value = "/findPlaca", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findPlaca(int rows, int page, String sidx, String sord,
			boolean loadonce, HttpSession session) {
		log.info("-- findPlaca --");
		Map<String, Object> map = new HashMap<String, Object>();
		/*
		 * UsuarioOsinerg user = (UsuarioOsinerg)
		 * session.getAttribute("usuarioOsinerg");
		 */
		if (true) {// user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findPlacaAlmacenamiento");
				log.info("buscando datosTrazabilidadPlaca con filtros: "
						+ "rows = " + rows + ", " + "page = " + page + ", "
						+ "sidx = " + sidx + ", " + "sord = " + sord);

				Long contador = new Long(listaPlacaHistorico.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal = indiceInicial + rows;
				List<PlacaViewDTO> listaPlacaHistoricoPaginada = new ArrayList<PlacaViewDTO>();
				if (loadonce) {
					listaPlacaHistoricoPaginada = listaPlacaHistorico;
				} else {
					listaPlacaHistoricoPaginada = listaPlacaHistorico.subList(
							indiceInicial, indiceFinal > listaPlacaHistorico
									.size() ? listaPlacaHistorico.size()
									: indiceFinal);
				}

				Long numeroFilas = (contador / rows);
				if ((contador % rows) > 0) {
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaPlacaHistoricoPaginada);
				log.info("size = " + listaPlacaHistoricoPaginada.size());
			} catch (Exception e) {
				log.error(e.getMessage(), e);
			}
		}
		return map;
	}

//	@RequestMapping(value = "/countPlacaTrazabilidad", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> countPlacaTrazabilidad(Long idPlaca, HttpSession session) {
//		log.info("-- countPlacaTrazabilidad --");
//		log.info("-- idPlaca = " + idPlaca);
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<TrazabilidadDTO> listaPlacaTrazabilidad = getPlacaTrazabilidad(idPlaca);
//		map.put("total", listaPlacaTrazabilidad.size());
//		return map;
//	}

	@RequestMapping(value = "/trazabilidadPlaca", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findTrazabilidadPlaca(int rows, int page, String sidx,
			String sord, boolean loadonce, Long idPlaca, HttpSession session) {
		log.info("-- findTrazabilidadPlaca --");
		Map<String, Object> map = new HashMap<String, Object>();
		/*
		 * UsuarioOsinerg user = (UsuarioOsinerg)
		 * session.getAttribute("usuarioOsinerg");
		 */
		if (true) {// user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findTrazabilidadPlaca");
				log.info("buscando datosTrazabilidadPlaca con filtros: "
						+ "rows = " + rows + ", " + "page = " + page + ", "
						+ "sidx = " + sidx + ", " + "sord = " + sord + ", "
						+ "idPlaca = " + idPlaca);

				List<AudTrazabilidadDTO> listaPlacaTrazabilidad = trazabilidadService.obtenerTrazabilidaPlaca(idPlaca);
				Long contador = new Long(listaPlacaTrazabilidad.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal = indiceInicial + rows;
				List<AudTrazabilidadDTO> listaPlacaTrazabilidadPaginada = new ArrayList<AudTrazabilidadDTO>();
				if (loadonce) {
					listaPlacaTrazabilidadPaginada = listaPlacaTrazabilidad;
				} else {
					listaPlacaTrazabilidadPaginada = listaPlacaTrazabilidad
							.subList(
									indiceInicial,
									indiceFinal > listaPlacaTrazabilidad.size() ? listaPlacaTrazabilidad
											.size() : indiceFinal);
				}

				Long numeroFilas = (contador / rows);
				if ((contador % rows) > 0) {
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaPlacaTrazabilidadPaginada);
				log.info("size = " + listaPlacaTrazabilidadPaginada.size());
			} catch (Exception e) {
				log.error(e.getMessage(), e);
			}
		}
		return map;
	}

//	private List<PlacaDTO> getPlacas() {
//		SimpleDateFormat formatoDeFecha = new SimpleDateFormat(
//				"dd/MM/yyyy HH:mm:ss");
//		List<PlacaDTO> listaPlaca = new ArrayList<PlacaDTO>();
//		PlacaDTO placa;
//		try {
//			if (idUnidadSupervisada != null) {
//				if (idUnidadSupervisada == 7L) {
//					placa = new PlacaDTO();
//					placa.setIdPlaca(new Long(100));
//					placa.setNombreTipoPlaca("PLACA CAMIÓN TANQUE");
//					placa.setNumeroPlaca("T8I-980");
//					placa.setFechaCreacion(formatoDeFecha
//							.parse("19/08/2013 16:34:24"));
//					placa.setUsuarioCreacion("EFRISANCHO");
//					placa.setNumTrazabilidad(0L);
//					listaPlaca.add(placa);
//
//					placa = new PlacaDTO();
//					placa.setIdPlaca(new Long(101));
//					placa.setNombreTipoPlaca("NÚMERO CISTERNA");
//					placa.setNumeroPlaca("SY-401");
//					placa.setFechaCreacion(formatoDeFecha
//							.parse("19/08/2013 12:11:22"));
//					placa.setUsuarioCreacion("EFRISANCHO");
//					placa.setNumTrazabilidad(0L);
//					listaPlaca.add(placa);
//
//					placa = new PlacaDTO();
//					placa.setIdPlaca(new Long(102));
//					placa.setNombreTipoPlaca("PLACA TRACTO");
//					placa.setNumeroPlaca("D4P-761");
//					placa.setFechaCreacion(formatoDeFecha
//							.parse("19/08/2013 10:34:10"));
//					placa.setUsuarioCreacion("EFRISANCHO");
//					placa.setNumTrazabilidad(0L);
//					listaPlaca.add(placa);
//				}
//			} else {
//				placa = new PlacaDTO();
//				placa.setIdPlaca(new Long(1));
//				placa.setNombreTipoPlaca("PLACA TRACTO");
//				placa.setNumeroPlaca("XVF-987");
//				placa.setFechaCreacion(formatoDeFecha
//						.parse("27/12/2013 12:14:04"));
//				placa.setUsuarioCreacion("EFRISANCHO");
//				placa.setNumTrazabilidad(0L);
//				listaPlaca.add(placa);
//
//				placa = new PlacaDTO();
//				placa.setIdPlaca(new Long(2));
//				placa.setNombreTipoPlaca("NÚMERO CISTERNA");
//				placa.setNumeroPlaca("100");
//				placa.setFechaCreacion(formatoDeFecha
//						.parse("18/12/2012 13:32:34"));
//				placa.setUsuarioCreacion("EFRISANCHO");
//				placa.setNumTrazabilidad(0L);
//				listaPlaca.add(placa);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return listaPlaca;
//	}

//	private List<TrazabilidadDTO> getPlacaTrazabilidad(Long idPlaca) {
//		List<TrazabilidadDTO> listaPlacaTrazabilidad = new ArrayList<TrazabilidadDTO>();
//		SimpleDateFormat formatoDeFecha = new SimpleDateFormat(
//				"dd/MM/yyyy HH:mm:ss");
//		TrazabilidadDTO placaTrazabilidad;
//		try {
//			if (idPlaca.equals(new Long(1))) {
//				placaTrazabilidad = new TrazabilidadDTO();
//				placaTrazabilidad.setIndex(new Integer(1));
//				placaTrazabilidad.setTipoCambio("Cambio de placa");
//				placaTrazabilidad.setDatoAnterior("XFL-964");
//				placaTrazabilidad.setDatoActual("XVF-987");
//				placaTrazabilidad.setFechaActualizacion(formatoDeFecha
//						.parse("18/12/2013 09:34:18"));
//				placaTrazabilidad.setUsuarioActualizacion("EFRISANCHO");
//				listaPlacaTrazabilidad.add(placaTrazabilidad);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return listaPlacaTrazabilidad;
//	}
}
