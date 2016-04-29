package gob.osinergmin.siguoweb.controller_old;

//import gob.osinergmin.siguocommon.domain.dto.ModuloDTO;
//import gob.osinergmin.siguocommon.domain.dto.UsuarioDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroModulo;

import gob.osinergmin.siguoweb.service_old.ModuloService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.io.File;
import java.net.URI;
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
 * Clase controladora de mantenimiento de Modulos
 *
 * @author
 * @version 1.0 04/11/2013
 * @see
 */
@Controller("moduloController")
@RequestMapping("/mantenimientos/modulos")
public class ModuloController {
//
//    private static final Logger LOG = LoggerFactory.getLogger(ModuloController.class);
//    @Inject
//    private ModuloService moduloService;
//
//    /**
//     *
//     * @param model
//     * @param request
//     * @param session
//     * @return
//     */
//    @RequestMapping(value = "/nuevo", method = RequestMethod.GET)
//    public String irCreate(Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /irCreate");
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO_NUEVO;
//    }
//
//    @RequestMapping(value = "/editar", method = RequestMethod.GET)
//    public String viewMaestroEdit(Long idModulo, final RedirectAttributes redirectAttributes) {
//        LOG.info("procesando GET para RequestMapping /viewMaestroEdit");
//        redirectAttributes.addFlashAttribute("idModulo", idModulo);
//
//        return "redirect:/pages/mantenimientos/modulos/irEditar";
//    }
//
//    @RequestMapping(value = "/detalle", method = RequestMethod.GET)
//    public String viewMaestroDetail(Long idModulo, final RedirectAttributes redirectAttributes) {
//        LOG.info("procesando GET para RequestMapping /viewMaestroEdit");
//        redirectAttributes.addFlashAttribute("idModulo", idModulo);
//
//        return "redirect:/pages/mantenimientos/modulos/irDetalles";
//    }
//
//    @RequestMapping(value = "/list", method = RequestMethod.GET)
//    public String getList(Integer tipoBusqueda, Model model, HttpServletRequest request,
//            HttpSession session) {
//        LOG.info("tipo:" + tipoBusqueda);
//        if (tipoBusqueda == null) {
//            session.removeAttribute("filtro");
//        }
//        LOG.info("procesando GET para RequestMapping /list");
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO;
//    }
//
//    /**
//     *
//     * @param ruta
//     * @param descripcion
//     * @param rows
//     * @param page
//     * @param session
//     * @return
//     */
//    @RequestMapping(value = "/find", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> find(FiltroModulo filtro, String texto,
//            int rows, int page, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /find");
//        List<ModuloDTO> listado = null;
//        Map<String, Object> listaResultado = new HashMap<String, Object>();
//        try {
//            int inicio = 0;
//
//            inicio = rows * page - rows;
//            filtro.setStartIndex(inicio);
//            filtro.setResultsNumber(rows);
//
//            Map<String, Object> salida = moduloService.buscarModulos(filtro);
//            long cuenta = (Long) salida.get(ConstantesWeb.VV_CUENTA);
//            int total = 0;
//
//            if (cuenta > 0) {
//                total = (int) Math.ceil((double) cuenta / (double) rows);
//                if (page > total) {
//                    page = total;
//                }
//                //inicio = rows * page - rows;
//                listado = (List<ModuloDTO>) salida.get(ConstantesWeb.VV_LISTADO);
//            }
//
//            listaResultado.put("total", total);
//            listaResultado.put("pagina", page);
//            listaResultado.put("registros", cuenta);
//            listaResultado.put("filas", listado);
//            filtro.setTipoBusqueda(Constantes.CONSTANTE_RETROCESO);
//            sesion.setAttribute("filtro", filtro);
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
//    @RequestMapping(value = "/abrirPopup", method = RequestMethod.GET)
//    public String abrirPopup(HttpSession sesion,
//            String tipoSelect, Model model) {
//        try {
//
////            LOG.info("tipoSelect:" + tipoSelect);
////            String path = getClass().getClassLoader().getResource(".").getPath();
//            URI url = getClass().getResource("../../../../../views/unidadSupervisada/modulos").toURI();
////            LOG.info("url:" + url.getPath());
////            LOG.info("turl:" + path);
//            File aFile = new File(url.getPath());
//            String aux = Process(aFile, "../");
//            List<ModuloDTO> modulos = moduloService.getAllModulos();
//            LOG.info("cadena:" + aux);
//            if (modulos != null) {
//                for (int i = 0; i < modulos.size(); i++) {
//                    if (aux.contains(modulos.get(i).getRuta())) {
//                        aux = eliminarCadena(aux, modulos.get(i).getRuta());
//                    }
//                }
//            }
//          //  LOG.info("cadena:" + aux);
//            model.addAttribute("arbol", aux);
//            model.addAttribute("tipoSelect", tipoSelect);
//        } catch (Exception ex) {
//            LOG.error("Error al inicio de TransporteController metodo abrirPopup ", ex);
//        }
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO_CARGA_RUTAS;
//    }
//
//    private String eliminarCadena(String cadena, String ruta) {
//        LOG.info("entro eliminar");
//        String cadenaEliminar = "<li id='" + ruta + "'>";
//        String[] aux = ruta.split("/");
//        String nombre = aux[aux.length - 1];
//        cadenaEliminar += nombre + "</li>";
//        LOG.info("cadenaEliminar" + cadenaEliminar);
//        cadena = cadena.replaceAll(cadenaEliminar, "");
//        return cadena;
//    }
//    //   static String padre="/";  
//    static int spc_count = -1;
//
//    static String Process(File aFile, String padre) {
//        spc_count++;
//        String spcs = "";
//        //System.out.println("spc_count:" + spc_count);
//       /* for (int i = 0; i < spc_count; i++) {
//         spcs += "/";
//          
//         }*/
//        //spcs+="["+spc_count+"]";
//        if (aFile.isFile()) {
//            //spcs += "[FILE]";
//            spcs += "<li id='" + padre + aFile.getName() + "'>";
//            spcs += aFile.getName();
//            spcs += "</li>";
//            // System.out.println(spcs + "[FILE] " + aFile.getName());
//        } else if (aFile.isDirectory()) {
//            spcs += "<li id='" + padre + aFile.getName() + "'  class='folder'>";
//            spcs += aFile.getName();
//            spcs += "<ul>";
//            // System.out.println(spcs + "[DIR] " + aFile.getName());
//            File[] listOfFiles = aFile.listFiles();
//            if (listOfFiles != null) {
//
//                for (int i = 0; i < listOfFiles.length; i++) {
//
//                    spcs += Process(listOfFiles[i], padre + aFile.getName() + "/");
//
//                }
//                spcs += "</ul>";
//                //spcs +="</li>";
//            } else {
////                System.out.println(spcs + " [ACCESS DENIED]");
//            }
//        }
//
//        spc_count--;
//        return spcs;
//    }
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    public @ResponseBody
//    Map<String, Object> create(ModuloDTO moduloDTO, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//        Map<String, Object> salida = new HashMap<String, Object>();
//        try {
//            UsuarioDTO usuarioDTO = new UsuarioDTO();
//            usuarioDTO.setCodigo("13");
//            usuarioDTO.setTerminal("dfdf");
//            moduloDTO.setActivo("SI");
//            salida = moduloService.crearModulo(moduloDTO, usuarioDTO);
//
//        } catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//            salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//        }
//        return salida;
//    }
//
//    @RequestMapping(value = "/irEditar", method = RequestMethod.GET)
//    public String irEdit(@ModelAttribute("idModulo") Long idModulo, Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /irEditar");
//        FiltroModulo filtro = new FiltroModulo();
//        filtro.setIdModulo(idModulo);
//        ModuloDTO modulo = moduloService.obtenerModulo(filtro);
//        if (modulo == null) {
//            return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO;
//        }
//        model.addAttribute("m", modulo);
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO_EDITAR;
//    }
//
//    @RequestMapping(value = "/irDetalles", method = RequestMethod.GET)
//    public String irDetail(@ModelAttribute("idModulo") Long idModulo, Model model, HttpSession sesion) {
//        LOG.info("procesando GET para RequestMapping /irEditar");
//        FiltroModulo filtro = new FiltroModulo();
//        filtro.setIdModulo(idModulo);
//
//        ModuloDTO modulo = moduloService.obtenerModulo(filtro);
//        if (modulo == null) {
//            return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO;
//        }
//        model.addAttribute("m", modulo);
//
//        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_MODULO_DETALLE;
//    }
//
//    @RequestMapping(value = "/edit", method = RequestMethod.POST)
//    public @ResponseBody
//    Map<String, Object> edit(ModuloDTO moduloDTO, HttpServletRequest request,
//            HttpSession sesion, Model model) {
//        Map<String, Object> salida = new HashMap<String, Object>();
//        try {
//            UsuarioDTO usuarioDTO = new UsuarioDTO();
//
//            usuarioDTO.setCodigo("13");//TODO a eliminar
//            usuarioDTO.setTerminal("12212..22");
//            if (moduloDTO.getActivo() == null) {
//                moduloDTO.setActivo(Constantes.CONSTANTE_NEGACION);
//            }
//            salida = moduloService.editarModulo(moduloDTO, usuarioDTO);
//
//        } catch (Exception e) {
//            LOG.error(e.getMessage(), e);
//            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//            salida.put(ConstantesWeb.VV_MENSAJE, e.getMessage());
//        }
//        return salida;
//    }
}
