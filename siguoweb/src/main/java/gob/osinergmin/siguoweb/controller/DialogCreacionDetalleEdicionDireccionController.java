package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.DireccionEmpSupDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.dto.PuntoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.DireccionEmpresaSupService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
import gob.osinergmin.siguoweb.service.UbigeoService;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("dialogCreacionDetalleEdicionDireccionController")
@RequestMapping("/mantenimiento/direcciones/dialog/creacionDetalleEdicion")
public class DialogCreacionDetalleEdicionDireccionController {
	
	private static final Logger LOG = LoggerFactory.getLogger(DialogCreacionDetalleEdicionDireccionController.class);
	public static final String DIRECCION_EMPRESA = "DireccionEmpresa";
	public static final String DIRECCION_UNIDAD = "DireccionUnidad";
	public static final String DIRECCION_REGION = "DireccionRegion";
	
	@Value("${coordenada.direccion.tipo.coordenada.dominio}")
    private String DOMINIO_TIPO_COORDENADA;
    @Value("${coordenada.direccion.tipo.coordenada.dominio.codigo.gps}")
    private String CODIGO_TIPO_COORDENADA_GPS;
	
	@Inject
	private UbigeoService ubigeoService;
	
	@Inject
	private MaestroColumnaService maestroColumnaService;
	
	@Inject
	private DireccionEmpresaSupService direccionEmpresaService;
		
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
    private List<EmpresaSupViewDTO> getListEmpresaSupervisadaDTOView(HttpSession sesion) {
    	return (List<EmpresaSupViewDTO>) sesion.getAttribute(Constantes.SESION_LISTA_EMPRESAS_SUPERVISADAS);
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
	 * Devuelve la lista de direcciones de empresa supervisada de sesion
	 * @param sesion Sesion Http
	 * @return Lista de EmpresaSupervisadaDTOView en sesion
	 */
	@SuppressWarnings("unchecked")
	private List<DireccionUnidadSupervisadaViewDTO> getListDireccionUnidadSupDTOView(HttpSession sesion){
		return (List<DireccionUnidadSupervisadaViewDTO>)sesion.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA);
	}
    
	@RequestMapping(value = "/initCreacion", method = RequestMethod.GET)
	public String initCreacion(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
			if (claseDireccion != null){
			    DireccionViewDTO direccion = null;			
				List<MaestroColumnaViewDTO> listaTiposDireccion = null;
				if (claseDireccion.equals(DIRECCION_EMPRESA)){
					direccion = new DireccionEmpSupViewDTO();
					listaTiposDireccion = maestroColumnaService.buscarTodos("TIPODIREMP");
					model.addAttribute("listaTiposDireccion",listaTiposDireccion);
				}else if (claseDireccion.equals(DIRECCION_UNIDAD)){
					direccion = new DireccionUnidadSupervisadaViewDTO();
				}else if (claseDireccion.equals(DIRECCION_REGION)){
					//TODO
				}												
				List<DepartamentoViewDTO> listaDepartamentos = ubigeoService.obtenerDepartamentos(); //ubigeoService.obtenerListadoDepartamentos();
				List<MaestroColumnaViewDTO> listaTiposVia = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_VIA);
				//direccion.setTipoDireccion(76L);//TODO direccion legal
				model.addAttribute(Constantes.SESION_DIRECCION,direccion);
				model.addAttribute("listaDepartamentos",listaDepartamentos);
				model.addAttribute("listaTiposVia",listaTiposVia);
//					model.addAttribute("tituloDialog","Nueva Direccion");
				model.addAttribute("claseDialog","dialogNuevo");				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "mantenimientos/direcciones/dialog/creacionDetalleEdicion";
	}
	
