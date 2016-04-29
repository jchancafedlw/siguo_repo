package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.EmpresaContactoService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("dialogCreacionDetalleEdicionRepresentanteLegalController")
@RequestMapping("/mantenimiento/representanteLegal/dialog/creacionDetalleEdicion")
public class DialogCreacionDetalleEdicionRepresentanteLegalController {

    @Value("${representante.legal.tipo.contacto.dominio}")
    private String DOMINIO_TIPO_CONTACTO;
    @Value("${representante.legal.tipo.contacto.dominio.codigo.representante}")
    private String CODIGO_TIPO_CONTACTO_REPRESENTANTE;

    private static final Logger LOG = LoggerFactory.getLogger(DialogCreacionDetalleEdicionRepresentanteLegalController.class);

    @Inject
    private MaestroColumnaService maestroColumnaService;
    @Inject
    private EmpresaContactoService empresaContactoService;

    /**
     * Devuelve la lista de empresa supervisada de sesion
     * @param sesion Sesion Http
     * @return Lista de EmpresaSupervisadaDTOView en sesion
     */
    @SuppressWarnings("unchecked")
    private List<EmpresaSupViewDTO> getListEmpresaSupervisadaDTOView(HttpSession sesion) {
    	return (List<EmpresaSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
    }
    
    /**
	 * Devuelve la lista de representantes legales de empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de RepresentanteLegalDTOView en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<EmpresaContactoViewDTO> getListRepresentanteLegalDTOView(HttpSession sesion){
		return (List<EmpresaContactoViewDTO>)sesion.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
	}

    /**
     * Deveelve el usuario en sesion
     * @param session Sesion Http
     * @return UsuarioViewDTO de sesion
     */
    private UsuarioViewDTO getUsuario(HttpSession session) {
    	return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
    }

    @RequestMapping(value = "/initCreacion", method = RequestMethod.GET)
    public String initCreacion(Model model, HttpServletRequest request, HttpSession session) {
	try {
	    List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos("TIPO_DOCUMENTO");
	    List<MaestroColumnaViewDTO> listaNacionalidad = maestroColumnaService.buscarTodos(Constantes.DOMINIO_NACIONALIDAD);
	    EmpresaContactoViewDTO representante = new EmpresaContactoViewDTO();
	    model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
	    model.addAttribute("listaNacionalidad", listaNacionalidad);
	    model.addAttribute(Constantes.SESION_REPRESENTANTE_LEGAL, representante);
	    model.addAttribute("tituloDialog", "Nuevo Representante Legal");
	    model.addAttribute("claseDialog", "dialogNuevo");
	} catch (MaestroColumnaException e) {
	    e.printStackTrace();
	}
	return "mantenimientos/representantesLegales/dialog/creacionDetalleEdicion";
    }

    @RequestMapping(value = "/initDetalle", method = RequestMethod.GET)
    public String initDetalle(Model model, HttpServletRequest request, HttpSession session) {
	try {
	    List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos("TIPO_DOCUMENTO");
	    List<MaestroColumnaViewDTO> listaNacionalidad = maestroColumnaService.buscarTodos(Constantes.DOMINIO_NACIONALIDAD);
	    model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
	    model.addAttribute("listaNacionalidad", listaNacionalidad);
	    model.addAttribute("tituloDialog", "Detalle Representante Legal");
	    model.addAttribute("claseDialog", "dialogDetalle");
	} catch (MaestroColumnaException e) {
	    e.printStackTrace();
	}
	return "mantenimientos/representantesLegales/dialog/creacionDetalleEdicion";
    }

    @RequestMapping(value = "/initEdicion", method = RequestMethod.GET)
    public String initEdicion(Model model, HttpServletRequest request, HttpSession session) {
	try {
	    List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos("TIPO_DOCUMENTO");
	    List<MaestroColumnaViewDTO> listaNacionalidad = maestroColumnaService.buscarTodos(Constantes.DOMINIO_NACIONALIDAD);
	    model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
	    model.addAttribute("listaNacionalidad", listaNacionalidad);
	    model.addAttribute("tituloDialog", "Editar Representante Legal");
	    model.addAttribute("claseDialog", "dialogEditar");

	} catch (MaestroColumnaException e) {
	    e.printStackTrace();
	}
	return "mantenimientos/representantesLegales/dialog/creacionDetalleEdicion";
    }

    @RequestMapping(value = "/crearRepresentanteLegal", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearRepresentanteLegal(EmpresaContactoViewDTO representanteLegal, HttpServletRequest request, HttpSession sesion, Model model) {
	LOG.info("procesando GET para RequestMapping /crearRepresentanteLegal");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    // seteamos el tipo de contacto
	    MaestroColumnaViewDTO tipoContacto = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_CONTACTO, CODIGO_TIPO_CONTACTO_REPRESENTANTE);
	    representanteLegal.setTipoContacto(tipoContacto);
	    representanteLegal.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	    // obtener el id de empresa supervisada
	    List<EmpresaSupViewDTO> listaEmpresaSupView = getListEmpresaSupervisadaDTOView(sesion);
	    List<EmpresaContactoViewDTO> listaRepresentantesView = getListRepresentanteLegalDTOView(sesion);
	    int index = listaRepresentantesView!=null ? listaRepresentantesView.size() : 0;
	    representanteLegal.setIdEmpresaSupervisada(listaEmpresaSupView.get(0).getIdEmpresaSupervisada());
	    representanteLegal.setPrincipal(Constantes.CONSTANTE_BOOLEANO_FALSE);
	    // guardar el representnate legal en bd
	    Long idRepresentante = empresaContactoService.crearEmpresaContacto(representanteLegal, getUsuario(sesion));
	    representanteLegal.setIdEmpresaContacto(idRepresentante);
	    representanteLegal.setIndex(index);
	    sesion.setAttribute(Constantes.SESION_REPRESENTANTE_LEGAL, representanteLegal);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
	} catch (Exception e) {
	    LOG.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

    @RequestMapping(value = "/editarRepresentanteLegal", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarRepresentanteLegal(EmpresaContactoViewDTO representanteLegal, HttpServletRequest request, HttpSession sesion,
	    Model model) {
	LOG.info("procesando GET para RequestMapping /editarRepresentanteLegal");
	Map<String, Object> map = new HashMap<String, Object>();
	try {
	    MaestroColumnaViewDTO tipoContacto = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_CONTACTO, CODIGO_TIPO_CONTACTO_REPRESENTANTE);
	    representanteLegal.setTipoContacto(tipoContacto);
	    representanteLegal.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
	    // obtener el id de empresa supervisada
	    List<EmpresaSupViewDTO> listaEmpresaSupView = getListEmpresaSupervisadaDTOView(sesion);
	    representanteLegal.setIdEmpresaSupervisada(listaEmpresaSupView.get(0).getIdEmpresaSupervisada());
	    representanteLegal.setPrincipal(Constantes.CONSTANTE_BOOLEANO_FALSE);
	    // call editar
	    Long idRepresentante = empresaContactoService.editarEmpresaContacto(representanteLegal, getUsuario(sesion));
	    representanteLegal.setIdEmpresaContacto(idRepresentante);
	    sesion.setAttribute(Constantes.SESION_REPRESENTANTE_LEGAL, representanteLegal);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);

	} catch (Exception e) {
	    LOG.error(e.getMessage(), e);
	    map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	}
	return map;
    }

}
