//package gob.osinergmin.siguoweb.controller_old;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import javax.inject.Inject;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpSession;
////import gob.osinergmin.siguoweb.domain_old.dto.DireccionEmpresaSupDTOView;
////import gob.osinergmin.siguoweb.domain_old.dto.EmpresaSupervisadaDTOView;
////import gob.osinergmin.siguoweb.domain_old.dto.RepresentanteLegalDTOView;
//import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaSunatViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
//import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
//import gob.osinergmin.siguoweb.service.EmpresaSupervisadaService;
//import gob.osinergmin.siguoweb.service.SunatService;
//import gob.osinergmin.siguoweb.service.builderWS.EmpresaSupervisadaWSBuilder;
//import gob.osinergmin.siguoweb.service.MaestroColumnaService;
//import gob.osinergmin.siguoweb.service.UbigeoService;
//import gob.osinergmin.siguoweb.util_old.Constantes;
//import gob.osinergmin.siguoweb.util_old.ConstantesWeb;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Scope;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.util.CollectionUtils;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//
//@Scope("session")
//@Controller
//@RequestMapping("/mantenimiento/empresaSupervisada")
//public class EmpresaSupervisadaController {
//	
//	@Inject 
//	private SunatService sunatService;
//	
//	//TODO revisar codigo de mantenimiento empresa supervisada
//	/**************************new Empresa Supervisada***************************************/
////	private List<DireccionEmpresaSupDTOView> newListaDirecciones = new ArrayList<DireccionEmpresaSupDTOView>();
////	private List<RepresentanteLegalDTOView> newListaRepresentantes = new ArrayList<RepresentanteLegalDTOView>();
////	private EmpresaSupervisadaDTOView newEmpresa = new EmpresaSupervisadaDTOView();
//	
//	
//    private static final Logger LOG = LoggerFactory.getLogger(EmpresaSupervisadaController.class);
//
//    @Autowired
//    private EmpresaSupervisadaService empresaSupervisadaService;
//    
//    @Autowired
//    private MaestroColumnaService maestroColumnaService;
//    
//    @Inject
//    private UbigeoService ubigeoService;
//    
//    private static final String TIPO_PERSONA="TIPO_PERSONA";
//    private static final String TIPO_IDENTIFICACION="TIPO_IDENTIFICACION";
//    private static final String TIPO_VIA="TIPO_VIA";
//    
//    @RequestMapping(value = "/inicio", method = RequestMethod.GET )
//    public String inicio(Model model , HttpSession sesion ) {
//        LOG.info("procesando GET para RequestMapping /inicio");
//        try {
//            List<MaestroColumnaViewDTO> listaTiposPersona = maestroColumnaService.buscarTodos(TIPO_PERSONA);
//            List<MaestroColumnaViewDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(TIPO_IDENTIFICACION);
//            model.addAttribute("listaTiposPersona", listaTiposPersona);
//            model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
//
//
//        } catch (Exception ex) {
//            LOG.error("", ex);
//        }
//      return ConstantesWeb.Navegacion.PAGE_EMPRESA_SUPERVISADA;
//     //   return "mantenimientos/empresaSupervisada/dialog/usPadre";
//    }
//    
//    
////    @RequestMapping(value = "/find", method = RequestMethod.GET)
////    public @ResponseBody
////    Map<String, Object> find(FiltroEmpresaSupervisada filtro, String texto,int rows, int page, HttpSession sesion) {
////        LOG.info("procesando GET para RequestMapping /find");
////     
////        List<EmpresaSupervisadaDTO> listado = null;
////        Map<String, Object> listaResultado = new HashMap<String, Object>();
////        try {
////            int inicio = 0;
////
////            inicio = rows * page - rows;
////            filtro.setStartIndex(inicio);
////            filtro.setResultsNumber(rows);
//////            LOG.info("filtro" + filtro.getVersion());
////
////            Map<String, Object> salida = null;//empresaSupervisadaService.buscarEmpresaSupervisada(filtro);
////            long cuenta = (Long) salida.get(ConstantesWeb.VV_CUENTA);
////            int total = 0;
////
////            if (cuenta > 0) {
////                total = (int) Math.ceil((double) cuenta / (double) rows);
////                if (page > total) {
////                    page = total;
////                }
////                //inicio = rows * page - rows;
////
////                listado = (List<EmpresaSupervisadaDTO>) salida.get(ConstantesWeb.VV_LISTADO);
////            }
////
////            listaResultado.put("total", total);
////            listaResultado.put("pagina", page);
////            listaResultado.put("registros", cuenta);
////            listaResultado.put("filas", listado);
////            filtro.setTipoBusqueda(Constantes.CONSTANTE_RETROCESO);
////            sesion.setAttribute("filtro", filtro);
////
////
////        } catch (Exception e) {
////            LOG.debug("Error de tipo conversi\u00f3n de datos. Error controlado");
////            LOG.error("", e);
////            return listaResultado;
////        }
////
////        return listaResultado;
////    }
//    
//    
////    @RequestMapping(value = "/create", method = RequestMethod.POST)
////    public @ResponseBody
////    Map<String, Object> create(EmpresaSupervisadaDTO empresaSupervisada, HttpServletRequest request,HttpSession sesion, Model model) {
////        Map<String, Object> salida = new HashMap<String, Object>();
////        try {
////
////            if (empresaSupervisada != null) {
////                LOG.info("empresaSupervisada:" + empresaSupervisada.getNombreComercial());
////		
////		UsuarioDTO usuario= new UsuarioDTO();
////		DireccionEmpresaSupDTO direccionEmpresaSup = new DireccionEmpresaSupDTO();
////		MaestroColumnaDTO maestroColumna = new MaestroColumnaDTO();
//////		empresaSupervisada.setVersion(new Long(1));
////		empresaSupervisada.setActivo(Constantes.CONSTANTE_AFIRMACION);
////		empresaSupervisada.setFlagBandera("SI");
////		
//////		direccionEmpresaSup.setIdDistrito(empresaSupervisada.getIdDistrito());
//////		direccionEmpresaSup.setIdProvincia(empresaSupervisada.getIdProvincia());
//////		direccionEmpresaSup.setIdDepartamento(empresaSupervisada.getIdDepartamento());
//////		direccionEmpresaSup.setVersion(new Long(1));
//////		direccionEmpresaSup.setNumeroVia(empresaSupervisada.getNumeroVia());
//////		direccionEmpresaSup.setManzana(empresaSupervisada.getManzana());
//////		direccionEmpresaSup.setNumeroDepartamento(empresaSupervisada.getNumeroDepartamento());
//////		direccionEmpresaSup.setLote(empresaSupervisada.getLote());
//////		direccionEmpresaSup.setKilometro(empresaSupervisada.getKilometro());
//////		direccionEmpresaSup.setEtapa(empresaSupervisada.getEtapa());
//////		direccionEmpresaSup.setInterior(empresaSupervisada.getInterior());
//////		direccionEmpresaSup.setReferencia(empresaSupervisada.getReferencia());
//////		direccionEmpresaSup.setDescripcion(empresaSupervisada.getDescripcion());
//////		direccionEmpresaSup.setUrbanizacion(empresaSupervisada.getUrbanizacion());
//////		direccionEmpresaSup.setTipoVia(empresaSupervisada.getTipoVia());
//////		direccionEmpresaSup.setNombreVia(empresaSupervisada.getNombreVia());
//////		direccionEmpresaSup.setBlockChalet(empresaSupervisada.getBlockChalet());
////		
////		FiltroMaestroColumna filtro = new FiltroMaestroColumna();
//////		filtro.setCodigo(empresaSupervisada.getCodigo());
////		maestroColumna = maestroColumnaService.obtenerColumnaByCodigo(filtro);
////		
////		maestroColumna.setIdMaestroColumna(maestroColumna.getIdMaestroColumna());//new Long(7));
////		empresaSupervisada.setTipoEmpresa(maestroColumna.getIdMaestroColumna());
////                usuario.setCodigo("13");
////                usuario.setTerminal("GMD");
//////                salida = empresaSupervisadaService.crearEmpresaSupervisada(empresaSupervisada, usuario, maestroColumna, direccionEmpresaSup);
////             }
////        } catch (Exception e) {
////            LOG.error(e.getMessage(), e);
////            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
////        }
////        return salida;
////    }
//    
//    
//    
//    
//    
////    @RequestMapping ( value = "/nuevaEmpresaSupervisada" , method = RequestMethod.GET )
////	public String get( HttpSession sesion , Model model , HttpSession session ) {
////
////		try {
////		    List<MaestroColumnaDTO> listaTiposPersona = maestroColumnaService.buscarTodos(TIPO_PERSONA);
////	            List<MaestroColumnaDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(TIPO_IDENTIFICACION);
////	            List<UbigeoDTO> listaDepartamentos = ubigeoService.obtenerListadoDepartamentos();
////	            List<MaestroColumnaDTO> listaTiposVia = maestroColumnaService.buscarTodos(TIPO_VIA);
////			
////	            model.addAttribute("listaTiposPersona", listaTiposPersona);
////	            model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
////	            model.addAttribute("listaDepartamentos",listaDepartamentos);
////	            model.addAttribute("listaTiposVia",listaTiposVia);
////		} catch ( Exception ex ) {
////
////		}
////
////		return "mantenimientos/empresaSupervisada/dialog/creacion";
////	}
//    
//    
////	@RequestMapping(value = "/findProvincias", method = RequestMethod.GET)
////	public @ResponseBody List<UbigeoDTO> obtenerListadoProvincias(String codigoDepartamento){
////		LOG.info("procesando GET para RequestMapping /findProvincias");
////		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
////		List<UbigeoDTO> listaProvincias = ubigeoService.obtenerListadoProvincias(codigoDepartamento);
////		return listaProvincias;
////	}
////	
////	@RequestMapping(value = "/findDistritos", method = RequestMethod.GET)
////	public @ResponseBody List<UbigeoDTO> obtenerListadoDistritos(String codigoDepartamento, String codigoProvincia){
////		LOG.info("procesando GET para RequestMapping /findDistritos");
////		/*UsuarioOsinerg user = (UsuarioOsinerg) session.getAttribute("usuarioOsinerg");*/
////		List<UbigeoDTO> listaDistritos = ubigeoService.obtenerListadoDistritos(codigoDepartamento, codigoProvincia);
////		return listaDistritos;
////	}
////	
//
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	/********************************** DATOS PARA LOS POPUP****************************/
//	
//	    
////	    @RequestMapping ( value = "/popupDatosDireccion" , method = RequestMethod.GET )
////	 		public String getDireccion( HttpSession sesion , Model model , HttpSession session ) {
////
////	 			try {
////	 			    
////	 			   List<UbigeoDTO> listaDepartamentos = ubigeoService.obtenerListadoDepartamentos();
////	 			  List<MaestroColumnaDTO> listaTiposVia = maestroColumnaService.buscarTodos(TIPO_VIA);
////	 				
////	 			  model.addAttribute("listaDepartamentos",listaDepartamentos);
////	 			  model.addAttribute("listaTiposVia",listaTiposVia);
////	 			} catch ( Exception ex ) {
////
////	 			}
////
////	 			return "mantenimientos/empresaSupervisada/dialog/direccionDialog";
////	 		}
//	    
//	    
////	    @RequestMapping(value = "/createDireccionDialog", method = RequestMethod.POST)
////	    public @ResponseBody
////	    Map<String, Object> createDireccionDialog(DireccionEmpresaSupDTO direccionEmpresaSup, HttpServletRequest request,HttpSession sesion, Model model) {
////	        Map<String, Object> salida = new HashMap<String, Object>();
////	        try {
////
////	            if (direccionEmpresaSup != null) {
////	                LOG.info("direccionEmpresaSup:" + direccionEmpresaSup.getNombreVia());
////	                sesion.setAttribute("direccionEmpresaSup",direccionEmpresaSup);
////	                
////	                System.out.println(" kilometro   "+direccionEmpresaSup.getKilometro());
////		
////	             }
////	        } catch (Exception e) {
////	            LOG.error(e.getMessage(), e);
////	            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
////	        }
////	        return salida;
////	    }
//	    
//	    
//	    
////	    @RequestMapping(value = "/createClienteDialogController", method = RequestMethod.POST)
////	    public @ResponseBody
////	    Map<String, Object> createClienteDialog(HttpServletRequest request,HttpSession sesion, Model model) {
////	        Map<String, Object> salida = new HashMap<String, Object>();
////	        try {
//
////	                sesion.setAttribute("empresaSupervisada",empresaSupervisada);
////	                EmpresaSupervisadaDTO empresaSupervisadaDTO = (EmpresaSupervisadaDTO) sesion.getAttribute( "empresaSupervisada" );
//	                
//	                
////	                System.out.println(" kilometro   "+empresaSupervisadaDTO.getKilometro());
////	                salida.put("empresaSupervisada", empresaSupervisadaDTO);
//	             
////	        } catch (Exception e) {
////	            LOG.error(e.getMessage(), e);
////	            salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
////	        }
////	        return salida;
////	    }
//	    
//	    /****************************** EOG *********************************/
//
////		@RequestMapping(value = "/busquedaEmpresa", method = RequestMethod.GET)
////		public String busquedaEmpresaSupervisada(HttpSession sesion, Model model, HttpSession session) {
////			try {
////				List<MaestroColumnaDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
////				model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
////			} catch (Exception ex) {
////
////			}
////			return "mantenimientos/empresaSupervisada/busquedaEmpresaSupervisada";
////		}
////		
////		@RequestMapping(value = "/crearEmpresaSupervisada", method = RequestMethod.GET)
////		public String crearEmpresaSupervisada(HttpSession sesion, Model model, HttpSession session) {
////			try {
////				List<MaestroColumnaDTO> listaTiposIdentificacion = maestroColumnaService.buscarTodos(Constantes.DOMINIO_TIPO_IDENTIFICACION);
////				model.addAttribute("listaTiposIdentificacion", listaTiposIdentificacion);
////				model.addAttribute("operacion", "creacion");
////			} catch (Exception ex) {
////
////			}
////			return "mantenimientos/empresaSupervisada/empresaSupervisada";
////		}
//		
//		@RequestMapping(value = "/dialogBusquedaSunat", method = RequestMethod.GET)
//		public String dialogBusquedaSunat(HttpSession sesion, Model model, HttpSession session) {
//			try {						
//			} catch (Exception ex) {
//
//			}
//			return "mantenimientos/empresaSupervisada/sunat/dialogBusquedaSunat";
//		}
//		
//		@RequestMapping(value = "/selectEmpresaSunat", method = RequestMethod.GET)
//		public @ResponseBody
//			Map<String, Object> selectEmpresaSunat(String ruc, HttpSession session) {
//			Map<String, Object> resultado = new HashMap<String, Object>();
//			LOG.info("procesando GET para RequestMapping de /selectEmpresaSunat");
//			LOG.debug("buscando sunat con filtros: " + "ruc = " + ruc);			
//			EmpresaCompletaViewDTO empresaCompletaView = null;
//			EmpresaSunatViewDTO empresaSunatView = null;
//			String direccionCompleta = null;
//			try{
//				empresaCompletaView = sunatService.buscarEmpresaSunat(ruc);																
//				if(empresaCompletaView!=null){
//					//si tiene direcciones de empresa
//					if(!CollectionUtils.isEmpty(empresaCompletaView.getListaDirecciones())){
//						DireccionEmpSupViewDTO direccionEmp = empresaCompletaView.getListaDirecciones().get(0);
//						direccionCompleta = direccionEmp.getDireccionCompleta();
//					}
//					empresaSunatView = EmpresaSupervisadaWSBuilder.getEmpresaSunatViewDTO(empresaCompletaView.getEmpresa(), direccionCompleta);
//					session.setAttribute(Constantes.SESION_SUNAT_EMP, empresaCompletaView);					
//					resultado.put("resultado", "0");
//					resultado.put("empresa", empresaSunatView);
//				}else{
//					resultado.put("resultado", "1");
//					resultado.put("mensaje", "error al traer empresa desde sunat");					
//				}				
//			}catch(Exception ex){
//				LOG.error("error selectEmpresaSunat", ex);
//				resultado.put("resultado", "1");
//				resultado.put("mensaje", "error al buscar empresa en sunat "+ex.getMessage());
//			}		
//			return resultado;
//		}
//		
//		@RequestMapping(value = "/findSunat", method = RequestMethod.GET)
//		public @ResponseBody
//			Map<String, Object> findSunat(String nombre, HttpSession session) {
////			Map<String, Object> resultado = null;
////			try{
////				sunatService.buscarEmpresasSunat(nombre);
////			}catch(Exception ex){
////				LOG.error("error buscarEmpresasSunat", ex);
////			}
//			//funciona
//			LOG.info("procesando GET para RequestMapping de /findSunat");
//			LOG.debug("buscando sunat con filtros: " +
//					"nombre = " + nombre );
//			Map<String, Object> resultado = new HashMap<String, Object>();
//			List<EmpresaSupViewDTO> listaEmpresas = null;
//			try{
//				listaEmpresas = sunatService.buscarEmpresasSunat(nombre);
//				resultado.put("resultado", "0");
//				resultado.put("listado", listaEmpresas);
////				resultado.put(ConstantesWeb., value)
////				resultado = new HashMap<String, Object>();
////				resultado.put("total", listaEmpresas.size());
////				resultado.put("pagina", 1);
////				resultado.put("registros", listaEmpresas.size());
////				resultado.put("filas", listaEmpresas);
//			}catch(Exception ex){
//				LOG.error("error buscarEmpresasSunat", ex);
//				resultado.put("resultado", "1");
//				resultado.put("mensaje", ex.getMessage());				
//			}									
//			
////			try {
////								
////				List<Map<String, Object>> listaSunat = new ArrayList<Map<String,Object>>();
////				
////				Map<String, Object> item = new HashMap<String, Object>();
////				item.put("ruc", "20503840121");
////				item.put("nombre", "REPSOL COMERCIAL SAC");
////				item.put("ubicacion", "LIMA-LIMA-LIMA");
////				item.put("estado", "ACTIVO");			
////				listaSunat.add(item);
////				
////				item = new HashMap<String, Object>();
////				item.put("ruc", "20352465331");
////				item.put("nombre", "REPSOL GAS DE LA AMAZONIA SAC");
////				item.put("ubicacion", "LA LIBERTAD-TRUJILLO-TRUJILLO");
////				item.put("estado", "ACTIVO");			
////				listaSunat.add(item);
////				
////				item = new HashMap<String, Object>();
////				item.put("ruc", "20100176450");
////				item.put("nombre", "REPSOL GAS DEL PERU S.A.");
////				item.put("ubicacion", "PIURA-PIURA-CASTILLA");
////				item.put("estado", "ACTIVO");			
////				listaSunat.add(item);
////				
////				item = new HashMap<String, Object>();
////				item.put("ruc", "20100176450");
////				item.put("nombre", "REPSOL GAS DEL PERU S.A.");
////				item.put("ubicacion", "ANCASH-HUARAZ-HUARAZ");
////				item.put("estado", "ACTIVO");			
////				listaSunat.add(item);
////				
////				item = new HashMap<String, Object>();
////				item.put("ruc", "20100176454");
////				item.put("nombre", "REPSOL GAS DEL PERU S.A.");
////				item.put("ubicacion", "LIMA-LIMA-LIMA");
////				item.put("estado", "ACTIVO");			
////				listaSunat.add(item);
////				
////				
////			} catch (Exception e) {
////				// TODO Auto-generated catch block
////				//e.printStackTrace();
////			}
//			return resultado;
//		}
//		
//		@RequestMapping(value = "/findNewDireccionesEmpresa", method = RequestMethod.GET)
//		public @ResponseBody Map<String, Object> findNewDireccionesEmpresa(Integer rows, Integer page, String sidx, String sord, HttpSession session) {
//			Map<String, Object> map = new HashMap<String, Object>();			
//			
////			log.info("procesando GET para RequestMapping de /findDireccionesEmpresa");
////			log.debug("buscando direcciones de empresa con filtros: " +
////					"rows = " + rows + ", " +
////					"page = " + page + ", " +
////					"sidx = " + sidx + ", " +
////					"sord = " + sord);
//			
////			Long contador = new Long(newListaDirecciones.size());
//////			int indiceInicial = (page - 1) * rows;
//////			int indiceFinal= indiceInicial + rows;
//////			List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisadaPaginada = listaDireccionesEmpresaSupervisada.subList(indiceInicial , indiceFinal > listaDireccionesEmpresaSupervisada.size() ? listaDireccionesEmpresaSupervisada.size() : indiceFinal); 
//////			Long numeroFilas = (contador/rows);
//////			if ((contador % rows) > 0){
//////				numeroFilas = numeroFilas + 1L;
//////			}
////			map.put("total", contador);
////			map.put("pagina", 1);
////			map.put("registros", contador);
////			map.put("filas", newListaDirecciones);
//													
//			return map;
//		}
//		
////		@RequestMapping(value = "/newAgregarDireccion", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> newAgregarDireccion(DireccionEmpresaSupDTOView direccion, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			newListaDirecciones.add(direccion);
//////			salida.put("idUnidadMedida",id);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//		
////		@RequestMapping(value = "/edtCargarEdicionDireccion", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> edtCargarEdicionDireccion(Integer indexDireccion, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			indexDireccion = 0;
////			DireccionEmpresaSupDTOView direccion = newListaDirecciones.get(indexDireccion);
////			salida.put("direccion", direccion);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//		
////		@RequestMapping(value = "/edtEditarDireccion", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> edtEditarDireccion(DireccionEmpresaSupDTOView direccion, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			newListaDirecciones.set(0, direccion);
//////			salida.put("idUnidadMedida",id);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//		
////		@RequestMapping(value = "/verCargarEdicionDireccion", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> verCargarEdicionDireccion(Integer indexDireccion, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			indexDireccion = 0;
////			DireccionEmpresaSupDTOView direccion = newListaDirecciones.get(indexDireccion);
////			salida.put("direccion", direccion);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//		
////		@RequestMapping(value = "/findNewRepresentantesEmpresa", method = RequestMethod.GET)
////		public @ResponseBody Map<String, Object> findNewRepresentantesEmpresa(Integer rows, Integer page, String sidx, String sord, HttpSession session) {
////			Map<String, Object> map = new HashMap<String, Object>();			
////			
//////			log.info("procesando GET para RequestMapping de /findDireccionesEmpresa");
//////			log.debug("buscando direcciones de empresa con filtros: " +
//////					"rows = " + rows + ", " +
//////					"page = " + page + ", " +
//////					"sidx = " + sidx + ", " +
//////					"sord = " + sord);
////			
////			Long contador = new Long(newListaRepresentantes.size());
//////			int indiceInicial = (page - 1) * rows;
//////			int indiceFinal= indiceInicial + rows;
//////			List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisadaPaginada = listaDireccionesEmpresaSupervisada.subList(indiceInicial , indiceFinal > listaDireccionesEmpresaSupervisada.size() ? listaDireccionesEmpresaSupervisada.size() : indiceFinal); 
//////			Long numeroFilas = (contador/rows);
//////			if ((contador % rows) > 0){
//////				numeroFilas = numeroFilas + 1L;
//////			}
////			map.put("total", contador);
////			map.put("pagina", 1);
////			map.put("registros", contador);
////			map.put("filas", newListaRepresentantes);
////													
////			return map;
////		}
//		
////		@RequestMapping(value = "/newAgregarRepresentante", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> newAgregarRepresentante(RepresentanteLegalDTOView representante, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			newListaRepresentantes.add(representante);
//////			salida.put("idUnidadMedida",id);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//		
////		@RequestMapping(value = "/edtCargarEdicionRepresentante", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> edtCargarEdicionRepresentante(Integer indexRepresentante, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			indexRepresentante = 0;
////			RepresentanteLegalDTOView representante = newListaRepresentantes.get(indexRepresentante);
////			salida.put("representante", representante);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//		
////		@RequestMapping(value = "/edtEditarRepresentante", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> edtEditarRepresentante(RepresentanteLegalDTOView representante, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			newListaRepresentantes.set(0, representante);
//////			salida.put("idUnidadMedida",id);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
////		@RequestMapping(value = "/verCargarEdicionRepresentante", method = RequestMethod.POST)
////		public @ResponseBody Map<String, Object> verCargarEdicionRepresentante(Integer indexRepresentante, HttpSession session) {
////			Map<String, Object> salida = new HashMap<String, Object>();
////			//validar
////			indexRepresentante = 0;
////			RepresentanteLegalDTOView representante = newListaRepresentantes.get(indexRepresentante);
////			salida.put("representante", representante);
////			salida.put(ConstantesWeb.VV_RESULTADO,ConstantesWeb.VV_EXITO);	
////			return salida;
////		}
//	
//}
