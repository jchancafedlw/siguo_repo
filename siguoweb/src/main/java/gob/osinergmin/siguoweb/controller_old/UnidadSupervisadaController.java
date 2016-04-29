/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.controller_old;

import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
//import gob.osinergmin.siguocommon.domain.dto.ActividadDTO;
//import gob.osinergmin.siguocommon.domain.dto.AlmacenamientoDTO;
//import gob.osinergmin.siguocommon.domain.dto.CertificadoConformidadDTO;
//import gob.osinergmin.siguocommon.domain.dto.CompartimientoDTO;
//import gob.osinergmin.siguocommon.domain.dto.ConfiguracionDTO;
//import gob.osinergmin.siguocommon.domain.dto.CriterioDTO;
//import gob.osinergmin.siguocommon.domain.dto.DireccionEmpresaSupDTO;
//import gob.osinergmin.siguocommon.domain.dto.DireccionUnidadSupDTO;
//import gob.osinergmin.siguocommon.domain.dto.EmpresaSupervisadaDTO_old;
//import gob.osinergmin.siguocommon.domain.dto.ExpedienteDTO;
//import gob.osinergmin.siguocommon.domain.dto.MaestroColumnaDTO;
//import gob.osinergmin.siguocommon.domain.dto.ModuloDTO;
//import gob.osinergmin.siguocommon.domain.dto.ModuloXActividadDTO;
//import gob.osinergmin.siguocommon.domain.dto.PlacaDTO;
//import gob.osinergmin.siguocommon.domain.dto.PolizaDTO;
//import gob.osinergmin.siguocommon.domain.dto.ProductoDTO;
//import gob.osinergmin.siguocommon.domain.dto.ProductoPorCompartimientoDTO;
//import gob.osinergmin.siguocommon.domain.dto.RegistroHidrocarburoDTO;
//import gob.osinergmin.siguocommon.domain.dto.UnidadMedidaDTO;
//import gob.osinergmin.siguocommon.domain.dto.UnidadSupervisadaDTO;
//import gob.osinergmin.siguocommon.domain.ui.FiltroProducto;
//import gob.osinergmin.siguocommon.domain.ui.FiltroUnidadSupervisada;
//import gob.osinergmin.siguocommon.domain.ws.RequestBuscarUnidadSupervisada;
//import gob.osinergmin.siguocommon.domain.ws.ResponseBuscarUnidadSupervisada;
//import gob.osinergmin.siguocommon.remote.UnidadSupervisadaEndpoint;
import gob.osinergmin.siguoweb.controller.DialogCreacionDetalleEdicionDireccionController;
import gob.osinergmin.siguoweb.controller.ModuloDatosAlmacenamientoController;
//import gob.osinergmin.siguoweb.domain_old.dto.ArbolDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionEmpresaSupDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionUnidadSupDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.EmpresaSupervisadaDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.InformeTecnicoDTOview;
//import gob.osinergmin.siguoweb.domain_old.dto.RepresentanteLegalDTOView;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.CIIUViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service_old.ActividadService;
import gob.osinergmin.siguoweb.service_old.ProductoService;
import gob.osinergmin.siguoweb.service_old.UnidadMedidaService;
import gob.osinergmin.siguoweb.service_old.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.service_old.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util_old.Constantes;
import gob.osinergmin.siguoweb.util_old.ConstantesWeb;
import java.beans.PropertyEditorSupport;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//@Scope("session")
//@Controller
//@RequestMapping("/unidadSupervisada")
public class UnidadSupervisadaController {

//	@Value("${serverPort}")
//    private String cadena;
	
//	private static final Logger log = LoggerFactory.getLogger(UnidadSupervisadaController.class);
//	@Value("${empresa.supervisada.tipo.documento.codigo.dni}")
//	private String codigoTipoDocumentoDni;
//	@Value("${empresa.supervisada.tipo.documento.codigo.ruc}")
//	private String codigoTipoDocumentoRuc;	
//	@Value("${empresa.supervisada.tipo.documento.codigo.ce}")
//	private String codigoTipoDocumentoCe;
//	
//	
//	/************************************************** ATRIBUTOS UNIDAD SUPERVISADA **************************************************/
//	private List<DireccionUnidadSupDTOView> listaDireccionesUnidadSupervisada = new ArrayList<DireccionUnidadSupDTOView>();
//	/************************************************** FIN ATRIBUTOS UNIDAD SUPERVISADA **************************************************/
//
//	
//	private List<UnidadSupervisadaDTO> listadoUnidadSupervisada = new ArrayList<UnidadSupervisadaDTO>();
//	private Long idActividad;
//	
//	@Inject
//	private MaestroColumnaService maestroColumnaService; 
//		
//	@InitBinder
//	public void binder(WebDataBinder binder) {
//		binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
//			public void setAsText(String value) {
//				try {
//					setValue(new SimpleDateFormat("dd/MM/yyyy").parse(value));
//				} catch (ParseException e) {
//					setValue(null);
//				}
//			}
//
//			public String getAsText() {
//				return new SimpleDateFormat("dd/MM/yyyy")
//						.format((Date) getValue());
//			}
//
//		});
//	}
//		
//	
//	/**
//	 * Iniciar las listas en sesion
//	 * @param sesion Session Http
//	 */
//	private void inicializarUnidadSupervisada(HttpSession sesion){
//		//seteamos el usuario en sesion
//		UsuarioViewDTO usuarioView = new  UsuarioViewDTO();
//		usuarioView.setCodigo("USU01");
//		usuarioView.setTerminal("terminal");
//		sesion.setAttribute(Constantes.SESION_USUARIO, usuarioView);		
//		try{
//			MaestroColumnaViewDTO tipoDni = maestroColumnaService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, codigoTipoDocumentoDni);
//			MaestroColumnaViewDTO tipoRuc = maestroColumnaService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, codigoTipoDocumentoRuc);
//			MaestroColumnaViewDTO tipoCe = maestroColumnaService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, codigoTipoDocumentoCe);			
//			sesion.setAttribute(Constantes.SESION_TIPO_DOC_DNI,tipoDni);
//			sesion.setAttribute(Constantes.SESION_TIPO_DOC_RUC,tipoRuc);
//			sesion.setAttribute(Constantes.SESION_TIPO_DOC_CE,tipoCe);			
//		}catch(Exception ex){
//			log.error("error al buscar tipos documnento", ex);
//		}		
//		//modulo datos empresa
//		sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, new ArrayList<EmpresaSupViewDTO>());
//		sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, new ArrayList<DireccionEmpSupViewDTO>());
//		sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, new ArrayList<EmpresaContactoViewDTO>());		
//		//modulo datos tecnicos local de venta
//		sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, new ArrayList<ProductoDTO>());		
//		sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, new ArrayList<CertificadoConformidadDTO>());
//		//modulo datos tecnicos transporte
//		sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, new ArrayList<InformeTecnicoDTOview>());				
//		sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA, new ArrayList<DireccionUnidadSupDTOView>());
//		//modulo documentos	
//		sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, new ArrayList<ExpedienteDTO>()); 		//listaExpedientes = new ArrayList<ExpedienteDTO>();
//		//modulo datos polizas
//		sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, new ArrayList<PolizaViewDTO>());
//		//modulo placas
//		sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, new ArrayList<PlacaDTO>());		//listaPlacas	 = new ArrayList<PlacaDTO>();
//		//modulo rho
//		sesion.setAttribute(Constantes.SESION_LISTA_RHO, new ArrayList<RegistroHidrocarburoDTO>());
//		//modulo alamcenamiento		
//		sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, ModuloDatosAlmacenamientoController.gerAlmacenamiento());
//		sesion.setAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO, ModuloDatosAlmacenamientoController.getCompartimiento());		
//	}
//	
//	/************************************************** METODOS DATOS GENERALES **************************************************/
//	
//	//TOOD repetido en EmpresaSupervisadaController
//	private List<MaestroColumnaDTO> getListaTipoDireccion(Long idActividad){
//		List<MaestroColumnaDTO> listaTiposDireccion = new ArrayList<MaestroColumnaDTO>();
//		MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
//		if (idActividad.equals(new Long(-1))) {
//			maestroColumna.setIdMaestroColumna(new Long(76));
//			maestroColumna.setDescripcion("LEGAL");
//			listaTiposDireccion.add(maestroColumna);
//		} else if (idActividad.equals(new Long(1))) {
//			maestroColumna.setIdMaestroColumna(new Long(6));
//			maestroColumna.setDescripcion("PECNOCTACION");
//			listaTiposDireccion.add(maestroColumna);
//		} else if (idActividad.equals(new Long(2))) {
//			maestroColumna.setIdMaestroColumna(new Long(75));
//			maestroColumna.setDescripcion("ESTABLECIMIENTO");
//			listaTiposDireccion.add(maestroColumna);
//		}
//		return listaTiposDireccion;
////	    List<MaestroColumnaDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_DIRECCION);
//	}
//	
//	
//	@RequestMapping ( value = "/openDialogNuevaDireccionUnidad" , method = RequestMethod.GET )
//	public String openDialogNuevaDireccionUnidad(HttpSession sesion, Model model,
//			HttpSession session, final RedirectAttributes redirectAttributes) {
//	    	List<MaestroColumnaDTO> listaTiposDireccion = getListaTipoDireccion(idActividad);
//		redirectAttributes.addFlashAttribute("listaTiposDireccion",listaTiposDireccion);
//		redirectAttributes.addFlashAttribute("idDialog", "dlgNuevaDireccionUnidad");
//		redirectAttributes.addFlashAttribute("tituloDialog", "Nueva Dirección Unidad");
//		redirectAttributes.addFlashAttribute("listenerJS", "mantenimientoUnidad.listenerDlgNuevaDireccionUnidad()");
//		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_UNIDAD);
//        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initCreacion"; 
//	}
//	
//	@RequestMapping ( value = "/openDialogDetalleDireccionUnidad" , method = RequestMethod.GET )
//	public String openDialogDetalleDireccionUnidad(int index, HttpSession sesion, Model model,
//			HttpSession session, final RedirectAttributes redirectAttributes) {
//		DireccionDTOView direccionUnidad = listaDireccionesUnidadSupervisada.get(index);
//		direccionUnidad.setIndex(index);
//		List<MaestroColumnaDTO> listaTiposDireccion = getListaTipoDireccion(idActividad);
//		redirectAttributes.addFlashAttribute("listaTiposDireccion",listaTiposDireccion);
//		redirectAttributes.addFlashAttribute(Constantes.SESION_DIRECCION, direccionUnidad);
//		redirectAttributes.addFlashAttribute("idDialog", "dlgDetalleDireccionUnidad");
//		redirectAttributes.addFlashAttribute("tituloDialog", "Detalle Dirección Unidad");
//		redirectAttributes.addFlashAttribute("listenerJS", "listenerDlgDetalleDireccionUnidad()");
//        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initDetalle"; 
//	}
//	
//	@RequestMapping ( value = "/openDialogEdicionDireccionUnidad" , method = RequestMethod.GET )
//	public String openDialogEdicionDireccionUnidad(int index, HttpSession sesion, Model model,
//			HttpSession session, final RedirectAttributes redirectAttributes) {
//		DireccionDTOView direccionUnidad = listaDireccionesUnidadSupervisada.get(index);
//		direccionUnidad.setIndex(index);
//		List<MaestroColumnaDTO> listaTiposDireccion = getListaTipoDireccion(idActividad);
//		redirectAttributes.addFlashAttribute("listaTiposDireccion",listaTiposDireccion);
//		redirectAttributes.addFlashAttribute(Constantes.SESION_DIRECCION, direccionUnidad);
//		redirectAttributes.addFlashAttribute("idDialog", "dlgEdicionDireccionUnidad");
//		redirectAttributes.addFlashAttribute("tituloDialog", "Editar Dirección Unidad");
//		redirectAttributes.addFlashAttribute("listenerJS", "mantenimientoUnidad.listenerDlgEdicionDireccionUnidad()");
//		redirectAttributes.addFlashAttribute(Constantes.SESION_CLASE_DIRECCION, DialogCreacionDetalleEdicionDireccionController.DIRECCION_UNIDAD);
//        return "redirect:/pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/initEdicion"; 
//	}
//	
//	@RequestMapping(value = "/findDireccionesUnidad", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> findDireccionesUnidad(int rows, int page, String sidx, String sord, HttpSession session) {
//		Map<String, Object> map = new HashMap<String, Object>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		if (true) {//user != null) {
//			try {
//				log.info("procesando GET para RequestMapping de /findDireccionesUnidad");
//				log.debug("buscando direcciones de unidad con filtros: " +
//						"rows = " + rows + ", " +
//						"page = " + page + ", " +
//						"sidx = " + sidx + ", " +
//						"sord = " + sord);
//				
//				Long contador = new Long(listaDireccionesUnidadSupervisada.size());
//				int indiceInicial = (page - 1) * rows;
//				int indiceFinal= indiceInicial + rows;
//				List<DireccionUnidadSupDTOView> listaDireccionesUnidadSupervisadaPaginada = listaDireccionesUnidadSupervisada.subList(indiceInicial , indiceFinal > listaDireccionesUnidadSupervisada.size() ? listaDireccionesUnidadSupervisada.size() : indiceFinal); 
//				Long numeroFilas = (contador/rows);
//				if ((contador % rows) > 0){
//					numeroFilas = numeroFilas + 1L;
//				}
//				map.put("total", numeroFilas);
//				map.put("pagina", page);
//				map.put("registros", contador);
//				map.put("filas", listaDireccionesUnidadSupervisadaPaginada);
//				
//			} catch (Exception e){
//				log.error(e.getMessage(), e);
//			} 
//		}
//		return map;
//	}
//	
//	
//	/**
//	 * Editar una coordenada de direccion de dirreccion unidad
//	 * @param request
//	 * @param sesion
//	 * @param model
//	 * @param coordenadaX
//	 * @param coordenadaY
//	 * @param indice
//	 * @return
//	 */
//	@RequestMapping(value = "/editarCoordenadasDireccionUnidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> editarCoordenadasDireccionUnidad(HttpServletRequest request, HttpSession sesion, Model model,String coordenadaX, String coordenadaY, int indice) {
//		log.info("procesando GET para RequestMapping /editarCoordenadasDireccionEmpresa");
//		Map<String, Object> map = new HashMap<String, Object>();
//		try {
//			DireccionUnidadSupDTOView direccion;//=(DireccionEmpresaSupDTOView) sesion.getAttribute(Constantes.SESION_DIRECCION);
//			direccion=listaDireccionesUnidadSupervisada.get(indice);
//			direccion.setCoordenadaXY(coordenadaX,coordenadaY);
//			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return map;
//	}
//	
//	//TODO repetido en EmpresaSupervisadaController
//	private DireccionUnidadSupDTOView copiarDireccionPrincipal(DireccionEmpresaSupDTOView direccionPrincipal, Long idActividad){
//		DireccionEmpresaSupDTO direccionPrincipalDTO = direccionPrincipal.getDireccion();		
//		DireccionUnidadSupDTOView direccionUS = new DireccionUnidadSupDTOView();
//		DireccionUnidadSupDTO direccionUSDTO = new DireccionUnidadSupDTO();
//		direccionUSDTO.setId(new Long(1));
//		direccionUSDTO.setActivo(direccionPrincipalDTO.getActivo());
//		direccionUSDTO.setBlockChalet(direccionPrincipalDTO.getBlockChalet());
//		direccionUSDTO.setDescripcion(direccionPrincipalDTO.getDescripcion());
//		direccionUSDTO.setEtapa(direccionPrincipalDTO.getEtapa());
//		direccionUSDTO.setIdDepartamento(direccionPrincipalDTO.getIdDepartamento());
//		direccionUSDTO.setIdUnidadSupervisada(1L);
//		direccionUSDTO.setIdDistrito(direccionPrincipalDTO.getIdDistrito());
//		direccionUSDTO.setIdProvincia(direccionPrincipalDTO.getIdProvincia());
//		direccionUSDTO.setInterior(direccionPrincipalDTO.getInterior());
//		direccionUSDTO.setKilometro(direccionPrincipalDTO.getKilometro());
//		direccionUSDTO.setLote(direccionPrincipalDTO.getLote());
//		direccionUSDTO.setManzana(direccionPrincipalDTO.getManzana());
//		direccionUSDTO.setNombreVia(direccionPrincipalDTO.getNombreVia());
//		direccionUSDTO.setNumeroDepartamento(direccionPrincipalDTO.getNumeroDepartamento());
//		direccionUSDTO.setNumeroVia(direccionPrincipalDTO.getNumeroVia());
//		direccionUSDTO.setReferencia(direccionPrincipalDTO.getReferencia());
//		direccionUSDTO.setTipoDireccion(direccionPrincipalDTO.getTipoDireccion());
//		direccionUSDTO.setTipoVia(direccionPrincipalDTO.getTipoVia());
//		direccionUSDTO.setUrbanizacion(direccionPrincipalDTO.getUrbanizacion());
//		direccionUS.setNombreDepartamento(direccionPrincipal.getNombreDepartamento());
//		direccionUS.setNombreProvincia(direccionPrincipal.getNombreProvincia());
//		direccionUS.setNombreDistrito(direccionPrincipal.getNombreDistrito());
//		direccionUS.setCodigoTipoVia(direccionPrincipal.getCodigoTipoVia());
//		direccionUS.setDescripcionTipoVia(direccionPrincipal.getDescripcionTipoVia());
//		if(idActividad.equals(new Long(1))){
//		    direccionUS.setCodigoTipoDireccion("PECN");
//		    direccionUS.setDescripcionTipoDireccion("PECNOCTACION");    
//		}else if(idActividad.equals(new Long(2))){
//		    direccionUS.setCodigoTipoDireccion("ESTB");
//		    direccionUS.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//		}
//		direccionUS.setIdDireccion(new Long(1));
//		direccionUS.setDireccion(direccionUSDTO);
//		
//		CoordenadaDTO coordenada = new CoordenadaDTO();  
//		coordenada = direccionPrincipal.getCoordenada();
//		direccionUS.setCoordenada(coordenada);
//		
//		return direccionUS;
//	}
//	
//	@RequestMapping(value = "/copyDireccionPrincipal", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> copyDireccionPrincipal(HttpServletRequest request, HttpSession sesion, Model model) {
//		log.info("procesando GET para RequestMapping /copyDireccionPrincipal");
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
//		try {
//			if (listaDireccionesEmpresaSupervisada == null 
//					|| listaDireccionesEmpresaSupervisada.size() == 0){
//				map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//				map.put(ConstantesWeb.VV_MENSAJE, "Ingrese una Dirección Principal");
//				return map;
//			}
//			
//			DireccionUnidadSupDTOView direccionUS = copiarDireccionPrincipal(listaDireccionesEmpresaSupervisada.get(0), idActividad);
//			listaDireccionesUnidadSupervisada.clear();
//			listaDireccionesUnidadSupervisada.add(direccionUS);
//			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//            
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return map;
//	}
//	
//	@RequestMapping(value = "/crearDireccionUnidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> crearDireccionUnidad(HttpServletRequest request, HttpSession sesion, Model model) {
//		log.info("procesando GET para RequestMapping /crearDireccionUnidad");
//		Map<String, Object> map = new HashMap<String, Object>();
//		try {
//			DireccionUnidadSupDTOView direccion = (DireccionUnidadSupDTOView) sesion.getAttribute(Constantes.SESION_DIRECCION);
//			
//			///////////////////////////////////////////////////////////////////
////			CoordenadaDTO coordenada = new CoordenadaDTO();
////			coordenada.setEstado("SI");
////			coordenada.setIdCoordenada(1L);
////			gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO tipo = new gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO();
////			tipo.setDescripcion("GPS");
////			coordenada.setTipoCoordenada(tipo);
//			PuntoDTO punto = new PuntoDTO();
////			punto.setIdPunto(1L);
////			punto.setCoordenadaX("");
////			punto.setCoordenadaY("");
//////			punto.setCoordenadaX("-77.03108355402946");
//////			punto.setCoordenadaY("-12.048584624181858");
////			coordenada.agregarPunto(punto);
////			direccion.setCoordenada(coordenada);
//			///////////////////////////////////////////////////////////////////
//			direccion.setIdDireccion(new Long(listaDireccionesUnidadSupervisada.size()));
//			log.info("Coodenada = "+direccion.getCoordenadaTexto());
//			sesion.removeAttribute(Constantes.SESION_DIRECCION);
//			listaDireccionesUnidadSupervisada.add(direccion);
//			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//            
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return map;
//	}
//	
//	@RequestMapping(value = "/editarDireccionUnidad", method = RequestMethod.GET)
//    public @ResponseBody
//    Map<String, Object> editarDireccionUnidad(HttpServletRequest request, HttpSession sesion, Model model) {
//		log.info("procesando GET para RequestMapping /editarDireccionUnidad");
//		Map<String, Object> map = new HashMap<String, Object>();
//		try {
//			DireccionUnidadSupDTOView direccion = (DireccionUnidadSupDTOView) sesion.getAttribute(Constantes.SESION_DIRECCION);
//			sesion.removeAttribute(Constantes.SESION_DIRECCION);
//			Integer index = direccion.getIndex();
//			direccion.setIndex(null);
//			listaDireccionesUnidadSupervisada.set(index, direccion);
//			map.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);
//            
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
//        }
//        return map;
//	}
//	
//	@RequestMapping ( value = "/eliminarDireccionUnidad" , method = RequestMethod.POST )
//	public @ResponseBody Map<String, Object> eliminarDireccionUnidad(Integer indice,HttpSession sesion, Model model, HttpSession session) {
//		Map<String, Object> map = new HashMap<String, Object>();
//		int indiceInt = indice;
//		listaDireccionesUnidadSupervisada.remove(indiceInt);	
//		map.put("resultado",0);
//        return map; 
//	}
//	
//	@RequestMapping ( value = "/guardarDatosUnidad" , method = RequestMethod.POST )
//	public @ResponseBody Map<String, Object> guardarDatosUnidad(boolean guardarDireccion, HttpSession sesion, Model model, HttpSession session) {
//		Map<String, Object> map = new HashMap<String, Object>();
//		if(guardarDireccion){
//		    if(!CollectionUtils.isEmpty(listaDireccionesUnidadSupervisada) && listaDireccionesUnidadSupervisada.size()>=1 ) {
//			map.put("resultado",0);
//		    }else {
//			map.put("resultado",1);
//        		map.put("error", "Dirección principal requerida");
//		    }    
//		}else{
//		    map.put("resultado",0);
//		}
//							
//        return map; 
//	}	
//	
//	@RequestMapping(value = "/findCIIPrincipal", method = RequestMethod.GET)
//	public @ResponseBody List<String> findCIIPrincipal(String term){
//		log.info("procesando POST para RequestMapping /findCIIPrincipal");
//		List<String> listaCIIPrincipal = new ArrayList<String>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		try {
//		    listaCIIPrincipal.add("CAZA ORDINARIA Y SERVICIOS CONEXOS");
//		    listaCIIPrincipal.add("CONSULTORES  PROG. Y SUMIN. INFORMATIC.");
//		    listaCIIPrincipal.add("CRIA DE ANIMALES DOMESTICOS");
//		    listaCIIPrincipal.add("CRIA DE GANADO");
//		    listaCIIPrincipal.add("CULTIVO DE FRUTAS");
//		    listaCIIPrincipal.add("CULTIVO DE HORTALIZAS Y LEGUMBRES");
//		    listaCIIPrincipal.add("CULTIVOS DE CEREALES");
//		    listaCIIPrincipal.add("EXPLOTACION MIXTA");
//		    listaCIIPrincipal.add("PESCA, EXPLOT. CRIADEROS DE PECES");
//		    listaCIIPrincipal.add("SERVICIOS AGRICOLAS, GANADERAS");
//		    listaCIIPrincipal.add("SILVICULTURA Y EXT. DE MADERA");
//		    int i=0;
//		    while(i < listaCIIPrincipal.size()){
//			String nombre = listaCIIPrincipal.get(i);
//			if (nombre.toUpperCase().startsWith(term.toUpperCase())){
//			    i++;
//			}else{
//			    listaCIIPrincipal.remove(i);
//			}
//		    }
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//		}				
//		return listaCIIPrincipal;
//	}
//	
//	@RequestMapping(value = "/findCIIPrincipal2", method = RequestMethod.GET)
//	public @ResponseBody Map<String, Object> findCIIPrincipal2(){
//		log.info("procesando POST para RequestMapping /findCIIPrincipal");
////		List<EmpresaSupAutoCompleteViewDTO> listaCIIPrincipal = new ArrayList<EmpresaSupAutoCompleteViewDTO>();
////		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		Map<String, Object> result = new HashMap<String, Object>();  
//		try {
//			List<MaestroColumnaViewDTO> listaCius = maestroColumnaService.buscarTodos("CIIU");	
//			List<CIIUViewDTO> listaCiusView = new ArrayList<CIIUViewDTO>();
//			CIIUViewDTO ciudView = null;
//			for(MaestroColumnaViewDTO maestroView : listaCius){
//				ciudView = new CIIUViewDTO();
//				ciudView.setId(maestroView.getIdMaestroColumna());
//				ciudView.setCodigo(maestroView.getCodigo());
//				ciudView.setLabel(maestroView.getDescripcion());
//				ciudView.setValue(maestroView.getDescripcion());
//				listaCiusView.add(ciudView);
//			}						
//			result.put("ciius", listaCiusView);
//			result.put("resultado", "0");
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//			result.put("resultado", "1");
//		}				
//		return result;
//	}
//	
//	/**************************************************FIN METODOS DATOS GENERALES **************************************************/
//
//	
//	
//	
//	
//	
//	
//	
//	/************************************************** METODOS CERTIFICADO **************************************************/
//	
//	@RequestMapping(value = "/findPlantasEnvasadoras", method = RequestMethod.GET)
//	public @ResponseBody List<String> findPlantasEnvasadoras(String term){
//		log.info("procesando POST para RequestMapping /findPlantasEnvasadoras");
//		List<String> listaNombresComercialesPlantasEnvasadoras = new ArrayList<String>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
//		try {
//			listaNombresComercialesPlantasEnvasadoras.add("ABASTIBLE GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("ANTA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("COSTA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("DELTA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("EXACTO GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("ECONO GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("FLAMA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("FUL GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("INTI GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("LIDER GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("LIMA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("LLAMA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("MEGA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("METRO GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("PURO GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("REPSOL GAS DEL PERU S.A.");
//			listaNombresComercialesPlantasEnvasadoras.add("SURSA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("VITA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("VILLA GAS");
//			listaNombresComercialesPlantasEnvasadoras.add("ZETA GAS");
//			int i=0;
//			while(i < listaNombresComercialesPlantasEnvasadoras.size()){
//				String nombre = listaNombresComercialesPlantasEnvasadoras.get(i);
//				if (nombre.toUpperCase().startsWith(term.toUpperCase())){
//					i++;
//				}else{
//					listaNombresComercialesPlantasEnvasadoras.remove(i);
//				}
//			}
////		} catch (MaestroColulmnaException e) {
////			log.error( e.getMessage() , e);
////			map.put("error", e.getMessage());
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//		}				
//		return listaNombresComercialesPlantasEnvasadoras;
//	}
//	
//	
//	
//	
//	
//	
//	
//	private static final String TIPO_ALMACENAMIENTO="TIPO_ALMACENAMIENTO";
//	
//	@Autowired
//	private ProductoService productoService;
//	@Autowired
//	private UnidadMedidaService unidadMedidaService;
////	@Autowired
////	private MaestroColumnaService maestroColumnaService;
////	@Autowired
//	private ActividadService actividadService;
//
//	@Autowired
//	private UnidadSupervisadaService unidadSupervisadaService;
//	@Inject
//	private UnidadSupervisadaEndpoint unidadSupervisadaEndpoint;
//	List<ActividadDTO> listaActividades = new ArrayList<ActividadDTO>();
//	List<ModuloDTO> listaModulos = new ArrayList<ModuloDTO>();
//	List<PlacaDTO> listaPlaca = new ArrayList<PlacaDTO>();
//	List<PolizaViewDTO> listaPoliza = new ArrayList<PolizaViewDTO>();
//	List<CompartimientoDTO> listaCompartimiento = new ArrayList<CompartimientoDTO>();
//	List<AlmacenamientoDTO> listaAlmacenamiento = new ArrayList<AlmacenamientoDTO>();	
//
//	@RequestMapping(method = RequestMethod.GET)
//	public String busqueda(Integer tipoBusqueda, Model model, HttpSession sesion) {
//
//		try {
//			listaActividades = new ArrayList<ActividadDTO>();
//			ActividadDTO aux;
//			aux = new ActividadDTO();
//			aux.setCodigo("046");
//			aux.setNombre("Distribuidor minorista de combustibles liquidos");
//			listaActividades.add(aux);
//			aux = new ActividadDTO();
//			aux.setCodigo("060");
//			aux.setNombre("Medio de Transporte de CL y/o OPDH en camión tanque/camión cisterna");
//			listaActividades.add(aux);
//			aux = new ActividadDTO();
//			aux.setCodigo("072");
//			aux.setNombre("Medio de Transporte de GL  a granel  en camión tanque/camión cisterna");
//			listaActividades.add(aux);
//			aux = new ActividadDTO();
//			aux.setCodigo("073");
//			aux.setNombre("Medio de Transporte de GLP en cilindros en camioneta Pick Up, camioneta baranda y camiones");
//			listaActividades.add(aux);
//
//			aux = new ActividadDTO();
//			aux.setCodigo("074");
//			aux.setNombre("Local de venta de GLP en cilindros con cpacidad menos a 5,000kg");
//			listaActividades.add(aux);
//			aux = new ActividadDTO();
//			aux.setCodigo("078");
//			aux.setNombre("Local de venta de GLP en cilindros con cpacidad mayor a 5,000kg");
//			listaActividades.add(aux);
//			// listaActividades= moduloService.findAll(SfhActvddes.class);
//
//			model.addAttribute("listaActividades", listaActividades);
//
//		} catch (Exception ex) {
//			// log.error("", ex);
//		}
//		return "unidadSupervisada/mantenimiento/busqueda";
//	}
//
//	@RequestMapping(value = "/find", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> list(String codigoOsinerg, int rows, int page,
//			HttpSession session) {
//		
////		log.info(cadena);
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//
//		CriterioDTO criterioDTO = new CriterioDTO();
//		criterioDTO.setCodigoOsinerg(codigoOsinerg);
//
//		try {
//			int inicio = 0;
//			List<UnidadSupervisadaDTO> listado = null;
//			FiltroUnidadSupervisada filtro = new FiltroUnidadSupervisada();
//			filtro.setCodigoOsinergmin("1");
//			filtro.setNroRHO("w");
//			filtro.setPlaca("h");
//			filtro.setDireccion("s");
//			filtro.setNroInforme("s");
//			filtro.setNroExpediente("d");
//			filtro.setCiiuPrincipal("s");
//			filtro.setRazonSocial("ww");
//			filtro.setIdActividad((long) 1);
//			filtro.setNroDocumento("s");
//			filtro.setIdEmpresaBandera((long) 1);
//			RequestBuscarUnidadSupervisada requestBuscarUnidadSupervisada = new RequestBuscarUnidadSupervisada();
//			inicio = rows * page - rows;
//			filtro.setStartIndex(inicio);
//			filtro.setResultsNumber(rows);
//			requestBuscarUnidadSupervisada.setFiltroUnidad(filtro);
//			ResponseBuscarUnidadSupervisada responseBuscarUnidadSupervisada;
//
////			responseBuscarUnidadSupervisada = unidadSupervisadaEndpoint
////					.buscarUnidadSupervisada(requestBuscarUnidadSupervisada);
////			int cuenta = responseBuscarUnidadSupervisada.getContador()
////					.intValue();
//			int total = 0;
//
////			if (cuenta > 0) {
////				total = (int) Math.ceil((double) cuenta / (double) rows);
////				if (page > total) {
////					page = total;
////				}
////
////				listado = responseBuscarUnidadSupervisada
////						.getListUnidadSupervisada();
////			}
//			
//			listado = new ArrayList<UnidadSupervisadaDTO>();
//			
//            UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(1));
//            unidad.setCodigoOsinergmin("100192");
//            unidad.setNombreComercial("TRANSPORTES LINDSAY S.A.C");
//            unidad.setNroRho("100192-060-070113");  
//            
//            DireccionUnidadSupDTO direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("CALLE SIN RETORNO 102 601 MZ E LT 2 KM 10");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("LIMA");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            PlacaDTO pl=new PlacaDTO();
//            pl.setNroPlaca("B4D-856");
//            List listaPlacas= new ArrayList<PlacaDTO>();
//            listaPlacas.add(pl);
//            unidad.setPlacaList(listaPlacas);
//            
//            
//            
//            ActividadDTO actividad = new ActividadDTO();                
//            actividad.setIdActividad(new Long(1));
//            actividad.setCodigo("2_1");
//            actividad.setNombre("060 - CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLES LIQUIDOS Y OPDH");                                                                             
//            unidad.setActividad(actividad);
//            
//            EmpresaSupervisadaDTO_old emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre("TRANSPORTES LINDSAY S.A.C");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);
//            ///////////////////////////////////////////////////
//            
//            unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(2));
//            unidad.setCodigoOsinergmin("100162");
//            unidad.setNombreComercial("NORA HUARCAYA CCANTO");
//            unidad.setNroRho("100162-074-271212");  
//            
//            direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("AVENIDA CÉSAR VALLEJO 2162 601 MZ E LT 2 KM 10 ");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("LIMA");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            actividad = new ActividadDTO();       
//            actividad.setIdActividad(new Long(2));
//            actividad.setCodigo("1_1");
//            actividad.setNombre("074 - LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");                                                                           
//            unidad.setActividad(actividad);
//            
//            emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre("NORA HUARCAYA CCANTO");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);
//            ///////////////////////////////////////////////////
//            unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(3));
//            unidad.setCodigoOsinergmin("100238");
//            unidad.setNombreComercial("DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC");
//            unidad.setNroRho("1002380");  
//            
//            direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("AVENIDA GRAU 120 LT 5 KM 10");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("LIMA");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            actividad = new ActividadDTO(); 
//            actividad.setIdActividad(new Long(2));
//            actividad.setCodigo("1_1");
//            actividad.setNombre("074 - LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");                                                                           
//            unidad.setActividad(actividad);
//            
//            emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre("DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);
//            /////////////////////////////////////////////////////
//
//            unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(4));
//            unidad.setCodigoOsinergmin("100338");
//            unidad.setNombreComercial("SERVOSA CARGO S.A.C.");
//            unidad.setNroRho("100338-060-040313");
//            
//            direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("JIRON JAUJA 555 22 MZ D LT 1 KM 10");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("LIMA");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            pl=new PlacaDTO();
//            pl.setNroPlaca("C2L-998");
//            listaPlacas= new ArrayList<PlacaDTO>();
//            listaPlacas.add(pl);
//            unidad.setPlacaList(listaPlacas);
//            actividad = new ActividadDTO();
//            actividad.setIdActividad(new Long(1));
//            actividad.setCodigo("2_2");
//            actividad.setNombre("072 - CAMIÓN TANQUE / CAMIÓN CISTERNA - TRANSPORTE DE GLP A GRANEL");                                                                             
//            unidad.setActividad(actividad);
//            
//            emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre("SERVOSA CARGO S.A.C.");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);
//            ////////////////////////////////////////////////////
//            
//            
//            unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(5));
//            unidad.setCodigoOsinergmin("100474");
//            unidad.setNombreComercial(" TUSE PARDO NORA LUZ");
//            unidad.setNroRho("100474-074-240113");
//            
//            direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("JIRON MOQUEGUA 111 605 LT 2 KM 11");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("SANTA ANITA");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            pl=new PlacaDTO();
//            pl.setNroPlaca("");
//            listaPlacas= new ArrayList<PlacaDTO>();
//            listaPlacas.add(pl);
//            unidad.setPlacaList(listaPlacas);
//            actividad = new ActividadDTO();  
//            actividad.setIdActividad(new Long(2));
//            actividad.setCodigo("1_1");
//            actividad.setNombre("074 - LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");                                                                           
//            unidad.setActividad(actividad);
//            
//            emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre(" TUSE PARDO NORA LUZ");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);
//            /////////////////////////////////////////////////////////
//            
//            unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(6));
//            unidad.setCodigoOsinergmin("109096");
//            unidad.setNombreComercial("DISTRIBUIDORA DE GAS SANTA AURELIA");
//            unidad.setNroRho("109096-074-240414");
//            
//            direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("JR. LOS TOPACIOS SANTA AURELIA COOP. SANTA AURELIA MZ B2 LT 24");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("SANTA ANITA");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            pl=new PlacaDTO();
//            pl.setNroPlaca("");
//            listaPlacas= new ArrayList<PlacaDTO>();
//            listaPlacas.add(pl);
//            unidad.setPlacaList(listaPlacas);
//            actividad = new ActividadDTO();  
//            actividad.setIdActividad(new Long(2));
//            actividad.setCodigo("1_1");
//            actividad.setNombre("074 - LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");                                                                           
//            unidad.setActividad(actividad);
//            
//            emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre("HUGO JESUS SANTIVAÑEZ CHUITON");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);
//            
////            //añadiendo transporte con data 'real'
////            
////            unidad = new UnidadSupervisadaDTO();
////            unidad.setIdUnidadSupervisada(new Long(5));
////            unidad.setCodigoOsinergmin("100474");
////            unidad.setNombreComercial(" TUSE PARDO NORA LUZ");
////            unidad.setNroRho("100474-074-240113");
////            
////            direccion = new DireccionUnidadSupDTO();
////            direccion.setFullDireccion("JIRON MOQUEGUA 111 605 LT 2 KM 11");
////            direccion.setNombreDepartamento("LIMA");
////            direccion.setNombreProvincia("LIMA");
////            direccion.setNombreDistrito("SANTA ANITA");
////            unidad.setDireccionUnidadSupBusqueda(direccion);
////            
////            pl=new PlacaDTO();
////            pl.setNroPlaca("");
////            listaPlacas= new ArrayList<PlacaDTO>();
////            listaPlacas.add(pl);
////            unidad.setPlacaList(listaPlacas);
////            actividad = new ActividadDTO();  
////            actividad.setIdActividad(new Long(2));
////            actividad.setCodigo("1_1");
////            actividad.setNombre("074 - LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");                                                                           
////            unidad.setActividad(actividad);
////            
////            emp = new EmpresaSupervisadaDTO_old();
////            emp.setNombre(" TUSE PARDO NORA LUZ");
////            unidad.setEmpresaSupervisada(emp);
////            listado.add(unidad);
//            /////////////////////////////////////////////////////////
//            
//            unidad = new UnidadSupervisadaDTO();
//            unidad.setIdUnidadSupervisada(new Long(7));
//            unidad.setCodigoOsinergmin("18996");
//            unidad.setNombreComercial("A & M TRANSPORTES S.R.L.");
//            unidad.setNroRho("18996-060-190813");
//            
//            direccion = new DireccionUnidadSupDTO();
//            direccion.setFullDireccion("CAL. LOS CEDROS MZA. A LOTE. 9-10 URB. HUERTOS DE VILLENA (2DA CALLE PASANDO PUENTE LURIN)");
//            direccion.setNombreDepartamento("LIMA");
//            direccion.setNombreProvincia("LIMA");
//            direccion.setNombreDistrito("LURIN");
//            unidad.setDireccionUnidadSupBusqueda(direccion);
//            
//            listaPlacas= new ArrayList<PlacaDTO>();
//            
//            pl=new PlacaDTO();
//            pl.setNroPlaca("T81-980");            
//            listaPlacas.add(pl);
//            
//            pl=new PlacaDTO();
//            pl.setNroPlaca("SY-401");		
//            listaPlacas.add(pl);
//            
//            pl=new PlacaDTO();
//            pl.setNroPlaca("D4P-761");            
//            listaPlacas.add(pl);      
//            
//            unidad.setPlacaList(listaPlacas);
//            
//            actividad = new ActividadDTO();  
//            actividad.setIdActividad(new Long(3));
//            actividad.setCodigo("2_1");
//            actividad.setNombre("060 - CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLES LIQUIDOS Y OPDH");                                                                           
//            unidad.setActividad(actividad);
//            
//            emp = new EmpresaSupervisadaDTO_old();
//            emp.setNombre("A & M TRANSPORTES S.R.L.");
//            unidad.setEmpresaSupervisada(emp);
//            listado.add(unidad);            
//            
//            /////////////////////////////////////////////////////////
//            
//            listadoUnidadSupervisada = new ArrayList<UnidadSupervisadaDTO>();
//            listadoUnidadSupervisada.addAll(listado);
//            /////////////////////////////////////////////////////////
//
//			listaResultado.put("total", 2);
//			listaResultado.put("pagina", 1);
//			listaResultado.put("registros", 20);
//			listaResultado.put("filas", listado);
//		} catch (Exception ex) {
//
//		}
//		return listaResultado;
//	}
//
//	@RequestMapping(value = "/nuevo", method = RequestMethod.GET)
//	public String nuevo(Long actividad, String codigo, Model model, HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /nuevo");
//		try {
//			inicializarUnidadSupervisada(sesion);
////			cargarDatosModulos(actividad);
////			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividad,"C");
//			////////////////////////////////////////////////////
//			sesion.removeAttribute("unidadSupervisada");
//			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(codigo);
////			idActividad = new Long(actividadConfiguracion.getTipoActividad());
//			////////////////////////////////////////////////////
//			//dummy for ITF
//			ConfiguracionDTO configuracion = new ConfiguracionDTO();
//			configuracion.setIdUnidadMedida(2L);
//			configuracion.setMaximaCapacidad(new BigDecimal("500"));
//			configuracion.setMinimaCapacidad(new BigDecimal("0"));
//			UnidadMedidaDTO unidadMedida = new UnidadMedidaDTO();
//			ActividadDTO actividadDto = new ActividadDTO();
//			if(actividad==1L){
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("GAL");			
//				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("640");
//				actividadDto.setNombre("TRANPORTES DE COMBUSTIBLES LIQUIDOS Y/U OTROS PRODUCTOS DERIVADOS DE LOS HIDROCARBUROS EN CILINDROS");
//			}else{
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("KG.");			
//				unidadMedida.setNombreLargo("KILOGRAMOS");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("074");
//				actividadDto.setNombre("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//			}				
//			
//			List<ProductoDTO> listaProductosxActividad = obtenerListaProductosxActividad();
//			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductosxActividad);//listaProductosxActividad = obtenerListaProductosxActividad();
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
//			model.addAttribute("actividadDto", actividadDto);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
//			//fin dummy for ITF
//			
////			log.info("listaModulos" + listaModulos.size());
//			log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
////			model.addAttribute("listaModulos", listaModulos);
//			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
//			model.addAttribute("claseModulosUnidad", "moduloNuevo");
//			///////////////////////////////////////////////////////////////
//			model.addAttribute("actividadConfiguracion", actividadConfiguracion);
//			///////////////////////////////////////////////////////////////
//			// listaTablas= maestroTablaService.findAllEditables();
//			// model.addAttribute("listadoTablas",listaTablas);
//			//////////////////////////////////////////////////////////////////////////////
//			//////////////////////////////////////////////////////////////////////////////
//		} catch (Exception ex) {
//			log.error("", ex);
//		}
//		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_NUEVO;
//	}
//	
//	private ActividadConfiguracionDTO obtenerActividadConfiguracion(String codigoActividad){
//	    ActividadConfiguracionDTO actividadConfiguracion = new ActividadConfiguracionDTO();
//	    //Tipo Local
////	    if(codigoActividad.equals("1_1")){
////			actividadConfiguracion.setNameTipoDireccion("Dirección Establecimiento");
////			actividadConfiguracion.setTieneDireccion(true);
////			actividadConfiguracion.setTipoActividad("2");
////			actividadConfiguracion.setGuardarDireccion(true);
////	    }else if(codigoActividad.equals("2_1")){
////			actividadConfiguracion.setNameTipoDireccion("");
////			actividadConfiguracion.setTieneDireccion(false);
////			actividadConfiguracion.setTipoActividad("3");
////			actividadConfiguracion.setGuardarDireccion(false);
////	    }else if(codigoActividad.equals("2_2")){
////			actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
////			actividadConfiguracion.setTieneDireccion(true);
////			actividadConfiguracion.setTipoActividad("4");
////			actividadConfiguracion.setGuardarDireccion(false);
////	    }else if(codigoActividad.equals("2_3")){
////			actividadConfiguracion.setNameTipoDireccion("Dirección de Pernoctación ");
////			actividadConfiguracion.setTieneDireccion(true);
////			actividadConfiguracion.setTipoActividad("5");
////			actividadConfiguracion.setGuardarDireccion(false);
////	    }else if(codigoActividad.equals("3")){
////			actividadConfiguracion.setNameTipoDireccion("");
////			actividadConfiguracion.setTieneDireccion(false);
////			actividadConfiguracion.setTipoActividad("6");
////			actividadConfiguracion.setGuardarDireccion(false);
////	    }
//	    return actividadConfiguracion;
//	} 
//	
//	//DUMMY
//	//TODO repetido en ModuloDatosTecnicosLocalVentaController
//	private List<ProductoDTO> obtenerListaProductosxActividad(){
//		List<ProductoDTO> listaProductosxActividad = new ArrayList<ProductoDTO>();
//		ProductoDTO producto = null;
//		for (int i=0; i<3; i++){
//			producto = new ProductoDTO();
//			producto.setId(new Long(i+1));
//			producto.setActivo("SI");
//			producto.setNombreCorto("GLP "+ ((i+1)*5) +" kG");
//			producto.setNombreLargo("GAS LICUADO DE PETROLEO - " +((i+1)*5)+ " KG");
//			listaProductosxActividad.add(producto);
//		}
//		producto = new ProductoDTO();
//		producto.setId(new Long(4));
//		producto.setActivo("SI");
//		producto.setNombreCorto("GLP 45 kG");
//		producto.setNombreLargo("GAS LICUADO DE PETROLEO - 45 KG");
//		listaProductosxActividad.add(producto);
//		return listaProductosxActividad;
//	}
//	
////	public void cargarDatosModulos(Long idActividad) {		
////		listaModulos.clear(); 
////		try {			
////			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(idActividad);
////			for(ModuloXActividadDTO moduloActividad : listaModulosPorActividad){
////				ModuloDTO moduloItem = new ModuloDTO();
////				moduloItem.setRuta(moduloActividad.getRutaModulo());
////				moduloItem.setDescripcion(moduloActividad.getDescripcionModulo());
////				moduloItem.setIdModulo(moduloActividad.getIdModulo());
////				listaModulos.add(moduloItem);
////			}		
////		} catch (ActividadException e) {
////			log.error( e.getMessage() , e);
////			//mapa.put("error", e.getMessage());
////		} catch (Exception e){
////			log.error( e.getMessage() , e);
////			//mapa.put("error", e.getMessage());
////		}		
////	}
//	
//
//	@RequestMapping(value = "/addPoliza", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> addPoliza(PolizaViewDTO poliza, HttpServletRequest request,
//			HttpSession sesion, Model model) {
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			// log.info("placa0:"+nroPlaca);
//
//			// PlacaDTO objPlaca= new PlacaDTO( nroPlaca,idTipo , nombreTipo);
//			poliza.setActivo("Si");
//			// poliza.setIdTipoPlaca(idTipo);
//			// if(idTipo==1){
//			// salida.put("esPrincipal", 1);
//			// }
//			// objPlaca.setNro(listaPlaca.size());
//			// objPlaca.setFechaCreacion(new Date());
//			// log.info("placa:"+objPlaca.getNroPlaca());
//			// listaPlaca.add(objPlaca);
//			listaPoliza.add(poliza);
//			// Collections.sort(listaPlaca, new CustomComparator());
//			log.info("size:" + listaPoliza.size());
//			salida.put("resultado", 0);
//
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}
//
//	
//
//	
//	
//	/*
//	 * METODOS ALMACENAMIENTO EOG
//	 * 
//	 * */
//		
//	@RequestMapping(value = "/listUnidadesMedida", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> listUnidadesMedida() {		
//		Map<String, Object> mapa = new HashMap<String, Object>();
//		try {
//			List<UnidadMedidaDTO> listaUnidades = unidadMedidaService.listarUnidadesMedida();
//			mapa.put("listaUnidadesMedida", listaUnidades);			
//		} catch (UnidadMedidaException e) {
//			log.error( e.getMessage() , e);
//			mapa.put("error", e.getMessage());
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//			mapa.put("error", e.getMessage());
//		}				
//		return mapa;
//	}
//	
//	@RequestMapping(value = "/listTiposAlmacenamieto", method = RequestMethod.POST)
//	public @ResponseBody
//	Map<String, Object> listTiposAlmacenamieto() {		
//		Map<String, Object> mapa = new HashMap<String, Object>();
//		try {
//			List<MaestroColumnaViewDTO> listaMaestroColumna = maestroColumnaService.buscarTodos(TIPO_ALMACENAMIENTO);
//			mapa.put("listaTiposAlmacenamiento", listaMaestroColumna);			
//		} catch (MaestroColumnaException e) {
//			log.error( e.getMessage() , e);
//			mapa.put("error", e.getMessage());
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//			mapa.put("error", e.getMessage());
//		}				
//		return mapa;
//	}
//	
//	@RequestMapping(value = "/addAlmacenamiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> addAlmacenamiento(AlmacenamientoDTO almacenamiento,
//			HttpServletRequest request, HttpSession sesion, Model model) {
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			almacenamiento.setNumero((long) listaAlmacenamiento.size());
//			almacenamiento.setActivo("SI");			
//			listaAlmacenamiento.add(almacenamiento);
//			log.info("size:" + listaAlmacenamiento.size());
//			salida.put("resultado", 0);
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}
//	
//	@RequestMapping(value = "/eliminarAlmacenamiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> eliminarAlmacenamiento(AlmacenamientoDTO almacenamiento,
//			HttpServletRequest request, HttpSession sesion, Model model) {
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			int i = -1;
//			int index = -1;
//			for(AlmacenamientoDTO alm : listaAlmacenamiento){
//				i ++;
//				if(alm.getNumero().equals(almacenamiento.getNumero())){
//					index = i;
//					break;
//				}				
//			}
//			if(index>=0){
//				listaAlmacenamiento.remove(index);
//				Long numero = 0L;
//				for(AlmacenamientoDTO alm : listaAlmacenamiento){
//					alm.setNumero(numero);	
//					numero++;								
//				}
//				salida.put("resultado", 0);
//			}else{
//				salida.put("resultado", 1);
//			}						
//			log.info("size:" + listaAlmacenamiento.size());			
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}
//
//	@RequestMapping(value = "/findAlmacenamiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> findAlmacenamiento(int rows, int page,
//			HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /findAlmacenamiento");
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		try {
//
//			int cuenta = listaAlmacenamiento.size();
//			log.info("cuenta:" + cuenta);							
//			listaResultado.put("total", cuenta);
//			listaResultado.put("pagina", 1);
//			listaResultado.put("registros", cuenta);
//			listaResultado.put("filas", listaAlmacenamiento);
//		} catch (Exception e) {
//			log.debug("Error de tipo conversi\u00f3n de datos. Error controlado");
//			log.error("", e);
//			return listaResultado;
//		}
//		return listaResultado;
//	}
//
//	@RequestMapping(value = "/addCompartimiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> addCompartimiento(CompartimientoDTO compartimiento,
//			HttpServletRequest request, HttpSession sesion, Model model) {
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			
//			int i = -1;
//			int index = -1;
//			for(AlmacenamientoDTO alm : listaAlmacenamiento){
//				i ++;
//				if(alm.getNumero().equals(compartimiento.getAlmacenamiento().getNumero())){
//					index = i;
//					break;
//				}				
//			}
//			if(index>=0){
//				List<CompartimientoDTO> listCompartimiento = listaAlmacenamiento.get(index).getCompartimientoList();
//				compartimiento.setNumero((long) listCompartimiento.size());
//				compartimiento.setActivo("SI");
//				listCompartimiento.add(compartimiento);
//				log.info("size:" + listCompartimiento.size());
//				salida.put("resultado", 0);
//			}else{
//				salida.put("resultado", 1);
//			}							
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}
//	
//	@RequestMapping(value = "/eliminarCompartimiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> eliminarCompartimiento(CompartimientoDTO compartimiento,
//			HttpServletRequest request, HttpSession sesion, Model model) {
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			int i = -1;
//			int index = -1;			
//			for(AlmacenamientoDTO alm : listaAlmacenamiento){
//				i ++;
//				if(alm.getNumero().equals(compartimiento.getAlmacenamiento().getNumero())){
//					index = i;
//					break;
//				}				
//			}
//			if(index>=0){
//				AlmacenamientoDTO almacenamiento = listaAlmacenamiento.get(index);
//				i = -1;
//				index = -1;			
//				for(CompartimientoDTO com : almacenamiento.getCompartimientoList()){
//					i ++;
//					if(com.getNumero().equals(compartimiento.getNumero())){
//						index = i;
//						break;
//					}				
//				}				
//				if(index>=0){
//					almacenamiento.getCompartimientoList().remove(index);
//					Long numero = 0L;
//					//renumerando
//					for(CompartimientoDTO cmp : almacenamiento.getCompartimientoList()){
//						cmp.setNumero(numero);
//						numero++;
//					}
//					log.info("size:" + almacenamiento.getCompartimientoList().size());
//					salida.put("resultado", 0);
//				}else{
//					salida.put("resultado", 1);	
//				}								
//			}else{
//				salida.put("resultado", 1);
//			}												
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}
//
//	@RequestMapping(value = "/findCompartimiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> findCompartimiento(int rows, int page, Long numeroAlmacenamiento, HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /findCompartimiento");
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		try {
//			int i = -1;
//			int index = -1;
//			for(AlmacenamientoDTO alm : listaAlmacenamiento){
//				i ++;
//				if(alm.getNumero().equals(numeroAlmacenamiento)){
//					index = i;
//					break;
//				}				
//			}
//			if(index>=0){
//				List<CompartimientoDTO> listCompartimiento = listaAlmacenamiento.get(index).getCompartimientoList();
//								
//				int cuenta = listCompartimiento.size();
//				log.info("cuenta:" + cuenta);
//				listaResultado.put("total", cuenta);
//				listaResultado.put("pagina", 1);
//				listaResultado.put("registros", cuenta);
//				listaResultado.put("filas", listCompartimiento);					
//			}								
//		} catch (Exception e) {
//			log.debug("Error de tipo conversi\u00f3n de datos. Error controlado");
//			log.error("", e);
//			return listaResultado;
//		}
//		return listaResultado;
//	}
//	
////	@RequestMapping(value = "/productoPickList", method = RequestMethod.GET)
////	public String getProductoPickList(Model model, HttpServletRequest request,
////			HttpSession session) {
////		return "unidadSupervisada/modulos/sub_modulo_datos_almacenamiento_producto";			
////	}
//	
//	
//	@RequestMapping(value = "/findProductosPorCompartimiento", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> findProductosPorCompartimiento(Long numeroAlmacenamiento, Long numeroCompartimiento, HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /findCompartimiento");
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		List<ProductoDTO> listaProductoIzquierda = new ArrayList<ProductoDTO>();
//		List<ProductoDTO> listaProductoDerecha = new ArrayList<ProductoDTO>();
//		try {
//			int i = -1;
//			int index = -1;
//			for(AlmacenamientoDTO alm : listaAlmacenamiento){
//				i ++;
//				if(alm.getNumero().equals(numeroAlmacenamiento)){
//					index = i;
//					break;
//				}				
//			}
//			if(index>=0){
//				List<CompartimientoDTO> listCompartimiento = listaAlmacenamiento.get(index).getCompartimientoList();
//				i = -1;
//				index = -1;	
//				for(CompartimientoDTO com : listCompartimiento){
//					i ++;
//					if(com.getNumero().equals(numeroCompartimiento)){
//						index = i;
//						break;
//					}				
//				}
//				if(index>=0){
//					FiltroProducto filtroProducto = new FiltroProducto();
//					CompartimientoDTO compartimiento = listCompartimiento.get(index);	
//					if(!CollectionUtils.isEmpty(compartimiento.getProductos())){						
//						List<ProductoDTO> productoIds = new ArrayList<ProductoDTO>();						
//						for(ProductoPorCompartimientoDTO prod : compartimiento.getProductos()){
//							ProductoDTO pdto = new ProductoDTO();
//							pdto.setId(prod.getIdProducto());
//							productoIds.add(pdto);
//						}	
//						filtroProducto = new FiltroProducto();
//						filtroProducto.setListaProductoIncluir(productoIds);
//						listaProductoDerecha = productoService.buscarTodos(filtroProducto);
//						
//						filtroProducto = new FiltroProducto();
//						filtroProducto.setListaProductoRestar(productoIds);					
//					}
//					listaProductoIzquierda = productoService.buscarTodos(filtroProducto);
//
//					listaResultado.put("listaProductoIzquierda", listaProductoIzquierda);
//					listaResultado.put("listaProductoDerecha", listaProductoDerecha);
//				}else{
//					listaResultado.put("error", "error buscando");
//				}							
//				//log.info("cuenta:" + cuenta);				
//			}else{
//				listaResultado.put("error", "error buscando");
//			}								
//		} catch (Exception e) {
//			log.debug("Error de tipo conversi\u00f3n de datos. Error controlado");
//			log.error("", e);
//			listaResultado.put("error", e.getMessage());
//			return listaResultado;
//		}
//		return listaResultado;
//	}
//	
//	@RequestMapping(value = "/guardarProductos", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> addProductos(Long numeroAlmacenamiento, CompartimientoDTO compartimiento,
//			HttpServletRequest request, HttpSession sesion, Model model) {
//		Map<String, Object> salida = new HashMap<String, Object>();
//		try {
//			int i = -1;
//			int index = -1;
//			for(AlmacenamientoDTO alm : listaAlmacenamiento){
//				i ++;
//				if(alm.getNumero().equals(numeroAlmacenamiento)){
//					index = i;
//					break;
//				}				
//			}
//			if(index>=0){
//				List<CompartimientoDTO> listCompartimiento = listaAlmacenamiento.get(index).getCompartimientoList();
//				i = -1;
//				index = -1;	
//				for(CompartimientoDTO com : listCompartimiento){
//					i ++;
//					if(com.getNumero().equals(compartimiento.getNumero())){
//						index = i;
//						break;
//					}				
//				}
//				if(index>=0){
//					CompartimientoDTO compDTO = listCompartimiento.get(index);					
//					for(ProductoPorCompartimientoDTO pro : compartimiento.getProductos()){
//						pro.setActivo("SI");						
//					}				
//					compDTO.setProductos(compartimiento.getProductos());
//					salida.put("resultado", 0);
//				}else{		
//					salida.put("resultado", 1);
//				}											
//			}else{
//				salida.put("resultado", 1);
//			}													
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			salida.put("resultado", 1);
//		}
//		return salida;
//	}
//	
//	
//	@RequestMapping(value = "/buscarActividades2", method = RequestMethod.GET)
//	public @ResponseBody
//	List<ArbolDTOView> listActividades2(
//			HttpSession session) {
//		List<ArbolDTOView> lista = new ArrayList<ArbolDTOView>();
//		ArbolDTOView raiz = new ArbolDTOView();
//		raiz.setKey("0");
//		raiz.setTitle("ACTIVIDADES");
//		raiz.setFolder(true);		
//		ArbolDTOView nodoTransporte = new ArbolDTOView();
//		nodoTransporte.setKey("1");
//		nodoTransporte.setTitle("TRANSPORTE");
//		nodoTransporte.setFolder(false);		
//		raiz.addChild(nodoTransporte);		
//		lista.add(raiz);		
//		return lista;
//	}
//	
//	
//	
//	@RequestMapping(value = "/buscarActividades", method = RequestMethod.GET,produces={"application/json"})
//	public @ResponseBody
//	List<Map<String, Object>> listActividades(
//			HttpSession session) {
//				
//		Map<String, Object> resultado = new HashMap<String, Object>();
//			
//		Map<String, Object> raiz = new HashMap<String, Object>();
//		raiz.put("key", "0");
//		raiz.put("title", "ACTIVIDADES");
//		raiz.put("folder", new Boolean(true));
//		
//		Map<String, Object> nodoTransporte = new HashMap<String, Object>();
//		nodoTransporte.put("key", "1");
//		nodoTransporte.put("title", "TRANSPORTE");
//		nodoTransporte.put("folder", new Boolean(true));
//		
//		Map<String, Object> nodo1_1 = new HashMap<String, Object>();
//		nodo1_1.put("key", "1_1");
//		nodo1_1.put("title", "TRANSPORTE CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLES LIQUIDOS Y OPDH");
//		
//		Map<String, Object> nodo1_2 = new HashMap<String, Object>();
//		nodo1_2.put("key", "1_2");
//		nodo1_2.put("title", "TRANSPORTE CAMIÖN TANQUE / CAMIÓN CISTERNA - TRANSPORTE DE GLP A GRANEL");		
//				
//		Map<String, Object> nodo1_3 = new HashMap<String, Object>();
//		nodo1_3.put("key", "1_3");
//		nodo1_3.put("title", "TRANSPORTE CAMIÖN PICK UP / CAMIONETA BARANDA Y CAMIONES - TRANSPORTE DE GLP EN CILINDROS");		
//
//		List<Map<String, Object>> childrenTransporte = new ArrayList<Map<String, Object>>();
//		childrenTransporte.add(nodo1_1);
//		childrenTransporte.add(nodo1_2);
//		childrenTransporte.add(nodo1_3);
//		
//		nodoTransporte.put("children", childrenTransporte);
//		
//		List<Map<String, Object>> childrenRaiz = new ArrayList<Map<String, Object>>();
//		childrenRaiz.add(nodoTransporte);
//		
//		raiz.put("children", childrenRaiz);
//				
//		List<Map<String, Object>> listaRaiz = new ArrayList<Map<String, Object>>();
//		listaRaiz.add(raiz);
//		
//		return listaRaiz;
//
////		nodoTransporte.addChild(nodo1_1);
////		
////				
////		nodoTransporte.addChild(nodo1_3);
////		
////		ArbolDTOView nodoLocalVenta = new ArbolDTOView();
////		nodoLocalVenta.setKey("2");
////		nodoLocalVenta.setTitle("LOCAL DE VENTA");
////		nodoLocalVenta.setFolder(true);
////		
////		raiz.addChild(nodoLocalVenta);
////		
////		ArbolDTOView nodo2_1 = new ArbolDTOView();
////		nodo2_1.setKey("2_1");
////		nodo2_1.setTitle("LOCALES DE VENTA DE GLP EN CILINDROS");
////		
////		nodoLocalVenta.addChild(nodo1_1);
////		
////		ArbolDTOView nodoDistribuidores = new ArbolDTOView();
////		nodoDistribuidores.setKey("3");
////		nodoDistribuidores.setTitle("DISTRIBUIDORES MINORISTAS DE COMBUSTIBLES LIQUIDOS");
////				
////		raiz.addChild(nodoDistribuidores);
////					
////		lista.add(raiz);
////		
//		
//	}
//	
//	//eog
//	@RequestMapping(value = "/nuevaUnidadSupervisada", method = RequestMethod.GET)
//	public String dialogCreacionUnidadSupervisada(HttpSession session,Model model) {		
//		String arbolActividades = 
//		"<li id='0' class='folder'>ACTIVIDADES"+
//			"<ul>"+
//				"<li id='1' class='folder'>LOCALES DE VENTA"+
//					"<ul>"+
//					"<li id='1_1'>LOCALES DE VENTA DE GLP EN CILINDROS</li>"+
//					"</ul>"+
//				"</li>"+
//				"<li id='2' class='folder'>TRANSPORTE"+
//					"<ul>"+
//						"<li id='2_1'>TRANSPORTE CAMION TANQUE / CAMIÓN CISTERNA - TRANSPORTE DE COMBUSTIBLES LIQUIDOS Y OPDH</li>"+
//						"<li id='2_2'>TRANSPORTE CAMION TANQUE / CAMIÓN CISTERNA - TRANSPORTE DE GLP A GRANEL</li>"+
//						"<li id='2_3'>TRANSPORTE CAMION PICK UP / CAMIONETA BARANDA Y CAMIONES - TRANSPORTE DE GLP EN CILINDROS</li>"+
//					"</ul>"+
//				"</li>"+
//				"<li id='3'>DISTRIBUIDORES MINORISTAS DE COMBUSTIBLES LIQUIDOS</li>"+
//			"</ul>"+	
//		"</li>";
//		model.addAttribute("arbolActividades", arbolActividades);		
//		return "unidadSupervisada/mantenimiento/dialogCreacionUnidadSupervisada";
//	}
//	
//	@RequestMapping(value = "/busquedaSeleccionActividad", method = RequestMethod.GET)
//	public String dialogSeleccionarBusquedaActividad(HttpSession session,Model model) {
//		String arbolActividades = 
//		"<li id='0' class='folder'>ACTIVIDADES"+
//			"<ul>"+
//				"<li id='1' class='folder'>LOCALES DE VENTA"+
//					"<ul>"+
//					"<li id='1_1'>LOCALES DE VENTA DE GLP EN CILINDROS</li>"+
//					"</ul>"+
//				"</li>"+
//				"<li id='2' class='folder'>TRANSPORTE"+
//					"<ul>"+
//						"<li id='2_1'>TRANSPORTE CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLES LIQUIDOS Y OPDH</li>"+
//						"<li id='2_2'>TRANSPORTE CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE GLP A GRANEL</li>"+
//						"<li id='2_3'>TRANSPORTE CAMION PICK UP / CAMIONETA BARANDA Y CAMIONES - TRANSPORTE DE GLP EN CILINDROS</li>"+
//					"</ul>"+
//				"</li>"+
//				"<li id='3'>DISTRIBUIDORES MINORISTAS DE COMBUSTIBLES LIQUIDOS</li>"+
//			"</ul>"+	
//		"</li>";
//		model.addAttribute("arbolActividades", arbolActividades);		
//		return "unidadSupervisada/mantenimiento/dialogBusquedaActividad";
//	}
//	
//	@RequestMapping(value = "/eog", method = RequestMethod.GET)
//	public String eog(HttpSession session,Model model) {
//		return "unidadSupervisada/mantenimiento/noSirve";
//	}
//	
//	/*
//	 * FIN METODOS ALMACENAMIENTO
//	 * */
//	
//	@RequestMapping(value = "/editar", method = RequestMethod.GET)
//	public String editar(Long unidadSupervisada, Model model, HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /editar");
//		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = null;
//		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = null;
//		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = null;
//		
//		List<InformeTecnicoDTOview> listaInformesTecnicos = null;
//		List<CertificadoConformidadDTO> listaCertificados = null;
//		List<RegistroHidrocarburoDTO> listaRegistrosHidrocarburos = null;
//		List<PolizaViewDTO> listaPolizas = null;
//			
//		List<PlacaDTO> listaPlacas = null;
//		
//		List<ExpedienteDTO> listaExpedientes = null;
//		
//		
//		try {											
//		    Long actividad = null;
//			String codigoActividad = "";
//			log.info("-- listadoUnidadSupervisada = "+listadoUnidadSupervisada.size());	
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.getIdUnidadSupervisada().equals(unidadSupervisada) ){
//					actividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//					codigoActividad = unidadSupervisadaDTO.getActividad().getCodigo();
//			    }			    
//			}
//			ActividadConfiguracionDTO actividadConfiguracion = new ActividadConfiguracionDTO();
//			log.info("-- codigoActividad = "+codigoActividad);
//			if(!listadoUnidadSupervisada.isEmpty()){
//			    actividadConfiguracion = obtenerActividadConfiguracion(codigoActividad);
////			    idActividad = new Long(actividadConfiguracion.getTipoActividad());    
//			}
//			log.info("idActividad" + idActividad);
//			
//			Long actividadBuscarModulo = idActividad;
//			if(idActividad.equals(3L)){
//				actividadBuscarModulo = 1L;
//			}
//			sesion.setAttribute("unidadSupervisada", unidadSupervisada);
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividadBuscarModulo,"E");
//										
//			//dummy for ITF
//			ConfiguracionDTO configuracion = new ConfiguracionDTO();
//			configuracion.setIdUnidadMedida(2L);
//			configuracion.setMaximaCapacidad(new BigDecimal("500"));
//			configuracion.setMinimaCapacidad(new BigDecimal("0"));
//			UnidadMedidaDTO unidadMedida = new UnidadMedidaDTO();
//			ActividadDTO actividadDto = new ActividadDTO();			
//			String codigoOsinergmin = null;
//			String nombreComercial = null;
//			String Observaciones = null;
//			if(actividad.equals(1L)){
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("GAL");			
//				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("640");
//				actividadDto.setNombre("TRANPORTES DE COMBUSTIBLES LIQUIDOS Y/U OTROS PRODUCTOS DERIVADOS DE LOS HIDROCARBUROS EN CILINDROS");
//				codigoOsinergmin="39856";
//				nombreComercial="NOMBRE COMERCIAL";
//			}else if(actividad.equals(3L)){
////				unidadMedida.setId(2L);
////				unidadMedida.setNombreCorto("GAL");			
////				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("060");
//				actividadDto.setNombre("CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLE LIQUIDOS Y OPDH");
//				codigoOsinergmin="18996";
//				nombreComercial="A & M TRANSPORTES S.R.L.";
//				Observaciones = "Con fecha 04/09/2013 se notificó al administrado la ficha de registro de hidrocarburos 18996-060-190813";
//			}else{
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("KG.");			
//				unidadMedida.setNombreLargo("KILOGRAMOS");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("074");
//				actividadDto.setNombre("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//				codigoOsinergmin="1002380";
//				nombreComercial="DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC";
//			}						
//			List<ProductoDTO> listaProductosxActividad = obtenerListaProductosxActividad();
//			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductosxActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
//			model.addAttribute("actividadDto", actividadDto);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
//			model.addAttribute("codigoOsinergmin",codigoOsinergmin);
//			model.addAttribute("nombreComercial",nombreComercial);
//			model.addAttribute("observaciones",Observaciones);
//			//chancando las listas
//			Map<String,Object> unidad = unidadSupervisadaService.getUnidadSupervisada(unidadSupervisada);
//			//TODO corregir
//			//listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) unidad.get("listaEmpresasSupervisadas");
//			//listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) unidad.get("listaDireccionesEmpresaSupervisada");
//			//listaRepresentantesLegalesEmpresaSupervisada =  (List<RepresentanteLegalDTOView>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//			listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
//			listaDireccionesEmpresaSupervisada  = (List<DireccionEmpSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
//			listaRepresentantesLegalesEmpresaSupervisada  = (List<EmpresaContactoViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
//			
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) sesion.getAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS);
//			
//			
//			listaEmpresasSupervisadas = (List<EmpresaSupViewDTO>) unidad.get("listaEmpresasSupervisadas");
//			listaDireccionesEmpresaSupervisada = (List<DireccionEmpSupViewDTO>) unidad.get("listaDireccionesEmpresaSupervisada");
//			listaRepresentantesLegalesEmpresaSupervisada =  (List<EmpresaContactoViewDTO>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//						
//			
//			listaDireccionesUnidadSupervisada = (List<DireccionUnidadSupDTOView>) unidad.get("listaDireccionesUnidadSupervisada");
//			for (DireccionUnidadSupDTOView direccionUnidadSupDTO : listaDireccionesUnidadSupervisada) {
//			    if(idActividad.equals(new Long(1))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("01");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("PECNOCTACION");
//			    }else if(idActividad.equals(new Long(2))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("02");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			    }
//			}
//			listaPolizas = (List<PolizaViewDTO>) unidad.get("listaPolizas");				
//			listaExpedientes = (List<ExpedienteDTO>) unidad.get("listaExpedientes");
//			listaCertificados = (List<CertificadoConformidadDTO>) unidad.get("listaCertificados");
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) unidad.get("listaInformesTecnicos");
//			//listaInformeTecnicoTransporte = listaInformesTecnicos; 
//			listaRegistrosHidrocarburos = (List<RegistroHidrocarburoDTO>) unidad.get("listaRho");//
//			listaPlacas= (List<PlacaDTO>) unidad.get("listaPlacas");
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
//			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
//			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, listaInformesTecnicos);
//			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRegistrosHidrocarburos);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPolizas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaExpedientes);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, ModuloDatosAlmacenamientoController.gerAlmacenamiento());
//			sesion.setAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO, ModuloDatosAlmacenamientoController.getCompartimiento());
//			
//			log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
//			log.info("unidadSupervisada" + unidadSupervisada);
//			
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.equals(unidadSupervisada)){
//			    	idActividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//			    }
//			}
//			log.info("idActividad" + idActividad);//			
//			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
//			model.addAttribute("claseModulosUnidad", "moduloEditar");
//            model.addAttribute("actividadConfiguracion", actividadConfiguracion);
//            model.addAttribute("idUnidadSupervisadaMant", unidadSupervisada);
//		} catch (Exception ex) {
//			log.error("", ex);
//		}
//		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_EDITAR;
//	}
//	
//	
//	@RequestMapping(value = "/detalle", method = RequestMethod.GET)
//	public String detalle(Long unidadSupervisada, Model model, HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /detalle");
//		try {
//			List<EmpresaSupervisadaDTOView> listaEmpresasSupervisadas = null;
//			List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = null;
//			List<RepresentanteLegalDTOView> listaRepresentantesLegalesEmpresaSupervisada = null;
//			List<InformeTecnicoDTOview> listaInformesTecnicos = null;
//			List<CertificadoConformidadDTO> listaCertificados = null;
//			List<RegistroHidrocarburoDTO> listaRegistrosHidrocarburos = null;					
//			List<PolizaViewDTO> listaPolizas = null;
//			List<PlacaDTO> listaPlacas = null;
//			List<ExpedienteDTO> listaExpedientes = null;					
//			Long actividad = null;
//			String codigoActividad = "";
//			log.info("-- listadoUnidadSupervisada = "+listadoUnidadSupervisada.size());	
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.getIdUnidadSupervisada().equals(unidadSupervisada)){
//				actividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//				codigoActividad = unidadSupervisadaDTO.getActividad().getCodigo();
//			    }
//			    
//			}
//			
//			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(codigoActividad);
////			idActividad = new Long(actividadConfiguracion.getTipoActividad());
//			sesion.setAttribute("unidadSupervisada", unidadSupervisada);
////			if(unidadSupervisada%2==0){
////				actividad = 1L;
////			}else{
////				actividad = 2L;
////			}
//			//////////////////////////////////////////////////////////
//			//////////////////////////////////////////////////////////
////			actividad = 2L;//TODO
////			cargarDatosModulos(actividad);
//			
//			Long actividadBuscarModulo = idActividad;
//			if(idActividad.equals(3L)){
//				actividadBuscarModulo = 1L;
//			}
//			
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividadBuscarModulo,"D");
//			//dummy for ITF
//			ConfiguracionDTO configuracion = new ConfiguracionDTO();
//			configuracion.setIdUnidadMedida(2L);
//			configuracion.setMaximaCapacidad(new BigDecimal("500"));
//			configuracion.setMinimaCapacidad(new BigDecimal("0"));
//			UnidadMedidaDTO unidadMedida = new UnidadMedidaDTO();
//			ActividadDTO actividadDto = new ActividadDTO();			
//			String codigoOsinergmin = null;
//			String nombreComercial = null;
//			String Observacion = "";
//			if(actividad.equals(1L)){
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("GAL");			
//				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("640");
//				actividadDto.setNombre("TRANPORTES DE COMBUSTIBLES LIQUIDOS Y/U OTROS PRODUCTOS DERIVADOS DE LOS HIDROCARBUROS EN CILINDROS");
//				codigoOsinergmin="39856";
//				nombreComercial="NOMBRE COMERCIAL";
//			}else if(actividad.equals(3L)){
////				unidadMedida.setId(2L);
////				unidadMedida.setNombreCorto("GAL");			
////				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("060");
//				actividadDto.setNombre("CAMION TANQUE / CAMION CISTERNA - TRANSPORTE DE COMBUSTIBLE LIQUIDOS Y OPDH");
//				codigoOsinergmin="18996";
//				nombreComercial="A & M TRANSPORTES S.R.L.";
//				Observacion = "Con fecha 04/09/2013 se notificó al administrado la ficha de registro de hidrocarburos 18996-060-190813.";
//			}else{
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("KG.");			
//				unidadMedida.setNombreLargo("KILOGRAMOS");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("074");
//				actividadDto.setNombre("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//				codigoOsinergmin="109096";
//				nombreComercial="SANTIVAÑEZ CHUITON HUGO JESUS";
//				Observacion = "Con fecha 29/04/2014 se notificó al administrado la ficha de registro de hidrocarburos 109096-074-240414.";
//			}						
//			List<ProductoDTO> listaProductosxActividad = obtenerListaProductosxActividad();
//			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductosxActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
//			model.addAttribute("actividadDto", actividadDto);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
//			model.addAttribute("codigoOsinergmin",codigoOsinergmin);
//			model.addAttribute("nombreComercial",nombreComercial);
//			model.addAttribute("observaciones",Observacion);
//			//chancando las listas
////			Map<String,Object> unidad = unidadSupervisadaService.getUnidadSupervisada(unidadSupervisada);
//			Map<String,Object> unidad = unidadSupervisadaService.getUnidadSupervisada(unidadSupervisada);
//			
//			listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) unidad.get("listaEmpresasSupervisadas");
//			listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) unidad.get("listaDireccionesEmpresaSupervisada");
//			listaRepresentantesLegalesEmpresaSupervisada =  (List<RepresentanteLegalDTOView>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//			listaDireccionesUnidadSupervisada = (List<DireccionUnidadSupDTOView>) unidad.get("listaDireccionesUnidadSupervisada");
//			for (DireccionUnidadSupDTOView direccionUnidadSupDTO : listaDireccionesUnidadSupervisada) {
//			    if(idActividad.equals(new Long(1))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("01");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("PECNOCTACION");
//			    }else if(idActividad.equals(new Long(2))){
//					direccionUnidadSupDTO.setCodigoTipoDireccion("02");
//					direccionUnidadSupDTO.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			    }
//			}
//			listaPolizas = (List<PolizaViewDTO>) unidad.get("listaPolizas");				
//			listaExpedientes = (List<ExpedienteDTO>) unidad.get("listaExpedientes");
//			listaCertificados = (List<CertificadoConformidadDTO>) unidad.get("listaCertificados");
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) unidad.get("listaInformesTecnicos");
//			listaRegistrosHidrocarburos = (List<RegistroHidrocarburoDTO>) unidad.get("listaRho");
//			listaPlacas= (List<PlacaDTO>) unidad.get("listaPlacas");
//			
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
//			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
//			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, listaInformesTecnicos);
//			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRegistrosHidrocarburos);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPolizas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_PLACAS, listaPlacas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaExpedientes );
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_ALMACENAMIENTO, ModuloDatosAlmacenamientoController.gerAlmacenamiento());
//			sesion.setAttribute(Constantes.SESION_LISTA_COMPARTIMIENTO, ModuloDatosAlmacenamientoController.getCompartimiento());
//			
////			log.info("listaModulos" + listaModulos.size());
//			log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
////			model.addAttribute("listaModulos", listaModulos);
//			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
//			model.addAttribute("claseModulosUnidad", "moduloDetalle");
//			///////////////////////////////////////////////////////////////
//			model.addAttribute("actividadConfiguracion", actividadConfiguracion);
//			model.addAttribute("detalle", "1");
//			model.addAttribute("idUnidadSupervisadaMant", unidadSupervisada);
//			///////////////////////////////////////////////////////////////
//			// listaTablas= maestroTablaService.findAllEditables();
//			// model.addAttribute("listadoTablas",listaTablas);
//		} catch (Exception ex) {
//			log.error("", ex);
//		}
//		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_DETALLE;
//	}
//	
//	@RequestMapping(value = "/trazabilidad", method = RequestMethod.GET)
//	public String trazabilidad(Long unidadSupervisada, Model model, HttpSession sesion) {
//		log.info("procesando GET para RequestMapping /detalle");
//		try {
//			List<EmpresaSupervisadaDTOView> listaEmpresasSupervisadas = null;
//			List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = null;
//			List<RepresentanteLegalDTOView> listaRepresentantesLegalesEmpresaSupervisada = null;
//			
//			List<InformeTecnicoDTOview> listaInformesTecnicos = null;
//			List<CertificadoConformidadDTO> listaCertificados = null;
//			
//			List<RegistroHidrocarburoDTO> listaRegistrosHidrocarburos = null;
//			
//			List<PolizaViewDTO> listaPolizas = null;
//			
//			List<ExpedienteDTO> listaExpedientes = null;
//			
//			Long actividad = null;
//			String codigoActividad = "";
//			log.info("-- listadoUnidadSupervisada = "+listadoUnidadSupervisada.size());	
//			for (UnidadSupervisadaDTO unidadSupervisadaDTO : listadoUnidadSupervisada) {
//			    if(unidadSupervisadaDTO.getIdUnidadSupervisada().equals(unidadSupervisada)){
//				actividad = unidadSupervisadaDTO.getActividad().getIdActividad();
//				codigoActividad = unidadSupervisadaDTO.getActividad().getCodigo();
//			    }
//			    
//			}
//			ActividadConfiguracionDTO actividadConfiguracion = obtenerActividadConfiguracion(codigoActividad);
////			idActividad = new Long(actividadConfiguracion.getTipoActividad());
////			if(unidadSupervisada%2==0){
////				actividad = 1L;
////			}else{
////				actividad = 2L;
////			}
//			//////////////////////////////////////////////////////////
//			//////////////////////////////////////////////////////////
////			actividad = 2L;//TODO
////			cargarDatosModulos(actividad);
//			List<ModuloXActividadDTO> listaModulosPorActividad = actividadService.listarModulosPorActividad(actividad,"D");
//			//dummy for ITF
//			ConfiguracionDTO configuracion = new ConfiguracionDTO();
//			configuracion.setIdUnidadMedida(2L);
//			configuracion.setMaximaCapacidad(new BigDecimal("500"));
//			configuracion.setMinimaCapacidad(new BigDecimal("0"));
//			UnidadMedidaDTO unidadMedida = new UnidadMedidaDTO();
//			ActividadDTO actividadDto = new ActividadDTO();			
//			String codigoOsinergmin = null;
//			String nombreComercial = null;
//			if(actividad==1L){
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("GAL");			
//				unidadMedida.setNombreLargo("GALONES");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("640");
//				actividadDto.setNombre("TRANPORTES DE COMBUSTIBLES LIQUIDOS Y/U OTROS PRODUCTOS DERIVADOS DE LOS HIDROCARBUROS EN CILINDROS");
//				codigoOsinergmin="39856";
//				nombreComercial="NOMBRE COMERCIAL";
//			}else{
//				unidadMedida.setId(2L);
//				unidadMedida.setNombreCorto("KG.");			
//				unidadMedida.setNombreLargo("KILOGRAMOS");
//				actividadDto.setIdActividad(actividad);
//				actividadDto.setCodigo("074");
//				actividadDto.setNombre("LOCALES DE VENTA DE GLP EN CILINDROS CON CAPACIDAD MENOR O IGUAL A 5,000 KG");
//				codigoOsinergmin="1002380";
//				nombreComercial="DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC";
//			}						
//			List<ProductoDTO> listaProductosxActividad = obtenerListaProductosxActividad();
//			sesion.setAttribute(Constantes.SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD, listaProductosxActividad);
//			model.addAttribute("configuracion", configuracion);
//			model.addAttribute("unidadMedida", unidadMedida);
//			model.addAttribute("actividadDto", actividadDto);
//			model.addAttribute("listaProductosxActividad", listaProductosxActividad);
//			model.addAttribute("codigoOsinergmin",codigoOsinergmin);
//			model.addAttribute("nombreComercial",nombreComercial);
//			//chancando las listas
//			Map<String,Object> unidad = unidadSupervisadaService.getUnidadSupervisada(1L);
//			listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) unidad.get("listaEmpresasSupervisadas");
//			listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) unidad.get("listaDireccionesEmpresaSupervisada");
//			listaRepresentantesLegalesEmpresaSupervisada =  (List<RepresentanteLegalDTOView>) unidad.get("listaRepresentantesLegalesEmpresaSupervisada");
//			listaDireccionesUnidadSupervisada = (List<DireccionUnidadSupDTOView>) unidad.get("listaDireccionesUnidadSupervisada");
//			for (DireccionUnidadSupDTOView direccionUnidadSupDTO : listaDireccionesUnidadSupervisada) {
//			    if(idActividad.equals(new Long(1))){
//				direccionUnidadSupDTO.setCodigoTipoDireccion("01");
//				direccionUnidadSupDTO.setDescripcionTipoDireccion("PECNOCTACION");
//			    }else if(idActividad.equals(new Long(2))){
//				direccionUnidadSupDTO.setCodigoTipoDireccion("02");
//				direccionUnidadSupDTO.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			    }
//			}
//			listaPolizas = (List<PolizaViewDTO>) unidad.get("listaPolizas");				
//			listaExpedientes = (List<ExpedienteDTO>) unidad.get("listaExpedientes");
//			listaCertificados = (List<CertificadoConformidadDTO>) unidad.get("listaCertificados");
//			listaInformesTecnicos = (List<InformeTecnicoDTOview>) unidad.get("listaInformesTecnicos");
//			listaRegistrosHidrocarburos = (List<RegistroHidrocarburoDTO>) unidad.get("listaRho");
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS, listaEmpresasSupervisadas);
//			sesion.setAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA, listaDireccionesEmpresaSupervisada);
//			sesion.setAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS, listaRepresentantesLegalesEmpresaSupervisada);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_INFORMES_TECNICOS, listaInformesTecnicos);
//			sesion.setAttribute(Constantes.SESION_LISTA_CERTIFICADOS_CONFORMIDAD, listaCertificados);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_RHO, listaRegistrosHidrocarburos);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_POLIZAS, listaPolizas);
//			
//			sesion.setAttribute(Constantes.SESION_LISTA_EXPEDIENTES, listaExpedientes );
//			
////			log.info("listaModulos" + listaModulos.size());
//			log.info("listaModulosPorActividad" + listaModulosPorActividad.size());
////			model.addAttribute("listaModulos", listaModulos);
//			model.addAttribute("listaModulosPorActividad", listaModulosPorActividad);
//			model.addAttribute("claseModulosUnidad", "moduloDetalle");
//			///////////////////////////////////////////////////////////////
//			model.addAttribute("actividadConfiguracion", actividadConfiguracion);
//			///////////////////////////////////////////////////////////////
//			model.addAttribute("trazabilidad", "1");
//			///////////////////////////////////////////////////////////////
//			// listaTablas= maestroTablaService.findAllEditables();
//			// model.addAttribute("listadoTablas",listaTablas);
//		} catch (Exception ex) {
//			log.error("", ex);
//		}
//		return ConstantesWeb.Navegacion.PAGE_UNIDAD_SUPERVISADA_DETALLE;
//	}
//	
//	
//	
//	@RequestMapping(value = "/findDireccionesUnidadAutocomplete", method = RequestMethod.GET)
//	public @ResponseBody List<String> findDireccionesUnidad(String term){
//		log.info("procesando POST para RequestMapping /findDireccionesUnidad");
//		List<String> lisaDireccionesUnidad = new ArrayList<String>();		
//		try {
//			lisaDireccionesUnidad.add("AVENIDA CÉSAR VALLEJO 2162 601 MZ E LT 2 KM 10 ");
//			lisaDireccionesUnidad.add("AVENIDA LIMA 1211 601 MZ E LT 3 KM 21");
//			lisaDireccionesUnidad.add("JIRON JAUJA 555 22 MZ D LT 1 KM 10");
//			lisaDireccionesUnidad.add("JIRON MOQUEGUA 111 605 LT 2 KM 11");
//			lisaDireccionesUnidad.add("AVENIDA GRAU 120 LT 5 KM 10");
//			lisaDireccionesUnidad.add("AVENIDA GRAU 1250 601 MZ E LT 2 KM 10");
//			lisaDireccionesUnidad.add("AVENIDA GRAU 2210 LT 4 KM 5");
//			lisaDireccionesUnidad.add("AVENIDA TUPAC AMARU 2162 601 MZ E LT 2 KM 10");
//			lisaDireccionesUnidad.add("AVENIDA TUPAC AMARU 502 605 MZ D LT 1 KM 5");
//			lisaDireccionesUnidad.add("AVENIDA TUPAC AMARU 3254 LT 1 KM 20");
//			lisaDireccionesUnidad.add("CALLE SIN RETORNO 102 601 MZ E LT 2 KM 10");
//			lisaDireccionesUnidad.add("CALLE SIN RETORNO 1520 MZ A LT 1 KM 11");
//			lisaDireccionesUnidad.add("AVENIDA LARCOMAR 2162 601 MZ E LT 2 KM 10");
//			lisaDireccionesUnidad.add("AVENIDA LARCOMAR 102 LT 1 KM 1");
//			lisaDireccionesUnidad.add("AVENIDA LARCOMAR 501 MZ H LT 1 KM 21");
//			lisaDireccionesUnidad.add("AVENIDA JAVIER PRADO ESTE 2162 601 MZ E LT 2 KM 10");
//			lisaDireccionesUnidad.add("AVENIDA JAVIER PRADO ESTE 254 KM 2");
//			lisaDireccionesUnidad.add("AVENIDA WILSON 2162 601 MZ E LT 2 KM 10");
//			lisaDireccionesUnidad.add("AVENIDA WILSON 1205 605 MZ K LT 1 KM 12");
//			lisaDireccionesUnidad.add("AVENIDA WILSON 3025 102 MZ E LT 5 KM 30");
//			int i=0;
//			while(i < lisaDireccionesUnidad.size()){
//				if(i>=ConstantesWeb.MAX_RESULT_AUTOCOMPLETE_DIRECCIONES_UNIDAD){
//					while(i<lisaDireccionesUnidad.size()){
//						lisaDireccionesUnidad.remove(i);						
//					}
//					break;
//				}
//				String nombre = lisaDireccionesUnidad.get(i);
//				if (nombre.toUpperCase().indexOf(term.toUpperCase())>=0){ //startsWith(term.toUpperCase())){
//					i++;					
//				}else{
//					lisaDireccionesUnidad.remove(i);
//				}
//			}
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//		}				
//		return lisaDireccionesUnidad;
//	}
//		
//	@RequestMapping(value = "/findRazonSocialPropietario", method = RequestMethod.GET)
//	public @ResponseBody List<String> findRazonSocialPropietario(String term){
//		log.info("procesando POST para RequestMapping /findRazonSocialPropietario");
//		List<String> listaRazonSocial = new ArrayList<String>();		
//		try {
//			listaRazonSocial.add("REPSOL COMERCIAL SAC");
//			listaRazonSocial.add("REPSOL GAS DE LA AMAZONIA SAC");
//			listaRazonSocial.add("REPSOL GAS DEL PERU S.A.");
//			listaRazonSocial.add("GRUPO REPSOL YPF DEL PERU SAC -GRYPESAC");
//			listaRazonSocial.add("REPSOL MARKETING S.A.C.	");
//			listaRazonSocial.add("REPSOL EXPLORACION PERU SUCURSAL DEL PER U");
//			listaRazonSocial.add("REPSOL S.A.C");
//			listaRazonSocial.add("REPSOL TRADING PERU S.A.C.");
//			listaRazonSocial.add("ABASTIBLE GAS");
//			listaRazonSocial.add("ANTA GAS");
//			listaRazonSocial.add("COSTA GAS");
//			listaRazonSocial.add("DELTA GAS");
//			listaRazonSocial.add("EXACTO GAS");
//			listaRazonSocial.add("ECONO GAS");
//			listaRazonSocial.add("FLAMA GAS");
//			listaRazonSocial.add("FUL GAS");
//			listaRazonSocial.add("INTI GAS");
//			listaRazonSocial.add("LIDER GAS");
//			listaRazonSocial.add("LIMA GAS");
//			listaRazonSocial.add("LLAMA GAS");
//			listaRazonSocial.add("MEGA GAS");
//			listaRazonSocial.add("METRO GAS");
//			listaRazonSocial.add("PURO GAS");
//			listaRazonSocial.add("SOLGAS");
//			listaRazonSocial.add("SURSA GAS");
//			listaRazonSocial.add("VITA GAS");
//			listaRazonSocial.add("VILLA GAS");
//			listaRazonSocial.add("ZETA GAS");
//			int i=0;
//			while(i < listaRazonSocial.size()){
//				if(i>=ConstantesWeb.MAX_RESULT_RAZON_SOCIAL_PROPIETARIO){
//					while(i<listaRazonSocial.size()){
//						listaRazonSocial.remove(i);						
//					}
//					break;
//				}
//				String nombre = listaRazonSocial.get(i);
//				if (nombre.toUpperCase().indexOf(term.toUpperCase())>=0){ //startsWith(term.toUpperCase())){
//					i++;					
//				}else{
//					listaRazonSocial.remove(i);
//				}
//			}
//		} catch (Exception e){
//			log.error( e.getMessage() , e);
//		}				
//		return listaRazonSocial;
//	}
//	
//	
//	
//	/*dmedrano*/
//	@RequestMapping ( value = "/openDialogEdicionCoordenadaUnidad" , method = RequestMethod.GET )
//	public String openDialogEdicionCoordenadaUnidad(int index, HttpSession sesion, Model model, HttpSession session, final RedirectAttributes redirectAttributes) {
//	    log.info("-- openDialogEdicionCoordenadaUnidad --");
//		model.addAttribute("tituloDialog","Editar Coordenada");
//		log.info("--- Ingreso ----");
//		log.info("--- listaDireccionesUnidadSupervisada = "+listaDireccionesUnidadSupervisada);
//		DireccionUnidadSupDTOView direccion = listaDireccionesUnidadSupervisada.get(index);
//		PuntoDTO puntoDTO = new PuntoDTO();
//		if(direccion.isTieneCoordenada()){
//		    puntoDTO = direccion.getCoordenada().getListaPuntos().get(0);
//		}
//		model.addAttribute("punto",puntoDTO);
//		model.addAttribute("indice",index);
//        return "mantenimientos/coordenadas/dialog/creacionDetalleEdicionUnidad"; 
//	}
//	
//	
//	
//	@RequestMapping ( value = "/openDialogDetalleCoordenadaUnidad" , method = RequestMethod.GET )
//	public String openDialogDetalleCoordenadaUnidad(int index, HttpSession sesion, Model model, HttpSession session, final RedirectAttributes redirectAttributes) {
//	    log.info("-- openDialogDetalleCoordenadaUnidad --");
////		DireccionDTOView direccionEmpresa = listaDireccionesEmpresaSupervisada.get(index);
////		direccionEmpresa.setIndex(index);		
//		model.addAttribute("claseDialog","dialogDetalle");
//		model.addAttribute("tituloDialog","Detalle Coordenada");
//		DireccionUnidadSupDTOView direccion = new DireccionUnidadSupDTOView();
//		for (DireccionUnidadSupDTOView boDireccion : listaDireccionesUnidadSupervisada) {
//		    if(boDireccion.getIdDireccion().intValue() == index){
//		    	direccion = boDireccion;
//		    }
//		}
////		DireccionEmpresaSupDTOView direccion = listaDireccionesEmpresaSupervisada.get(index);
//		PuntoDTO puntoDTO = new PuntoDTO();
//		if(direccion.isTieneCoordenada())
//			puntoDTO = direccion.getCoordenada().getListaPuntos().get(0);				
//		model.addAttribute("punto",puntoDTO);
//		return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion"; 
//	}
//	
//	/**
//	 * verifica si la empresa es valida
//	 * @param sesion
//	 * @param model
//	 * @param session
//	 * @return
//	 */
//	@RequestMapping ( value = "/isEmpresaValida" , method = RequestMethod.POST )
//	public @ResponseBody Map<String, Object> isEmpresaValida(HttpSession sesion, Model model, HttpSession session){
//		Map<String, Object> map = new HashMap<String, Object>();
//		List<EmpresaSupervisadaDTOView> listaEmpresasSupervisadas = (List<EmpresaSupervisadaDTOView>) session.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
//		List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = (List<DireccionEmpresaSupDTOView>) session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
//		List<RepresentanteLegalDTOView> listaRepresentantesLegalesEmpresaSupervisada = (List<RepresentanteLegalDTOView>) session.getAttribute(Constantes.SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS);
//		if(!CollectionUtils.isEmpty(listaEmpresasSupervisadas) && !CollectionUtils.isEmpty(listaDireccionesEmpresaSupervisada) && !CollectionUtils.isEmpty(listaRepresentantesLegalesEmpresaSupervisada)) {			
//			map.put("resultado", 0);
//		}else {
//			map.put("resultado", 1);
//		}				
//		return map;
//	}
//	
}
