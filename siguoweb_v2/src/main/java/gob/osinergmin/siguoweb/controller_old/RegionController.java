package gob.osinergmin.siguoweb.controller_old;

//import gob.osinergmin.siguocommon.domain.dto.RegionDTO;
//import gob.osinergmin.siguocommon.domain.dto.UbigeoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguoweb.domain_old.ui.EliminarUbigeosRegionDTO;
import gob.osinergmin.siguoweb.service_old.RegionService;
import gob.osinergmin.siguoweb.service_old.UbigeoService;
import gob.osinergmin.siguoweb.service_old.exception.RegionException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.ArrayList;
import java.util.Arrays;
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
 * Clase controladora de mantenimiento de Regiones
 * 
 * @author Erick Ortiz Gil
 * @version 1.0 31/10/2013
 * @see
 */
@Controller("regionController")
@RequestMapping("/mantenimiento/region")
public class RegionController {
//	private static final Logger LOG = LoggerFactory
//			.getLogger(RegionController.class);
//	// inyectar servicios
//	@Inject
//	private RegionService regionService;
//	@Inject
//	private UbigeoService ubigeoService;
//
//	/**
//	 * 
//	 * @param model
//	 * @param request
//	 * @param session
//	 * @return
//	 */
//
//	/***************** Inicio General **************************/
//
//	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
//	public @ResponseBody
//	List<UbigeoDTO> obtenerListadoProvincias(String codigoDepartamento) {
//		LOG.info("procesando GET para RequestMapping /findProvincias");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		List<UbigeoDTO> listaProvincias = ubigeoService
//				.obtenerListadoProvincias(codigoDepartamento);
//		return listaProvincias;
//	}
//
//	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
//	public @ResponseBody
//	List<UbigeoDTO> obtenerListadoDistritos(String codigoDepartamento,
//			String codigoProvincia) {
//		LOG.info("procesando GET para RequestMapping /findDistritos");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		List<UbigeoDTO> listaDistritos = ubigeoService.obtenerListadoDistritos(
//				codigoDepartamento, codigoProvincia);
//		return listaDistritos;
//	}
//
//	/***************** Fin General **************************/
//
//	/**************** Inicio Busqueda *************************/
//
//	@RequestMapping(value = "/list", method = RequestMethod.GET)
//	public String getList(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /list");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg) session
//		 * .getAttribute("usuarioOsinerg");
//		 */
//		return "mantenimientos/regiones/busqueda";
//	}
//
//	@RequestMapping(value = "/list2", method = RequestMethod.GET)
//	public String getList2(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /list");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg) session
//		 * .getAttribute("usuarioOsinerg");
//		 */
//		return "mantenimientos/regiones/busqueda2";
//	}
//
//	@RequestMapping(value = "/find", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> list(String nombre, int rows, int page,
//			HttpSession session) {
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg) session
//		 * .getAttribute("usuarioOsinerg");
//		 */
//		if (true) {// user != null) {
//			try {
//				LOG.info("procesando GET para RequestMapping de /find");
//				LOG.debug("buscando regiones con filtros: " + "nombre = "
//						+ nombre + ", " + "rows = " + rows + ", " + "page = "
//						+ page);
//
//				Map<String, Object> resultado;
//				try {
//					resultado = regionService.obtenerListadoRegiones(nombre,
//							rows, (page - 1) * rows);
//					Long contador = (Long) resultado.get("contador");
//					List<RegionDTO> listaRegion = (List<RegionDTO>) resultado
//							.get("listaRegiones");
//					Long numeroFilas = (contador / rows);
//					if ((contador % rows) > 0) {
//						numeroFilas = numeroFilas + 1L;
//					}
//					listaResultado.put("total", numeroFilas);
//					listaResultado.put("pagina", page);
//					listaResultado.put("registros", contador);
//					listaResultado.put("filas", listaRegion);
//				} catch (RegionException e) {
//					// TODO Auto-generated catch block
//					// e.printStackTrace();
//				}
//			} catch (RuntimeException ex) {
//				/*
//				 * LOG.error(PropertyUtils.getProperty(ex.getCodigoException()),
//				 * ex); throw new RuntimeException(ex);
//				 */
//			}
//		}
//		return listaResultado;
//	}
//
//	/**************** Fin Busqueda *************************/
//
//	/**************** Inicio Creacion ************************/
//
//	@RequestMapping(value = "/create", method = RequestMethod.GET)
//	public String create(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /create");
//		model.addAttribute("listaDepartamentos",
//				ubigeoService.obtenerListadoDepartamentos());
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		return "mantenimientos/regiones/creacion";
//	}
//
//	@RequestMapping(value = "/create2", method = RequestMethod.GET)
//	public String create2(Model model, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /create");
//		model.addAttribute("listaDepartamentos",
//				ubigeoService.obtenerListadoDepartamentos());
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		return "mantenimientos/regiones/creacion2";
//	}
//
//	@RequestMapping(value = "/create", method = RequestMethod.POST)
//	public @ResponseBody
//	Map<String, Object> create(RegionDTO region, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando POST para RequestMapping /create");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			region.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			Long id = regionService.crearRegion(region, usuario);
//			salida.put("idRegion", id);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//		} catch (RegionException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//		} catch (Exception e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//		}
//		return salida;
//	}
//
//	/**************** Fin Creacion ************************/
//
//	//
//	/********************** Inicio Editar ****************************/
//
//	@RequestMapping(value = "/editRegion", method = RequestMethod.GET)
//	public String editRegion(String idRegion,
//			final RedirectAttributes redirectAttributes) {
//		redirectAttributes.addFlashAttribute("idRegion", idRegion);
//		return "redirect:/pages/mantenimiento/region/edit";
//	}
//
//	@RequestMapping(value = "/editRegion2", method = RequestMethod.GET)
//	public String editRegion2(String idRegion,
//			final RedirectAttributes redirectAttributes) {
//		redirectAttributes.addFlashAttribute("idRegion", idRegion);
//		return "redirect:/pages/mantenimiento/region/edit2";
//	}
//
//	@RequestMapping(value = "/edit", method = RequestMethod.GET)
//	public String edit(@ModelAttribute("idRegion") String idRegion,
//			Model model, HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /edit");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		if (idRegion != null && idRegion.trim().length() > 0) {
//			RegionDTO region = null;
//			try {
//				region = regionService.obtenerRegionPorId(new Long(idRegion));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (RegionException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (region != null) {
//				model.addAttribute("region", region);
//				model.addAttribute("listaDepartamentos",
//						ubigeoService.obtenerListadoDepartamentos());
//				if (region.getDireccion() != null
//						&& !region.getDireccion().esVacio()) {
//					if (region.getDireccion().getIdDepartamento() != null) {
//						model.addAttribute("listaProvincias", ubigeoService
//								.obtenerListadoProvincias(region.getDireccion()
//										.getIdDepartamento()));
//					}
//					if (region.getDireccion().getIdProvincia() != null) {
//						model.addAttribute("listaDistritos", ubigeoService
//								.obtenerListadoDistritos(region.getDireccion()
//										.getIdDepartamento(), region
//										.getDireccion().getIdProvincia()));
//					}
//				}
//
//			}
//		}
//		return "mantenimientos/regiones/edicion";
//	}
//
//	@RequestMapping(value = "/edit2", method = RequestMethod.GET)
//	public String edit2(@ModelAttribute("idRegion") String idRegion,
//			Model model, HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /edit");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		if (idRegion != null && idRegion.trim().length() > 0) {
//			RegionDTO region = null;
//			try {
//				region = regionService.obtenerRegionPorId(new Long(idRegion));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (RegionException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (region != null) {
//				model.addAttribute("region", region);
//				model.addAttribute("listaDepartamentos",
//						ubigeoService.obtenerListadoDepartamentos());
//				if (region.getDireccion() != null
//						&& !region.getDireccion().esVacio()) {
//					if (region.getDireccion().getIdDepartamento() != null) {
//						model.addAttribute("listaProvincias", ubigeoService
//								.obtenerListadoProvincias(region.getDireccion()
//										.getIdDepartamento()));
//					}
//					if (region.getDireccion().getIdProvincia() != null) {
//						model.addAttribute("listaDistritos", ubigeoService
//								.obtenerListadoDistritos(region.getDireccion()
//										.getIdDepartamento(), region
//										.getDireccion().getIdProvincia()));
//					}
//				}
//
//			}
//		}
//		return "mantenimientos/regiones/edicion2";
//	}
//
//	@RequestMapping(value = "/editarRegion", method = RequestMethod.POST)
//	public @ResponseBody
//	Map<String, Object> editarLocalidad(RegionDTO region,
//			HttpServletRequest request, HttpSession sesion, Model model) {
//		LOG.info("procesando GET para RequestMapping /editarRegion");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			if (region.getActivo() == null) {
//				region.setActivo(Constantes.CONSTANTE_NEGACION);
//			} else {
//				region.setActivo(Constantes.CONSTANTE_AFIRMACION);
//			}
//			Long id = regionService.editarRegion(region, usuario);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//
//		} catch (RegionException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//
//		} catch (Exception e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//		}
//		return salida;
//	}
//
//	/********************* Fin Editar *************************/
//
//	/************************ Detalle *************************/
//
//	@RequestMapping(value = "/viewRegion2", method = RequestMethod.GET)
//	public String viewRegion2(String idRegion,
//			final RedirectAttributes redirectAttributes) {
//		redirectAttributes.addFlashAttribute("idRegion", idRegion);
//		return "redirect:/pages/mantenimiento/region/view2";
//	}
//
//	@RequestMapping(value = "/viewRegion", method = RequestMethod.GET)
//	public String viewRegion(String idRegion,
//			final RedirectAttributes redirectAttributes) {
//		redirectAttributes.addFlashAttribute("idRegion", idRegion);
//		return "redirect:/pages/mantenimiento/region/view";
//	}
//
//	@RequestMapping(value = "/view", method = RequestMethod.GET)
//	public String view(@ModelAttribute("idRegion") String idRegion,
//			Model model, HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /view");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		if (idRegion != null && idRegion.trim().length() > 0) {
//			RegionDTO region = null;
//			try {
//				region = regionService.obtenerRegionPorId(new Long(idRegion));// unidadMedidaService.obtenerUnidadMedidaPorId(new
//																				// Long(idRegion));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (RegionException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (region != null) {
//				UbigeoDTO departamento = null;
//				UbigeoDTO provincia = null;
//				UbigeoDTO distrito = null;
//				if (region.getDireccion() != null) {
//					if (region.getDireccion().getIdDepartamento() != null) {
//						departamento = ubigeoService.obtenetUbigeoPorCodigo(
//								region.getDireccion().getIdDepartamento(),
//								"00", "00");
//						if (region.getDireccion().getIdProvincia() != null) {
//							provincia = ubigeoService.obtenetUbigeoPorCodigo(
//									region.getDireccion().getIdDepartamento(),
//									region.getDireccion().getIdProvincia(),
//									"00");
//							if (region.getDireccion().getIdDistrito() != null) {
//								distrito = ubigeoService
//										.obtenetUbigeoPorCodigo(region
//												.getDireccion()
//												.getIdDepartamento(), region
//												.getDireccion()
//												.getIdProvincia(), region
//												.getDireccion().getIdDistrito());
//							}
//						}
//					}
//				}
//				if (departamento != null) {
//					model.addAttribute("nombreDepartamento",
//							departamento.getDescripcion());
//				}
//				if (provincia != null) {
//					model.addAttribute("nombreProvincia",
//							provincia.getDescripcion());
//				}
//				if (distrito != null) {
//					model.addAttribute("nombreDistrito",
//							distrito.getDescripcion());
//				}
//				model.addAttribute("region", region);
//			}
//		}
//		return "mantenimientos/regiones/detalle";
//	}
//
//	@RequestMapping(value = "/view2", method = RequestMethod.GET)
//	public String view2(@ModelAttribute("idRegion") String idRegion,
//			Model model, HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /view");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		if (idRegion != null && idRegion.trim().length() > 0) {
//			RegionDTO region = null;
//			try {
//				region = regionService.obtenerRegionPorId(new Long(idRegion));// unidadMedidaService.obtenerUnidadMedidaPorId(new
//																				// Long(idRegion));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (RegionException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (region != null) {
//				UbigeoDTO departamento = null;
//				UbigeoDTO provincia = null;
//				UbigeoDTO distrito = null;
//				if (region.getDireccion() != null) {
//					if (region.getDireccion().getIdDepartamento() != null) {
//						departamento = ubigeoService.obtenetUbigeoPorCodigo(
//								region.getDireccion().getIdDepartamento(),
//								"00", "00");
//						if (region.getDireccion().getIdProvincia() != null) {
//							provincia = ubigeoService.obtenetUbigeoPorCodigo(
//									region.getDireccion().getIdDepartamento(),
//									region.getDireccion().getIdProvincia(),
//									"00");
//							if (region.getDireccion().getIdDistrito() != null) {
//								distrito = ubigeoService
//										.obtenetUbigeoPorCodigo(region
//												.getDireccion()
//												.getIdDepartamento(), region
//												.getDireccion()
//												.getIdProvincia(), region
//												.getDireccion().getIdDistrito());
//							}
//						}
//					}
//				}
//				if (departamento != null) {
//					model.addAttribute("nombreDepartamento",
//							departamento.getDescripcion());
//				}
//				if (provincia != null) {
//					model.addAttribute("nombreProvincia",
//							provincia.getDescripcion());
//				}
//				if (distrito != null) {
//					model.addAttribute("nombreDistrito",
//							distrito.getDescripcion());
//				}
//				model.addAttribute("region", region);
//			}
//		}
//		return "mantenimientos/regiones/detalle2";
//	}
//
//	/*********************** Fin Detalle ****************************/
//
//	/****************** Distritos ****************************/
//
//	@RequestMapping(value = "/editDistritosRegion", method = RequestMethod.GET)
//	public String editDistritos(String idRegion,
//			final RedirectAttributes redirectAttributes) {
//		redirectAttributes.addFlashAttribute("idRegion", idRegion);
//		return "redirect:/pages/mantenimiento/region/editDistritos";
//	}
//
//	@RequestMapping(value = "/editDistritos", method = RequestMethod.GET)
//	public String editDistritos(@ModelAttribute("idRegion") String idRegion,
//			Model model, HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando GET para RequestMapping /editDistritos");
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg)
//		 * session.getAttribute("usuarioOsinerg");
//		 */
//		if (idRegion != null && idRegion.trim().length() > 0) {
//			RegionDTO region = null;
//			try {
//				region = regionService.obtenerRegionPorId(new Long(idRegion));
//			} catch (NumberFormatException e) {
//				LOG.error(e.getMessage(), e);
//			} catch (RegionException e) {
//				LOG.error(e.getMessage(), e);
//			}
//			if (region != null) {
//				model.addAttribute("region", region);
//				model.addAttribute("listaDepartamentos",
//						ubigeoService.obtenerListadoDepartamentos());
//			}
//		}
//		return "mantenimientos/regiones/distritos";
//	}
//
//	@RequestMapping(value = "/findDistritosLista", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> list(Long idRegion, int rows, int page,
//			HttpSession session) {
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		/*
//		 * UsuarioOsinerg user = (UsuarioOsinerg) session
//		 * .getAttribute("usuarioOsinerg");
//		 */
//		if (true) {// user != null) {
//			try {
//				LOG.info("procesando GET para RequestMapping de /find");
//				LOG.debug("buscando regiones con filtros: " + "idRegion = "
//						+ idRegion + ", " + "rows = " + rows + ", " + "page = "
//						+ page);
//
//				Map<String, Object> resultado;
//				try {
//					resultado = regionService
//							.obtenerListadoDistritosPorRegiones(idRegion, rows,
//									(page - 1) * rows);
//					Long contador = (Long) resultado.get("contador");
//					List<UbigeoDTO> listaUbigeo = (List<UbigeoDTO>) resultado
//							.get("listaUbigeos");
//					Long numeroFilas = (contador / rows);
//					if ((contador % rows) > 0) {
//						numeroFilas = numeroFilas + 1L;
//					}
//					listaResultado.put("total", numeroFilas);
//					listaResultado.put("pagina", page);
//					listaResultado.put("registros", contador);
//					listaResultado.put("filas", listaUbigeo);
//				} catch (RegionException e) {
//					// TODO Auto-generated catch block
//					// e.printStackTrace();
//				}
//			} catch (RuntimeException ex) {
//				/*
//				 * LOG.error(PropertyUtils.getProperty(ex.getCodigoException()),
//				 * ex); throw new RuntimeException(ex);
//				 */
//			}
//		}
//		return listaResultado;
//	}
//
//	@RequestMapping(value = "/agregarUbigeosEnRegion", method = RequestMethod.POST)
//	public @ResponseBody
//	Map<String, Object> agregarUbigeosEnRegion(Long idRegion, UbigeoDTO ubigeo,
//			HttpServletRequest request, HttpSession session) {
//		LOG.info("procesando POST para RequestMapping /create");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			RegionDTO region = regionService.agregarDistritosEnRegion(idRegion,
//					ubigeo, usuario);
//			salida.put("idRegion", region.getId());
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//		} catch (RegionException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//		} catch (Exception e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//		}
//		return salida;
//	}
//
//	@RequestMapping(value = "/eliminarUbigeosEnRegion", method = RequestMethod.POST)
//	public @ResponseBody
//	Map<String, Object> eliminarUbigeosEnRegion(
//			EliminarUbigeosRegionDTO parameters, HttpServletRequest request,
//			HttpSession session) {
//		LOG.info("procesando POST para RequestMapping /create");
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			UsuarioDTO usuario = new UsuarioDTO();
//			usuario.setCodigo("37");
//			usuario.setTerminal("192.168.1.1");
//			RegionDTO region = regionService.eliminarDistritosEnRegion(
//					parameters.getIdRegion(), parameters.getListaDistritos(),
//					usuario);
//			salida.put("idRegion", region.getId());
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
//		} catch (RegionException e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//			salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//		} catch (Exception e) {
//			LOG.error(e.getMessage(), e);
//			salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//		}
//		return salida;
//	}
//
//	/****************** Fin Distritos ****************************/
//
//	@RequestMapping(value = "/prueba", method = RequestMethod.GET)
//	public String prueba() {
//		return "mantenimientos/regiones/testComponentes";
//	}
}
