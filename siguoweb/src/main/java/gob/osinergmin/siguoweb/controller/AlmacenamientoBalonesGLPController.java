/**
* Resumen                        
* Objeto              : AlmacenamientoBalonesGLPController.java
* Descripción         : Clase controladora de la entidad balonesGLP
* Fecha de Creación   : 22/07/2016
* PR de Creación      : RSIS26
* Autor               : Diana Medrano
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   25/07/2016      Diana Medrano            
*
*/

package gob.osinergmin.siguoweb.controller;

import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import gob.osinergmin.mdicommon.domain.dto.BalonesGLPDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.service.BalonesGLPService;
import gob.osinergmin.siguoweb.service.MaestroColumnaService;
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
@RequestMapping("/balonesGLP")
public class AlmacenamientoBalonesGLPController {

	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoBalonesGLPController.class);
	
	@Inject
	private BalonesGLPService balonesGLPService;
	@Inject
	private MaestroColumnaService maestroColumnaService;
	
	private BalonesGLPDTO nuevoBalonDto;
	
	
	@RequestMapping(value = "/obtenerBalonesGLP", method = RequestMethod.GET)
	public  String obtenerBalonesGLP( Long idUnidadSupervisada,Model model, HttpSession sesion) {
		try{ 
			model.addAttribute("listadoProducto", balonesGLPService.getTipoCilindro());
			model.addAttribute(Constantes.SESION_TIPO_ACCION, sesion.getAttribute(Constantes.SESION_TIPO_ACCION));
			nuevoBalonDto = new BalonesGLPDTO();
			model.addAttribute("nuevoBalonDto", nuevoBalonDto);
			model.addAttribute("idUnidadSupervisada", idUnidadSupervisada);
		
		} catch (Exception ex) {
			log.error("error en tiempo de ejecucion", ex);
		}
		
		return "mantenimientos/balonesGLP/tabBalonesGLP";
	}
	
	
	@RequestMapping(value = "/guardarBalonGLP", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarBalonGLP(BalonesGLPDTO nuevoBalonDto, HttpServletRequest request,
															HttpSession session, Model model){
		Map<String, Object> salida = new HashMap<String, Object>();
		try{
			
			List<BalonesGLPDTO> listaBalonesGLPDTO = balonesGLPService.listar(nuevoBalonDto.getIdUnidadSupervisada().getIdUnidadSupervisada());
			Long cantidadMaximaRegistroRack = 0L;
			MaestroColumnaViewDTO  maestroColumnaViewDTO  = maestroColumnaService.buscarDominioUnico(Constantes.DOMINIO_CANT_MAXIMA_REG_RACK);
			if(maestroColumnaViewDTO != null) {
				cantidadMaximaRegistroRack = new Long(maestroColumnaViewDTO.getCodigo());
			}else {
				cantidadMaximaRegistroRack = Constantes.VALOR_CANT_MAXIMA_REG_RACK_TEMP;
			}
			if (listaBalonesGLPDTO.size() > (cantidadMaximaRegistroRack - 1)) {
				salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
				salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_VALIDACION_CANTIDAD_MAXIMA_REGISTRAR_RACK);
			}else {
				BalonesGLPDTO guardarBalonGLP = new BalonesGLPDTO();
				
				UsuarioDTO usuarioDTO = new UsuarioDTO();
		        usuarioDTO.setCodigo(Constantes.getUsuario(request));
		        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
				
		        guardarBalonGLP.setIdBalon(nuevoBalonDto.getIdBalon());
		        guardarBalonGLP.setNumeroRack(nuevoBalonDto.getNumeroRack());
		        
		        ProductoDTO producto=new ProductoDTO();
		        producto.setIdProducto(nuevoBalonDto.getIdProducto().getIdProducto());
		        guardarBalonGLP.setIdProducto(producto);
		        
		        guardarBalonGLP.setCantidadBalones(nuevoBalonDto.getCantidadBalones());
		        guardarBalonGLP.setEstado(Constantes.ESTADO_ACTIVO);
		        guardarBalonGLP.setIdUnidadSupervisada(nuevoBalonDto.getIdUnidadSupervisada());
		        // REQF-003 - BITMINDS - Inicio
		        //guardarBalonGLP.setCapacidad(nuevoBalonDto.getCantidadBalones()*10);
		        guardarBalonGLP.setCapacidad(nuevoBalonDto.getCapacidad());
		        guardarBalonGLP.setNombreMarca(nuevoBalonDto.getNombreMarca());
		        // REQF-003 - BITMINDS - Fin	
		        
		        salida= balonesGLPService.guardarBalonGLP(guardarBalonGLP, usuarioDTO);
			}
			
		} catch (Exception e) {
		   salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
		   salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_CREATE);
		   log.error("Error en guardarBalonGLP,",e);
		}
		
		return salida;
	}
	@RequestMapping(value = "/editarBalonGLP", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object>editarBalonGLP(BalonesGLPDTO nuevoBalonDto, HttpServletRequest request,
															HttpSession session, Model model){
		Map<String, Object> salida = new HashMap<String, Object>();
		try{
			BalonesGLPDTO guardarBalonGLP = new BalonesGLPDTO();
			
			UsuarioDTO usuarioDTO = new UsuarioDTO();
	        usuarioDTO.setCodigo(Constantes.getUsuario(request));
	        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
			
	        guardarBalonGLP.setIdBalon(nuevoBalonDto.getIdBalon());
	        guardarBalonGLP.setNumeroRack(nuevoBalonDto.getNumeroRack());
	        
	        ProductoDTO producto=new ProductoDTO();
	        producto.setIdProducto(nuevoBalonDto.getIdProducto().getIdProducto());
	        guardarBalonGLP.setIdProducto(producto);
	        
	        guardarBalonGLP.setCantidadBalones(nuevoBalonDto.getCantidadBalones());
	        guardarBalonGLP.setIdUnidadSupervisada(nuevoBalonDto.getIdUnidadSupervisada());
	        guardarBalonGLP.setCapacidad(nuevoBalonDto.getCantidadBalones()*10);
	        // REQF-003 - BITMINDS - Inicio
	        guardarBalonGLP.setNombreMarca(nuevoBalonDto.getNombreMarca());
	        // REQF-003 - BITMINDS - Fin
	        
	        salida= balonesGLPService.actualizarBalonGLP(guardarBalonGLP, usuarioDTO);
		} catch (Exception e) {
			   salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			   salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_UPDATE);
			   log.error("Error en editarBalonGLP,",e);
			}
		
		return salida;
	}
	@RequestMapping(value = "/eliminarBalonGLP", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object>eliminarBalonGLP(Long idBalon,Long idUnidadSupervisada, HttpServletRequest request,
															HttpSession session, Model model){
		Map<String, Object> salida = new HashMap<String, Object>();
		try{
			UsuarioDTO usuarioDTO = new UsuarioDTO();
	        usuarioDTO.setCodigo(Constantes.getUsuario(request));
	        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	     
	        salida= balonesGLPService.eliminarBalonGLP(idBalon, usuarioDTO);
		} catch (Exception e) {
			   salida.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.ERROR);
			   salida.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
			   log.error("Error en eliminarBalonGLP,",e);
			}
		
		return salida;
	}
	
	@RequestMapping(value = "/listarBalonesGLP", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> listarBalonesGLP( Long idUnidadSupervisada,int rows,  int page, String sidx,  String sort, HttpSession session) {
		Map<String, Object> map = new HashMap<String, Object>();
		List<BalonesGLPDTO> listaBalonesGLPDTO = new ArrayList<BalonesGLPDTO>();
		try {
			log.info("Controlador: Entrando al listar.....");
			Long cantidadMaximaRegistroRack = 0L;
			MaestroColumnaViewDTO  maestroColumnaViewDTO  = maestroColumnaService.buscarDominioUnico(Constantes.DOMINIO_CANT_MAXIMA_REG_RACK);
			if(maestroColumnaViewDTO != null) {
				cantidadMaximaRegistroRack = new Long(maestroColumnaViewDTO.getCodigo());
			}else {
				cantidadMaximaRegistroRack = Constantes.VALOR_CANT_MAXIMA_REG_RACK_TEMP;
			}
			
			listaBalonesGLPDTO  = balonesGLPService.listar(idUnidadSupervisada);
			
			Long contador = new Long(listaBalonesGLPDTO.size());
			int indiceInicial = (page - 1) * rows;
			int indiceFinal = indiceInicial + rows;
			
			Long sumaCapacitad=0L;
			Long numeroRacks = 0L;
		    for(BalonesGLPDTO registro: listaBalonesGLPDTO){
			   numeroRacks++;
			   registro.setNumeroRack(numeroRacks);
			   sumaCapacitad=sumaCapacitad+registro.getCapacidad();
		    }
		
			List<BalonesGLPDTO> listaDTOPaginada = new ArrayList<BalonesGLPDTO>();
			
			listaDTOPaginada = listaBalonesGLPDTO.subList( indiceInicial, indiceFinal > listaBalonesGLPDTO.size() ? listaBalonesGLPDTO.size() : indiceFinal );
			
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {
			    numeroFilas = numeroFilas + 1L;
			}
			
			map.put("sumaCapacitad", sumaCapacitad);
			map.put("cantidadRacks", numeroRacks);
			map.put("cantidadMaximaRegistroRack", cantidadMaximaRegistroRack);
			map.put("total", numeroFilas);
			map.put("pagina", page);
			map.put("registros", contador);
			map.put("filas", listaDTOPaginada);
		} catch (Exception e) {
			log.error("Error en listarBalonesGLP",e);
        }
        return map;
	}
	
}
