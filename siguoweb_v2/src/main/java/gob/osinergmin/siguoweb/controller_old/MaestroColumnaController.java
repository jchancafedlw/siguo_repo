/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.controller_old;

//import gob.osinergmin.siguocommon.domain.dto.MaestroColumnaDTO;
//import gob.osinergmin.siguocommon.domain.dto.MaestroTablaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroMaestroColumna;

import gob.osinergmin.siguoweb.service_old.MaestroColumnaService;
import gob.osinergmin.siguoweb.service_old.MaestroTablaService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/maestroColumna")
public class MaestroColumnaController {

//    private static final Logger log = LoggerFactory
//            .getLogger(MaestroColumnaController.class);
//    @Autowired
//    MaestroTablaService maestroTablaService;
//    @Autowired
//    MaestroColumnaService maestroColumnaService;
//    List<MaestroTablaDTO> listaTablas = new ArrayList<MaestroTablaDTO>();
//    List<MaestroColumnaDTO> listaColumnas = new ArrayList<MaestroColumnaDTO>();
//
//    @RequestMapping(value = "/inicio", method = RequestMethod.GET)
//    public String viewMaestro(MaestroTablaDTO maestro, final RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("maestro", maestro);
//
//        return "redirect:/pages/maestroColumna/busqueda";
//    }
//
//    @RequestMapping(value = "/nuevo", method = RequestMethod.GET)
//    public String viewMaestroCreate(MaestroTablaDTO maestro, final RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("maestro", maestro);
//
//        return "redirect:/pages/maestroColumna/irNuevo";
//    }
//
//    @RequestMapping(value = "/editar", method = RequestMethod.GET)
//    public String viewMaestroEdit(Long idMaestroColumna, final RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("idMaestroColumna", idMaestroColumna);
//
//        return "redirect:/pages/maestroColumna/irEditar";
//    }
//
//    @RequestMapping(value = "/detalle", method = RequestMethod.GET)
//    public String viewMaestroDetail(Long idMaestroColumna, final RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("idMaestroColumna", idMaestroColumna);
//
//        return "redirect:/pages/maestroColumna/irDetalle";
//    }
//
//    @RequestMapping(value = "/busqueda", method = RequestMethod.GET)
//    public String busqueda(@ModelAttribute("maestro") MaestroTablaDTO maestro, Model model, HttpSession sesion) {//String tabla, String dominio,
//        log.info("procesando GET para RequestMapping /inicio");
//        try {
// 
//            model.addAttribute("m", maestro);
//
//
//        } catch (Exception ex) {
//            log.error("", ex);
//        }
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_COLUMNA;
//    }
//
//    @RequestMapping(value = "/irNuevo", method = RequestMethod.GET)
//    public String irCreate(@ModelAttribute("maestro") MaestroTablaDTO maestro, Model model, HttpSession sesion) {
//        log.info("procesando GET para RequestMapping /irCreate");
//        model.addAttribute("m", maestro);
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_COLUMNA_NUEVO;
//    }
//
//    @RequestMapping(value = "/irEditar", method = RequestMethod.GET)
//    public String irEdit(@ModelAttribute("idMaestroColumna") Long idMaestroColumna, Model model, HttpSession sesion) {
//        log.info("procesando GET para RequestMapping /irCreate");
//        FiltroMaestroColumna filtro = new FiltroMaestroColumna();
//        filtro.setIdMaestroColumna(idMaestroColumna);
//        MaestroColumnaDTO maestro = maestroColumnaService.obtenerColumna(filtro);
//        model.addAttribute("c", maestro);
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_COLUMNA_EDITAR;
//    }
//
//    @RequestMapping(value = "/irDetalle", method = RequestMethod.GET)
//    public String irDetalle(@ModelAttribute("idMaestroColumna") Long idMaestroColumna, Model model, HttpSession sesion) {
//        log.info("procesando GET para RequestMapping /irCreate");
//        FiltroMaestroColumna filtro = new FiltroMaestroColumna();
//        filtro.setIdMaestroColumna(idMaestroColumna);
//        MaestroColumnaDTO maestro = maestroColumnaService.obtenerColumna(filtro);
//        model.addAttribute("c", maestro);
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MAESTRO_COLUMNA_DETALLE;
//    }
//
//    @RequestMapping(value = "/find", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> find(String dominio,
//            int rows, int page, HttpSession sesion) {
//        log.info("procesando GET para RequestMapping /find");
//        List<MaestroColumnaDTO> listado = null;
//        Map<String, Object> listaResultado = new HashMap<String, Object>();
//        try {
//            int inicio = 0;
//            FiltroMaestroColumna filtro = new FiltroMaestroColumna();
//
//            inicio = rows * page - rows;
//            filtro.setDominio(dominio);
//            filtro.setStartIndex(inicio);
//            filtro.setResultsNumber(rows);
//              Map<String, Object> salida = maestroColumnaService.buscarColumna(filtro);
//            long cuenta = (Long) salida.get(ConstantesWeb.VV_CUENTA);
//         
//
//            int total = 0;
//
//            if (cuenta > 0) {
//                total = (int) Math.ceil((double) cuenta / (double) rows);
//                if (page > total) {
//                    page = total;
//                }
//                //inicio = rows * page - rows;
//
//                listado = (List<MaestroColumnaDTO>) salida.get(ConstantesWeb.VV_LISTADO);
//            }
//
//            listaResultado.put("total", total);
//            listaResultado.put("pagina", page);
//            listaResultado.put("registros", cuenta);
//            listaResultado.put("filas", listado);
//
//
//        } catch (Exception e) {
//            log.debug("Error de tipo conversi\u00f3n de datos. Error controlado");
//            log.error("", e);
//            return listaResultado;
//        }
//
//        return listaResultado;
//    }
//
//    @RequestMapping(value = "/edit", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> edit(MaestroColumnaDTO columna, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//        Map<String, Object> salida = new HashMap<String, Object>();
//        try {
//
//            log.info("columna:" + columna);
//            UsuarioDTO usuarioDTO = new UsuarioDTO();
//
//            usuarioDTO.setCodigo("13");
//            usuarioDTO.setTerminal("12212..22");
//            if (columna.getActivo() == null) {
//                columna.setActivo(Constantes.CONSTANTE_NEGACION);
//            }
//            salida = maestroColumnaService.editarColumna(columna, usuarioDTO);
//          
//        } catch (Exception e) {
//            log.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return salida;
//    }
//
//    @RequestMapping(value = "/abrirPopup", method = RequestMethod.POST)
//    public String abrirPopup(HttpSession sesion, Integer idMaestroColumna, String dominio, Model model) {
//        try {
//            MaestroColumnaDTO aux;
//            if (idMaestroColumna == 0) {
//                model.addAttribute("m", new MaestroColumnaDTO());
//            } else {
//                if (dominio.equals(listaTablas.get(0).getDominio())) {
//                    aux = listaTablas.get(0).getMaestroColumnaList().get(idMaestroColumna - 1);
//
//                } else {
//
//                    aux = listaTablas.get(1).getMaestroColumnaList().get(idMaestroColumna - 1);
//
//                }
//
//                model.addAttribute("m", aux);
//            }
//        } catch (Exception e) {
//            log.error(e.getMessage());
//        }
//        return ConstantesWeb.Navegacion.POPUP_MANT_MAESTRO_TABLA;
//    }
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    public @ResponseBody
//    Map<String, Object> create(MaestroColumnaDTO columna, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//        Map<String, Object> salida = new HashMap<String, Object>();
//        try {
//
//            if (columna != null) {
//                log.info("columna.descripcion:" + columna.getDescripcion());
//
//                columna.setActivo(Constantes.CONSTANTE_AFIRMACION);
//
//                UsuarioDTO usuarioDTO = new UsuarioDTO();
//                usuarioDTO.setCodigo("13");
//                usuarioDTO.setTerminal("dfdf");
//                salida = maestroColumnaService.crearColumna(columna, usuarioDTO);
//             }
//        } catch (Exception e) {
//            log.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return salida;
//    }

}
