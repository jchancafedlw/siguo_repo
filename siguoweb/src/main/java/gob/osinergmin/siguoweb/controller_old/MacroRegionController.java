package gob.osinergmin.siguoweb.controller_old;

import org.springframework.stereotype.Controller;

//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import gob.osinergmin.siguocommon.domain.dto.MacroRegionDTO;
//import gob.osinergmin.siguocommon.domain.dto.RegionDTO;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguoweb.service_old.MacroRegionService;
//import gob.osinergmin.siguoweb.service_old.exception.MacroRegionException;
//import gob.osinergmin.siguoweb.service_old.exception.RegionException;
//import gob.osinergmin.siguoweb.util_old.Constantes;
//import gob.osinergmin.siguoweb.util_old.ConstantesWeb;
//
//import javax.inject.Inject;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpSession;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Clase controladora de mantenimiento de Regiones
 * @author Erick Ortiz Gil
 * @version 1.0 31/10/2013	
 * @see
 */
@Controller
@RequestMapping("/mantenimiento/macroregion")
public class MacroRegionController {
//	private static final Logger LOG = LoggerFactory
//			.getLogger(RegionController.class);
//	//inyectar servicios
//	@Inject
//	private MacroRegionService macroRegionService;
//	
///****************Inicio Busqueda*************************/
//	
//	@RequestMapping(value = "/list", method = RequestMethod.GET)
//	public String getList(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /list");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session
//				.getAttribute("usuarioOsinerg");*/		
//		return "mantenimientos/macroregiones/busqueda";
//	}
//	
//	@RequestMapping(value = "/find", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> list(String nombre, int rows, int page,
//			HttpSession session) {
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session
//				.getAttribute("usuarioOsinerg");*/
//		if (true) {//user != null) {
//			try {
//				LOG.info("procesando GET para RequestMapping de /find");
//				LOG.debug("buscando macroregiones con filtros: " +
//						"nombre = " + nombre + ", " +						
//						"rows = " + rows + ", " +
//						"page = " + page);
//																			
//				Map<String, Object> resultado;
//				try {
//					resultado = macroRegionService.obtenerListadoMacroRegiones(nombre, rows, (page-1)*rows);
//					Long contador = (Long) resultado.get("contador");
//					List<RegionDTO> listaRegion = (List<RegionDTO>) resultado.get("listaRegiones");							
//					Long numeroFilas = (contador/rows);
//					if ((contador % rows) > 0){
//						numeroFilas = numeroFilas + 1L;
//					}
//					listaResultado.put("total", numeroFilas);
//					listaResultado.put("pagina", page);
//					listaResultado.put("registros", contador);
//					listaResultado.put("filas", listaRegion);
//				} catch (MacroRegionException e) {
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
//	/****************Fin Busqueda*************************/
//	
//	@RequestMapping(value = "/create", method = RequestMethod.GET)
//	public String create(Model model, HttpServletRequest request,	HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /create");		
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/				
//		return "mantenimientos/macroregiones/creacion";
//	}
//	
//	@RequestMapping(value = "/create", method = RequestMethod.POST)
//	public @ResponseBody Map<String, Object> create(MacroRegionDTO macroregion, HttpServletRequest request,	HttpSession session) {
//		LOG.info("procesando POST para RequestMapping /create");		
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			macroregion.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			Long id = macroRegionService.crearMacroRegion(macroregion, usuario); 					
//			salida.put("idMacroRegion",id);
//			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);			
//		} catch (MacroRegionException e) {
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
///**********************Inicio Editar****************************/
//	
//	@RequestMapping(value = "/editMacroRegion", method = RequestMethod.GET)
//	public String editRegion(String idMacroRegion, final RedirectAttributes redirectAttributes){
//		redirectAttributes.addFlashAttribute("idMacroRegion", idMacroRegion);
//		return "redirect:/pages/mantenimiento/macroregion/edit";
//	}
//	
//	@RequestMapping(value = "/edit", method = RequestMethod.GET)
//	public String edit(@ModelAttribute("idMacroRegion") String idMacroRegion, Model model, HttpServletRequest request,	
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /edit");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (idMacroRegion != null && idMacroRegion.trim().length() > 0){
//			MacroRegionDTO macroregion = null;
//			try {
//				macroregion =  macroRegionService.obtenerMacroRegionPorId(new Long(idMacroRegion));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (MacroRegionException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (macroregion != null){				
//				model.addAttribute("macroregion",macroregion);											
//			}
//		}
//		return "mantenimientos/macroregiones/edicion";
//	}
//	
//	
//	
//	@RequestMapping(value = "/editarMacroRegion", method = RequestMethod.POST)
//    public @ResponseBody
//    Map<String, Object> editarLocalidad(MacroRegionDTO macroregion, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//		LOG.info("procesando GET para RequestMapping /editarRegion");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			if (macroregion.getActivo() == null) {
//				macroregion.setActivo(Constantes.CONSTANTE_NEGACION);
//			}else{
//				macroregion.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			} 
//			Long id = macroRegionService.editarMacroRegion(macroregion, usuario);
//			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);			
//		} catch (MacroRegionException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//			
//		} catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return salida;
//	}
//	
///************************Detalle*************************/
//	
//	@RequestMapping(value = "/viewMacroRegion", method = RequestMethod.GET)
//	public String viewLocalidad(String idMacroRegion, final RedirectAttributes redirectAttributes){
//		redirectAttributes.addFlashAttribute("idMacroRegion", idMacroRegion);
//		return "redirect:/pages/mantenimiento/macroregion/view";
//	}
//	
//	@RequestMapping(value = "/view", method = RequestMethod.GET)
//	public String view(@ModelAttribute("idRegion") String idRegion, Model model, HttpServletRequest request,	
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /view");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (idRegion != null && idRegion.trim().length() > 0){
////			RegionDTO region = null;
////			try {
////				region = regionService.obtenerRegionPorId(new Long(idRegion));//unidadMedidaService.obtenerUnidadMedidaPorId(new Long(idRegion));
////			} catch (NumberFormatException e) {
////				LOG.error(e.getMessage(), e);
////			} catch (RegionException e) {
////				LOG.error(e.getMessage(), e);
////			}
////			if (region != null){
////				UbigeoDTO departamento = null;
////				UbigeoDTO provincia = null;
////				UbigeoDTO distrito = null;
////				if(region.getDireccion()!=null){					
////					if(region.getDireccion().getIdDepartamento()!=null){
////						departamento = ubigeoService.obtenetUbigeoPorCodigo(region.getDireccion().getIdDepartamento(), "00", "00");
////						if(region.getDireccion().getIdProvincia()!=null){
////							provincia = ubigeoService.obtenetUbigeoPorCodigo(region.getDireccion().getIdDepartamento(), region.getDireccion().getIdProvincia(), "00");
////							if(region.getDireccion().getIdDistrito()!=null){
////								distrito = ubigeoService.obtenetUbigeoPorCodigo(region.getDireccion().getIdDepartamento(), region.getDireccion().getIdProvincia(), region.getDireccion().getIdDistrito());
////							}
////						}
////					}						
////				}
////				if(departamento!=null){
////					model.addAttribute("nombreDepartamento",departamento.getDescripcion());
////				}
////				if(provincia!=null){
////					model.addAttribute("nombreProvincia",provincia.getDescripcion());
////				}
////				if(distrito!=null){
////					model.addAttribute("nombreDistrito",distrito.getDescripcion());
////				}
////				model.addAttribute("region",region);
////			}
//		}
//		return "mantenimientos/regiones/detalle";
//	}
//
///***********************Fin Detalle****************************/
//	
	
	
}
