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
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;
import gob.osinergmin.siguoweb.service.DetalleIslaProductoService;
import gob.osinergmin.siguoweb.service.DetalleIslaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.UnidadMedidaService;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.net.Inet4Address;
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
@RequestMapping("/isladetalle")
public class DespachoIslaDetalleController {
	
    private static final Logger log = LoggerFactory.getLogger(DespachoIslaDetalleController.class);
    
    @Autowired
    private DetalleIslaService detalleislaservice;
    
    @Autowired
    private DetalleIslaProductoService detalleIslaProductoService;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
    private UnidadMedidaService unidadMedidaServiceNeg;
       
	@RequestMapping(value = "/abrirDetalleIsla", method = RequestMethod.POST)
	public String abrirDetalleIsla(String accion,DetalleIslaDTO detalle,String atiende, Long numeroIsla, Model model, HttpSession sesion) throws DetalleIslaException {				
		log.info("procesando GET para RequestMapping2 /abrirTipoDespacho");
		try {				
			model.addAttribute("listadoTipoDespacho", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_DESPACHO, Constantes.APPLICACION));
			model.addAttribute("accionDetalleIsla",accion);
			model.addAttribute("numeroisla",numeroIsla);
			model.addAttribute("atiende",atiende);
			model.addAttribute("Detalle",detalle);
		} catch (Exception ex) {
			throw new DetalleIslaException(ex.getMessage(),ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_DETALLE_ISLA;
	}
	
	 @RequestMapping(value = "/mantenimientoDetalleIsla", method = RequestMethod.POST)
	    public String mantenimientoDetalleIsla(String accion, DetalleIslaDTO detalle, String atiende, HttpSession session, Model model) throws DetalleIslaException{
			log.info("abrirMantenimientoDetalleIsla");
			try{
				String rutadestino="";
				model.addAttribute("accionMantenimientoDetalleIsla",accion);
				model.addAttribute("detalle",detalle);
				model.addAttribute("atiende",atiende);
				model.addAttribute("listadoTipoDespacho", maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_TIPO_DESPACHO, Constantes.APPLICACION));
				rutadestino=ConstantesWeb.Navegacion.PAGE_ABRIR_EDITAR_DETALLEISLA;
				log.info("cerrarMantenimientoDetalleIsla");
				return rutadestino;
			}catch(Exception ex){
				throw new DetalleIslaException(ex.getMessage(),ex);
			}
		}
	
	@RequestMapping(value = "/guardarDetalleIsla", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> guardarDetalleIsla(String accion, DetalleIslaDTO detalleislaDTO, HttpServletRequest request, HttpSession session, Model model)throws DetalleIslaException {
		log.info("procesando POST para RequestMapping /guardarDetalleIsla");
        Map<String, Object> retorno = new HashMap<String, Object>();
        try {
        	UsuarioDTO usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigo(Constantes.getUsuario(request));
            usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
        	if (accion.equals(Constantes.ACCION_MODIFICAR)){
        		DetalleIslaFilter filtro = new DetalleIslaFilter();
        		filtro.setIdDetalleIsla(detalleislaDTO.getIdDetalleIsla());
        		List<DetalleIslaDTO> ListaDetalleIsla=detalleislaservice.findDetalleIsla(filtro);
        		if(ListaDetalleIsla!=null && ListaDetalleIsla.size()!=0){
        			DetalleIslaDTO registro = ListaDetalleIsla.get(0);
        			//SETEANDO CAMPOS
        			registro.setEstadoElectrico(detalleislaDTO.getEstadoElectrico());
        			registro.setEstadoMecanico(detalleislaDTO.getEstadoMecanico());
        			registro.setNroManguerasLado1(detalleislaDTO.getNroManguerasLado1());
        			registro.setNroManguerasLado2(detalleislaDTO.getNroManguerasLado2());
        			if(detalleislaDTO.getTipoDespacho()!=null && detalleislaDTO.getTipoDespacho().getIdMaestroColumna()!=null){
        				MaestroColumnaDTO mdimaestro = new MaestroColumnaDTO();
        				mdimaestro.setIdMaestroColumna(detalleislaDTO.getTipoDespacho().getIdMaestroColumna());
        				registro.setTipoDespacho(mdimaestro);
        			}
        			retorno = detalleislaservice.actualizarDetalleIsla(registro, usuarioDTO);
        			 if(retorno.get(ConstantesWeb.VV_RESULTADO).equals(ConstantesWeb.SUCCESS)){
     	                retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
     	                if(accion.equals("modificar")){
     	                	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_UPDATE);
     	                }else{
     	                	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
     	                }
     	            }else{
     	                log.error("Error en detalleislaeditar");
     	                retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
     	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
     	            }
        		}
        	}else{
        		//NUEVO DESPACHOISLADETALLE
	            detalleislaDTO.setEstado(Constantes.CONSTANTE_ACTIVO);
	            retorno=detalleislaservice.guardarDetalleIsla(detalleislaDTO, usuarioDTO);
	            if(retorno.get(ConstantesWeb.VV_RESULTADO).equals(ConstantesWeb.SUCCESS)){
	                retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_CREATE);
	            }else{
	                log.error("Error en detalleislaguardar");
	                retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
	                retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
	            }
        	}
        } catch (Exception e) {
        	log.error("Error en detalleislaguardar ",e);
            retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
        	retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
        	throw new DetalleIslaException(e.getMessage(),e);
        }
        return retorno;
    }
	
	@RequestMapping(value="/eliminarDetalleIsla", method = RequestMethod.POST )
	public @ResponseBody Map<String, Object>  eliminarDetalleIsla(HttpServletRequest request, Long idDetalleIsla, boolean eliminarProducto)throws DetalleIslaException {
		  log.info("Procesando Eliminar Detalle Isla");
		  Map<String, Object> retorno = new HashMap<String, Object>();
		  try {
			  DetalleIslaDTO detalle = new DetalleIslaDTO();
			  UsuarioDTO usuarioDTO = new UsuarioDTO();
			  usuarioDTO.setCodigo(Constantes.getUsuario(request));
			  usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			  
			  //Verifica Existencia de ProductosEnDetalleIsla
			  DetalleIslaProductoFilter FiltroProducto = new DetalleIslaProductoFilter();
			  DetalleIslaDTO detalleIslaDto = new DetalleIslaDTO();
			  detalleIslaDto.setIdDetalleIsla(idDetalleIsla);
			  FiltroProducto.setIdDetalle(detalleIslaDto);
			  List<DetalleIslaProductoDTO> listaDetalleProducto = detalleIslaProductoService.findDetalleIslaProducto(FiltroProducto);
			  
			  if(listaDetalleProducto!=null && listaDetalleProducto.size()>0 && !eliminarProducto){
				  retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.RESTRICT);	
	               retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_RESTRICT_DETALLE_PRODUCTOS);
			  }else{
				  detalle = detalleislaservice.eliminarDetalleIsla(idDetalleIsla,usuarioDTO);
				  if(detalle !=null){
					  retorno.put("DetalleIsla", detalle);
					  retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
						retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
				  }else{
						retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
						retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
				  }
			  }
		} catch (Exception e) {
			log.error("error al Eliminar Detalle Isla ", e);
			throw new DetalleIslaException(e.getMessage(),e);
		}
		  return retorno;
	  }    
}