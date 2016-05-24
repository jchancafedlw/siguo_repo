package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.common.util.PropertyUtils;
//import gob.osinergmin.siguocommon.domain.dto.MaestroColumnaDTO;

import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupAutoCompleteViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PuntoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroEmSupViewDTO;
import gob.osinergmin.siguoweb.service.DireccionEmpresaSupService;
import gob.osinergmin.siguoweb.service.EmpresaContactoService;
import gob.osinergmin.siguoweb.service.EmpresaSupervisadaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import gob.osinergmin.siguoweb.util.StringUtil;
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
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller("moduloDatosEmpresaController")
@RequestMapping("/unidadSupervisada/moduloDatosEmpresa")
public class ModuloDatosEmpresaController {

	private static final Logger log = LoggerFactory.getLogger(ModuloDatosEmpresaController.class);		
	@Inject
	private EmpresaContactoService empresaContactoService;
	@Inject
	private DireccionEmpresaSupService direccionEmpresaService;
	@Inject
	private EmpresaSupervisadaService empresaSupervisadaService;
	@Inject
	private MaestroColumnaService maestroService;
	
	@Value("${max.result.autocomplete.empresa}")
	private String cantidadEmpresas;
	
	/**
     * Deveelve el usuario en sesion
     * @param session Sesion Http
     * @return UsuarioViewDTO de sesion
     */
    private UsuarioViewDTO getUsuario(HttpSession session) {
    	return (UsuarioViewDTO) session.getAttribute(Constantes.SESION_USUARIO);
    }
	
