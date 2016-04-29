package gob.osinergmin.siguoweb.controller_old;

//import gob.osinergmin.siguocommon.domain.dto.LocalidadDTO;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroLocalidad;
import gob.osinergmin.siguoweb.service_old.LocalidadService;
import gob.osinergmin.siguoweb.service_old.UbigeoService;
import gob.osinergmin.siguoweb.service_old.exception.LocalidadException;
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
 * Clase controladora de mantenimiento de Localidades
 * @author Tomas Torres
 * @version 1.0 27/12/2013	
 * @see
 */
@Controller
@RequestMapping("/mantenimiento/localidad")
public class LocalidadController {
	
//	private static final Logger LOG = LoggerFactory.getLogger(LocalidadController.class);
//	
//	@Inject
//	private LocalidadService localidadService;
//	
//	@Inject
//	private UbigeoService ubigeoService;
//	
//	/********************************************* Busqueda *********************************************/
//	
//	@RequestMapping(value = "/list", method = RequestMethod.GET)
//	public String list(Model model, HttpServletRequest request,	HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /list");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		List<UbigeoDTO> listaDepartamentos = ubigeoService.obtenerListadoDepartamentos();
//		model.addAttribute("listaDepartamentos",listaDepartamentos);
//		return "mantenimientos/localidades/busqueda";
//	}
//	
//	@RequestMapping(value = "/obtenerFiltro", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> obtenerFiltro(HttpServletRequest request, HttpSession session, Model model) {
//		LOG.info("procesando GET para RequestMapping /obtenerFiltro");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			FiltroLocalidad filtro = (FiltroLocalidad) session.getAttribute(ConstantesWeb.VV_FILTRO);
//			
//			if (filtro == null){
//				salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//				
//			}else{
//				if (filtro.getRetroceso() != null 
//						&& filtro.getRetroceso().equals(Constantes.CONSTANTE_RETROCESO)){
//					filtro.setRetroceso(null);
//					session.setAttribute(ConstantesWeb.VV_FILTRO, filtro);
//					salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//					salida.put(ConstantesWeb.VV_FILTRO, filtro);
//				}else{
//					session.setAttribute(ConstantesWeb.VV_FILTRO, null);
//					salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//				}
//			}
//		} catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return salida;
//	}
//	
//	@SuppressWarnings("unchecked")
//	@RequestMapping(value = "/find", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> find(String nombreLocalidad, String codigoDepartamento, String codigoProvincia,
//			String codigoDistrito, boolean guardarFiltro, int rows, int page, String sidx, String sord, HttpSession session,
//			final RedirectAttributes redirectAttributes) {
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (true) {//user != null) {
//			try {
//				LOG.info("procesando GET para RequestMapping de /find");
//				LOG.debug("buscando localidades con filtros: " +
//						"nombreLocalidad = " + nombreLocalidad + ", " +
//						"codigoDepartamento = " + codigoDepartamento + ", " +
//						"codigoProvincia = " + codigoProvincia + ", " +
//						"codigoDistrito = " + codigoDistrito + ", " +
//						"guardarFiltro = " + guardarFiltro + ", " +
//						"rows = " + rows + ", " +
//						"page = " + page);
//				if (codigoDepartamento != null){
//					codigoDepartamento = codigoDepartamento.trim().length() == 0? null : codigoDepartamento.trim();
//				}
//				if (codigoProvincia != null){
//					codigoProvincia = codigoProvincia.trim().length() == 0? null : codigoProvincia.trim();
//				}
//				if (codigoDistrito != null){
//					codigoDistrito = codigoDistrito.trim().length() == 0? null : codigoDistrito.trim();
//				}
//				
//				Map<String, Object> resultado= localidadService.obtenerListadoLocalidades(nombreLocalidad, codigoDepartamento,
//						codigoProvincia, codigoDistrito, rows, (page-1)*rows);
//				if (guardarFiltro){
//					//Se guarda en sesión el filtro usado
//					FiltroLocalidad filtro = (FiltroLocalidad) resultado.get("filtro");
//					session.setAttribute(ConstantesWeb.VV_FILTRO, filtro);
//				}
//				//Se obtiene el contador y la lista
//				Long contador = (Long) resultado.get("contador");
//				List<LocalidadDTO> listaLocalidad = (List<LocalidadDTO>) resultado.get("listaLocalidad");
//				
//				Long numeroFilas = (contador/rows);
//				if ((contador % rows) > 0){
//					numeroFilas = numeroFilas + 1L;
//				}
//				listaResultado.put("total", numeroFilas);
//				listaResultado.put("pagina", page);
//				listaResultado.put("registros", contador);
//				listaResultado.put("filas", listaLocalidad);
//			} catch (RuntimeException ex) {
//				/*LOG.error(PropertyUtils.getProperty(ex.getCodigoException()),
//						ex);
//				throw new RuntimeException(ex);*/				
//			} 
//		}
//		return listaResultado;
//	}
//	
//	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
//	public @ResponseBody List<UbigeoDTO> obtenerListadoProvincias(String codigoDepartamento){
//		LOG.info("procesando GET para RequestMapping /findProvincias");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		List<UbigeoDTO> listaProvincias = ubigeoService.obtenerListadoProvincias(codigoDepartamento);
//		return listaProvincias;
//	}
//	
//	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
//	public @ResponseBody List<UbigeoDTO> obtenerListadoDistritos(String codigoDepartamento, String codigoProvincia){
//		LOG.info("procesando GET para RequestMapping /findDistritos");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		List<UbigeoDTO> listaDistritos = ubigeoService.obtenerListadoDistritos(codigoDepartamento, codigoProvincia);
//		return listaDistritos;
//	}
//	
//	@RequestMapping(value = "/viewLocalidad", method = RequestMethod.GET)
//	public String viewLocalidad(String idLocalidad, final RedirectAttributes redirectAttributes){
//		redirectAttributes.addFlashAttribute("idLocalidad", idLocalidad);
//		return "redirect:/pages/mantenimiento/localidad/view";
//	}
//	
//	@RequestMapping(value = "/editLocalidad", method = RequestMethod.GET)
//	public String editLocalidad(String idLocalidad, final RedirectAttributes redirectAttributes){
//		redirectAttributes.addFlashAttribute("idLocalidad", idLocalidad);
//		return "redirect:/pages/mantenimiento/localidad/edit";
//	}
//	
//	/********************************************* Detalle *********************************************/
//	
//	@RequestMapping(value = "/view", method = RequestMethod.GET)
//	public String view(@ModelAttribute("idLocalidad") String idLocalidad, Model model, HttpServletRequest request,	
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /view");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (idLocalidad != null && idLocalidad.trim().length() > 0){
//			LocalidadDTO localidad = localidadService.obtenerLocalidadConUbigeoPorID(new Long(idLocalidad));
//			if (localidad != null){
//				model.addAttribute("localidad",localidad);
//			}
//		}
//		return "mantenimientos/localidades/detalle";
//	}
//	
///********************************************* Creacion *********************************************/
//	
//	@RequestMapping(value = "/create", method = RequestMethod.GET)
//	public String create(Model model, HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /create");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		List<UbigeoDTO> listaDepartamentos = ubigeoService.obtenerListadoDepartamentos();
//		model.addAttribute("listaDepartamentos",listaDepartamentos);
//		return "mantenimientos/localidades/creacion";
//	}
//	
//	@RequestMapping(value = "/crearLocalidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> crearLocalidad(LocalidadDTO localidad, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//		LOG.info("procesando GET para RequestMapping /crearLocalidad");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			localidad.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			Long id = localidadService.crearLocalidad(localidad, usuario);
//			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//			
//		} catch (LocalidadException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//            
//		} catch (Exception e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return salida;
//	}
//	
//	/********************************************* Edicion *********************************************/
//	
//	@RequestMapping(value = "/edit", method = RequestMethod.GET)
//	public String edit(@ModelAttribute("idLocalidad") String idLocalidad, Model model, HttpServletRequest request,	
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /edit");
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (idLocalidad != null && idLocalidad.trim().length() > 0){
//			LocalidadDTO localidad = localidadService.obtenerLocalidadPorId(new Long(idLocalidad));
//			if (localidad != null){
//				List<UbigeoDTO> listaDepartamentos = ubigeoService.obtenerListadoDepartamentos();
//				List<UbigeoDTO> listaProvincias = ubigeoService.obtenerListadoProvincias(localidad.getIdDepartamento());
//				List<UbigeoDTO> listaDistritos = ubigeoService.obtenerListadoDistritos(
//						localidad.getIdDepartamento(), localidad.getIdProvincia());
//				model.addAttribute("localidad",localidad);
//				model.addAttribute("listaDepartamentos",listaDepartamentos);
//				model.addAttribute("listaProvincias",listaProvincias);
//				model.addAttribute("listaDistritos",listaDistritos);
//			}
//		}
//		return "mantenimientos/localidades/edicion";
//	}
//	
//	@RequestMapping(value = "/editarLocalidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> editarLocalidad(LocalidadDTO localidad, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//		LOG.info("procesando GET para RequestMapping /editLocalidad");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			if (localidad.getActivo() == null) {
//				localidad.setActivo(Constantes.CONSTANTE_NEGACION);
//			}else{
//				localidad.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			}
//			Long id = localidadService.editarLocalidad(localidad, usuario);
//			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//			
//		} catch (LocalidadException e) {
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
//	@RequestMapping(value = "/regresar", method = RequestMethod.GET)
//	public String regresar(HttpServletRequest request, HttpSession session){
//		FiltroLocalidad filtro = (FiltroLocalidad) session.getAttribute(ConstantesWeb.VV_FILTRO);
//		if (filtro != null){
//			filtro.setRetroceso(Constantes.CONSTANTE_RETROCESO);
//			session.setAttribute(ConstantesWeb.VV_FILTRO, filtro);
//		}
//		return "redirect:/pages/mantenimiento/localidad/list";
//	}
	
}
