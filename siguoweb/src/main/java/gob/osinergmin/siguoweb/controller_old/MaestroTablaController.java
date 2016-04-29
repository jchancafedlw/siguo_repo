/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.controller_old;

//import gob.osinergmin.siguocommon.domain.dto.MaestroTablaDTO;
//
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroMaestroTabla;
import gob.osinergmin.siguoweb.service_old.MaestroTablaService;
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
 *
 * @author pmoralesg
 */
@Controller
@RequestMapping("/maestroTabla")
public class MaestroTablaController {

//    private static final Logger LOG = LoggerFactory
//            .getLogger(MaestroTablaController.class);
//    @Inject
//    private MaestroTablaService maestroService;
//
//    @RequestMapping(method = RequestMethod.GET)
//    public String inicio(Integer tipoBusqueda, Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /inicio");
//        if (tipoBusqueda == null) {
//            sesion.removeAttribute("filtro");
//        }
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_TABLA;
//    }
//
//    @RequestMapping(value = "/nuevo", method = RequestMethod.GET)
//    public String irCreate(Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /irCreate");
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_TABLA_NUEVO;
//    }
//
//    @RequestMapping(value = "/editar", method = RequestMethod.GET)
//    public String viewMaestro(String dominio, String descripcion, final RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("dominio", dominio);
//        redirectAttributes.addFlashAttribute("descripcion", descripcion);
//        return "redirect:/pages/maestroTabla/irEditar";
//    }
//
//    @RequestMapping(value = "/detalle", method = RequestMethod.GET)
//    public String viewMaestroDetail(String dominio, String descripcion, final RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("dominio", dominio);
//        redirectAttributes.addFlashAttribute("descripcion", descripcion);
//        return "redirect:/pages/maestroTabla/irDetalle";
//    }
//
//    @RequestMapping(value = "/irEditar", method = RequestMethod.GET)
//    public String irEdit(@ModelAttribute("dominio") String dominio, @ModelAttribute("descripcion") String descripcion, Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /irCreate");
//        MaestroTablaDTO maestroTablaDTO = new MaestroTablaDTO();
//        maestroTablaDTO.setDominio(dominio);
//        maestroTablaDTO.setDescripcion(descripcion);
//        model.addAttribute("m", maestroTablaDTO);
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_TABLA_EDITAR;
//    }
//
//    @RequestMapping(value = "/irDetalle", method = RequestMethod.GET)
//    public String irDetalle(@ModelAttribute("dominio") String dominio, @ModelAttribute("descripcion") String descripcion, Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /irCreate");
//        MaestroTablaDTO maestroTablaDTO = new MaestroTablaDTO();
//        maestroTablaDTO.setDominio(dominio);
//        maestroTablaDTO.setDescripcion(descripcion);
//        model.addAttribute("m", maestroTablaDTO);
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_TABLA_DETALLE;
//    }
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    public @ResponseBody
//    Map<String, Object> create(MaestroTablaDTO maestroTablaDTO, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//        Map<String, Object> salida = new HashMap<String, Object>();
//        try {
//            UsuarioDTO usuarioDTO = new UsuarioDTO();
//            usuarioDTO.setCodigo("13");
//            usuarioDTO.setTerminal("dfdf");
//
//            salida = maestroService.crearTabla(maestroTablaDTO, usuarioDTO);
//        } catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//            salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//        }
//        return salida;
//    }
//
//    @RequestMapping(value = "/find", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> find(FiltroMaestroTabla filtro, String texto,
//            int rows, int page, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /find");
//        List<MaestroTablaDTO> listado = null;
//        Map<String, Object> listaResultado = new HashMap<String, Object>();
//        try {
//            int inicio = 0;
//
//            inicio = rows * page - rows;
//            filtro.setStartIndex(inicio);
//            filtro.setResultsNumber(rows);
//            LOG.info("filtro" + filtro.getDescripcion());
//
//            Map<String, Object> salida = maestroService.buscarTablas(filtro);
//            long cuenta = (Long) salida.get(ConstantesWeb.VV_CUENTA);
//            int total = 0;
//
//            if (cuenta > 0) {
//                total = (int) Math.ceil((double) cuenta / (double) rows);
//                if (page > total) {
//                    page = total;
//                }
//                //inicio = rows * page - rows;
//
//                listado = (List<MaestroTablaDTO>) salida.get(ConstantesWeb.VV_LISTADO);
//            }
//
//            listaResultado.put("total", total);
//            listaResultado.put("pagina", page);
//            listaResultado.put("registros", cuenta);
//            listaResultado.put("filas", listado);
//            filtro.setTipoBusqueda(Constantes.CONSTANTE_RETROCESO);
//            sesion.setAttribute("filtro", filtro);
//
//
//        } catch (Exception e) {
//            LOG.debug("Error de tipo conversi\u00f3n de datos. Error controlado");
//            LOG.error("", e);
//            return listaResultado;
//        }
//
//        return listaResultado;
//    }
//
//    @RequestMapping(value = "/edit", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> edit(MaestroTablaDTO maestroTablaDTO, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//        Map<String, Object> salida = new HashMap<String, Object>();
//        try {
//            UsuarioDTO usuarioDTO = new UsuarioDTO();
//            usuarioDTO.setCodigo("13");//TODO a eliminar
//            usuarioDTO.setTerminal("dfdf");
//            salida = maestroService.editarTabla(maestroTablaDTO, usuarioDTO);
//        } catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//            salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//        }
//        return salida;
//    }
}