	/**
	 * Devuelve la lista de empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de EmpresaSupervisadaDTOView en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<EmpresaSupViewDTO> getListEmpresaSupervisadaDTOView(HttpSession sesion){
		return (List<EmpresaSupViewDTO>)sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
	}
	
	/**
	 * Devuelve la lista de direcciones de empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de EmpresaSupervisadaDTOView en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<DireccionEmpSupViewDTO> getListDireccionEmpresaSupDTOView(HttpSession sesion){
		return (List<DireccionEmpSupViewDTO>)sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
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
	 * Setea la lista de empresas supervisadas en sesion
	 * @param sesion
	 * @param listaEmpresas
	 */
	private void setListEmpresaSupervisadaDTOView(HttpSession sesion, List<EmpresaSupViewDTO> listaEmpresas){		
		sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresas);
		//return listaEmpresas;
	}
	
	/**
	 * Setea la lista de direccion de empresa supervisada en sesion
	 * @param sesion
	 * @param listaDirecciones
	 */
	private void setListDireccionEmpresaSupDTOView(HttpSession sesion, List<DireccionEmpSupViewDTO> listaDirecciones){
		sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDirecciones);
		//return listaDirecciones;
	}
	
	/**
	 * Setea la lista de representantes legales de empresa supervisada en sesion
	 * @param sesion
	 * @param listaRepresentantes
	 */
	private void setListRepresentanteLegalDTOView(HttpSession sesion, List<EmpresaContactoViewDTO> listaRepresentantes){
		sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantes);
		//return listaRepresentantes;
	}	
	
	/**
	 * Redirige al controlador DialogCreacionDetalleEdicionEmpresaSupervisadaController
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogNuevaEmpresa" , method = RequestMethod.GET )
	public String openDialogNuevaEmpresa(String fuente, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Nueva Empresa Supervisada");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgBusquedaEmpresa()");
		redirectAttributes.addFlashAttribute("fuente",fuente);
		String paramFuente = (fuente!=null)? "?fuente="+fuente : ""; 
        return "redirect:/pages/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion/initCreacion"+paramFuente; 
	}
	
	/**
	 * Redirige al controlador DialogBusquedaEmpresaSupervisadaController
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogBusquedaEmpresa" , method = RequestMethod.GET )
	public String openDialogBusquedaEmpresa(HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("idDialog", "dlgBusquedaEmpresa");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgBusquedaEmpresa()");
        return "redirect:/pages/mantenimiento/empresaSupervisada/dialogBusqueda/init"; 
	}
	
	/**
	 * Redirige al controlador DialogCreacionDetalleEdicionEmpresaSupervisadaController
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogDetalleEmpresa" , method = RequestMethod.GET )
	public String openDialogDetalleEmpresa(int index, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		EmpresaSupViewDTO empresaSupervisada = getListEmpresaSupervisadaDTOView(sesion).get(index);//listaEmpresasSupervisadas.get(index);
		empresaSupervisada.setIndex(index);
		redirectAttributes.addFlashAttribute(Constantes.SESION_EMPRESA_SUPERVISADA, empresaSupervisada);
		redirectAttributes.addFlashAttribute("idDialog", "dlgDetalleEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Detalle Empresa Supervisada");
		redirectAttributes.addFlashAttribute("listenerJS", "listenerDlgDetalleEmpresa()");
        return "redirect:/pages/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion/initDetalle"; 
	}
	
	/**
	 * Redirige al controlador DialogCreacionDetalleEdicionEmpresaSupervisadaController
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogEdicionEmpresa" , method = RequestMethod.GET )
	public String openDialogEdicionEmpresa(int index, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		List<EmpresaSupViewDTO> listaEmpresas = getListEmpresaSupervisadaDTOView(sesion);
		EmpresaSupViewDTO empresaSupervisada = listaEmpresas.get(index);//listaEmpresasSupervisadas.get(index);
		empresaSupervisada.setIndex(index);
		String fuenteApx = "";
		if(Constantes.TIPO_ORIGEN_MANUAL.equals(empresaSupervisada.getOrigenInformacion())){
			fuenteApx += "?fuente=MA";		
		}
		redirectAttributes.addFlashAttribute(Constantes.SESION_EMPRESA_SUPERVISADA, empresaSupervisada);
		redirectAttributes.addFlashAttribute("idDialog", "dlgEdicionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Editar Empresa Supervisada");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgEdicionEmpresa()");
        return "redirect:/pages/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion/initEdicion"+fuenteApx; 
	}
	
	/**
	 * Devuelve Empresas Supervisadas según tipo y numero de identificacion
	 * @param tipoIdentificacion
	 * @param term
	 * @return
	 */
	@RequestMapping(value = "/findEmpresasSupervisadasByDocument", method = RequestMethod.GET)
	public @ResponseBody List<EmpresaSupAutoCompleteViewDTO> findEmpresasSupervisadasByDocument(String tipoIdentificacion, String term){
		log.info("procesando POST para RequestMapping /findEmpresasSupervisadasByDocument");
		List<EmpresaSupAutoCompleteViewDTO> nombresEmpresasReturn = new ArrayList<EmpresaSupAutoCompleteViewDTO>();
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		try {			
			MaestroColumnaViewDTO tipoDocumento = null;
			if (tipoIdentificacion.equalsIgnoreCase("RUC")){
				tipoDocumento = maestroService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, "RUC");
			}else if (tipoIdentificacion.equalsIgnoreCase("DNI")){
				tipoDocumento = maestroService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, "DNI");
			}else if (tipoIdentificacion.equalsIgnoreCase("OTROS")){
				tipoDocumento = maestroService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, "CE");
			}
			if(tipoDocumento!=null && tipoDocumento.getIdMaestroColumna()!=null){
				FiltroEmSupViewDTO filtroEmpresa = new FiltroEmSupViewDTO();
				filtroEmpresa.setTipoDocumentoIdentidad(tipoDocumento.getIdMaestroColumna());
				filtroEmpresa.setNroIdentificacion(term);
				filtroEmpresa.setResultsNumber(Integer.parseInt(cantidadEmpresas));
				Map<String, Object> result = empresaSupervisadaService.buscarEmpresaSupervisada(filtroEmpresa);
				if(result!=null){
					List<EmpresaSupViewDTO> listaEmpresaView = (List<EmpresaSupViewDTO>) result.get("listado");
					EmpresaSupAutoCompleteViewDTO empresaAutoView = null;
					for(EmpresaSupViewDTO empresView : listaEmpresaView){
						empresaAutoView = new EmpresaSupAutoCompleteViewDTO();
						empresaAutoView.setIdEmpresaSupervisada(empresView.getIdEmpresaSupervisada());
						empresaAutoView.setIdTipoDocumento(empresView.getTipoDocumentoIdentidad().getIdMaestroColumna());
						empresaAutoView.setDescTipoDocumento(empresView.getTipoDocumentoIdentidad().getDescripcion());
						empresaAutoView.setNumeroDocumento(empresView.getNroIdentificacion());
						empresaAutoView.setNombreCompleto(empresView.getRazonSocialYNombreCompleto());
						empresaAutoView.setValue(empresView.getNroIdentificacion());
						empresaAutoView.setLabel(empresView.getRazonSocialYNombreCompleto());
						nombresEmpresasReturn.add(empresaAutoView);
					}
				}								
			}
			
		} catch (Exception e){
			log.error( e.getMessage() , e);
		}				
		return nombresEmpresasReturn;
	}
	
	/**
	 * Copia una direccion de empresa a direccion de unidad.
	 * @param direccionPrincipal
	 * @param idActividad
	 * @return
	 */
	private void copiarDireccionPrincipal(HttpSession sesion, DireccionEmpSupViewDTO direccionPrincipal){
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
	    DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView = new DireccionUnidadSupervisadaViewDTO();
		//TODO corregir
	    ActividadConfiguracionDTO actividadConfiguracion = (ActividadConfiguracionDTO)sesion.getAttribute(Constantes.SESION_ACTIVIDAD_CONFIGURACION);
	    MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
	    if(actividadConfiguracion != null){
		if(actividadConfiguracion.getTipoActividad().equals("LOCAL")){
			tipoDireccion.setIdMaestroColumna(new Long(510));
			tipoDireccion.setDescripcion("ESTABLECIMIENTO");
		    }else if(actividadConfiguracion.getTipoActividad().equals("TRANSPORTE")){
			tipoDireccion.setIdMaestroColumna(new Long(511));
			tipoDireccion.setDescripcion("PECNOCTACION");
		    }
	    }else{
		tipoDireccion.setIdMaestroColumna(new Long(510));
		tipoDireccion.setDescripcion("ESTABLECIMIENTO");
	    }
	    
	    
	    direccionUnidadSupervisadaView.setIdDireccion(new Long((listaDireccionUnidadSupervisadaView.size() + 1) * -1));
	    direccionUnidadSupervisadaView.setBlockChalet(direccionPrincipal.getBlockChalet());
	    direccionUnidadSupervisadaView.setDepartamento(direccionPrincipal.getDepartamento());
	    direccionUnidadSupervisadaView.setDescripcionVia(direccionPrincipal.getDescripcionVia());
	    direccionUnidadSupervisadaView.setDireccionCompleta(direccionPrincipal.getDireccionCompleta());
	    direccionUnidadSupervisadaView.setDistrito(direccionPrincipal.getDistrito());
	    direccionUnidadSupervisadaView.setEstado(direccionPrincipal.getEstado());
	    direccionUnidadSupervisadaView.setEtapa(direccionPrincipal.getEtapa());
	    direccionUnidadSupervisadaView.setInterior(direccionPrincipal.getInterior());
	    direccionUnidadSupervisadaView.setKilometro(direccionPrincipal.getKilometro());
	    direccionUnidadSupervisadaView.setLote(direccionPrincipal.getLote());
	    direccionUnidadSupervisadaView.setManzana(direccionPrincipal.getManzana());
	    direccionUnidadSupervisadaView.setNumeroDepartamento(direccionPrincipal.getNumeroDepartamento());
	    direccionUnidadSupervisadaView.setNumeroVia(direccionPrincipal.getNumeroVia());
	    direccionUnidadSupervisadaView.setProvincia(direccionPrincipal.getProvincia());
	    direccionUnidadSupervisadaView.setReferencia(direccionPrincipal.getReferencia());
	    direccionUnidadSupervisadaView.setTipoDireccion(tipoDireccion);
	    direccionUnidadSupervisadaView.setTipoVia(direccionPrincipal.getTipoVia());
	    direccionUnidadSupervisadaView.setUrbanizacion(direccionPrincipal.getUrbanizacion());
	    
	    listaDireccionUnidadSupervisadaView.add(direccionUnidadSupervisadaView);
	    sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, listaDireccionUnidadSupervisadaView);
	}
	
	/**
	 * Busca una empresa supervisada desde el eb service de sunat.
	 * @param codigoTipoDoc
	 * @param numeroDoc
	 * @param nombreCompleto
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/buscarEmpresaSunat", method = RequestMethod.GET)
    public @ResponseBody
    //TODO pasar idActividad a las llamadas
    Map<String, Object> buscarEmpresaSunat(String codigoTipoDoc, String numeroDoc, String nombreCompleto, Long idActividad, HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /buscarEmpresaSunat");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			//TODO corregir
			idActividad = idActividad!=null? idActividad : -1l;
			
			Map<String, Object> result = null;//unidadSupervisadaService.getDatosSunat(codigoTipoDoc, numeroDoc, nombreCompleto);
			
			List<EmpresaSupViewDTO> listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) result.get("listaEmpresasSupervisadas");
			List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) result.get("listaDireccionesEmpresaSupervisada");
			List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>) result.get("listaRepresentantesLegalesEmpresaSupervisada");
			
			setListEmpresaSupervisadaDTOView(sesion, listaEmpresasSupervisadas); //listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) result.get("listaEmpresasSupervisadas");
			setListDireccionEmpresaSupDTOView(sesion, listaDireccionesEmpresaSupervisada);	//listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) result.get("listaDireccionesEmpresaSupervisada");
			setListRepresentanteLegalDTOView(sesion,  listaRepresentantesLegalesEmpresaSupervisada); //listaRepresentantesLegalesEmpresaSupervisada =  (List<RepresentanteLegalDTOView>) result.get("listaRepresentantesLegalesEmpresaSupervisada");
			
			//Se copia la direccion principal			
			if (CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada)){
				//TODO terminar de pasar modulo Datos Unidad Supervisada
				//listaDireccionesUnidadSupervisada.clear();
			}
			else{
			    copiarDireccionPrincipal(sesion, listaDireccionesEmpresaSupervisada.get(0));
			}
								
			//Se asigna la razon social de la unidad
			String nombreComercial = "";			
			if(!CollectionUtils.isEmpty(listaEmpresasSupervisadas)){ //si tenemos una empresa supervisada como resultado
				nombreComercial = listaEmpresasSupervisadas.get(0).getRazonSocialYNombreCompleto();
			}			
			map.put("nombreComercial", nombreComercial);
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/**
	 * EOG por ver que es lo que hace
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/crearEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearEmpresa(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /crearEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		//TODO traer el idActividad
		Long idActividad = -1l;
		try {
			//recuperamos las listas de sesion
//			listaEmpresasSupervisadas = getListEmpresaSupervisadaDTOView(sesion);
//			listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
//			listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
			
			EmpresaSupViewDTO empresa = (EmpresaSupViewDTO) sesion.getAttribute(Constantes.SESION_EMPRESA_SUPERVISADA);
			sesion.removeAttribute(Constantes.SESION_EMPRESA_SUPERVISADA);
			listaEmpresasSupervisadas = new ArrayList<EmpresaSupViewDTO>();		
			listaEmpresasSupervisadas.add(empresa);
			//eog
//			if(!CollectionUtils.isEmpty(listaEmpresasSupervisadas) &&
//				listaEmpresasSupervisadas.get(0).getEmpresa().getIdEmpresaSupervisada().equals(empresa.getEmpresa().getIdEmpresaSupervisada())) {
//				sesion.removeAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA);
//				sesion.removeAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA);
//			}else {
			
			//TODO revisar
//			if(empresa.getCodigoTipoEmpresa() != null && empresa.getCodigoTipoEmpresa().equals("JUR")){
//			    empresa.setCodigoTipoIdentificacion("RUC");
//			}
			
					
			//Se obtiene las direcciones y representantes de la empresa
			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) sesion.getAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA);
			listaRepresentantesLegalesEmpresaSupervisada = (List<EmpresaContactoViewDTO>) sesion.getAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA);			
			sesion.removeAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA);
			sesion.removeAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA);
			//Se asigna las listas
			if(listaDireccionesEmpresaSupervisada != null && !listaDireccionesEmpresaSupervisada.isEmpty()){
			    copiarDireccionPrincipal(sesion, listaDireccionesEmpresaSupervisada.get(0));
			}
//			if (CollectionUtils.isEmpty(direcciones)){// direcciones == null || direcciones.size() == 0){
//				listaDireccionesEmpresaSupervisada.clear();
//				//TODO terminar de separar modulo datos unidad supervisada
//				//listaDireccionesUnidadSupervisada.clear();
//			}else{
//				listaDireccionesEmpresaSupervisada = direcciones;
//				//Se copia la direccion principal
//				DireccionUnidadSupDTOView direccionUS = copiarDireccionPrincipal(listaDireccionesEmpresaSupervisada.get(0),idActividad);
//				//TODO terminar de separar modulo datos unidad supervisada
//				//listaDireccionesUnidadSupervisada.clear();
//				//listaDireccionesUnidadSupervisada.add(direccionUS);
//			}
//			if (CollectionUtils.isEmpty(representantes)){//  representantes == null || representantes.size() == 0){
//				listaRepresentantesLegalesEmpresaSupervisada.clear();
//			}else{
//				listaRepresentantesLegalesEmpresaSupervisada = representantes;
//			}			
			//seteamos listas en sesion
			if(listaDireccionesEmpresaSupervisada==null)
				listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpSupViewDTO>();							
			if(listaRepresentantesLegalesEmpresaSupervisada==null)
				listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<EmpresaContactoViewDTO>();
			setListEmpresaSupervisadaDTOView(sesion, listaEmpresasSupervisadas);
			setListDireccionEmpresaSupDTOView(sesion, listaDireccionesEmpresaSupervisada);
			setListRepresentanteLegalDTOView(sesion, listaRepresentantesLegalesEmpresaSupervisada);			
			//Se asigna la razon social de la unidad
			String nombreComercial = empresa.getRazonSocialYNombreCompleto();
			map.put("nombreComercial", nombreComercial);							
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
//		log.info("procesando GET para RequestMapping /crearEmpresa");
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<EmpresaSupervisadaDTOView> listaEmpresasSupervisadas = null;
//		List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = null;
//		List<RepresentanteLegalDTOView> listaRepresentantesLegalesEmpresaSupervisada = null;
//		//TODO traer el idActividad
//		Long idActividad = -1l;
//		try {
//			//recuperamos las listas de sesion
//			listaEmpresasSupervisadas = getListEmpresaSupervisadaDTOView(sesion);
//			listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
//			listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
//			
//			EmpresaSupervisadaDTOView empresa = (EmpresaSupervisadaDTOView) sesion.getAttribute(Constantes.SESION_EMPRESA_SUPERVISADA);
//			sesion.removeAttribute(Constantes.SESION_EMPRESA_SUPERVISADA);
//			//eog
////			if(!CollectionUtils.isEmpty(listaEmpresasSupervisadas) &&
////				listaEmpresasSupervisadas.get(0).getEmpresa().getIdEmpresaSupervisada().equals(empresa.getEmpresa().getIdEmpresaSupervisada())) {
////				sesion.removeAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA);
////				sesion.removeAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA);
////			}else {
//			if(empresa.getCodigoTipoEmpresa() != null && empresa.getCodigoTipoEmpresa().equals("JUR")){
//			    empresa.setCodigoTipoIdentificacion("RUC");
//			}
//			
//			listaEmpresasSupervisadas.clear();			
//			listaEmpresasSupervisadas.add(empresa);
//			
//			//Se obtiene las direcciones y representantes de la empresa
//			List<DireccionEmpresaSupDTOView> direcciones = (List<DireccionEmpresaSupDTOView>) sesion.getAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA);
//			List<RepresentanteLegalDTOView> representantes = (List<RepresentanteLegalDTOView>) sesion.getAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA);
//			sesion.removeAttribute(Constantes.SESION_DIRECCIONES_EMPRESA_SUPERVISADA);
//			sesion.removeAttribute(Constantes.SESION_REPRESENTANTES_EMPRESA_SUPERVISADA);
//			//Se asigna las listas
//			if (CollectionUtils.isEmpty(direcciones)){// direcciones == null || direcciones.size() == 0){
//				listaDireccionesEmpresaSupervisada.clear();
//				//TODO terminar de separar modulo datos unidad supervisada
//				//listaDireccionesUnidadSupervisada.clear();
//			}else{
//				listaDireccionesEmpresaSupervisada = direcciones;
//				//Se copia la direccion principal
//				DireccionUnidadSupDTOView direccionUS = copiarDireccionPrincipal(listaDireccionesEmpresaSupervisada.get(0),idActividad);
//				//TODO terminar de separar modulo datos unidad supervisada
//				//listaDireccionesUnidadSupervisada.clear();
//				//listaDireccionesUnidadSupervisada.add(direccionUS);
//			}
//			if (CollectionUtils.isEmpty(representantes)){//  representantes == null || representantes.size() == 0){
//				listaRepresentantesLegalesEmpresaSupervisada.clear();
//			}else{
//				listaRepresentantesLegalesEmpresaSupervisada = representantes;
//			}
//
//			//seteamos listas en sesion
//			setListEmpresaSupervisadaDTOView(sesion, listaEmpresasSupervisadas);
//			setListDireccionEmpresaSupDTOView(sesion, listaDireccionesEmpresaSupervisada);
//			setListRepresentanteLegalDTOView(sesion, listaRepresentantesLegalesEmpresaSupervisada);
//			
//			//Se asigna la razon social de la unidad
//			String nombreComercial = empresa.getRazonSocialYNombreCompleto();
//			map.put("nombreComercial", nombreComercial);							
//			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);            
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return map;
	}
	
	/**
	 * EOG Por ver si funciona
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/editarEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarEmpresa(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		try {
			listaEmpresasSupervisadas = getListEmpresaSupervisadaDTOView(sesion);
			
			EmpresaSupViewDTO empresa = (EmpresaSupViewDTO) sesion.getAttribute(Constantes.SESION_EMPRESA_SUPERVISADA);
			sesion.removeAttribute(Constantes.SESION_EMPRESA_SUPERVISADA);
			Integer index = empresa.getIndex();
			empresa.setIndex(null);
			listaEmpresasSupervisadas.set(index, empresa);
			
			setListEmpresaSupervisadaDTOView(sesion, listaEmpresasSupervisadas);
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/**
	 * EOG por ver si se esta llamando
	 * @param rows
	 * @param page
	 * @param sidx
	 * @param sord
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/findEmpresas", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findEmpresas(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findEmpresas");
				log.debug("buscando polizas con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				listaEmpresasSupervisadas = getListEmpresaSupervisadaDTOView(session);
				
				Long contador = new Long(listaEmpresasSupervisadas.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<EmpresaSupViewDTO> listaEmpresasSupervisadasPaginada = listaEmpresasSupervisadas.subList(indiceInicial , indiceFinal > listaEmpresasSupervisadas.size() ? listaEmpresasSupervisadas.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaEmpresasSupervisadasPaginada);
				
			} catch (Exception e){
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
	
	/**
	 * Redirige a DialogCreacionDetalleEdicionDireccionController
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogNuevaDireccionEmpresa" , method = RequestMethod.GET )
	public String openDialogNuevaDireccionEmpresa(HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
//	    	List<MaestroColumnaDTO> listaTiposDireccion = getListaTipoDireccion(new Long(-1));
//		redirectAttributes.addFlashAttribute("listaTiposDireccion",listaTiposDireccion);
		redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaDireccionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Nueva Direcci\u00F3n Empresa");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgNuevaDireccionEmpresa()");
		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_EMPRESA);
        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initCreacion"; 
	}
	
	/**
	 * Redirige a DialogCreacionDetalleEdicionDireccionController
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogDetalleDireccionEmpresa" , method = RequestMethod.GET )
	public String openDialogDetalleDireccionEmpresa(int index, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		DireccionEmpSupViewDTO direccionEmpresa = getListDireccionEmpresaSupDTOView(sesion).get(index);//listaDireccionesEmpresaSupervisada.get(index);
		direccionEmpresa.setIndex(index);
//		List<MaestroColumnaDTO> listaTiposDireccion = getListaTipoDireccion(new Long(-1));
//		redirectAttributes.addFlashAttribute("listaTiposDireccion",listaTiposDireccion);
		redirectAttributes.addFlashAttribute(Constantes.SESION_DIRECCION, direccionEmpresa);
		redirectAttributes.addFlashAttribute("idDialog", "dlgDetalleDireccionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Detalle Dirección Empresa");
		redirectAttributes.addFlashAttribute("listenerJS", "listenerDlgDetalleDireccionEmpresa()");
		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_EMPRESA);
        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initDetalle"; 
	}
	
	/**
	 * Redirige a DialogCreacionDetalleEdicionDireccionController
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogEdicionDireccionEmpresa" , method = RequestMethod.GET )
	public String openDialogEdicionDireccionEmpresa(int index, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		DireccionEmpSupViewDTO direccionEmpresa = getListDireccionEmpresaSupDTOView(sesion).get(index);
		direccionEmpresa.setIndex(index);
//		List<MaestroColumnaDTO> listaTiposDireccion = //getListaTipoDireccion(new Long(-1));
//		redirectAttributes.addFlashAttribute("listaTiposDireccion",listaTiposDireccion);
		redirectAttributes.addFlashAttribute(Constantes.SESION_DIRECCION, direccionEmpresa);
		redirectAttributes.addFlashAttribute("idDialog", "dlgEdicionDireccionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Editar Dirección Empresa");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgEdicionDireccionEmpresa()");
		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_EMPRESA);
        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initEdicion"; 
	}
	
	/**
	 * 
	 * @param idActividad
	 * @return
	 */
	private List<MaestroColumnaViewDTO> getListaTipoDireccion(Long idActividad){
		List<MaestroColumnaViewDTO> listaTiposDireccion = new ArrayList<MaestroColumnaViewDTO>();
		MaestroColumnaViewDTO maestroColumna = new MaestroColumnaViewDTO();
		if (idActividad.equals(new Long(-1))) {
			maestroColumna.setIdMaestroColumna(new Long(76));
			maestroColumna.setDescripcion("LEGAL");
			listaTiposDireccion.add(maestroColumna);
		} else if (idActividad.equals(new Long(1))) {
			maestroColumna.setIdMaestroColumna(new Long(6));
			maestroColumna.setDescripcion("PECNOCTACION");
			listaTiposDireccion.add(maestroColumna);
		} else if (idActividad.equals(new Long(2))) {
			maestroColumna.setIdMaestroColumna(new Long(75));
			maestroColumna.setDescripcion("ESTABLECIMIENTO");
			listaTiposDireccion.add(maestroColumna);
		}
		return listaTiposDireccion;
//	    List<MaestroColumnaDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_DIRECCION);
	}
	
	/**
	 * Elimina direccion de empresa
	 * @param indice
	 * @param sesion
	 * @param model
	 * @param session
	 * @return
	 */
	@RequestMapping ( value = "/eliminarDireccionEmpresa" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarDireccionEmpresa(Integer indice,HttpSession sesion, Model model, HttpSession session) {
		log.info("inicio eliminarDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		try{
			List<DireccionEmpSupViewDTO> listaDireccoines = getListDireccionEmpresaSupDTOView(sesion);
			DireccionEmpSupViewDTO direccionEliminarView = listaDireccoines.get(indice.intValue());
			Long idDireccionEliminada = direccionEmpresaService.eliminarDireccionEmpresa(direccionEliminarView.getIdDireccion(), getUsuario(sesion));
			if(idDireccionEliminada!=null){
				listaDireccoines.remove(indice.intValue());
				//recalcular indices
				int index = 0;
				for(DireccionEmpSupViewDTO direccionView : listaDireccoines){
					direccionView.setIndex(index);
					index++;
				}		
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar direccion empresa idDireccionEliminada="+idDireccionEliminada);
			}					
		}catch(Exception ex){
			log.error("error eliminarDireccionEmpresa", ex);
			map.put("resultado", 1);		
		}		
        return map; 
	}
	
	/**
	 * Devuelve la lista de direcciones empresa
	 * @param rows
	 * @param page
	 * @param sidx
	 * @param sord
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/findDireccionesEmpresa", method = {RequestMethod.GET,RequestMethod.POST})
	public @ResponseBody
	Map<String, Object> findDireccionesEmpresa(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findDireccionesEmpresa");
				log.debug("buscando direcciones de empresa con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				
				//recuperamos la lista direcciones de sesion
				listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(session);
				
				Long contador = new Long(listaDireccionesEmpresaSupervisada.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisadaPaginada = listaDireccionesEmpresaSupervisada.subList(indiceInicial , indiceFinal > listaDireccionesEmpresaSupervisada.size() ? listaDireccionesEmpresaSupervisada.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
				
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas",listaDireccionesEmpresaSupervisadaPaginada);//listaDireccionesEmpresaSupervisadaPaginada
				
			} catch (Exception e){
				e.printStackTrace();
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
	
	@RequestMapping(value = "/findDireccionesEmpresa2", method = {RequestMethod.POST})
	public @ResponseBody
	Map<String, Object> findDireccionesEmpresa2(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findDireccionesEmpresa");
				log.debug("buscando direcciones de empresa con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				
				//recuperamos la lista direcciones de sesion
				listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(session);
				
				Long contador = new Long(listaDireccionesEmpresaSupervisada.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisadaPaginada = listaDireccionesEmpresaSupervisada.subList(indiceInicial , indiceFinal > listaDireccionesEmpresaSupervisada.size() ? listaDireccionesEmpresaSupervisada.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
//				listaDireccionesEmpresaSupervisadaPaginada = null;
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaDireccionesEmpresaSupervisadaPaginada);
				
			} catch (Exception e){
				e.printStackTrace();
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
	
	/**
	 * EOG Crea una direccion de empresa supervisada
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/crearDireccionEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearDireccionEmpresa(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /crearDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		//TODO recuperar id de actividad.
		Long idActividad = -1l;
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		try {
			listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
			
			DireccionEmpSupViewDTO direccion = (DireccionEmpSupViewDTO) sesion.getAttribute(Constantes.SESION_DIRECCION);
			sesion.removeAttribute(Constantes.SESION_DIRECCION);
                        ///////////////////////////////////////////////////////////////////
//                        CoordenadaDTO coordenada = new CoordenadaDTO();
//                        coordenada.setEstado("SI");
//                        coordenada.setIdCoordenada(1L);
//                        gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO tipo = new gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO();
//                        tipo.setDescripcion("GPS");
//                        coordenada.setTipoCoordenada(tipo);
//                        PuntoDTO punto = new PuntoDTO();
//                        punto.setIdPunto(1L);
//                        punto.setCoordenadaX("");
//                        punto.setCoordenadaY("");
//                        coordenada.agregarPunto(punto);
//			direccion.setCoordenada(coordenada);
                        ///////////////////////////////////////////////////////////////////
                        
						//TODO revisar
                        //direccion.setIdDireccion(new Long(listaDireccionesEmpresaSupervisada.size()+1));
			listaDireccionesEmpresaSupervisada.add(direccion);
			if (listaDireccionesEmpresaSupervisada.size() == 1){
				//Se copia la direccion principal
				copiarDireccionPrincipal(sesion, listaDireccionesEmpresaSupervisada.get(0));
				//TODO terminar de pasar modulo datos empresa.
//				listaDireccionesUnidadSupervisada.clear();
//				listaDireccionesUnidadSupervisada.add(direccionUS);
			}
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/**
	 * Editar una direccion de empresa supervisada
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/editarDireccionEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarDireccionEmpresa(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
		try {
			listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
			DireccionEmpSupViewDTO direccion = (DireccionEmpSupViewDTO) sesion.getAttribute(Constantes.SESION_DIRECCION);
			sesion.removeAttribute(Constantes.SESION_DIRECCION);			
			listaDireccionesEmpresaSupervisada.set(direccion.getIndex().intValue(), direccion);
//			listaDireccionesEmpresaSupervisada.set(index, direccion);
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/**
	 * Redirige al 
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogNuevaCoordenadaEmpresa" , method = RequestMethod.GET )
	public String openDialogNuevaCoordenadaEmpresa(int index, HttpSession sesion, Model model, HttpSession session, final RedirectAttributes redirectAttributes) {
	    log.info("-- openDialogNuevaCoordenadaEmpresa --");
	    redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaCoordenadaDireccionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Nueva Coordenada");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgNuevaCoordenadaDireccionEmpresa()");
		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_EMPRESA);
		redirectAttributes.addFlashAttribute("indice",index);
        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initCreacionCoordenadaDireccionEmpresa"; 		
	}
	
	@RequestMapping(value = "/crearCoordenadaDireccionEmpresa", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> crearCoordenadaDireccionEmpresa(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /crearCoordenadaDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresa = null;
		try {
			listaDireccionesEmpresa = getListDireccionEmpresaSupDTOView(sesion);			
			CoordenadaViewDTO coordenada = (CoordenadaViewDTO) sesion.getAttribute(Constantes.SESION_COORDENADA);
			sesion.removeAttribute(Constantes.SESION_COORDENADA);
			DireccionEmpSupViewDTO direccionEmpresa = listaDireccionesEmpresa.get(coordenada.getIndexDireccion().intValue());
			if(!CollectionUtils.isEmpty(direccionEmpresa.getListaCoordenadas())){
				direccionEmpresa.getListaCoordenadas().clear();
			}			
			direccionEmpresa.agregarCoordenada(coordenada);			
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
	
	/**
	 * Redirige al 
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogEdicionCoordenadaEmpresa" , method = RequestMethod.GET )
	public String openDialogEdicionCoordenadaEmpresa(int index, HttpSession sesion, Model model, HttpSession session, final RedirectAttributes redirectAttributes) {
	    log.info("-- openDialogEdicionCoordenadaEmpresa --");	
	    List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
	    DireccionEmpSupViewDTO direccion = listaDireccionesEmpresaSupervisada.get(index);
	    PuntoViewDTO punto = direccion.getListaCoordenadas().get(0).getListaPuntos().get(0);
	    redirectAttributes.addFlashAttribute("punto", punto);
	    redirectAttributes.addFlashAttribute("idDialog", "dlgEditarCoordenadaDireccionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Editar Coordenada");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgEdicionCoordenadaDireccionEmpresa()");
		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_EMPRESA);		
		redirectAttributes.addFlashAttribute("indice",index);
		return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initEdicionCoordenadaDireccionEmpresa";	    					    	   		
	}
	
	
	@RequestMapping(value = "/editarCoordenadaDireccionEmpresa", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> editarCoordenadaDireccionEmpresa(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarCoordenadaDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		List<DireccionEmpSupViewDTO> listaDireccionesEmpresa = null;
		try {
			listaDireccionesEmpresa = getListDireccionEmpresaSupDTOView(sesion);			
			CoordenadaViewDTO coordenada = (CoordenadaViewDTO) sesion.getAttribute(Constantes.SESION_COORDENADA);
			sesion.removeAttribute(Constantes.SESION_COORDENADA);
			DireccionEmpSupViewDTO direccionEmpresa = listaDireccionesEmpresa.get(coordenada.getIndexDireccion().intValue());
			if(!CollectionUtils.isEmpty(direccionEmpresa.getListaCoordenadas())){
				direccionEmpresa.getListaCoordenadas().clear();
			}			
			direccionEmpresa.agregarCoordenada(coordenada);			
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
		}
		return map;
	}
	
	
	@RequestMapping ( value = "/openDialogDetalleCoordenadaEmpresa" , method = RequestMethod.GET )
	public String openDialogDetalleCoordenadaEmpresa(int index, HttpSession sesion, Model model, HttpSession session, final RedirectAttributes redirectAttributes) {
		log.info("-- openDialogDetalleCoordenadaEmpresa --");	
	    List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
	    DireccionEmpSupViewDTO direccion = listaDireccionesEmpresaSupervisada.get(index);
	    PuntoViewDTO punto = direccion.getListaCoordenadas().get(0).getListaPuntos().get(0);
	    redirectAttributes.addFlashAttribute("punto", punto);
	    redirectAttributes.addFlashAttribute("idDialog", "dlgDetalleCoordenadaDireccionEmpresa");
		redirectAttributes.addFlashAttribute("tituloDialog", "Detalle Coordenada");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgDetalleCoordenadaDireccionEmpresa()");
		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_EMPRESA);		
		redirectAttributes.addFlashAttribute("indice",index);
		return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initDetalleCoordenadaDireccionEmpresa";
	}	
	
//	/**
//	 * Edita coordenada de direccion de empresa
//	 * @param request
//	 * @param sesion
//	 * @param model
//	 * @param coordenadaX
//	 * @param coordenadaY
//	 * @param indice
//	 * @return
//	 */
//	@RequestMapping(value = "/editarCoordenadasDireccionEmpresa", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> editarCoordenadasDireccionEmpresa(HttpServletRequest request, HttpSession sesion, Model model,String coordenadaX, String coordenadaY, int indice) {
//		log.info("procesando GET para RequestMapping /editarCoordenadasDireccionEmpresa");
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
//		try {
//			listaDireccionesEmpresaSupervisada = getListDireccionEmpresaSupDTOView(sesion);
//			DireccionEmpSupViewDTO direccion;//=(DireccionEmpresaSupDTOView) sesion.getAttribute(Constantes.SESION_DIRECCION);
//			direccion=listaDireccionesEmpresaSupervisada.get(indice);
//			//TODO revisar
//			//direccion.setCoordenadaXY(coordenadaX,coordenadaY);
//			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return map;
//	}
	
	/**
	 * Redirige a DialogCreacionDetalleEdicionRepresentanteLegalController		
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogNuevoRepresentanteLegal" , method = RequestMethod.GET )
	public String openDialogNuevoRepresentanteLegal(HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("idDialog", "dlgNuevoRepresentanteLegal");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgNuevoRepresentanteLegal()");
        return "redirect:/pages/mantenimiento/representanteLegal/dialog/creacionDetalleEdicion/initCreacion"; 
	}
	
	/**
	 * Redirige a DialogCreacionDetalleEdicionRepresentanteLegalController
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogDetalleRepresentanteLegal" , method = RequestMethod.GET )
	public String openDialogDetalleRepresentanteLegal(int index, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
		EmpresaContactoViewDTO representanteLegal = listaRepresentantesLegalesEmpresaSupervisada.get(index);
		representanteLegal.setIndex(index);
		redirectAttributes.addFlashAttribute(Constantes.SESION_REPRESENTANTE_LEGAL, representanteLegal);
		redirectAttributes.addFlashAttribute("idDialog", "dlgDetalleRepresentanteLegal");
		redirectAttributes.addFlashAttribute("listenerJS", "listenerDlgDetalleRepresentanteLegal()");
        return "redirect:/pages/mantenimiento/representanteLegal/dialog/creacionDetalleEdicion/initDetalle"; 
	}
	
	/**
	 * Redirige a DialogCreacionDetalleEdicionRepresentanteLegalController
	 * @param index
	 * @param sesion
	 * @param model
	 * @param session
	 * @param redirectAttributes
	 * @return
	 */
	@RequestMapping ( value = "/openDialogEdicionRepresentanteLegal" , method = RequestMethod.GET )
	public String openDialogEdicionRepresentanteLegal(int index, HttpSession sesion, Model model,
			HttpSession session, final RedirectAttributes redirectAttributes) {
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
		EmpresaContactoViewDTO representanteLegal = listaRepresentantesLegalesEmpresaSupervisada.get(index);		
		redirectAttributes.addFlashAttribute(Constantes.SESION_REPRESENTANTE_LEGAL, representanteLegal);
		redirectAttributes.addFlashAttribute("idDialog", "dlgEdicionRepresentanteLegal");
		redirectAttributes.addFlashAttribute("listenerJS", "moduloDatosEmpresa.listenerDlgEdicionRepresentanteLegal()");
        return "redirect:/pages/mantenimiento/representanteLegal/dialog/creacionDetalleEdicion/initEdicion"; 
	}
	
	/**
	 * Eliminar un representante legal
	 * @param indice
	 * @param sesion
	 * @param model
	 * @param session
	 * @return
	 */
	@RequestMapping ( value = "/eliminarRepresentanteLegal" , method = RequestMethod.POST )
	public @ResponseBody Map<String, Object> eliminarRepresentanteLegal(Integer indice,HttpSession sesion, Model model, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		try{						
			List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
			EmpresaContactoViewDTO empresaEliminarView = listaRepresentantesLegalesEmpresaSupervisada.get(indice.intValue());
			Long idEmpresaEliminada = empresaContactoService.eliminarEmpresaContacto(empresaEliminarView.getIdEmpresaContacto(), getUsuario(sesion));
			if(idEmpresaEliminada!=null){
				listaRepresentantesLegalesEmpresaSupervisada.remove(indice.intValue());
				//recalcular indices
				int index = 0;
				for(EmpresaContactoViewDTO contactocView : listaRepresentantesLegalesEmpresaSupervisada){
					contactocView.setIndex(index);
					index++;
				}
				map.put("resultado",0);
			}else{
				throw new Exception("Error al eliminar empresa contacto idEmpresaEliminada="+idEmpresaEliminada);
			}														
		}catch(Exception ex){
			map.put("resultado",1);
			log.error("error eliminarRepresentanteLegal", ex);
		}			
        return map; 
	}
	
	/**
	 * busca representantes legales de la empresa supervisada
	 * @param rows
	 * @param page
	 * @param sidx
	 * @param sord
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/findRepresentantesLegalesEmpresa", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> findRepresentantesLegalesEmpresa(int rows, int page, String sidx, String sord, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		if (true) {//user != null) {
			try {
				log.info("procesando GET para RequestMapping de /findRepresentantesLegalesEmpresa");
				log.debug("buscando representantes legales de empresa con filtros: " +
						"rows = " + rows + ", " +
						"page = " + page + ", " +
						"sidx = " + sidx + ", " +
						"sord = " + sord);
				//recuperar lista de sesion
				listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(session);
				Long contador = new Long(listaRepresentantesLegalesEmpresaSupervisada.size());
				int indiceInicial = (page - 1) * rows;
				int indiceFinal= indiceInicial + rows;
				List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisadaPaginado = listaRepresentantesLegalesEmpresaSupervisada.subList(indiceInicial , indiceFinal > listaRepresentantesLegalesEmpresaSupervisada.size() ? listaRepresentantesLegalesEmpresaSupervisada.size() : indiceFinal); 
				Long numeroFilas = (contador/rows);
				if ((contador % rows) > 0){
					numeroFilas = numeroFilas + 1L;
				}
				map.put("total", numeroFilas);
				map.put("pagina", page);
				map.put("registros", contador);
				map.put("filas", listaRepresentantesLegalesEmpresaSupervisadaPaginado);
				
			} catch (Exception e){
				log.error(e.getMessage(), e);
			} 
		}
		return map;
	}
	
	/**
	 * Crea un representante legal
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/crearRepresentanteLegal", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearRepresentanteLegal(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /crearRepresentanteLegal");
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		try {
			listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
			EmpresaContactoViewDTO representanteLegal = (EmpresaContactoViewDTO) sesion.getAttribute(Constantes.SESION_REPRESENTANTE_LEGAL);
			sesion.removeAttribute(Constantes.SESION_REPRESENTANTE_LEGAL);
			listaRepresentantesLegalesEmpresaSupervisada.add(representanteLegal);
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/**
	 * Edita un representante legal 
	 * @param request
	 * @param sesion
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/editarRepresentanteLegal", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarRepresentanteLegal(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /editarRepresentanteLegal");
		Map<String, Object> map = new HashMap<String, Object>();
		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
		try {
			listaRepresentantesLegalesEmpresaSupervisada = getListRepresentanteLegalDTOView(sesion);
			EmpresaContactoViewDTO representanteLegal = (EmpresaContactoViewDTO) sesion.getAttribute(Constantes.SESION_REPRESENTANTE_LEGAL);
			sesion.removeAttribute(Constantes.SESION_REPRESENTANTE_LEGAL);
			Integer index = representanteLegal.getIndex();
			listaRepresentantesLegalesEmpresaSupervisada.set(index, representanteLegal);
			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	
	@RequestMapping(value = "/importarEmpresaSunat", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> importarEmpresaSunat(HttpServletRequest request, HttpSession sesion, Model model) {
		log.info("procesando GET para RequestMapping /importarEmpresaSunat");
		Map<String, Object> map = new HashMap<String, Object>();		
		try {			
			//llamar a guardar completo empresa sunat
			EmpresaCompletaViewDTO empresaCompletaView = (EmpresaCompletaViewDTO) sesion.getAttribute(Constantes.SESION_SUNAT_EMP);
			sesion.removeAttribute(Constantes.SESION_SUNAT_EMP);
			if(empresaCompletaView!=null){
				
				//guardamos la empresa cargada en base de datos
				empresaCompletaView = empresaSupervisadaService.crearEmpresaCompleta2(empresaCompletaView, getUsuario(sesion));
								
				List<EmpresaSupViewDTO> listaEmpresas = getListEmpresaSupervisadaDTOView(sesion);
				listaEmpresas.clear();
				listaEmpresas.add(empresaCompletaView.getEmpresa());
				
				List<DireccionEmpSupViewDTO> listaDireccionEmpresa = getListDireccionEmpresaSupDTOView(sesion);
				listaDireccionEmpresa.clear();
				if(!CollectionUtils.isEmpty(empresaCompletaView.getListaDirecciones())){
					int index = 0;					
					for(DireccionEmpSupViewDTO direccoinView : empresaCompletaView.getListaDirecciones()){	
						direccoinView.setIndex(0);
						listaDireccionEmpresa.add(direccoinView);
						index++;						
					}
				}
				List<EmpresaContactoViewDTO> listaRepresentantesEmpresa = getListRepresentanteLegalDTOView(sesion);
				listaRepresentantesEmpresa.clear();				
				if(!CollectionUtils.isEmpty(empresaCompletaView.getListaRepresentantes())){
					int index = 0;
					for(EmpresaContactoViewDTO repView : empresaCompletaView.getListaRepresentantes()){
						repView.setIndex(index);
						listaRepresentantesEmpresa.add(repView);
						index++;
					}
				}
				map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
			}else{
				throw new Exception("No existe empresa supervisada completa en sesion");
			}	
		} catch(EmpresaSupervisadaException e){
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
			if(!StringUtil.isEmpty(e.getCodigoWS())){
				map.put("mensaje",PropertyUtils.getProperty(e.getCodigoWS()));
			}else{
				map.put("mensaje","Error al crear empresa supervisada");
			}
					
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
			map.put("mensaje","error al buscar empresa en sunat");
        }		
        return map;
	}
	
	

}
