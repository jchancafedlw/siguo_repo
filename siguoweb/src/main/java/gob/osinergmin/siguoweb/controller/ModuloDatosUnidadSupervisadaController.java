package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PuntoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;

import java.util.ArrayList;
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
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller("moduloDatosUnidadSupervisadaController")
@RequestMapping("/moduloDatosUnidadSupervisada")
public class ModuloDatosUnidadSupervisadaController {

    private static final Logger log = LoggerFactory.getLogger(ModuloDatosUnidadSupervisadaController.class);

    @Inject
    private UnidadSupervisadaService unidadSupervisadaService;

    @Inject
    private MaestroColumnaService maestroColumnaService;

    /**
     * Devuelve la lista de direcciones de la Unidad Supervisada de sesion
     * @param sesion Sesion Http
     * @return Lista de DireccionUnidadSupDTOView en sesion
     */
    @SuppressWarnings("unchecked")
    private List<DireccionUnidadSupervisadaViewDTO> getListDireccionUnidadSupervisadaViewDTO(HttpSession sesion) {
		log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - getListDireccionUnidadSupDTOView --");
		return (List<DireccionUnidadSupervisadaViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA);
    }

    /**
     * Asigna la lista de direccion de la unidad supervisada en sesion
     * @param sesion
     * @param listaDirecciones
     */
    private void setListDireccionUnidadSupervisadaViewDTO(HttpSession sesion, List<DireccionUnidadSupervisadaViewDTO> listaDirecciones) {
    	sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDirecciones);
    }

    /**
     * Devuelve una Direccion existente de la Unidad Supervisada
     * @param sesion
     * @param idDireccionUnidadSupervisada
     * @return
     */
    private DireccionUnidadSupervisadaViewDTO getDireccionUnidadSupervisada(HttpSession sesion, Long idDireccionUnidadSupervisada) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - getDireccionUnidadSup --");
	DireccionUnidadSupervisadaViewDTO direccionUnidadSupervidad = null;
	List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada = getListDireccionUnidadSupervisadaViewDTO(sesion);
	if (listaDireccionUnidadSupervisada != null) {
	    for (DireccionUnidadSupervisadaViewDTO direccionUnidadSupDTO : listaDireccionUnidadSupervisada) {
		if (direccionUnidadSupDTO.getIdDireccion().equals(idDireccionUnidadSupervisada)) {
		    direccionUnidadSupervidad = direccionUnidadSupDTO;
		}
	    }
	}
	return direccionUnidadSupervidad;
    }
    
    private Long getIdUnidadSupervisada(HttpSession sesion) {
	Long idUnidadSupervisada =  (Long) sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA);
