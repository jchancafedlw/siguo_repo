/**
* Resumen
* Objeto			: AlmacenamientoProcesosAreaProcesoController.java
* Descripción		: Objeto Controller para el manejo del mantenimiento del Area Proceso.
* PR de Creación	: OSINE_SFS-598-RSIS21.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.ElementoAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.SistemaEnvaseAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.service.AreaProcesoService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.UnidadMedidaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.beans.PropertyEditorSupport;
import java.net.Inet4Address;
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
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/areaProceso")
public class AlmacenamientoProcesosAreaProcesoController {

	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoProcesosAreaProcesoController.class);
        
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
    
    @Inject
    private AreaProcesoService areaProcesoService;
    
    @Inject
    private ProductoService productoService;
    
    String mensajeError="";
    
    @RequestMapping(value = "/abrirAreaProceso", method = RequestMethod.GET)
	public String abrirAreaProceso(Long idUnidadSupervisada, Model model, HttpSession sesion,HttpServletRequest request) {
		//cambiar el usuario
		sesion.setAttribute(Constantes.SESION_USUARIO, Constantes.getUsuario(request));				
		log.info("procesando GET para RequestMapping /abrirAreaProceso");
		
		try {
			// Tipo de Elementos Area Proceso
	        List<MaestroColumnaDTO> listaTipoElementos=maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_ELEMENTO_AREA_PROCESO,Constantes.APPLICACION);
	        if(listaTipoElementos!=null && listaTipoElementos.size()>0)
	        	sesion.setAttribute(Constantes.DOMINIO_TIPO_ELEMENTO_AREA_PROCESO, listaTipoElementos);
	        
	        // Unidades de Medida x Defecto Certificado
	    	List<UnidadMedidaDTO> listaUnidadesAreaProceso = unidadMedidaServiceNeg.listarUnidadPorIdentificador(Constantes.UNIDADES_MEDIDA_AREA_PROCESO);	
	    	if(listaUnidadesAreaProceso!=null && listaUnidadesAreaProceso.size()>0){
	    		model.addAttribute("idUMAreaPlataforma", listaUnidadesAreaProceso.get(0).getIdUnidadMedida());
	    		model.addAttribute("idUMAreaNoPlataforma", listaUnidadesAreaProceso.get(0).getIdUnidadMedida());
	    	}
	        
			// Obtener AreaProceso
	        AreaProcesoDTO area = new AreaProcesoDTO();
	        area.setIdUnidadSupervisada(new UnidadSupervisadaDTO());
	        area.getIdUnidadSupervisada().setIdUnidadSupervisada(idUnidadSupervisada);
	        List<AreaProcesoDTO> listaAreaProceso=areaProcesoService.listarAreasProceso(area);
	        if(listaAreaProceso!=null && listaAreaProceso.size()>0){
	        	model.addAttribute("idUnidadSupervisada", listaAreaProceso.get(0).getIdUnidadSupervisada().getIdUnidadSupervisada());
	        	model.addAttribute("areaProceso", listaAreaProceso.get(0));
	        }
	        
		} catch (Exception ex) {
			log.error("error abrirAreaProceso: ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_AREA_PROCESO;
	}
    
    @RequestMapping(value = "/obtenerCapacidadCilindros", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> obtenerCapacidadCilindros (Long idAreaProceso, HttpServletRequest request, HttpSession session, Model model) {
        log.info(" obtenerCapacidadCilindros");
        log.info("-- idAreaProceso = " + idAreaProceso);
        Map<String, Object> map = new HashMap<String, Object>();
        try {
        	ProductoFilter productoFilter = new ProductoFilter();
	        productoFilter.setIdentificador(Constantes.PRODUCTOS_AREA_PROCESO);
	        List<ProductoDTO> listaTipoCapacidadCilindro=productoService.listarProductos(productoFilter);
	        
	        if(idAreaProceso != null){
		        int existe;
		        
		        UsuarioDTO usuarioDTO = new UsuarioDTO();
	            usuarioDTO.setCodigo(Constantes.getUsuario(request));
	            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
		        
		        // Obtener capacidad de cilindros activada en Pgh_Cilindro_Area_Proc
		        //cilindro
		        List<CilindroAreaProcesoDTO> listaCilindroAP=null;
		        if(idAreaProceso != null){
					CilindroAreaProcesoDTO cilindroDTO = new CilindroAreaProcesoDTO();
					cilindroDTO.setIdAreaProceso(new AreaProcesoDTO());
					cilindroDTO.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
					listaCilindroAP = areaProcesoService.listarCilindros(cilindroDTO);    
				}
		        
		        // Comparación de Listas Tabla Cilindros vs Tabla Producto	        
		        if(listaTipoCapacidadCilindro!=null && listaTipoCapacidadCilindro.size()>0 && listaCilindroAP!=null){
		        	
	        		List<CilindroAreaProcesoDTO> listaCilindrosInsertar = new ArrayList<CilindroAreaProcesoDTO>();
	        		CilindroAreaProcesoDTO nuevoCilindro=null;
	        		
	        		List<CilindroAreaProcesoDTO> listaCilindrosActualizar = new ArrayList<CilindroAreaProcesoDTO>();
	        		CilindroAreaProcesoDTO cilindroActualizar=null;
	        		
		        	for(ProductoDTO productoCilindro: listaTipoCapacidadCilindro){
		        		existe=0;
		        		for(CilindroAreaProcesoDTO cilindroAP: listaCilindroAP){
		        			if(cilindroAP.getIdProducto().getIdProducto()==productoCilindro.getIdProducto()){
		        				if(productoCilindro.getEstado().equals(cilindroAP.getEstado())){
		        				}else{
		        					cilindroActualizar=new CilindroAreaProcesoDTO();
		        					cilindroActualizar.setIdCilindroAreaProceso(cilindroAP.getIdCilindroAreaProceso());
		        					cilindroActualizar.setEstado(productoCilindro.getEstado());
		        					
		        					listaCilindrosActualizar.add(cilindroActualizar);
		        				}
		        				existe=1;
		        				break;
		        			}
		        		}
		        		if(existe==0){
		        			// Inserta con Seleccionado 0 en Cilindro.
		        			nuevoCilindro = new CilindroAreaProcesoDTO();
		        			nuevoCilindro.setIdAreaProceso(new AreaProcesoDTO());
		        			nuevoCilindro.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
		        			nuevoCilindro.setSeleccionado(Constantes.CONSTANTE_INACTIVO);
		        			nuevoCilindro.setEstado(productoCilindro.getEstado());
		        			nuevoCilindro.setIdProducto(new ProductoDTO());
		        			nuevoCilindro.getIdProducto().setIdProducto(productoCilindro.getIdProducto());
		        			
		        			listaCilindrosInsertar.add(nuevoCilindro);
		        		}
		        	}
		        	
		        	areaProcesoService.gestionarCilindros(listaCilindrosInsertar, listaCilindrosActualizar, usuarioDTO);
		        	
		        	CilindroAreaProcesoDTO cilindro = new CilindroAreaProcesoDTO();
		        	cilindro.setIdAreaProceso(new AreaProcesoDTO());
		        	cilindro.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
					listaCilindroAP = areaProcesoService.listarCilindros(cilindro);
		        	
		        	map.put("listaCilindrosCapacidad", listaCilindroAP);
		        }
	        }else{
	        	map.put("listaProductoCilindros", listaTipoCapacidadCilindro);
	        }
	        map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
        } catch (Exception e) {
        	log.error(e.getMessage(), e);
            map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CAPACIDAD_CILINDROS);
            map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
    }
    
    @RequestMapping(value = "/obtenerSistemasEnvasado", method = RequestMethod.GET)
    public @ResponseBody
    Map<String, Object> obtenerSistemasEnvasado(Long idAreaProceso, HttpServletRequest request, HttpSession session, Model model) {
    	log.info(" obtenerSistemasEnvasado");
        log.info("-- idAreaProceso = " + idAreaProceso);
        Map<String, Object> map = new HashMap<String, Object>();
        try {	        
            int existe;
            
            // Tipo de Sistemas de Envasado Area Proceso
	        List<MaestroColumnaDTO> listaTipoSistemasEnvasado=maestroColumnaServiceNeg.findByAllDominioAplicacion(Constantes.DOMINIO_TIPO_SIST_ENVAS_AREA_PROCESO,Constantes.APPLICACION);
            
	        if(idAreaProceso != null){
	        	UsuarioDTO usuarioDTO = new UsuarioDTO();
	            usuarioDTO.setCodigo(Constantes.getUsuario(request));
	            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	        	
		        // Obtener sistemas de envase activada en PghSistEnvaAreaProc
		        List<SistemaEnvaseAreaProcesoDTO> listaSistemaEnvaseAP=null;
	        
	        	SistemaEnvaseAreaProcesoDTO sistemaDTO = new SistemaEnvaseAreaProcesoDTO();
	        	sistemaDTO.setIdAreaProceso(new AreaProcesoDTO());
				sistemaDTO.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
				listaSistemaEnvaseAP = areaProcesoService.listarSistemasEnvasado(sistemaDTO);    
				
		        if(listaTipoSistemasEnvasado!=null && listaTipoSistemasEnvasado.size()>0 && listaSistemaEnvaseAP!=null){
		        	
		        	List<SistemaEnvaseAreaProcesoDTO> listaSistemasInsertar = new ArrayList<SistemaEnvaseAreaProcesoDTO>();
		        	SistemaEnvaseAreaProcesoDTO nuevoSistema=null;
	        		
	        		List<SistemaEnvaseAreaProcesoDTO> listaSistemasActualizar = new ArrayList<SistemaEnvaseAreaProcesoDTO>();
	        		SistemaEnvaseAreaProcesoDTO sistemaActualizar=null;
	        		
		        	for(MaestroColumnaDTO maestroSistema: listaTipoSistemasEnvasado){
		        		existe=0;
		        		for(SistemaEnvaseAreaProcesoDTO sistemaAP: listaSistemaEnvaseAP){
		        			if(sistemaAP.getIdTipoSistemaEnvasado().getIdMaestroColumna().longValue()==maestroSistema.getIdMaestroColumna().longValue()){
		        				if(maestroSistema.getEstado().equals(sistemaAP.getEstado())){
		        				}else{
		        					sistemaActualizar=new SistemaEnvaseAreaProcesoDTO();
		        					sistemaActualizar.setIdSistemaEnvasado(sistemaAP.getIdSistemaEnvasado());
		        					sistemaActualizar.setEstado(maestroSistema.getEstado());
		        					
		        					listaSistemasActualizar.add(sistemaActualizar);
		        				}
		        				existe=1;
		        				break;
		        			}
		        		}
		        		if(existe==0){
		        			// Inserta con Seleccionado 0 en Cilindro.
		        			nuevoSistema = new SistemaEnvaseAreaProcesoDTO();
		        			nuevoSistema.setIdAreaProceso(new AreaProcesoDTO());
		        			nuevoSistema.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
		        			nuevoSistema.setEstado(maestroSistema.getEstado());
		        			nuevoSistema.setIdTipoSistemaEnvasado(new MaestroColumnaDTO());
		        			nuevoSistema.getIdTipoSistemaEnvasado().setIdMaestroColumna(maestroSistema.getIdMaestroColumna());
		        			
		        			listaSistemasInsertar.add(nuevoSistema);
		        		}
		        	}
		        	
		        	areaProcesoService.gestionarEnvases(listaSistemasInsertar, listaSistemasActualizar, usuarioDTO);
		        	
		        	if(idAreaProceso != null){
			        	SistemaEnvaseAreaProcesoDTO sistema = new SistemaEnvaseAreaProcesoDTO();
			        	sistema.setIdAreaProceso(new AreaProcesoDTO());
			        	sistema.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
						listaSistemaEnvaseAP = areaProcesoService.listarSistemasEnvasado(sistema);  
		        	}
				    
		        	map.put("listaSistemasEnvase", listaSistemaEnvaseAP);
		    	}
	        }else{
	    		map.put("listaMaestroSistemas",listaTipoSistemasEnvasado);
	    	}
	        map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_EXITO);
        } catch (Exception e) {
        	log.error(e.getMessage(), e);
            map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_SISTEMAS_ENVASADO);
            map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
        }
        return map;
    }
    
    @RequestMapping(value = "/abrirMantenimientoElementoAreaProceso", method = RequestMethod.POST)
    public String abrirMantenimientoElementoAreaProceso (String accion, String tipoElemento,ElementoAreaProcesoDTO elementoAreaProceso, HttpSession sesion, Model model ) throws UnidadMedidaException {	
        log.info("abrirMantenimientoElementoAreaProceso");
        
        model.addAttribute("accionElemento", accion);
        model.addAttribute("tipoElemento", tipoElemento);
        model.addAttribute("elemento",elementoAreaProceso);
        
        return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_ELEMENTO_AREA_PROCESO;
    }
    
    @RequestMapping(value = "/findElementoAreaProceso", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findElementoAreaProceso(Long idAreaProceso, String codigoElemento,  int rows, int page, HttpSession sesion,HttpServletRequest request) {
    	log.info("-- findTanques --");
    	Map<String, Object> map = new HashMap<String, Object>();
    	
		try {
			log.info("procesando GET para RequestMapping de /findElementoAreaProceso");
			
			List<ElementoAreaProcesoDTO> listaElemento = new ArrayList<ElementoAreaProcesoDTO>();
			
			Long idTipoElemento=0L;
			List<MaestroColumnaDTO> listaTipoElementos=(List<MaestroColumnaDTO>)sesion.getAttribute(Constantes.DOMINIO_TIPO_ELEMENTO_AREA_PROCESO);
			if(listaTipoElementos!=null){
				for(MaestroColumnaDTO maestro : listaTipoElementos){
					if(maestro.getCodigo().equals(codigoElemento)){
						idTipoElemento=maestro.getIdMaestroColumna();
						break;
	        		}
				}
			}
			
			if(idAreaProceso != null){
				ElementoAreaProcesoDTO elementoDTO = new ElementoAreaProcesoDTO();
				elementoDTO.setIdAreaProceso(new AreaProcesoDTO());
				elementoDTO.getIdAreaProceso().setIdAreaProceso(idAreaProceso);
				elementoDTO.setIdTipoElementoAreaProceso(new MaestroColumnaDTO());
				elementoDTO.getIdTipoElementoAreaProceso().setIdMaestroColumna(idTipoElemento);
				listaElemento = areaProcesoService.listarElementos(elementoDTO);    
			}
			Long ElementoAreaProcesoDTO=0L;
			for(ElementoAreaProcesoDTO registro: listaElemento){
				ElementoAreaProcesoDTO++;
				registro.setNumeroElemento(ElementoAreaProcesoDTO);
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaElemento.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			
			List<ElementoAreaProcesoDTO> listaElementoPaginada = listaElemento.subList(indiceInicial > listaElemento.size() ? listaElemento.size() : indiceInicial, indiceFinal > listaElemento.size() ? listaElemento.size() : indiceFinal);
			
			
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaElementoPaginada);

		} catch (Exception e) {
			map.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			map.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_LISTAR);
			log.error(e.getMessage(), e);
		}
    	return map;
    }
    
    @RequestMapping(value = "/guardarElemento", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarElemento(String accion, String tipoElemento, ElementoAreaProcesoDTO elemento, HttpServletRequest request, HttpSession sesion, Model model){
        log.info("procesando guardarElemento");
        Map<String, Object> salida = new HashMap<String, Object>();
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
            elemento.setSerie(elemento.getSerie().toUpperCase());
            elemento.setMarca(elemento.getMarca().toUpperCase());
            elemento.setModelo(elemento.getModelo().toUpperCase());
        	
            if(accion.equals(Constantes.ACCION_MODIFICAR)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
        		salida=areaProcesoService.actualizarElemento(elemento, usuarioDTO);
            }else if(accion.equals(Constantes.ACCION_NUEVO)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	elemento.setEstado(Constantes.CONSTANTE_ACTIVO);
            	
            	List<MaestroColumnaDTO> listaTipos=(List<MaestroColumnaDTO>)sesion.getAttribute(Constantes.DOMINIO_TIPO_ELEMENTO_AREA_PROCESO);
            	if(listaTipos != null && listaTipos.size()>0){
            		for(MaestroColumnaDTO maestro : listaTipos){
                		if(maestro.getCodigo().equals(tipoElemento)){
                			elemento.setIdTipoElementoAreaProceso(maestro);
                		}
                	}
            	}
            	
            	salida=areaProcesoService.guardarElemento(elemento, usuarioDTO);
            }
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarElemento,",e);
        }
        return salida;
    }
    
    @RequestMapping(value = "/eliminarElemento", method = RequestMethod.POST)
    public @ResponseBody  Map<String, Object> eliminarElemento(Long idElemento,  HttpServletRequest request){
        log.info("procesando eliminarElemento");
        Map<String,Object> retorno = new HashMap<String,Object>();
        try{
        	ElementoAreaProcesoDTO elemento = new ElementoAreaProcesoDTO();
        	
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            elemento = areaProcesoService.eliminarElemento(idElemento, Constantes.CONSTANTE_INACTIVO, usuarioDTO);
        	if(elemento!=null){
        		retorno.put("ElementoAreaProceso",elemento);
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
        	}
        }catch(Exception ex){
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
            retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            log.error("Error en eliminarElemento: "+ex.getMessage());
        }
        return retorno;
    }
    
    @RequestMapping(value = "/guardarAreaProceso", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarAreaProceso(String accion, AreaProcesoDTO areaProceso, HttpServletRequest request, HttpSession sesion, Model model){
        log.info("procesando guardarAreaProceso");
        Map<String, Object> salida = new HashMap<String, Object>();
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	
            if(accion.equals(Constantes.ACCION_MODIFICAR)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE;
        		salida=areaProcesoService.actualizarAreaProceso(areaProceso, usuarioDTO);
            }else if(accion.equals(Constantes.ACCION_NUEVO)){
            	mensajeError=ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE;
            	areaProceso.setEstado(Constantes.CONSTANTE_ACTIVO);
            	
            	salida=areaProcesoService.guardarAreaProceso(areaProceso, usuarioDTO);
            	
            	model.addAttribute("areaProceso", ((AreaProcesoDTO) salida.get("AreaProceso")));
            }
            
        } catch (Exception e) {
        	salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	salida.put(ConstantesWeb.VV_MENSAJE, mensajeError);
            log.error("Error en guardarAreaProceso,",e);
        }
        return salida;
    }
    
    @InitBinder
    public void binder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
	        public void setAsText(String value) {
	            try {
	                setValue(new SimpleDateFormat("dd/MM/yyyy").parse(value));
	            } catch (ParseException e) {
	                setValue(null);
	            }
	        }   
	
	        public String getAsText() {
	            return new SimpleDateFormat("dd/MM/yyyy").format((Date) getValue());
	        }

        });
    }
	
}
