/**
* Resumen
* Objeto			:DespachoIslasController.java
* Descripción		: Objeto Controller para el manejo del mantenimiento de Islas.
* PR de Creación	: OSINE_SFS-598-RSIS15.
* Autor				: Cristian Gonzalez Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.controller;

import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.IslaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.IslaFilter;
import gob.osinergmin.siguoweb.service.DetalleIslaProductoService;
import gob.osinergmin.siguoweb.service.DetalleIslaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.IslaService;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.IslaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/isla")
public class DespachoIslasController {
	
    private static final Logger log = LoggerFactory.getLogger(DespachoIslasController.class);
    
    private void setListIsla(HttpSession sesion, List<IslaDTO> listaIsla) {
    	sesion.setAttribute(Constantes.SESION_LISTA_ISLA, listaIsla);
    }
    
    @Autowired
    private IslaService islaService;
    
    @Autowired
    private DetalleIslaService detalleislaservice;
    
    @Autowired
    private DetalleIslaProductoService detalleIslaProductoService;
        
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
    
	@RequestMapping(value = "/abrirIsla", method = RequestMethod.GET)
	public String abrirIsla(Long idUnidadSupervisada, Model model, HttpSession sesion) throws IslaException{		
		log.info("procesando GET para RequestMapping /abrirIsla");
		try {				
            model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
		} catch (Exception e) {
			throw new IslaException(e.getMessage(),e);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_ISLA;
	}
    
	/*Metodo Usado para Listar Islas*/
    @RequestMapping(value = "/findIslas", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findIslas(Long idUnidadSupervisada, int rows, int page, HttpSession session,HttpServletRequest request) throws IslaException {
    	log.info("-- Inicio  Controlador findIslas --");
    	Map<String, Object> mapIslas = new HashMap<String, Object>();
		try {
			log.info("procesando GET para RequestMapping de /findIslas");
			List<IslaDTO> listaIslas = new ArrayList<IslaDTO>();
			if(idUnidadSupervisada != null){
				IslaFilter islaDTO = new IslaFilter();
				islaDTO.setIdUnidadSupervisada(new UnidadSupervisadaDTO());
				islaDTO.getIdUnidadSupervisada().setIdUnidadSupervisada(idUnidadSupervisada);
				listaIslas = islaService.listarIslas(islaDTO);
			}
			Long numeroIsla=0L;
			for(IslaDTO registro: listaIslas){
				numeroIsla++;
				registro.setNumeroIsla(numeroIsla);
			}
			setListIsla(session, listaIslas);
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long)listaIslas.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			List<IslaDTO> listaIslaPaginada = listaIslas.subList(indiceInicial > listaIslas.size() ? listaIslas.size() : indiceInicial, indiceFinal > listaIslas.size() ? listaIslas.size() : indiceFinal);
			mapIslas.put("total", numeroFilas);
			mapIslas.put("pagina", page);
			mapIslas.put("registros", contador);
			mapIslas.put("filas", listaIslaPaginada);
			log.info("-- Fin Controlador findIslas --");
		} catch (Exception e) {
			throw new IslaException(e.getMessage(),e);
		}
    	return mapIslas;
    }
     
    @RequestMapping(value = "/mantenimientoIsla", method = RequestMethod.POST)
    public String abrirMantenimientoIsla(String accion, IslaDTO isla, HttpSession session, Model model){
		log.info("abrirMantenimientoIsla");
		model.addAttribute("accionMantenimientoIsla", accion);
		String rutadestino="";
		//Atributos para los COMBOS
		model.addAttribute("listadoRadioGiro", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_RADIO_GIRO, Constantes.APPLICACION));
		model.addAttribute("txtLado1", Constantes.TEXTO_LADO1);
		model.addAttribute("txtLado2", Constantes.TEXTO_LADO2);
		if ( accion.equals(Constantes.ACCION_MODIFICAR) ) { 
			model.addAttribute("Isla", isla);
			if(isla.getRadioGiroLado2().getIdMaestroColumna()!=null){
				model.addAttribute("radiocheked2",isla.getRadioGiroLado2().getIdMaestroColumna());
			}else{
				model.addAttribute("radiocheked2",0);
			}
			rutadestino=ConstantesWeb.Navegacion.PAGE_ABRIR_EDITAR_ISLA;
		}
		else if ( accion.equals(Constantes.ACCION_NUEVO)) { 
			model.addAttribute("radiocheked2",0);
			isla.setNumeroIsla(isla.getNumeroIsla());
			model.addAttribute("Isla",isla);
			rutadestino=ConstantesWeb.Navegacion.PAGE_ABRIR_MANTENIMIENTO_ISLA;
		}
		else if (accion.equals(Constantes.ACCION_CONSULTAR)){ 
			model.addAttribute("Isla", isla);
			if(isla.getRadioGiroLado2().getIdMaestroColumna()!=null){
				model.addAttribute("radiocheked2",isla.getRadioGiroLado2().getIdMaestroColumna());
			}else{
				model.addAttribute("radiocheked2",0);
			}
			rutadestino=ConstantesWeb.Navegacion.PAGE_ABRIR_CONSULTA_ISLA;
		}
		log.info("ruta destino:"+rutadestino);
		return rutadestino;
	}
    
    @RequestMapping(value="/guardarIsla", method= RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarIsla( String accion, IslaDTO isla , boolean auxiliarTipoDespacho, HttpServletRequest request , HttpSession session, Model model )throws IslaException{
		 log.info("procesando guardarIsla");
		 Map<String, Object> salida = new HashMap<String, Object>();
		 try {
			 /*CODIGO PARA TRAZABILIDAD DE LA TABLA*/
			 UsuarioDTO usuarioDTO = new UsuarioDTO();
	         usuarioDTO.setCodigo(Constantes.getUsuario(request));
	         usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	         if(accion.equals(Constantes.ACCION_MODIFICAR)){
	        	 IslaFilter filtro=new IslaFilter();
	        	 filtro.setIdIsla(isla.getIdIsla());
	        	 List<IslaDTO> listaIsla=islaService.listarIslas(filtro);
	        	 if(listaIsla!=null && listaIsla.size()!=0){
	        		 IslaDTO registro = listaIsla.get(0);
	        		 //SETEANDO CAMPOS
	        		 registro.setAtiende(isla.getAtiende());
	        		 Long idmedidaradiogiro1 = unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_RADIO_GIRO).get(0).getIdUnidadMedida();
	 				 UnidadMedidaDTO unidadmedida1 = new UnidadMedidaDTO();
	 				 unidadmedida1.setIdUnidadMedida(idmedidaradiogiro1);
	 				 if(isla.getRadioGiroLado1().getIdMaestroColumna()!=null){
	 					isla.setIdUnidadMedidaRadLad1(unidadmedida1);
	 				 }else{
	 					isla.setIdUnidadMedidaRadLad1(null);
	 				 }
	 				 if(isla.getRadioGiroLado2().getIdMaestroColumna()!=null){
	 					isla.setIdUnidadMedidaRadLad2(unidadmedida1);
	 				 }else{
	 					isla.setIdUnidadMedidaRadLad2(null);
	 				 }
	        		 if(isla.getRadioGiroLado1()!=null && isla.getRadioGiroLado1().getIdMaestroColumna()!=null){
	        			 MaestroColumnaDTO mdimaestro1 = new MaestroColumnaDTO();
						 mdimaestro1.setIdMaestroColumna(isla.getRadioGiroLado1().getIdMaestroColumna());
		        		 registro.setRadioGiroLado1(mdimaestro1);
		        		 registro.setIdUnidadMedidaRadLad1(isla.getIdUnidadMedidaRadLad1());
	        		 }
	        		 if(isla.getRadioGiroLado2()!=null && isla.getRadioGiroLado2().getIdMaestroColumna()!=null){
	        			 MaestroColumnaDTO mdimaestro2 = new MaestroColumnaDTO();
						 mdimaestro2.setIdMaestroColumna(isla.getRadioGiroLado2().getIdMaestroColumna());
		        		 registro.setRadioGiroLado2(mdimaestro2);
		        		 registro.setIdUnidadMedidaRadLad2(isla.getIdUnidadMedidaRadLad2());
	        		 }else{
	        			 registro.setRadioGiroLado2(null);
	        			 registro.setIdUnidadMedidaRadLad2(null);
	        		 }
	        		 //FIN SETEANDO CAMPOS
	        		 salida = islaService.actualizarIsla(registro, usuarioDTO,auxiliarTipoDespacho);
	        	 }	        	 
	         }else if(accion.equals(Constantes.ACCION_NUEVO)){ 
	        	 /*SETEANDO CAMPOS*/
	        	Long idmedidaradiogiro1 = unidadMedidaServiceNeg.buscarIdUnidadMedidaPorAbreviatura(Constantes.UM_RADIO_GIRO).get(0).getIdUnidadMedida();
				UnidadMedidaDTO unidadmedida1 = new UnidadMedidaDTO();
				unidadmedida1.setIdUnidadMedida(idmedidaradiogiro1);
				if(isla.getRadioGiroLado1().getIdMaestroColumna()!=null){
					isla.setIdUnidadMedidaRadLad1(unidadmedida1);
				}else{
					isla.setIdUnidadMedidaRadLad1(null);
				}
				if(isla.getRadioGiroLado2().getIdMaestroColumna()!=null){
					isla.setIdUnidadMedidaRadLad2(unidadmedida1);
				}else{
					isla.setIdUnidadMedidaRadLad2(null);
				}
	        	 isla.setEstado(Constantes.CONSTANTE_ACTIVO);
	        	 isla.setNroDispensadores(new Long(0));
	        	 isla.setNroMangueras(new Long(0));
	        	 isla.setNroSurtidores(new Long(0));
	        	 //FIN SETEANDO CAMPOS
	        	 salida = islaService.guardarIsla(isla,usuarioDTO);
	         }	         
		} catch (Exception e) {
			log.error("Error en guardarIsla,",e);
			throw new IslaException(e.getMessage(),e);
		}
		 return salida;
	 }
    
    @RequestMapping(value="/eliminarIsla", method = RequestMethod.POST )
	public @ResponseBody Map<String, Object>  eliminarIsla(HttpServletRequest request, Long idIsla, boolean eliminarDetalle, boolean eliminarProductos )throws IslaException {
		  log.info("Procesando Eliminar Isla");
		  Map<String, Object> retorno = new HashMap<String, Object>();
		  try {
			   IslaDTO isla = new IslaDTO();
			   UsuarioDTO usuarioDTO = new UsuarioDTO();
			   usuarioDTO.setCodigo(Constantes.getUsuario(request));
			   usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			   
			   //Verifica Existencia de IslaDetalle
			   DetalleIslaFilter filtroDetalle = new DetalleIslaFilter();
			   IslaDTO islaDto = new IslaDTO();
			   islaDto.setIdIsla(idIsla);
			   filtroDetalle.setIdIsla(islaDto);
			   List<DetalleIslaDTO> listaDetalleIsla = detalleislaservice.findDetalleIsla(filtroDetalle);
			   
			   /*VALIDA SI LA ISLA TIENE DETALLES*/
			   if(listaDetalleIsla!=null && listaDetalleIsla.size()>0 && !eliminarDetalle){
				   for(DetalleIslaDTO detalleIsla : detalleislaservice.findDetalleIsla(filtroDetalle)){
					   DetalleIslaProductoFilter filtroProducto2 = new DetalleIslaProductoFilter();
					   filtroProducto2.setIdDetalle(detalleIsla);
					   List<DetalleIslaProductoDTO> listaProducto= detalleIslaProductoService.findDetalleIslaProducto(filtroProducto2);
					   if(listaProducto!=null && listaProducto.size()>0){
						   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);	
			               retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_ISLAS_PRODUCTOS);
					   }else{
						   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);	
			               retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_ISLAS_DETALLE);
					   }
				   }
			   }else{
						   /*RUTINA PARA ELIMINAR LA ISLA*/
						   isla = islaService.eliminarIsla(idIsla,usuarioDTO,eliminarDetalle);
						   if( isla != null){
							   retorno.put("Isla", isla);
							   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
							   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
						   }else{
							   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
							   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
						   }
				   }	
		} catch (Exception e) {
			log.error("error al eliminar Isla ", e);
			throw new IslaException(e.getMessage(),e);
		}
		  return retorno;
	}

    /*Metodo para Listar Detalle Islas*/
    @RequestMapping(value = "/findDetalleIslasConsulta", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findDetalleIslas(IslaDTO isla, int rows, int page, HttpSession session, Model model) throws IslaException{
    	log.info("-- Inicio findDetalleIslasConsulta --");
    	Map<String, Object> mapIsla = new HashMap<String, Object>();
		try {
			log.info("procesando GET para RequestMapping de /findDetalleIslasConsulta");
			if(isla != null && isla.getIdIsla()!=null && isla.getIdIsla()!=null){
				DetalleIslaFilter filtro = new DetalleIslaFilter();
				filtro.setIdIsla(isla);
				List<DetalleIslaDTO> listaDetalle = detalleislaservice.findDetalleIsla(filtro);
				int indiceInicial = -1;
				int indiceFinal = -1;
				Long contador = (long) 0;
				if(listaDetalle!=null && listaDetalle.size()!=0){
					contador = (long) listaDetalle.size();
				}
				Long numeroDetalleIsla=0L;
				for(DetalleIslaDTO registro: listaDetalle){
					numeroDetalleIsla++;
					registro.setNumero(numeroDetalleIsla);
					if(registro.getEstadoElectrico().charAt(0)=='1'){
						registro.setEstadoElectrico(Constantes.ESTADO_ELECTRICO_SI);
					}else{
						registro.setEstadoElectrico(Constantes.ESTADO_ELECTRICO_NO);
					}
					if(registro.getEstadoMecanico().charAt(0)=='1'){
						registro.setEstadoMecanico(Constantes.ESTADO_MECANICO_SI);
					}else{
						registro.setEstadoMecanico(Constantes.ESTADO_MECANICO_NO);
					}
					registro.setNumero(numeroDetalleIsla);
				}
				Long numeroFilas = (contador / rows);
				if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
				if(numeroFilas<page){page = numeroFilas.intValue();}
	            if(page == 0){rows = 0;}
	            indiceInicial = (page - 1) * rows;
	            indiceFinal = indiceInicial + rows;
	            List<DetalleIslaDTO> listaIslaPaginada = listaDetalle.subList(indiceInicial > listaDetalle.size() ? listaDetalle.size() : indiceInicial, indiceFinal > listaDetalle.size() ? listaDetalle.size() : indiceFinal);
	            mapIsla.put("total", numeroFilas);
	            mapIsla.put("pagina", page);
	            mapIsla.put("registros", contador);
	            mapIsla.put("filas", listaIslaPaginada);
			}
			log.info("-- Fin findDetalleIslasConsulta --");
		} catch (Exception e) {
			throw new IslaException(e.getMessage(),e);
		}
    	return mapIsla;
    }
}