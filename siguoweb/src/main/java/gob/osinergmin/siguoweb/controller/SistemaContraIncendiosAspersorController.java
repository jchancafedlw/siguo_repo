/**
* Resumen                        
* Objeto              : AspersorController.java
* Descripción         : Clase controladora de la entidad ValvulaActiacion
* Fecha de Creación   : 22/08/2016
* PR de Creación      : RSIS27
* Autor               : mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------       
*
*/

package gob.osinergmin.siguoweb.controller;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import gob.osinergmin.mdicommon.domain.dto.AspersorDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.AspersorFilter;
import gob.osinergmin.mdicommon.domain.ui.TanqueFilter;
import gob.osinergmin.siguoweb.service.AspersorService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.TanqueService;
import gob.osinergmin.siguoweb.service.exception.AspersorException;
import gob.osinergmin.siguoweb.service.exception.TanqueException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;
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

@Controller
@RequestMapping("/aspersor")
public class SistemaContraIncendiosAspersorController {

	private static final Logger log = LoggerFactory.getLogger(SistemaContraIncendiosAspersorController.class);

	@Inject
	private AspersorService AspersorService;
	
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
	
	@Inject
	private TanqueService tanqueService;
	
	@RequestMapping(value = "/abrirAspersor", method = RequestMethod.GET)
	public String abrirEmpresaBandera(Long idUnidadSupervisada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirAspersor");
		try {			
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));
			model.addAttribute(Constantes.SESION_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
			model.addAttribute(Constantes.SESION_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ACTIVIDAD));
		} catch (Exception ex) {
			log.error("error en abrirAspersor ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_ASPERSOR;
	}
	
	@RequestMapping(value = "/abrirMantenimientoAspersor", method = RequestMethod.GET)
	public String abrirDetalleAspersor(AspersorFilter filtro, String accion, String tipoAspersor, Long ubicacionSeleccionada, Model model, HttpSession sesion) {				
		log.info("procesando GET para RequestMapping /abrirMantenimientoAspersor");
		List<AspersorDTO> listaAspersor = new ArrayList<AspersorDTO>();
		try {
			listaAspersor=AspersorService.findAspersor(filtro);
			if( accion.equals(Constantes.ACCION_NUEVO)){
				List<MaestroColumnaDTO> listaTipoUbicacion = AspersorService.getTipoUbicacionDisponibles(filtro.getIdUnidadSupervisada());
				model.addAttribute("listaTipoUbicacionAspersor", listaTipoUbicacion);
				model.addAttribute("accion", "insertar");
				
			}else if( accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
				List<MaestroColumnaDTO> listaTipoUbicacion = maestroColumnaServiceNeg.findByIdMaestroColumna(ubicacionSeleccionada);
				model.addAttribute("accion", "modificar");
				model.addAttribute("listaTipoUbicacionAspersor", listaTipoUbicacion);
				model.addAttribute("tipoAspersor", tipoAspersor);			
			}
			Long idmcTanque = maestroColumnaServiceNeg.findByDominioAplicacionDescripcion(Constantes.DOMINIO_UBICACION_ASPERSOR, Constantes.APPLICACION, Constantes.ASPERSOR_TIPO_TANQUE).get(0).getIdMaestroColumna();
			
			model.addAttribute("tipoTanque", idmcTanque);
			model.addAttribute("listaAspersor", listaAspersor);
			model.addAttribute("idAspersor", filtro.getIdAspersor());
			model.addAttribute("accionAspersor", accion);
			model.addAttribute("activo", Constantes.CONSTANTE_ACTIVO);
			model.addAttribute("inactivo", Constantes.CONSTANTE_INACTIVO);
			model.addAttribute("codigoUbicacionAspersorPlataforma", Constantes.CODIGO_UBICACION_ASPERSOR_PLATAFORMA_ENVASADO);
			model.addAttribute("codigoUbicacionAspersorZonaCarga", Constantes.CODIGO_UBICACION_ASPERSOR_ZONA_CARGA);
			model.addAttribute("codigoUbicacionAspersorZonaDescarga", Constantes.CODIGO_UBICACION_ASPERSOR_ZONA_DESCARGA);
			model.addAttribute("codigoUbicacionAspersorTanque", Constantes.CODIGO_UBICACION_ASPERSOR_TANQUE);
			
			model.addAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA, sesion.getAttribute(Constantes.SESION_ID_UNIDAD_SUPERVISADA));			
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			model.addAttribute(Constantes.SESION_ID_ACTIVIDAD, sesion.getAttribute(Constantes.SESION_ID_ACTIVIDAD));
		} catch (Exception ex) {
			log.error("error en abrirMantenimientoAspersor ", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_ASPERSOR;
	}

	@RequestMapping(value = "/listarAspersor", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> listarAspersor(AspersorFilter filtro, int rows, int page, HttpSession session,HttpServletRequest request, Long idUnidadSupervisada) {
		log.info("procesando POST para RequestMapping /listarAspersor");
    	Map<String, Object> retorno = new HashMap<String, Object>(); 
    	List<AspersorDTO> listaAspersor=null;
		try {
			log.info("procesando POST para RequestMapping de /listarAspersor");		
			listaAspersor = AspersorService.findAspersor(filtro);
			if (listaAspersor!=null && listaAspersor.size() > 0) {
				Collections.sort(listaAspersor);        
			} else {
				listaAspersor = new ArrayList<AspersorDTO>();
			}
						
			int contadorAspersores = 0;
			int contadorTanques = 0;
			for (AspersorDTO aspersorDTO : listaAspersor) {
				if(aspersorDTO.getEstado().equals(Constantes.CONSTANTE_ACTIVO) && aspersorDTO.getEstadoUbicacion().equals(Constantes.CONSTANTE_ACTIVO))
					contadorAspersores++;
				if(aspersorDTO.getEstado().equals(Constantes.CONSTANTE_ACTIVO) && aspersorDTO.getEstadoUbicacion().equals(Constantes.CONSTANTE_ACTIVO)  &&  aspersorDTO.getTanque()!=null){
					contadorTanques++;
				}
			}
			
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaAspersor!=null && listaAspersor.size()!=0)
				contador = (long)listaAspersor.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			            
            TanqueFilter filter = new TanqueFilter();
			UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
			unidad.setIdUnidadSupervisada(idUnidadSupervisada);
			filter.setIdUnidadSupervisada(unidad);
			int numTanques=0;
			int numTipoUbicacion=0;

    		List<MaestroColumnaDTO>listaUbicacionAspersor=maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_UBICACION_ASPERSOR, Constantes.APPLICACION);
    		if(listaUbicacionAspersor!=null && listaUbicacionAspersor.size()!=0){
    			for(MaestroColumnaDTO maestro:listaUbicacionAspersor){
    				if(!maestro.getCodigo().equals(Constantes.CODIGO_UBICACION_ASPERSOR_TANQUE)){
    					numTipoUbicacion++;
    				}
    			}    			
    		}

			List<TanqueDTO> lista = tanqueService.listarTanques(filter);
			if(lista!=null){
				numTanques = lista.size();	
			}
			int totalAspersores =  numTanques + numTipoUbicacion;
			retorno.put("totalAspersores", totalAspersores);
			List<AspersorDTO> listaAspersorPaginada = listaAspersor.subList(indiceInicial > listaAspersor.size() ? listaAspersor.size() : indiceInicial, indiceFinal > listaAspersor.size() ? listaAspersor.size() : indiceFinal);
			
			retorno.put("totalTanques", numTanques);
            retorno.put("contadorTanques", contadorTanques);
			retorno.put("contadorAspersores", contadorAspersores);
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaAspersorPaginada);
		} catch (Exception e) {
			log.error("error en listarAspersor ", e);
	    }
	    return retorno;
	}
	
	@RequestMapping(value = "/findTanqueAspersor", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> findTanqueAspersor(AspersorFilter filtro, String accion, String tipoAspersor, int rows, int page, HttpSession session, HttpServletRequest request) {
		log.info("procesando POST para RequestMapping /findTanqueAspersor");
    	Map<String, Object> retorno = new HashMap<String, Object>();    	
		try {
			log.info("procesando POST para RequestMapping de /findTanqueAspersor");			
			List<AspersorDTO> listaDetalleAspersor = new ArrayList<AspersorDTO>();
			if(accion.equals(Constantes.ACCION_NUEVO)){
				listaDetalleAspersor =  AspersorService.getListaTipoTanqueDisponible(filtro);
			}else if(accion.equals(Constantes.ACCION_MODIFICAR) || accion.equals(Constantes.ACCION_CONSULTAR)){
				if (tipoAspersor.equals("tipoTanque") ) {
					listaDetalleAspersor = AspersorService.findAspersor(filtro);
				}
			}
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaDetalleAspersor!=null && listaDetalleAspersor.size()!=0)
				contador = (long)listaDetalleAspersor.size();
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
			List<AspersorDTO> listaDetalleAspersorPaginada = listaDetalleAspersor.subList(indiceInicial > listaDetalleAspersor.size() ? listaDetalleAspersor.size() : indiceInicial, indiceFinal > listaDetalleAspersor.size() ? listaDetalleAspersor.size() : indiceFinal);
			
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaDetalleAspersorPaginada);
		} catch (Exception e) {
			log.error("error findTanqueAspersor ", e);
	    }
	    return retorno;
	}
	
	@RequestMapping(value = "/actualizarAspersor", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> actualizarAspersor(String accion, UnidadSupervisadaDTO unidadSupervisadaDTO, HttpServletRequest request, HttpSession session, Model model) throws AspersorException, TanqueException{
		log.info("procesando POST para RequestMapping /actualizarAspersor");
        Map<String, Object> retorno = new HashMap<String, Object>();
		try{
			UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
           
            List<AspersorDTO> listaAspersorNueva=unidadSupervisadaDTO.getAspersorlist();
            if(accion.equals(Constantes.ACCION_NUEVO)){
            	//insert Aspersor  
            	if(listaAspersorNueva!=null){
	            	for(AspersorDTO aspersorNuevaDTO:listaAspersorNueva){
	            		if(aspersorNuevaDTO.getIdAspersor()!=null){
		            		AspersorFilter filtro=new AspersorFilter();
		            		filtro.setIdAspersor(aspersorNuevaDTO.getIdAspersor());
		            		filtro.setIdUnidadSupervisada(aspersorNuevaDTO.getIdUnidadSupervisada());
		            		List<AspersorDTO> listaAspersor=AspersorService.findAspersor(filtro);
		            		if(listaAspersor!=null && listaAspersor.size()!=0){
		            			AspersorDTO aspersorDTO=listaAspersor.get(0);
		            			if(aspersorDTO.getEstado().equals(Constantes.ESTADO_INACTIVO)){
		            				aspersorNuevaDTO.setIdAspersor(null);
		            				aspersorNuevaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
			            			aspersorNuevaDTO=AspersorService.guardarAspersor(aspersorNuevaDTO, usuarioDTO);
		            			} else {
			            			aspersorDTO.setCantidad(aspersorNuevaDTO.getCantidad());
			    					aspersorDTO.setMarca(aspersorNuevaDTO.getMarca());
			    					aspersorDTO.setFactork(aspersorNuevaDTO.getFactork());
			    					aspersorDTO.setEstadoUbicacion(aspersorNuevaDTO.getEstadoUbicacion());
			    					aspersorDTO.setEstadoAspersor(aspersorNuevaDTO.getEstadoAspersor());
			    					aspersorDTO.setEstado(Constantes.ESTADO_ACTIVO);
				            		aspersorDTO=AspersorService.actualizarAspersor(aspersorDTO, usuarioDTO);
		            			}
		    				}
	            		} else {
	            			aspersorNuevaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
	            			aspersorNuevaDTO=AspersorService.guardarAspersor(aspersorNuevaDTO, usuarioDTO);
	            		}	    
	            	}
	            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
                	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
            	} else {
            		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            	}
            } else { 
            	if(listaAspersorNueva!=null && listaAspersorNueva.size()!=0){
            		AspersorDTO aspersorNuevaDTO=listaAspersorNueva.get(0);
            		AspersorFilter filtro=new AspersorFilter();
            		filtro.setIdUnidadSupervisada(aspersorNuevaDTO.getIdUnidadSupervisada());
            		filtro.setIdAspersor(aspersorNuevaDTO.getIdAspersor());
            		List<AspersorDTO> listaAspersor=AspersorService.findAspersor(filtro);
    				if(listaAspersor!=null && listaAspersor.size()!=0){
    					AspersorDTO aspersorDTO=listaAspersor.get(0);
    					aspersorDTO.setCantidad(aspersorNuevaDTO.getCantidad());
    					aspersorDTO.setMarca(aspersorNuevaDTO.getMarca());
    					aspersorDTO.setFactork(aspersorNuevaDTO.getFactork());
    					aspersorDTO.setEstadoUbicacion(aspersorNuevaDTO.getEstadoUbicacion());
    					aspersorDTO.setEstadoAspersor(aspersorNuevaDTO.getEstadoAspersor());
    					aspersorDTO.setEstado(Constantes.ESTADO_ACTIVO);
    					aspersorDTO.setModelo(aspersorNuevaDTO.getModelo());
    					aspersorDTO.setAnguloDescarga(aspersorNuevaDTO.getAnguloDescarga());
    					aspersorDTO=AspersorService.actualizarAspersor(aspersorDTO, usuarioDTO);
    					retorno.put("aspersor", aspersorDTO);
        	 			retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
        	 			retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
    				}            		
            	} else {
            		retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            		retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            	}
            }
            
            int numTanques=0;
            int numTipoUbicacion=0;
            int numAspersores=0;
            AspersorFilter filtro=new AspersorFilter();
    		filtro.setIdUnidadSupervisada(unidadSupervisadaDTO.getIdUnidadSupervisada());
    		List<AspersorDTO> listaAspersorActivos=AspersorService.findAspersorActivos(filtro);
    		if(listaAspersorActivos!=null){
    			numAspersores=listaAspersorActivos.size();
    		}
    		
    		List<MaestroColumnaDTO>listaUbicacionAspersor=maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_UBICACION_ASPERSOR, Constantes.APPLICACION);
    		if(listaUbicacionAspersor!=null && listaUbicacionAspersor.size()!=0){
    			for(MaestroColumnaDTO maestro:listaUbicacionAspersor){
    				if(!maestro.getCodigo().equals(Constantes.CODIGO_UBICACION_ASPERSOR_TANQUE)){
    					numTipoUbicacion++;
    				}
    			}    			
    		}
    		
    		TanqueFilter filter = new TanqueFilter();
    		UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
    		unidad.setIdUnidadSupervisada(unidadSupervisadaDTO.getIdUnidadSupervisada());
    		filter.setIdUnidadSupervisada(unidad);
    		List<TanqueDTO> lista = tanqueService.listarTanques(filter);
    		if(lista!=null){
    			numTanques = lista.size();	
    		}
    		if( numAspersores == numTanques + numTipoUbicacion){
    			model.addAttribute("totalAspersores", 1);
    		}else{
    			model.addAttribute("totalAspersores", 0);
    		}
            
		}catch(Exception e){
			log.error("Error en actualizarAspersor ", e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            if(accion.equals(Constantes.ACCION_NUEVO)){
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
            } else {
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
            }
		}		
		return retorno;
	}
	
	@RequestMapping(value = "/eliminarAspersor", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> eliminarAspersor(Long idAspersor, HttpServletRequest request, HttpSession session, Model model){
		log.info("procesando POST para RequestMapping /eliminarAspersor");
        Map<String, Object> retorno = new HashMap<String, Object>();
        boolean valor=false;
		try{
			UsuarioDTO usuarioDTO=new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
            
            AspersorFilter filtro=new AspersorFilter();
            filtro.setIdAspersor(idAspersor);
        	valor=AspersorService.eliminarAspersor(idAspersor, usuarioDTO);
        	if(valor){
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
            } else {
            	retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
            	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
            }	
		}catch(Exception e){
			log.error("Error en eliminarAspersor ",e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
		}
		return retorno;
	}
}