	@RequestMapping(value = "/initDetalle", method = RequestMethod.GET)
	public String initDetalle(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			List<MaestroColumnaViewDTO> listaTiposDireccion = new ArrayList<MaestroColumnaViewDTO>();
			String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
			if (claseDireccion != null){				
				if (claseDireccion.equals(DIRECCION_EMPRESA)){					
					listaTiposDireccion = maestroColumnaService.buscarTodos("TIPODIREMP");
					model.addAttribute("listaTiposDireccion",listaTiposDireccion);
				}
			}
//			List<MaestroColumnaDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_DIRECCION);
			List<DepartamentoViewDTO> listaDepartamentos = ubigeoService.obtenerDepartamentos();//ubigeoService.obtenerListadoDepartamentos();
			List<MaestroColumnaViewDTO> listaTiposVia = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_VIA);
			DireccionViewDTO direccion = (DireccionViewDTO) model.asMap().get(Constantes.SESION_DIRECCION);
			List<ProvinciaViewDTO> listaProvincias = ubigeoService.obtenerProvincias(direccion.getDepartamento().getIdDepartamento());//ubigeoService.obtenerListadoProvincias(direccion.getDepartamento().getIdDepartamento());
			List<DistritoViewDTO> listaDistritos = ubigeoService.obtenerDistritos(direccion.getDepartamento().getIdDepartamento(), direccion.getProvincia().getIdProvincia());//ubigeoService.obtenerListadoDistritos(direccion.getDepartamento().getIdDepartamento(), direccion.getProvincia().getIdProvincia());
//			model.addAttribute("listaTiposDireccion",listaTiposDireccion);
			model.addAttribute("listaDepartamentos",listaDepartamentos);
			model.addAttribute("listaProvincias",listaProvincias);
			model.addAttribute("listaDistritos",listaDistritos);
			model.addAttribute("listaTiposVia",listaTiposVia);
//			model.addAttribute("tituloDialog","Detalle Direccion");
			model.addAttribute("claseDialog","dialogDetalle");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "mantenimientos/direcciones/dialog/creacionDetalleEdicion";
	}
	
	@RequestMapping(value = "/initEdicion", method = RequestMethod.GET)
	public String initEdicion(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			List<MaestroColumnaViewDTO> listaTiposDireccion = new ArrayList<MaestroColumnaViewDTO>();
			String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
			if (claseDireccion != null){				
				if (claseDireccion.equals(DIRECCION_EMPRESA)){					
					listaTiposDireccion = maestroColumnaService.buscarTodos("TIPODIREMP");
					model.addAttribute("listaTiposDireccion",listaTiposDireccion);
				}
			}
//			List<MaestroColumnaDTO> listaTiposDireccion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_DIRECCION);
			List<DepartamentoViewDTO> listaDepartamentos = ubigeoService.obtenerDepartamentos();//ubigeoService.obtenerListadoDepartamentos();					
			List<MaestroColumnaViewDTO> listaTiposVia = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_VIA);
			DireccionViewDTO direccion = (DireccionViewDTO) model.asMap().get(Constantes.SESION_DIRECCION);
			List<ProvinciaViewDTO> listaProvincias = ubigeoService.obtenerProvincias(direccion.getDepartamento().getIdDepartamento());//ubigeoService.obtenerListadoProvincias(direccion.getDepartamento().getIdDepartamento());
			List<DistritoViewDTO> listaDistritos = ubigeoService.obtenerDistritos(direccion.getDepartamento().getIdDepartamento(), direccion.getProvincia().getIdProvincia());//ubigeoService.obtenerListadoDistritos(direccion.getDepartamento().getIdDepartamento(), direccion.getProvincia().getIdProvincia());
//			model.addAttribute("listaTiposDireccion",listaTiposDireccion);
			model.addAttribute("listaDepartamentos",listaDepartamentos);
			model.addAttribute("listaProvincias",listaProvincias);
			model.addAttribute("listaDistritos",listaDistritos);
			model.addAttribute("listaTiposVia",listaTiposVia);
