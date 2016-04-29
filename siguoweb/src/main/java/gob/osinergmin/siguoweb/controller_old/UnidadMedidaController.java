package gob.osinergmin.siguoweb.controller_old;

//import gob.osinergmin.siguocommon.domain.dto.EmpresaSupervisadaCompletaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UnidadMedidaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroEmpresaSupervisada;
import gob.osinergmin.siguoweb.service.EmpresaSupervisadaService;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import gob.osinergmin.siguoweb.service_old.UnidadMedidaService;
import gob.osinergmin.siguoweb.service_old.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


/**
 * Clase controladora de mantenimiento de Unidades de Medida
 * @author Erick Ortiz Gil
 * @version 1.0 31/10/2013	
 * @see
 */
//@Controller("unidadMedidaController")
//@RequestMapping("/mantenimiento/unidadMedida")
public class UnidadMedidaController {
//	private static final Logger LOG = LoggerFactory
//			.getLogger(UnidadMedidaController.class);
//	//inyectar servicios
//	@Inject
//	private UnidadMedidaService unidadMedidaService;
//	@Inject
//	private EmpresaSupervisadaService empresaService;
//	
//	@RequestMapping(value = "/demo", method = RequestMethod.GET)
//	public String getDemo(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /list");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session
//				.getAttribute("usuarioOsinerg");*/		
//		return "mantenimientos/unidadesMedida/demoDialog";
//	}
//	
//	
//	/**
//	 * 
//	 * @param model
//	 * @param request
//	 * @param session
//	 * @return
//	 */
//	@RequestMapping(value = "/list", method = RequestMethod.GET)
//	public String getList(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /list");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session
//				.getAttribute("usuarioOsinerg");*/		
//		return "mantenimientos/unidadesMedida/busqueda";
//	}
//	
//	@RequestMapping(value = "/find", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> list(String codigo, String nombreCorto, String nombreLargo, int rows, int page,
//			HttpSession session) {
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session
//				.getAttribute("usuarioOsinerg");*/
//		if (true) {//user != null) {
//			try {
//				LOG.info("procesando GET para RequestMapping de /find");
//				LOG.debug("buscando plantillas con filtros: " +
//						"codigo = " + codigo + ", " +
//						"nombreCorto = " + nombreCorto + ", " +
//						"nombreLargo = " + nombreLargo + ", " +
//						"rows = " + rows + ", " +
//						"page = " + page);
//																			
//				Map<String, Object> resultado;
//				try {
//					resultado = unidadMedidaService.obtenerListadoUnidadesMedida(codigo, nombreCorto, nombreLargo, rows, (page-1)*rows);
//					Long contador = (Long) resultado.get("contador");
//					List<UnidadMedidaDTO> listaUnidadMedida = (List<UnidadMedidaDTO>) resultado.get("listaUnidad");							
//					Long numeroFilas = (contador/rows);
//					if ((contador % rows) > 0){
//						numeroFilas = numeroFilas + 1L;
//					}
//					listaResultado.put("total", numeroFilas);
//					listaResultado.put("pagina", page);
//					listaResultado.put("registros", contador);
//					listaResultado.put("filas", listaUnidadMedida);
//				} catch (UnidadMedidaException e) {
//					// TODO Auto-generated catch block
//					//e.printStackTrace();
//				}							
//			} catch (RuntimeException ex) {
//				/*LOG.error(PropertyUtils.getProperty(ex.getCodigoException()),
//						ex);
//				throw new RuntimeException(ex);*/				
//			} 
//		}
//		return listaResultado;
//	}
//	
//	@RequestMapping(value = "/create", method = RequestMethod.GET)
//	public String create(Model model, HttpServletRequest request,	HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /create");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/				
//		return "mantenimientos/unidadesMedida/creacion";
//	}
//	
//	@RequestMapping(value = "/create", method = RequestMethod.POST)
//	public @ResponseBody Map<String, Object> create(UnidadMedidaDTO unidadMedida, HttpServletRequest request,	HttpSession session) {
//		LOG.info("procesando POST para RequestMapping /create");		
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			unidadMedida.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			Long id = unidadMedidaService.crearUnidadMedida(unidadMedida, usuario);
//			salida.put("idUnidadMedida",id);
//			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);			
//		} catch (UnidadMedidaException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());            
//		} catch (Exception e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }						
//        return salida;
//	}
//			
//	/************************Detalle*************************/
//	
////	@RequestMapping(value = "/viewUnidadMedida", method = RequestMethod.GET)
////	public String viewLocalidad(String idUnidad, final RedirectAttributes redirectAttributes){
////		redirectAttributes.addFlashAttribute("idUnidadMedida", idUnidad);
////		return "redirect:/pages/mantenimiento/unidadMedida/view";
////	}		
////	
////	@RequestMapping(value = "/view", method = RequestMethod.GET)
////	public String view(@ModelAttribute("idUnidadMedida") String idRegion,
////			Model model, HttpServletRequest request, HttpSession session) {
////		LOG.info("procesando GET para RequestMapping /view");
////		/*
////		 * UsuarioOsinerg user = (UsuarioOsinerg)
////		 * session.getAttribute("usuarioOsinerg");
////		 */
////		if (idRegion != null && idRegion.trim().length() > 0) {
////			RegionDTO region = null;
////			try {
////				region = regionService.obtenerRegionPorId(new Long(idRegion));// unidadMedidaService.obtenerUnidadMedidaPorId(new
////																				// Long(idRegion));
////			} catch (NumberFormatException e) {
////				LOG.error(e.getMessage(), e);
////			} catch (RegionException e) {
////				LOG.error(e.getMessage(), e);
////			}
////			if (region != null) {
////				UbigeoDTO departamento = null;
////				UbigeoDTO provincia = null;
////				UbigeoDTO distrito = null;
////				if (region.getDireccion() != null) {
////					if (region.getDireccion().getIdDepartamento() != null) {
////						departamento = ubigeoService.obtenetUbigeoPorCodigo(
////								region.getDireccion().getIdDepartamento(),
////								"00", "00");
////						if (region.getDireccion().getIdProvincia() != null) {
////							provincia = ubigeoService.obtenetUbigeoPorCodigo(
////									region.getDireccion().getIdDepartamento(),
////									region.getDireccion().getIdProvincia(),
////									"00");
////							if (region.getDireccion().getIdDistrito() != null) {
////								distrito = ubigeoService
////										.obtenetUbigeoPorCodigo(region
////												.getDireccion()
////												.getIdDepartamento(), region
////												.getDireccion()
////												.getIdProvincia(), region
////												.getDireccion().getIdDistrito());
////							}
////						}
////					}
////				}
////				if (departamento != null) {
////					model.addAttribute("nombreDepartamento",
////							departamento.getDescripcion());
////				}
////				if (provincia != null) {
////					model.addAttribute("nombreProvincia",
////							provincia.getDescripcion());
////				}
////				if (distrito != null) {
////					model.addAttribute("nombreDistrito",
////							distrito.getDescripcion());
////				}
////				model.addAttribute("region", region);
////			}
////		}
////		return "mantenimientos/regiones/detalle";
////	}
//	
//	/***********************Fin Detalle****************************/
//	
//	/**********************Editar****************************/
//	
//	@RequestMapping(value = "/editUnidadMedida", method = RequestMethod.GET)
//	public String editUnidadMedida(String idUnidad, final RedirectAttributes redirectAttributes){
//		redirectAttributes.addFlashAttribute("idUnidadMedida", idUnidad);
//		return "redirect:/pages/mantenimiento/unidadMedida/edit";
//	}
//	
//	@RequestMapping(value = "/edit", method = RequestMethod.GET)
//	public String edit(@ModelAttribute("idUnidadMedida") String idUnidadMedida, Model model, HttpServletRequest request,	
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /edit");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (idUnidadMedida != null && idUnidadMedida.trim().length() > 0){
//			UnidadMedidaDTO unidad = null;
//			try {
//				unidad = unidadMedidaService.obtenerUnidadMedidaPorId(new Long(idUnidadMedida));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (UnidadMedidaException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (unidad != null){				
//				model.addAttribute("unidad",unidad);				
//			}
//		}
//		return "mantenimientos/unidadesMedida/edicion";
//	}
//	
//	@RequestMapping(value = "/editarUnidadMedida", method = RequestMethod.POST)
//    public @ResponseBody
//    Map<String, Object> editarLocalidad(UnidadMedidaDTO unidad, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//		LOG.info("procesando GET para RequestMapping /editarUnidadMedida");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			if (unidad.getActivo() == null) {
//				unidad.setActivo(Constantes.CONSTANTE_NEGACION);
//			}else{
//				unidad.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			}
//			Long id = unidadMedidaService.editarUnidadMedida(unidad, usuario);
//			salida.put("idUnidad",id);
//			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);			
//		} catch (UnidadMedidaException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());			
//		} catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return salida;
//	}
//	
//	/*********************Fin Editar*************************/
//	
//	@RequestMapping(value = "/nosirve", method = RequestMethod.GET)
//	public String nosirve( HttpServletRequest request,	
//			HttpSession session) {
//		FiltroEmpresaSupervisada filtro = new FiltroEmpresaSupervisada();
//		filtro.setNombreMultiple("indra");
//		Map<String, Object> map  = null;
//		Map<String, Object> empresaCompleto = null;
////		try {			
////			map = empresaService.buscarEmpresaSupervisada(filtro);
////			
////		} catch (EmpresaSupervisadaException e) {
////			e.printStackTrace();
////		}	
//		
//		try {
//			empresaCompleto = empresaService.obtenerEmpresaSupervisadaPorId(1L);
//		} catch (EmpresaSupervisadaException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		return "mantenimientos/unidadesMedida/busqueda";
//	}
}
