/**
* Resumen		
* Objeto			: EmpresaBanderaController.java
* Descripción		: Clase Controller EmpresaBanderaController
* Fecha de Creación	: 08/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.controller;
import java.net.Inet4Address;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.EmpresaBanderaFilter;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidSupEmprBanderaFilter;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaBanderaDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidSupEmprBanderaDTO;
import gob.osinergmin.siguoweb.service.EmpresaBanderaService;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.UnidSupEmprBanderaService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

@Controller
@RequestMapping("/empresaBandera")
public class EmpresaBanderaController {
	private static final Logger log = LoggerFactory.getLogger(EmpresaBanderaController.class);
	
	@Inject
	private EmpresaBanderaService empresaBanderaService;
	
	@Inject
	private UnidSupEmprBanderaService unidSupEmprBanderaService;
	
	@Inject
	private UbigeoService ubigeoService;
	
	@Inject
	OrgaActiModuSeccService orgaActiModuSeccService;
	
	@RequestMapping(value = "/abrirEmpresaBandera", method = RequestMethod.GET)
	public String abrirEmpresaBandera(Long idUnidadSupervisada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirEmpresaBandera");
		try {			
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
			model.addAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
			model.addAttribute(Constantes.SESION_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ACTIVIDAD));
			
			ActividadViewDTO actividad=(ActividadViewDTO) sesion.getAttribute(Constantes.SESION_ACTIVIDAD);


			 List<PersonalModuloSeccionDTO> personalModuloList = null;
			 
			 Object obj = sesion.getAttribute("personalModuloList");
			 if (obj instanceof List) {
				 personalModuloList = (List<PersonalModuloSeccionDTO>) obj;
			 }
			 
			 
			if(actividad!=null && actividad.getCodigo()!=null){
				model.addAttribute("codigoActividadSesion", actividad.getCodigo());
			}			
			
			
			OrgaActiModuSeccFilter orgaActiModuSeccFilter = new OrgaActiModuSeccFilter();
			orgaActiModuSeccFilter.setIdActividad(actividad.getIdActividad());

			
		    List<OrgaActiModuSeccDTO> listaComponentes= orgaActiModuSeccService.listarModulosSeccion(orgaActiModuSeccFilter);
			
		    for (OrgaActiModuSeccDTO componente : listaComponentes) {
		        Long idModuloComp = componente.getIdModulo().getIdModulo();
		        Long idSeccionComp = componente.getIdSeccion().getIdSeccion();
		        String nomModuCom = componente.getIdModulo().getDescripcion();
		        String nomSeccCom = componente.getIdSeccion().getDescripcion();
		        
		        for (PersonalModuloSeccionDTO permiso : personalModuloList) {
		            Long idModuloPerm = permiso.getIdModulo();
		            Long idSeccionPerm = permiso.getIdSeccion();

		            if (idModuloComp.equals(idModuloPerm) && idSeccionComp.equals(idSeccionPerm)) {
		           
			            if(nomModuCom.equalsIgnoreCase("Datos de la Unidad Operativa")) {
			            	if(nomSeccCom.equalsIgnoreCase("Empresa Bandera")) {
				             String tipoPermiso = permiso.getTipoPermiso(); // "R", "W", etc.
				 			 model.addAttribute("tipoPermiso", tipoPermiso);

			            	}
			            }
		            } 	
		        }
		    }
		    
		} catch (Exception ex) {
			log.error("error ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_EMPRESA_BANDERA;
	}
	
	@RequestMapping(value = "/abrirMantenimientoEmpresaBandera", method = RequestMethod.GET)
	public String abrirMantenimientoEmpresaBandera(String accion, Long idEmpresaBandera, Long idUnidSupEmprBandera, Model model, HttpSession sesion){
		log.info("procesando GET para RequestMapping /abrirMantenimientoEmpresaBandera");
		try {			
			List<DepartamentoViewDTO> listaDepartamento = ubigeoService.obtenerDepartamentos();	
			model.addAttribute("listaDepartamentos", listaDepartamento);
			if(!accion.equals(Constantes.ACCION_NUEVO) && idEmpresaBandera!=null){
				EmpresaBanderaFilter filtro=new EmpresaBanderaFilter();
	            filtro.setIdEmpresaBandera(idEmpresaBandera);
	            List<EmpresaBanderaDTO> listaEmpresa=empresaBanderaService.findEmpresaBandera(filtro);
	            if(listaEmpresa!=null && listaEmpresa.size()!=0){
	            	EmpresaBanderaDTO empresaBanderaDTO=listaEmpresa.get(0);
	            	model.addAttribute("empresaBandera", empresaBanderaDTO);
	            }	            
			}
			model.addAttribute("idUnidSupEmprBanderaMant", idUnidSupEmprBandera);
			model.addAttribute("idEmpresaBanderaMant", idEmpresaBandera);
			model.addAttribute("accionEmpresaBandera", accion);
        	model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
		} catch (Exception ex) {
			log.error("error ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_EMPRESA_BANDERA;
	}
	
	@RequestMapping(value = "/listarEmpresaBandera", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarEmpresaBandera(EmpresaBanderaFilter filtro, String accion, int rows, int page, HttpSession session,HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /listarEmpresaBandera");
    	Map<String, Object> retorno = new HashMap<String, Object>();    	
		try {
			log.info("procesando POST para RequestMapping de /listarEmpresaBandera");
			//Validación
			if(filtro.getDepartamento()!=null && filtro.getDepartamento().getIdDepartamento().equals("")){filtro.setDepartamento(null);}
			if(filtro.getProvincia()!=null && filtro.getProvincia().getIdProvincia().equals("")){filtro.setProvincia(null);}
			if(filtro.getDistrito()!=null && filtro.getDistrito().getIdDistrito().equals("")){filtro.setDistrito(null);}
			if(filtro.getRuc()!=null && filtro.getRuc().equals("")){ filtro.setRuc(null); }
			if(filtro.getRzonScial()!=null && filtro.getRzonScial().equals("")){ filtro.setRzonScial(null); }
			if(accion.equals(Constantes.ACCION_NUEVO)){
				filtro.setFlagNotInIdUnidadSupervisada(true);
				filtro.setFlagFindQueryEmpresaBandera(true);
			} else {
				filtro.setFlagNotInIdUnidadSupervisada(false);
				filtro.setFlagFindQueryEmpresaBandera(true);
				filtro.setIdUnidadSupervisada(null);
			}
			
			List<EmpresaBanderaDTO> listaEmpresaBandera = new ArrayList<EmpresaBanderaDTO>();			
			listaEmpresaBandera=empresaBanderaService.findEmpresaBandera(filtro);
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaEmpresaBandera!=null && listaEmpresaBandera.size()!=0)
				contador = (long)listaEmpresaBandera.size();
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<EmpresaBanderaDTO> listaEmpresaPaginada = listaEmpresaBandera.subList(indiceInicial > listaEmpresaBandera.size() ? listaEmpresaBandera.size() : indiceInicial, indiceFinal > listaEmpresaBandera.size() ? listaEmpresaBandera.size() : indiceFinal);
			
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaEmpresaPaginada);
		} catch (Exception e) {
			log.error("error ", e);
		}
    	return retorno;
	}
	
	@RequestMapping(value = "/listarUnidSupEmprBandera", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarUnidSupEmprBandera(UnidSupEmprBanderaFilter filtro, int rows, int page, HttpSession session,HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /listarUnidSupEmprBandera");
    	Map<String, Object> retorno = new HashMap<String, Object>();    	
		try {
			log.info("procesando POST para RequestMapping de /listarUnidSupEmprBandera");
			List<UnidSupEmprBanderaDTO> listaUnidSupEmprBandera = new ArrayList<UnidSupEmprBanderaDTO>();			
			listaUnidSupEmprBandera=unidSupEmprBanderaService.findUnidSupeEmprBandera(filtro);
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaUnidSupEmprBandera!=null && listaUnidSupEmprBandera.size()!=0)
				contador = (long)listaUnidSupEmprBandera.size();
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<UnidSupEmprBanderaDTO> listaEmpresaPaginada = listaUnidSupEmprBandera.subList(indiceInicial > listaUnidSupEmprBandera.size() ? listaUnidSupEmprBandera.size() : indiceInicial, indiceFinal > listaUnidSupEmprBandera.size() ? listaUnidSupEmprBandera.size() : indiceFinal);
			
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaEmpresaPaginada);
		} catch (Exception e) {
			log.error("error ", e);
		}
    	return retorno;
	}
	
	@RequestMapping(value = "/guardarEmpresaBandera", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarEmpresaBandera(EmpresaBanderaDTO empresaBanderaDTO, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /guardarEmpresaBandera");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            empresaBanderaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
            empresaBanderaDTO=empresaBanderaService.guardarEmpresaBandera(empresaBanderaDTO, usuarioDTO);
            retorno.put("empresaBandera", empresaBanderaDTO);
        	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
        } catch (Exception e) {
            log.error("Error en guardarEmpresaBandera ",e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
        }
        return retorno;
    }
	
	@RequestMapping(value = "/actualizarEmpresaBandera", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> actualizarEmpresaBandera(UnidSupEmprBanderaDTO unidSupEmprBanderaDTO, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /actualizarEmpresaBandera");
        Map<String, Object> retorno = new HashMap<String, Object>();        
        try {
        	String mensaje="";
        	
        	UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            if(unidSupEmprBanderaDTO.getIdUnidSupEmprBandera()!=null){
            	UnidSupEmprBanderaFilter filtro=new UnidSupEmprBanderaFilter();
            	filtro.setIdUnidSupEmprBandera(unidSupEmprBanderaDTO.getIdUnidSupEmprBandera());
            	List<UnidSupEmprBanderaDTO> listaUndSupEmpresa=unidSupEmprBanderaService.findUnidSupeEmprBandera(filtro);
            	if(listaUndSupEmpresa!=null && listaUndSupEmpresa.size()!=0){
            		UnidSupEmprBanderaDTO registro=listaUndSupEmpresa.get(0);
            		if(!unidSupEmprBanderaDTO.getEstado().equals(Constantes.ESTADO_ACTIVO)){
                		registro.setEstado(unidSupEmprBanderaDTO.getEstado());
                		mensaje=ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE;
                	} else {    
                		if(unidSupEmprBanderaDTO.getIdEmpresaBandera()!=null && unidSupEmprBanderaDTO.getIdEmpresaBandera().getIdEmpresaBandera()!=null){
	                		EmpresaBanderaDTO empresaDTO=new EmpresaBanderaDTO();
	                		empresaDTO.setIdEmpresaBandera(unidSupEmprBanderaDTO.getIdEmpresaBandera().getIdEmpresaBandera());
	                		registro.setIdEmpresaBandera(empresaDTO);
                		}
                		registro.setEstado(unidSupEmprBanderaDTO.getEstado());
    	            	mensaje=ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE;
                	}
            		unidSupEmprBanderaDTO=unidSupEmprBanderaService.actualizarUnidSupeEmprBandera(registro, usuarioDTO);
                    retorno.put("unidSupEmprBanderaDTO", unidSupEmprBanderaDTO);
                	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
                	retorno.put(ConstantesWeb.VV_MENSAJE, mensaje);
            	} else {
            		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
                	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            	}
            } else {
            	unidSupEmprBanderaDTO.setEstado(Constantes.ESTADO_ACTIVO);
        		unidSupEmprBanderaDTO=unidSupEmprBanderaService.guardarUnidSupeEmprBandera(unidSupEmprBanderaDTO, usuarioDTO);
                retorno.put("unidSupEmprBanderaDTO", unidSupEmprBanderaDTO);
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
            }            
        } catch (Exception e) {
            log.error("Error en actualizarEmpresaBandera ",e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
        }
        return retorno;
    }
	
	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
	public @ResponseBody
	List<ProvinciaViewDTO> obtenerListadoProvincias(String idDepartamento) {
		log.info("procesando GET para RequestMapping /findProvincias");
		List<ProvinciaViewDTO> listaProvincias = ubigeoService.obtenerProvincias(idDepartamento);
		return listaProvincias;
	}

	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
	public @ResponseBody
	List<DistritoViewDTO> obtenerListadoDistritos(String idDepartamento,
			String idProvincia) {
		log.info("procesando GET para RequestMapping /findDistritos");

		List<DistritoViewDTO> listaDistrito = ubigeoService.obtenerDistritos(
				idDepartamento, idProvincia);
		return listaDistrito;
	}
}