//			model.addAttribute("tituloDialog","Editar Direccion");
			model.addAttribute("claseDialog","dialogEditar");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "mantenimientos/direcciones/dialog/creacionDetalleEdicion";
	}
	
	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
	public @ResponseBody List<ProvinciaViewDTO> obtenerListadoProvincias(String codigoDepartamento){
		LOG.info("procesando GET para RequestMapping /findProvincias");
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		List<ProvinciaViewDTO> listaProvincias = ubigeoService.obtenerProvincias(codigoDepartamento);//.obtenerListadoProvincias(codigoDepartamento);
		return listaProvincias;
	}
	
	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
	public @ResponseBody List<DistritoViewDTO> obtenerListadoDistritos(String codigoDepartamento, String codigoProvincia){
		LOG.info("procesando GET para RequestMapping /findDistritos");
		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
		List<DistritoViewDTO> listaDistritos = ubigeoService.obtenerDistritos(codigoDepartamento, codigoProvincia);//obtenerListadoDistritos(codigoDepartamento, codigoProvincia);
		return listaDistritos;
	}
	
	@RequestMapping(value = "/crearDireccionEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearDireccionEmpresa(DireccionEmpSupViewDTO direccion, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /crearDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			direccion.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			fixDireccion(direccion);
			//obtener el id de empresa supervisada
			List<EmpresaSupViewDTO> listaEmpresaSupView = getListEmpresaSupervisadaDTOView(sesion);
			List<DireccionEmpSupViewDTO> listaDireccionEmpresaView = getListDireccionEmpresaSupDTOView(sesion);
			int index = listaDireccionEmpresaView!=null ? listaDireccionEmpresaView.size() : 0;
			direccion.setIdEmpresaSupervisada(listaEmpresaSupView.get(0).getIdEmpresaSupervisada());
			//completamos los codigos de departamentos, provincias y distritos.
			direccion.getDepartamento().setIdProvincia("00");
			direccion.getDepartamento().setIdDistrito("00");
			direccion.getProvincia().setIdDepartamento(direccion.getDepartamento().getIdDepartamento());
			direccion.getProvincia().setIdDistrito("00");
			direccion.getDistrito().setIdDepartamento(direccion.getDepartamento().getIdDepartamento());
			direccion.getDistrito().setIdProvincia(direccion.getProvincia().getIdProvincia());
			//llamar a servicio crear direccion empesa.
			Long idDireccionEmpresa = direccionEmpresaService.crearDireccionEmpresa(direccion, getUsuario(sesion));
			direccion.setIdDireccion(idDireccionEmpresa);
			direccion.setIndex(index);			
			sesion.setAttribute(Constantes.SESION_DIRECCION, direccion);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
//	private DireccionEmpSupViewDTO fixEmpresaSup(DireccionEmpSupViewDTO dirEmpSup){
//    	if(dirEmpSup!=null){
//    		if(!StringUtil.isEmpty(dirEmpSup.getDescripcionVia()))
//    			dirEmpSup.setDescripcionVia(StringUtil.fixerUpper(dirEmpSup.getDescripcionVia()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getInterior()))
//    			dirEmpSup.setInterior(StringUtil.fixerUpper(dirEmpSup.getInterior()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getManzana()))
//    			dirEmpSup.setManzana(StringUtil.fixerUpper(dirEmpSup.getManzana()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getLote()))
//    			dirEmpSup.setLote(StringUtil.fixerUpper(dirEmpSup.getLote()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getBlockChalet()))
//    			dirEmpSup.setBlockChalet(StringUtil.fixerUpper(dirEmpSup.getBlockChalet()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getEtapa()))
//    			dirEmpSup.setEtapa(StringUtil.fixerUpper(dirEmpSup.getEtapa()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getUrbanizacion()))
//    			dirEmpSup.setUrbanizacion(StringUtil.fixerUpper(dirEmpSup.getUrbanizacion()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getDireccionCompleta()))
//    			dirEmpSup.setDireccionCompleta(StringUtil.fixerUpper(dirEmpSup.getDireccionCompleta()));
//    		if(!StringUtil.isEmpty(dirEmpSup.getReferencia()))
//    			dirEmpSup.setReferencia(StringUtil.fixerUpper(dirEmpSup.getReferencia()));
//    		
//    	}
//    	return dirEmpSup;
//    }
	
	/**
	 * Convierte a mayusculas y elimina espacios en blanco de las cadenas
	 * @param direccion
	 */
	private void fixDireccion(DireccionViewDTO direccion){
		if(direccion!=null){
    		if(!StringUtil.isEmpty(direccion.getDescripcionVia()))
    			direccion.setDescripcionVia(StringUtil.fixerUpper(direccion.getDescripcionVia()));
    		if(!StringUtil.isEmpty(direccion.getInterior()))
    			direccion.setInterior(StringUtil.fixerUpper(direccion.getInterior()));
    		if(!StringUtil.isEmpty(direccion.getManzana()))
    			direccion.setManzana(StringUtil.fixerUpper(direccion.getManzana()));
    		if(!StringUtil.isEmpty(direccion.getLote()))
    			direccion.setLote(StringUtil.fixerUpper(direccion.getLote()));
    		if(!StringUtil.isEmpty(direccion.getBlockChalet()))
    			direccion.setBlockChalet(StringUtil.fixerUpper(direccion.getBlockChalet()));
    		if(!StringUtil.isEmpty(direccion.getEtapa()))
    			direccion.setEtapa(StringUtil.fixerUpper(direccion.getEtapa()));
    		if(!StringUtil.isEmpty(direccion.getUrbanizacion()))
    			direccion.setUrbanizacion(StringUtil.fixerUpper(direccion.getUrbanizacion()));
    		if(!StringUtil.isEmpty(direccion.getDireccionCompleta()))
    			direccion.setDireccionCompleta(StringUtil.fixerUpper(direccion.getDireccionCompleta()));
    		if(!StringUtil.isEmpty(direccion.getReferencia()))
    			direccion.setReferencia(StringUtil.fixerUpper(direccion.getReferencia()));
    		
    	}
//    	return dirEmpSup;
//		direccion.setNumeroVia(StringUtil.fixerUpper(direccion.getNumeroVia()));
//		direccion.setManzana(StringUtil.fixerUpper(direccion.getManzana()));
//		direccion.setLote(StringUtil.fixerUpper(direccion.getLote()));
//		direccion.setKilometro(StringUtil.fixerUpper(direccion.getKilometro()));
//		direccion.setInterior(StringUtil.fixerUpper(direccion.getInterior()));
//		direccion.setEtapa(StringUtil.fixerUpper(direccion.getEtapa()));
//		direccion.setReferencia(StringUtil.fixerUpper(direccion.getReferencia()));
//		direccion.setUrbanizacion(StringUtil.fixerUpper(direccion.getUrbanizacion()));
//		direccion.setBlockChalet(StringUtil.fixerUpper(direccion.getBlockChalet()));
//		direccion.setDescripcionVia(StringUtil.fixerUpper(direccion.getDescripcionVia()));						
	}
	
	@RequestMapping(value = "/crearDireccionUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearDireccionUnidad(DireccionUnidadSupervisadaViewDTO direccion, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /crearDireccionUnidad");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			fixDireccion(direccion);
			direccion.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			sesion.setAttribute(Constantes.SESION_DIRECCION, direccion);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping(value = "/editarDireccionEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarDireccionEmpresa(DireccionEmpSupViewDTO direccion, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /editarDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			direccion.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			//obtener el id de empresa supervisada
			List<EmpresaSupViewDTO> listaEmpresaSupView = getListEmpresaSupervisadaDTOView(sesion);
			direccion.setIdEmpresaSupervisada(listaEmpresaSupView.get(0).getIdEmpresaSupervisada());
			//completamos los codigos de departamentos, provincias y distritos.
			direccion.getDepartamento().setIdProvincia("00");
			direccion.getDepartamento().setIdDistrito("00");
			direccion.getProvincia().setIdDepartamento(direccion.getDepartamento().getIdDepartamento());
			direccion.getProvincia().setIdDistrito("00");
			direccion.getDistrito().setIdDepartamento(direccion.getDepartamento().getIdDepartamento());
			direccion.getDistrito().setIdProvincia(direccion.getProvincia().getIdProvincia());
			//llamar a servicio editar direccion empesa
			Long idDireccionEmpresa = direccionEmpresaService.editarDireccionEmpresa(direccion, getUsuario(sesion));
			direccion.setIdDireccion(idDireccionEmpresa);			
			sesion.setAttribute(Constantes.SESION_DIRECCION, direccion);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping(value = "/editarDireccionUnidad", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarDireccionUnidad(DireccionUnidadSupervisadaViewDTO direccion, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /editarDireccionUnidad");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			fixDireccion(direccion);
			if (direccion.getEstado() == null){
				direccion.setEstado(Constantes.CONSTANTE_BOOLEANO_FALSE);
			}else{
				direccion.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			}
			sesion.setAttribute(Constantes.SESION_DIRECCION, direccion);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	/****************************Coordenadas Direccion Empresa************************************/
	@RequestMapping(value = "/initCreacionCoordenadaDireccionEmpresa", method = RequestMethod.GET)
	public String initCreacionCoordenadaDireccionEmpresa(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);
			Integer indice = (Integer)model.asMap().get("indice");
			///////////////////////////////////
			String dialog = (String)model.asMap().get("idDialog");
//		    	if(dialog.equals("dlgNuevaCoordenadaDireccionEmpresa")){
		    	    List<DireccionEmpSupViewDTO> listDireccionEmpSupViewDTO =(List<DireccionEmpSupViewDTO>)session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
		    	    DireccionEmpSupViewDTO  direccionEmpSupViewDTO = listDireccionEmpSupViewDTO.get(indice);
		    	    model.addAttribute("direccionCompleta",direccionEmpSupViewDTO.getDireccionCompleta());
//		    	}else{
//		    	    List<DireccionUnidadSupervisadaViewDTO> listDireccionUniSupViewDTO =(List<DireccionUnidadSupervisadaViewDTO>)session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA);
//		    	    for (DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO : listDireccionUniSupViewDTO) {
//				if(direccionUnidadSupervisadaViewDTO.getIdUnidadSupervisada().equals(new Long(indice.toString()))){
//			    	    model.addAttribute("direccionCompleta",direccionUnidadSupervisadaViewDTO.getDireccionCompleta());
//				}
//			    }
//		    	}
			/////////////////////////////////////////
			if (claseDireccion != null){
				model.addAttribute("punto",new PuntoViewDTO());				
				model.addAttribute("claseDialog","dialogNuevo");				
			}
			if(indice!=null){
				List<DireccionEmpSupViewDTO> listaDirecciones = getListDireccionEmpresaSupDTOView(session);
				DireccionEmpSupViewDTO direccionEmpresa = listaDirecciones.get(indice.intValue());
				String precargaMap = "PERU "+direccionEmpresa.getDepartamento().getNombre()+", "+direccionEmpresa.getProvincia().getNombre()+", "+direccionEmpresa.getDistrito().getNombre()+ " "+direccionEmpresa.getDescripcionVia();// LIMA, LIMA, LIMA;
//				String precargaMap = "PERU "+direccionEmpSupViewDTO.getDireccionCompleta();// LIMA, LIMA, LIMA;
				model.addAttribute("coordenadaPrecarga", precargaMap);
			}else{
				model.addAttribute("coordenadaPrecarga", "PERU LIMA, LIMA, LIMA");
			}			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
	}	
	
	@RequestMapping(value = "/crearCoordenadaDireccionEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> crearCoordenadaDireccionEmpresa(PuntoViewDTO puntoView, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /crearCoordenadaDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			int indexDireccion = puntoView.getIndexDireccion();
			//obtenemos el id de direccion
			List<DireccionEmpSupViewDTO> listaDireccionesEmpresa = getListDireccionEmpresaSupDTOView(sesion);
			Long idDireccionEmpresa = listaDireccionesEmpresa.get(puntoView.getIndexDireccion().intValue()).getIdDireccion();			
			//creamos la coordenada
			CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
			coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			coordenadaView.setIdDireccionEmpSup(idDireccionEmpresa);
			//buscamos el tipo GPS
			MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
			coordenadaView.setTipoCoordenada(tipoCoordenada);
			//setemos el punto de la coordenada
			puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			coordenadaView.agregarPunto(puntoView);			
			coordenadaView = direccionEmpresaService.guardarCoordenada(coordenadaView, getUsuario(sesion));
			coordenadaView.setIndexDireccion(indexDireccion);						
			sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping(value = "/initEdicionCoordenadaDireccionEmpresa", method = RequestMethod.GET)
	public String initEdicionCoordenadaDireccionEmpresa(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
			if (claseDireccion != null){						
				model.addAttribute("claseDialog","dialogEditar");				
			}			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
	}	
		
	@RequestMapping(value = "/editarCoordenadaDireccionEmpresa", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> editarCoordenadaDireccionEmpresa(PuntoViewDTO puntoView, HttpServletRequest request, HttpSession sesion, Model model) {
		LOG.info("procesando GET para RequestMapping /editarCoordenadaDireccionEmpresa");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			int indexDireccion = puntoView.getIndexDireccion();
			//obtenemos el id de direccion
			List<DireccionEmpSupViewDTO> listaDireccionesEmpresa = getListDireccionEmpresaSupDTOView(sesion);
			Long idDireccionEmpresa = listaDireccionesEmpresa.get(puntoView.getIndexDireccion().intValue()).getIdDireccion();			
			//creamos la coordenada
			CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
			coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			coordenadaView.setIdDireccionEmpSup(idDireccionEmpresa);
			//buscamos el tipo GPS
			MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
			coordenadaView.setTipoCoordenada(tipoCoordenada);
			//setemos el punto de la coordenada
			puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
			coordenadaView.agregarPunto(puntoView);			
			coordenadaView = direccionEmpresaService.editarCoordenada(coordenadaView, getUsuario(sesion));
			coordenadaView.setIndexDireccion(indexDireccion);						
			sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
	}
	
	@RequestMapping(value = "/initDetalleCoordenadaDireccionEmpresa", method = RequestMethod.GET)
	public String initDetalleCoordenadaDireccionEmpresa(Model model, HttpServletRequest request,	HttpSession session) {
		try {
			String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
			if (claseDireccion != null){						
				model.addAttribute("claseDialog","dialogDetalle");				
			}			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
	}
	
	/****************************Coordenadas ***********************************************/
	@RequestMapping(value = "/initCreacionCoordenada", method = RequestMethod.GET)
	public String initCreacionCoordenada(Model model, HttpServletRequest request,	HttpSession session) {
	    try {
	    	String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);
	    	Integer indice = (Integer)model.asMap().get("indice");
	    	String dialog = (String)model.asMap().get("idDialog");
	    	if(dialog.equals("dlgNuevaCoordenadaDireccionEmpresa")){
	    	    List<DireccionEmpSupViewDTO> listDireccionEmpSupViewDTO =(List<DireccionEmpSupViewDTO>)session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA);
	    	    DireccionEmpSupViewDTO  direccionEmpSupViewDTO = listDireccionEmpSupViewDTO.get(indice);
	    	    model.addAttribute("direccionCompleta",direccionEmpSupViewDTO.getDireccionCompleta());
	    	}else{
	    	   /* List<DireccionUnidadSupervisadaViewDTO> listDireccionUniSupViewDTO =(List<DireccionUnidadSupervisadaViewDTO>)session.getAttribute(Constantes.SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA);
	    	    for (DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO : listDireccionUniSupViewDTO) {
			if(direccionUnidadSupervisadaViewDTO.getIdUnidadSupervisada().equals(new Long(indice.toString()))){
		    	    model.addAttribute("direccionCompleta",direccionUnidadSupervisadaViewDTO.getDireccionCompleta());
			}
		    }*/
	    	    model.addAttribute("direccionCompleta","borrar");
	    	}
	    	////////////////////////////////////////////
	    	////////////////////////////////////////////
			if (claseDireccion != null){
			    model.addAttribute("punto",new PuntoViewDTO());				
			    model.addAttribute("claseDialog","dialogNuevo");				   
			}
			DireccionUnidadSupervisadaViewDTO direccionUnidad = null;
//			if(indice >=0){
			
        	    List<DireccionUnidadSupervisadaViewDTO> listaDirecciones = getListDireccionUnidadSupDTOView(session);// getd(session);
        	    // DireccionUnidadSupervisadaViewDTO direccionUnidad = listaDirecciones.get(indice.intValue());
        	    for (DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO : listaDirecciones) {
        		if (direccionUnidadSupervisadaViewDTO.getIdDireccion().equals(new Long(indice.toString()))) {
        		    // model.addAttribute("direccionCompleta",direccionUnidadSupervisadaViewDTO.getDireccionCompleta());
        		    direccionUnidad = direccionUnidadSupervisadaViewDTO ;
        		}
        	    }
        	    if (direccionUnidad != null) {
        
        		String precargaMap = "PERU " + direccionUnidad.getDepartamento().getNombre() + ", " + direccionUnidad.getProvincia().getNombre()
        			+ ", " + direccionUnidad.getDistrito().getNombre()+ " "+direccionUnidad.getDescripcionVia();// LIMA, LIMA, LIMA;
        		model.addAttribute("coordenadaPrecarga", precargaMap);
        	    } else {
        		model.addAttribute("coordenadaPrecarga", "PERU LIMA, LIMA, LIMA");
        	    }
	    } catch (Exception e) {
		e.printStackTrace();
	    }
	    return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
	}
	
	@RequestMapping(value = "/crearCoordenada", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> crearCoordenada(PuntoViewDTO puntoView, HttpServletRequest request, HttpSession sesion, Model model) {
	    LOG.info("procesando GET para RequestMapping /crearCoordenadaDireccionEmpresa");
	    Map<String, Object> map = new HashMap<String, Object>();
	    try {
		int indexDireccion = puntoView.getIndexDireccion();
		MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
		puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
		coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		coordenadaView.setTipoCoordenada(tipoCoordenada);
		coordenadaView.setIndexDireccion(indexDireccion);	
		coordenadaView.agregarPunto(puntoView);			
		sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
	    } catch (Exception e) {
		LOG.error(e.getMessage(), e);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    }
	    return map;
	}
	
	@RequestMapping(value = "/crearCoordenadaDireccionUnidad", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> crearCoordenadaDireccionUnidad(PuntoViewDTO puntoView, HttpServletRequest request, HttpSession sesion, Model model) {
	    LOG.info("procesando GET para RequestMapping /crearCoordenadaDireccionEmpresa");
	    Map<String, Object> map = new HashMap<String, Object>();
	    try {
		int indexDireccion = puntoView.getIndexDireccion();
		MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
		puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
		coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		coordenadaView.setTipoCoordenada(tipoCoordenada);
		coordenadaView.setIndexDireccion(indexDireccion);	
		coordenadaView.agregarPunto(puntoView);			
		sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
	    } catch (Exception e) {
		LOG.error(e.getMessage(), e);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    }
	    return map;
	}
	
	@RequestMapping(value = "/crearCoordenadaDetalleUnidad", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> crearCoordenadaDetalleUnidad(PuntoViewDTO puntoView, HttpServletRequest request, HttpSession sesion, Model model) {
	    LOG.info("procesando GET para RequestMapping /crearCoordenadaDireccionEmpresa");
	    Map<String, Object> map = new HashMap<String, Object>();
	    try {
		int indexDireccion = puntoView.getIndexDireccion();
		MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
		puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
		coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		coordenadaView.setTipoCoordenada(tipoCoordenada);
		coordenadaView.setIndexDireccion(indexDireccion);	
		coordenadaView.agregarPunto(puntoView);			
		sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
	    } catch (Exception e) {
		LOG.error(e.getMessage(), e);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    }
	    return map;
	}
	
	@RequestMapping(value = "/initEdicionCoordenada", method = RequestMethod.GET)
	public String initEdicionCoordenada(Model model, HttpServletRequest request,	HttpSession session) {
	    try {
		String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
		if (claseDireccion != null){						
		    model.addAttribute("claseDialog","dialogEditar");				
		}			
	    } catch (Exception e) {
		e.printStackTrace();
	    }
	    return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
	}
	
	@RequestMapping(value = "/editarCoordenada", method = RequestMethod.GET)
	public @ResponseBody
	Map<String, Object> editarCoordenada(PuntoViewDTO puntoView, HttpServletRequest request, HttpSession sesion, Model model) {
	    LOG.info("procesando GET para RequestMapping /editarCoordenadaDireccionEmpresa");
	    Map<String, Object> map = new HashMap<String, Object>();
	    try {
		int indexDireccion = puntoView.getIndexDireccion();
		MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
		puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
		coordenadaView.setIdCoordenada(puntoView.getIdCoordenada());
		coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
		coordenadaView.setTipoCoordenada(tipoCoordenada);
		coordenadaView.setIndexDireccion(indexDireccion);	
		coordenadaView.agregarPunto(puntoView);			
		sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO); 
		
//		int indexDireccion = puntoView.getIndexDireccion();
		//obtenemos el id de direccion
//		List<DireccionEmpSupViewDTO> listaDireccionesEmpresa = getListDireccionEmpresaSupDTOView(sesion);
//		Long idDireccionEmpresa = listaDireccionesEmpresa.get(puntoView.getIndexDireccion().intValue()).getIdDireccion();			
		//creamos la coordenada
//		CoordenadaViewDTO coordenadaView = new CoordenadaViewDTO();
//		coordenadaView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
//		coordenadaView.setIdDireccionEmpSup(idDireccionEmpresa);
		//buscamos el tipo GPS
//		MaestroColumnaViewDTO tipoCoordenada = maestroColumnaService.buscarCodigo(DOMINIO_TIPO_COORDENADA, CODIGO_TIPO_COORDENADA_GPS);
//		coordenadaView.setTipoCoordenada(tipoCoordenada);
		//setemos el punto de la coordenada
//		puntoView.setEstado(Constantes.CONSTANTE_BOOLEANO_TRUE);
//		coordenadaView.agregarPunto(puntoView);			
//		coordenadaView = direccionEmpresaService.editarCoordenada(coordenadaView, getUsuario(sesion));
//		coordenadaView.setIndexDireccion(indexDireccion);						
//		sesion.setAttribute(Constantes.SESION_COORDENADA, coordenadaView);
//		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);            
	    } catch (Exception e) {
		LOG.error(e.getMessage(), e);
		map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
	    }
	    return map;
	}
	
	@RequestMapping(value = "/initDetalleCoordenada", method = RequestMethod.GET)
	public String initDetalleCoordenada(Model model, HttpServletRequest request,	HttpSession session) {
	    try {
		String claseDireccion = (String) model.asMap().get(Constantes.SESION_CLASE_DIRECCION);			
		if (claseDireccion != null){						
		    model.addAttribute("claseDialog","dialogDetalle");				
		}			
	    } catch (Exception e) {
		e.printStackTrace();
	    }
	    return "mantenimientos/coordenadas/dialog/creacionDetalleEdicion";
	}
}
