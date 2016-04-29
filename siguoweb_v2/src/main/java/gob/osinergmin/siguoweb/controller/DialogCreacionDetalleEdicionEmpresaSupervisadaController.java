package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.EmpresaSupervisadaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion")
public class DialogCreacionDetalleEdicionEmpresaSupervisadaController {
	
	private static final Logger LOG = LoggerFactory.getLogger(DialogCreacionDetalleEdicionEmpresaSupervisadaController.class);
	
	@Inject
    private MaestroColumnaService maestroColumnaService;
	@Inject
	private EmpresaSupervisadaService empresaService;
	@Value("${empresa.supervisada.tipo.documento.codigo.ruc}")
	private String codigoRUC;
	
	/**
	 * Deveelve el usuario en sesion 
	 * @param session Sesion Http
	 * @return UsuarioViewDTO de sesion
	 */
	private UsuarioViewDTO getUsuario(HttpSession session){
		return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
	}
	
	@RequestMapping(value = "/initCreacion", method = RequestMethod.GET)
	public String initCreacion(String fuente, Model model, HttpServletRequest request,	HttpSession session) {
		try {
			LOG.info("inicio initCreacion");
			List<MaestroColumnaViewDTO> listaTiposIdentificacion = new ArrayList<MaestroColumnaViewDTO>();
			//solo creacion manual retirar ruc			
//			List<MaestroColumnaDTO> listaTiposIdentificacion = getListaTiposPersona();//maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
			EmpresaSupViewDTO empresa = new EmpresaSupViewDTO();
//			empresa.getEmpresa().setTipoEmpresa(Constantes.ID_TIPO_PERSONA_JURIDICA);
//			empresa.getEmpresa().setTipoIdentificacion(Constantes.ID_TIPO_IDENTIFICACION_RUC);
			//si es manual solo personas naturales			
			if(Constantes.TIPO_ORIGEN_MANUAL.equals(fuente)){
				empresa.setNaturaleza(Constantes.CODIGO_CORTO_PERSONA_NATURAL);
				empresa.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_NATURAL);
				listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
				int index=0;
				boolean borrar = false;
				for(MaestroColumnaViewDTO columna : listaTiposIdentificacion){
					if(codigoRUC.equals(columna.getCodigo())){
						borrar = true;
						break; 
					}
					index ++;
				}
				if(borrar)
					listaTiposIdentificacion.remove(index);
			}
//			model.addAttribute("listaTiposPersona", listaTiposPersona);
			//model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
			model.addAttribute(Constantes.SESION_EMPRESA_SUPERVISADA, empresa);
			model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
//			model.addAttribute("tituloDialog", "Nueva Empresa");
			model.addAttribute("claseDialog", "dialogNuevo");
			LOG.info("fin initCreacion");
		} catch (MaestroColumnaException e) {
			e.printStackTrace();
		}
		return "mantenimientos/empresaSupervisada/dialog/creacionDetalleEdicion";
	}
	
	
	
	@RequestMapping(value = "/initDetalle", method = RequestMethod.GET)
	public String initDetalle(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
//			List<MaestroColumnaViewDTO> listaTiposPersona = getListaTiposPersona(); //new ArrayList<MaestroColumnaDTO>(); //maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_PERSONA);									
			model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
//			model.addAttribute("listaTiposPersona", listaTiposPersona);
//			model.addAttribute("tituloDialog", "Detalle Empresa");
			model.addAttribute("claseDialog", "dialogDetalle");
			
		} catch (MaestroColumnaException e) {
			e.printStackTrace();
		}
		return "mantenimientos/empresaSupervisada/dialog/creacionDetalleEdicion";
	}
	
	@RequestMapping(value = "/initEdicion", method = RequestMethod.GET)
	public String initEdicion(String fuente, Model model, HttpServletRequest request,	HttpSession session) {
		try {
			List<MaestroColumnaViewDTO> listaTiposIdentificacion = new ArrayList<MaestroColumnaViewDTO>();//maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
			//por el momento solo editar personas naturales
			if(Constantes.TIPO_ORIGEN_MANUAL.equals(fuente)){
//				listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_DOCUMENTO_NATURAL);
				listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
				int index=0;
				boolean borrar = false;
				for(MaestroColumnaViewDTO columna : listaTiposIdentificacion){
					if(codigoRUC.equals(columna.getCodigo())){
						borrar = true;
						break; 
					}
					index ++;
				}
				if(borrar)
					listaTiposIdentificacion.remove(index);
			}		
//			List<MaestroColumnaDTO> listaTiposPersona = getListaTiposPersona();// maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_PERSONA);			
//			if("M".equals(fuente)){
//				empresa.setNaturaleza(Constantes.CODIGO_CORTO_PERSONA_NATURAL);
//				empresa.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_NATURAL);
//				listaTiposIdentificacion = maestroColumnaService.buscarTodos("TIPO_DOC_NATURAL");
//			}
			model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
//			model.addAttribute("listaTiposPersona", listaTiposPersona);
//			model.addAttribute("tituloDialog", "Editar Empresa");
			model.addAttribute("claseDialog", "dialogEditar");
			
		} catch (MaestroColumnaException e) {
			e.printStackTrace();
		}
		return "mantenimientos/empresaSupervisada/dialog/creacionDetalleEdicion";
	}
	
	
	/**
	 * Crea la empresa supervisada y la guarda en sesion
	 * @param empresaSupervisada Empresa supervisada
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/crearEmpresaSupervisada", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearEmpresaSupervisada(EmpresaSupViewDTO empresaSupervisada, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /crearEmpresaSupervisada");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			if(Constantes.CODIGO_CORTO_PERSONA_JURIDICA.equals(empresaSupervisada.getNaturaleza())){
				empresaSupervisada.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_JURIDICA);
			}else{
				empresaSupervisada.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_NATURAL);
			}
			empresaSupervisada.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			if(empresaSupervisada.getCiiuPrincipal()!=null && empresaSupervisada.getCiiuPrincipal().getIdMaestroColumna()==null){
				empresaSupervisada.setCiiuPrincipal(null);
			}
			//por el momento solo se crean empresas manuales
			empresaSupervisada.setOrigenInformacion(Constantes.TIPO_ORIGEN_MANUAL);
			Long idEmpresa = empresaService.crearEmpresaSupervisada(empresaSupervisada, getUsuario(sesion));
			empresaSupervisada.setIdEmpresaSupervisada(idEmpresa);
			sesion.setAttribute(Constantes.SESION_EMPRESA_SUPERVISADA, empresaSupervisada);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
		} 	catch(EmpresaSupervisadaException e){
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, e.getTextoMensaje());
		}catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping(value = "/editarEmpresaSupervisada", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarEmpresaSupervisada(EmpresaSupViewDTO empresaSupervisada, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /editarEmpresaSupervisada");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			if(Constantes.CODIGO_CORTO_PERSONA_JURIDICA.equals(empresaSupervisada.getNaturaleza())){
				empresaSupervisada.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_JURIDICA);
			}else{
				empresaSupervisada.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_NATURAL);
			}
			//las ediciones no elminan
			empresaSupervisada.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			//por el momento solo se crean empresas manuales
			empresaSupervisada.setOrigenInformacion(Constantes.TIPO_ORIGEN_MANUAL);
			Long idEmpresa = empresaService.editarEmpresaSupervisada(empresaSupervisada, getUsuario(sesion));
			empresaSupervisada.setIdEmpresaSupervisada(idEmpresa);			
			sesion.setAttribute(Constantes.SESION_EMPRESA_SUPERVISADA, empresaSupervisada);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
}