//	if(idUnidadSupervisada == null){
//	    idUnidadSupervisada = 1L;
//	}
	return idUnidadSupervisada;
    }
    
    private Long getIdEmpresaSupervisada(HttpSession sesion) {
	
	Long idEmpresaSupervisada = null;
	List<EmpresaSupViewDTO> listaEmpresaSupView = (List<EmpresaSupViewDTO>)sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
	if(listaEmpresaSupView != null && !listaEmpresaSupView.isEmpty()){
	    idEmpresaSupervisada = listaEmpresaSupView.get(0).getIdEmpresaSupervisada();
	}
//	else{
//	    idEmpresaSupervisada = 1L;
//	}
	return idEmpresaSupervisada;
    }

    private UsuarioViewDTO getUsuario(HttpSession sesion) {
	UsuarioViewDTO usuarioView = (UsuarioViewDTO) sesion.getAttribute(Constantes.SESION_USUARIO);
	return usuarioView;
    }
    
    /**
     * Redirige al controllador DialogCreacionDetalleEdicionDireccionController en modo de Detalle
     * @param idDireccionUnidadSupervisada
     * @param sesion
     * @param model
     * @param session
     * @param redirectAttributes
     * @return
     */
    @RequestMapping(value = "/openDialogNuevaDireccionUnidad", method = RequestMethod.GET)
    public String openDialogNuevaDireccionUnidad(String tipoActividad, HttpSession sesion, Model model, HttpSession session,
	    final RedirectAttributes redirectAttributes) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - openDialogNuevaDireccionUnidad");
	try {
	    String dominio = "";
	    if (tipoActividad.equals("LOCAL")) {
		dominio = "TIPODIRLOCAL";
	    } else if (tipoActividad.equals("TRANSPORTE")) {
		dominio = "TIPODIRTRANS";
	    }
	    List<MaestroColumnaViewDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(dominio);
	    redirectAttributes.addFlashAttribute("listaTiposDireccion", listaTiposDireccion);

	    // List<MaestroColumnaViewDTO> listaTiposDireccion = getListaTipoDireccionUnidadSupervisada();
	    // redirectAttributes.addFlashAttribute("listaTiposDireccion", listaTiposDireccion);

	    redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaDireccionUnidad");
	    redirectAttributes.addFlashAttribute("tituloDialog", "Nueva Dirección Unidad");
	    redirectAttributes.addFlashAttribute("listenerJS", "mantenimientoUnidad.listenerDlgNuevaDireccionUnidad()");
	    redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_UNIDAD);
	} catch (Exception e) {
	    e.printStackTrace();
	}
	return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initCreacion";
    }

    /**
     * Redirige al controllador DialogCreacionDetalleEdicionDireccionController en modo de Edicion
     * @param idDireccionUnidadSupervisada
     * @param sesion
     * @param model
     * @param session
     * @param redirectAttributes
     * @return
     */
    @RequestMapping(value = "/openDialogEdicionDireccionUnidad", method = RequestMethod.GET)
    public String openDialogEdicionDireccionUnidad(Long idDireccionUnidadSupervisada, String tipoActividad, HttpSession sesion, Model model,
	    HttpSession session, final RedirectAttributes redirectAttributes) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - openDialogEdicionDireccionUnidad --");
	log.info("-- idDireccionUnidadSupervisada = " + idDireccionUnidadSupervisada);
	try {
	    DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisada = getDireccionUnidadSupervisada(sesion, idDireccionUnidadSupervisada);
	    // Long idActividad = (Long) sesion.getAttribute("idActividad");
	    String dominio = "";
	    if (tipoActividad.equals("LOCAL")) {
		dominio = "TIPODIRLOCAL";
	    } else if (tipoActividad.equals("TRANSPORTE")) {
		dominio = "TIPODIRTRANS";
	    }
	    List<MaestroColumnaViewDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(dominio);
	    redirectAttributes.addFlashAttribute("listaTiposDireccion", listaTiposDireccion);
	    redirectAttributes.addFlashAttribute(Constantes.SESION_DIRECCION, direccionUnidadSupervisada);
	    redirectAttributes.addFlashAttribute("idDialog", "dlgEdicionDireccionUnidad");
	    redirectAttributes.addFlashAttribute("tituloDialog", "Editar Dirección Unidad");
	    redirectAttributes.addFlashAttribute("listenerJS", "mantenimientoUnidad.listenerDlgEdicionDireccionUnidad()");
	    redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_UNIDAD);
	} catch (Exception e) {
	    e.printStackTrace();
	}
	return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initEdicion";
    }

    /**
     * Redirige al controllador DialogCreacionDetalleEdicionDireccionController en modo de Detalle
     * @param idDireccionUnidadSupervisada
     * @param sesion
     * @param model
     * @param session
     * @param redirectAttributes
     * @return
     */
    @RequestMapping(value = "/openDialogDetalleDireccionUnidad", method = RequestMethod.GET)
    public String openDialogDetalleDireccionUnidad(Long idDireccionUnidadSupervisada, String tipoActividad, HttpSession sesion, Model model,
	    HttpSession session, final RedirectAttributes redirectAttributes) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - openDialogDetalleDireccionUnidad --");
	try {
	    DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisada = getDireccionUnidadSupervisada(sesion, idDireccionUnidadSupervisada);
	    String dominio = "";
	    if (tipoActividad.equals("LOCAL")) {
		dominio = "TIPODIRLOCAL";
	    } else if (tipoActividad.equals("TRANSPORTE")) {
		dominio = "TIPODIRTRANS";
	    }
	    List<MaestroColumnaViewDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(dominio);
	    redirectAttributes.addFlashAttribute("listaTiposDireccion", listaTiposDireccion);
	    redirectAttributes.addFlashAttribute(Constantes.SESION_DIRECCION, direccionUnidadSupervisada);
	    redirectAttributes.addFlashAttribute("idDialog", "dlgDetalleDireccionUnidad");
	    redirectAttributes.addFlashAttribute("tituloDialog", "Detalle Dirección Unidad");
	    redirectAttributes.addFlashAttribute("listenerJS", "listenerDlgDetalleDireccionUnidad()");
	} catch (Exception e) {
	    e.printStackTrace();
	}
	return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initDetalle";
    }

    //Nuevo
    @RequestMapping ( value = "/openDialogNuevaCoordenadaUnidad" , method = RequestMethod.GET )
	public String openDialogNuevaCoordenadaUnidad(Long idDireccionUnidadSupervisada, HttpSession sesion, Model model, HttpSession session, 
		final RedirectAttributes redirectAttributes) {
	    log.info("-- openDialogNuevaCoordenadaUnidad --");
	    
	    redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaCoordenadaDireccionUnidad");
	    redirectAttributes.addFlashAttribute("tituloDialog", "Nueva Coordenada");
	    redirectAttributes.addFlashAttribute("listenerJS", "mantenimientoUnidad.listenerDlgNuevaCoordenadaDireccionUnidad()");
	    redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, "");
	    redirectAttributes.addFlashAttribute("indice",new Integer(idDireccionUnidadSupervisada.toString()));
	    return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initCreacionCoordenada"; 		
    }
    
    //Nuevo
    @RequestMapping(value = "/crearCoordenadaDireccionUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearCoordenadaDireccionUnidad(String idUnidadSupervisada, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("procesando GET para RequestMapping /crearCoordenadaDireccionEmpresa");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada = getListDireccionUnidadSupervisadaViewDTO(sesion);
	    CoordenadaViewDTO coordenadaView = (CoordenadaViewDTO) sesion.getAttribute(Constantes.SESION_COORDENADA);
	    sesion.removeAttribute(Constantes.SESION_COORDENADA);
	    Integer idDireccion = coordenadaView.getIndexDireccion();
	    DireccionUnidadSupervisadaViewDTO direccionUnidadSup = getDireccionUnidadSupervisada(sesion, new Long(idDireccion.toString()));
	    int indice = listaDireccionUnidadSupervisada.indexOf(direccionUnidadSup);
	    direccionUnidadSup.agregarCoordenada(coordenadaView);
	    listaDireccionUnidadSupervisada.set(indice, direccionUnidadSup);
	    setListDireccionUnidadSupervisadaViewDTO(sesion, listaDireccionUnidadSupervisada);
	    
	    if(!idUnidadSupervisada.isEmpty()){
		coordenadaView.setIdDireccionUniSup(new Long(idDireccion));
		UsuarioViewDTO usuarioView = getUsuario(sesion);
		unidadSupervisadaService.guardarCoordenada(coordenadaView, usuarioView);    
	    }
	    map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }
    
    /**
     * Obtiene el contenido del Dialog creacionDetalleEdicion en modo de Edicion
     * @param idDireccionUnidadSupervisada
     * @param sesion
     * @param model
     * @param session
     * @param redirectAttributes
     * @return
     */
    @RequestMapping(value = "/openDialogEdicionCoordenadaUnidad", method = RequestMethod.GET)
    public String openDialogEdicionCoordenadaUnidad(Long idDireccionUnidadSupervisada, HttpSession sesion, Model model, HttpSession session,
	    final RedirectAttributes redirectAttributes) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - openDialogEdicionCoordenadaUnidad --");
	log.info("-- openDialogEdicionCoordenadaUnidad --");
	
	DireccionUnidadSupervisadaViewDTO direccionUnidadSup = getDireccionUnidadSupervisada(sesion, idDireccionUnidadSupervisada);
	PuntoViewDTO puntoDTO = new PuntoViewDTO();
	log.info("-- direccionUnidadSup.isTieneCoordenada = " + direccionUnidadSup.isTieneCoordenada());
	if (direccionUnidadSup.isTieneCoordenada()) {
	    puntoDTO = direccionUnidadSup.getListaCoordenadas().get(0).getListaPuntos().get(0);
	}
	redirectAttributes.addFlashAttribute("punto", puntoDTO);
	redirectAttributes.addFlashAttribute("idDialog", "dlgEdicionCoordenadaDireccionUnidad");
	redirectAttributes.addFlashAttribute("tituloDialog", "Editar Coordenada");
	redirectAttributes.addFlashAttribute("listenerJS", "mantenimientoUnidad.listenerDlgEdicionCoordenadaDireccionUnidad()");
	redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, "");
	redirectAttributes.addFlashAttribute("indice",idDireccionUnidadSupervisada);
	return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initEdicionCoordenada"; 
    }
    
    /**
     * @param request
     * @param sesion
     * @param model
     * @param coordenadaX
     * @param coordenadaY
     * @param idDireccionUnidadSupervisada
     * @return
     */
    @RequestMapping(value = "/editarCoordenadasDireccionUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarCoordenadasDireccionUnidad(HttpServletRequest request, HttpSession sesion, Model model, String idUnidadSupervisada) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - editarCoordenadasDireccionEmpresa");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada = getListDireccionUnidadSupervisadaViewDTO(sesion);
	    CoordenadaViewDTO coordenadaView = (CoordenadaViewDTO) sesion.getAttribute(Constantes.SESION_COORDENADA);
	    sesion.removeAttribute(Constantes.SESION_COORDENADA);
	    Integer idDireccion = coordenadaView.getIndexDireccion();
	    DireccionUnidadSupervisadaViewDTO direccionUnidadSup = getDireccionUnidadSupervisada(sesion, new Long(idDireccion.toString()));
	    int indice = listaDireccionUnidadSupervisada.indexOf(direccionUnidadSup);
	    direccionUnidadSup.agregarCoordenada(coordenadaView);
	    listaDireccionUnidadSupervisada.set(indice, direccionUnidadSup);
	    setListDireccionUnidadSupervisadaViewDTO(sesion, listaDireccionUnidadSupervisada);
	    
	    if(!idUnidadSupervisada.isEmpty()){
		UsuarioViewDTO usuarioView = getUsuario(sesion);
		unidadSupervisadaService.actualizarCoordenada(coordenadaView, usuarioView);
	    }
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    /**
     * Obtiene el contenido del Dialog creacionDetalleEdicion en modo de Detalle
     * @param idDireccionUnidadSupervisada
     * @param sesion
     * @param model
     * @param session
     * @param redirectAttributes
     * @return
     */
    @RequestMapping(value = "/openDialogDetalleCoordenadaUnidad", method = RequestMethod.GET)
    public String openDialogDetalleCoordenadaUnidad(Long idDireccionUnidadSupervisada, HttpSession sesion, Model model, HttpSession session,
	    final RedirectAttributes redirectAttributes) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - openDialogDetalleCoordenadaUnidad --");

	DireccionUnidadSupervisadaViewDTO direccionUnidadSup = getDireccionUnidadSupervisada(sesion, idDireccionUnidadSupervisada);
	PuntoViewDTO puntoDTO = new PuntoViewDTO();
	if (direccionUnidadSup.isTieneCoordenada())
	    puntoDTO = direccionUnidadSup.getListaCoordenadas().get(0).getListaPuntos().get(0);
	model.addAttribute("idDialog", "dlgDetalleCoordenadaDireccionUnidad");
	model.addAttribute("claseDialog", "dialogDetalle");
	model.addAttribute("tituloDialog", "Detalle Coordenada");
	model.addAttribute("punto", puntoDTO);
	return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
    }

    /**
     * @param request
     * @param sesion
     * @param model
     * @return
     */
    @RequestMapping(value = "/crearDireccionUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearDireccionUnidad(String idUnidadSupervisada, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("-- procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - crearDireccionUnidad --");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    DireccionUnidadSupervisadaViewDTO direccion = (DireccionUnidadSupervisadaViewDTO) sesion.getAttribute(Constantes.SESION_DIRECCION);
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada = getListDireccionUnidadSupervisadaViewDTO(sesion);
	    if(idUnidadSupervisada.isEmpty()){
		direccion.setIdDireccion(new Long((listaDireccionUnidadSupervisada.size() + 1) * -1));
	    }else{
		UsuarioViewDTO usuarioView = getUsuario(sesion);
		direccion.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
		Long idDireccion = unidadSupervisadaService.guardarDireccionUnidadUsupervisada(direccion, usuarioView);
		direccion.setIdDireccion(idDireccion);
	    }
	    listaDireccionUnidadSupervisada.add(direccion);
	    setListDireccionUnidadSupervisadaViewDTO(sesion, listaDireccionUnidadSupervisada);
	    sesion.removeAttribute(Constantes.SESION_DIRECCION);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    /**
     * @param request
     * @param sesion
     * @param model
     * @return
     */
    @RequestMapping(value = "/editarDireccionUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarDireccionUnidad(String idUnidadSupervisada, HttpServletRequest request, HttpSession sesion, Model model) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - editarDireccionUnidad");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    DireccionUnidadSupervisadaViewDTO direccion = (DireccionUnidadSupervisadaViewDTO) sesion.getAttribute(Constantes.SESION_DIRECCION);
	    sesion.removeAttribute(Constantes.SESION_DIRECCION);
	    if(!idUnidadSupervisada.isEmpty() ){
		direccion.setIdUnidadSupervisada(new Long(idUnidadSupervisada));
		log.info("-- idDireccionUnidadSupervisada a editar = " + direccion.getIdDireccion());
		UsuarioViewDTO usuarioView = getUsuario(sesion);
		unidadSupervisadaService.actualizarDireccionUnidadUsupervisada(direccion, usuarioView);
	    }else{
		//DireccionUnidadSupervisadaViewDTO direccionModificada = getDireccionUnidadSupervisada(sesion.);
		int indice = 0;
		boolean encontrado = false;
		List<DireccionUnidadSupervisadaViewDTO> lista = getListDireccionUnidadSupervisadaViewDTO(sesion);
		for (DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO : lista) {
		    
		    if(direccionUnidadSupervisadaViewDTO.getIdDireccion().equals(new Long(direccion.getIdDireccion()))){
			encontrado=true;
			break;
		    }
		    indice++;
		}
		if(encontrado)
		{
		    lista.set(indice, direccion);
		}
	    }
	    
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    /**
     * @param idDireccionUnidadSupervisada
     * @param sesion
     * @param model
     * @param session
     * @return
     */
    @RequestMapping(value = "/eliminarDireccionUnidad", method = RequestMethod.POST)
    public @ResponseBody
    Map<String, Object> eliminarDireccionUnidad(Long idDireccionUnidadSupervisada, HttpSession sesion, Model model, HttpSession session) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - eliminarDireccionUnidad");

	Map<String, Object> map = new HashMap<String, Object>();
	try{
	    UsuarioViewDTO usuarioView = getUsuario(sesion);
	    log.info("-- idDireccionUnidadSupervisada a editar = " + idDireccionUnidadSupervisada);
	    if(idDireccionUnidadSupervisada > 0){
		unidadSupervisadaService.eliminarDireccionUnidadSupervisada(idDireccionUnidadSupervisada, usuarioView);
	    }else{
		DireccionUnidadSupervisadaViewDTO direccion = getDireccionUnidadSupervisada(sesion, idDireccionUnidadSupervisada);
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView =  getListDireccionUnidadSupervisadaViewDTO(sesion);
		listaDireccionUnidadSupervisadaView.remove(direccion);
		setListDireccionUnidadSupervisadaViewDTO(sesion, listaDireccionUnidadSupervisadaView);
	    }
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	}catch(Exception e){
	    log.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }


    /**
     * @param rows
     * @param page
     * @param sidx
     * @param sord
     * @param session
     * @return
     */
    @RequestMapping(value = "/findDireccionesUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> findDireccionesUnidad(int rows, int page, String sidx, String sord, HttpSession session) {
	log.info("procesando GET para RequestMapping /ModuloDatosUnidadSupervisadaController - findDireccionesUnidad");
	Map<String, Object> map = new HashMap<String, Object>();
	/*
	 * UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");
	 */
	if (true) {// user != null) {
	    try {
		log.info("buscando direcciones de unidad con filtros: " +
			"rows = " + rows + ", " +
			"page = " + page + ", " +
			"sidx = " + sidx + ", " +
			"sord = " + sord);

		List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidadSupervisada = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
		if (getIdUnidadSupervisada(session) != null) {
		    Long idUnidadSupervisada = getIdUnidadSupervisada(session);
		    listaDireccionesUnidadSupervisada = unidadSupervisadaService.obtenerDireccionUnidadSupervisada(idUnidadSupervisada);
		    setListDireccionUnidadSupervisadaViewDTO(session, listaDireccionesUnidadSupervisada);
		}else{
		    listaDireccionesUnidadSupervisada = getListDireccionUnidadSupervisadaViewDTO(session);
		}
		Long contador = new Long(listaDireccionesUnidadSupervisada.size());
		int indiceInicial = (page - 1) * rows;
		int indiceFinal = indiceInicial + rows;
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidadSupervisadaPaginada = listaDireccionesUnidadSupervisada.subList(
			indiceInicial,
			indiceFinal > listaDireccionesUnidadSupervisada.size() ? listaDireccionesUnidadSupervisada.size() : indiceFinal);
		Long numeroFilas = (contador / rows);
		if ((contador % rows) > 0) {
		    numeroFilas = numeroFilas + 1L;
		}
		map.put("total", numeroFilas);
		map.put("pagina", page);
		map.put("registros", contador);
		map.put("filas", listaDireccionesUnidadSupervisadaPaginada);

	    } catch (Exception e) {
		e.printStackTrace();
		log.error(e.getMessage(), e);
	    }
	}
	return map;
    }

    /**
     * @param guardarDatosUnidad
     * @param sesion
     * @param model
     * @param session
     * @return
     */
    @RequestMapping(value = "/guardarDatosUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> guardarDatosUnidad(UnidadSupervisadaViewDTO unidadSupervisada, HttpSession sesion, Model model) {
	log.info("-- guardarDatosUnidad --");
	boolean validacionDireccion = false;
	Map<String, Object> map = new HashMap<String, Object>();
	List<DireccionUnidadSupervisadaViewDTO> listaDireccionesUnidadSupervisada = getListDireccionUnidadSupervisadaViewDTO(sesion);
	
	ActividadConfiguracionDTO actividadConfiguracion = (ActividadConfiguracionDTO) sesion.getAttribute(Constantes.SESION_ACTIVIDAD_CONFIGURACION);
	if (actividadConfiguracion.getTieneDireccion()) {
	    if (actividadConfiguracion.getGuardarDireccion()) {
		if (!CollectionUtils.isEmpty(listaDireccionesUnidadSupervisada) && listaDireccionesUnidadSupervisada.size() >= 1) {
		    validacionDireccion = true;
		}
	    }else{
		validacionDireccion = true;
	    }
	} else {
	    listaDireccionesUnidadSupervisada = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
	    validacionDireccion = true;
	}
	////////////////
//	if (actividadConfiguracion.getGuardarDireccion()){
//	    if (!CollectionUtils.isEmpty(listaDireccionesUnidadSupervisada) && listaDireccionesUnidadSupervisada.size() >= 1){
//		validacionDireccion = true;
//	    }
//	}else{
//	    listaDireccionesUnidadSupervisada = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
//	    validacionDireccion = true;
//	}
	if(validacionDireccion){
	    try{
		Long idEmpresaSupervisada = getIdEmpresaSupervisada(sesion);
                //////////////////////////////////////////////////////////////////////////////
                unidadSupervisada.setIdEtapa(new Long(1)); // Etapa Pre-Operativa
                unidadSupervisada.setIdEmpresaSupervisada(idEmpresaSupervisada);
                //////////////////////////////////////////////////////////////////////////////
                UsuarioViewDTO usuarioView = getUsuario(sesion);
                log.info("-- unidadSupervisada.getIdUnidadSupervisada = "+unidadSupervisada.getIdUnidadSupervisada());
                if(unidadSupervisada.getIdUnidadSupervisada() == null){
                    unidadSupervisadaService.guardarUnidadSupervisada(unidadSupervisada, listaDireccionesUnidadSupervisada, usuarioView);    
                }else{
                    unidadSupervisadaService.actualizarUnidadSupervisada(unidadSupervisada, usuarioView);
                }
                map.put("codigoOsinergmin", unidadSupervisada.getCodigoOsinergmin());
                map.put("idUnidadSupervisada", unidadSupervisada.getIdUnidadSupervisada());
                map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
                /////
                sesion.setAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, unidadSupervisada.getIdUnidadSupervisada());
	    }catch(Exception e){
		e.printStackTrace();
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		map.put("error", "No se puedo guardar la Unidad Supervisada");
	    }
	}else{
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    map.put("error", "Dirección principal requerida");
	}
	return map;
    }

}
