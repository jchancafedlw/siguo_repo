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

import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.IslaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.service.DetalleIslaProductoService;
import gob.osinergmin.siguoweb.service.DetalleIslaService;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.NivelExistenciaCombustibleService;
import gob.osinergmin.siguoweb.service.ProductoService;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaProductoException;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.ConstantesWeb;

import java.math.BigDecimal;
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
@RequestMapping("/isladetalleproducto")
public class DespachoIslaDetalleProductoController {
	
    private static final Logger log = LoggerFactory.getLogger(DespachoIslaDetalleProductoController.class);
    
    @Autowired
    private DetalleIslaService detalleislaservice;
    
    @Autowired
    private DetalleIslaProductoService detalleislaproductoservice;
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    
    @Inject
	private NivelExistenciaCombustibleService nivelExistenciaCombustibleService;
    
    @Inject
    private ProductoService productoService;
    
    //Metodo usado para AgregarProducto
	@RequestMapping(value = "/abrirDetalleIslaProducto", method = RequestMethod.POST)
	public String abrirDetalleIsla(String accion,DetalleIslaDTO detalle,String atiende, Model model, HttpSession sesion) {
		log.info("procesando GET para RequestMapping /abrirDetalleIslaProducto");
		try {				
			model.addAttribute("accionDetalleIslaProducto",accion);
			model.addAttribute("atiende",atiende);
			model.addAttribute("Detalle",detalle);
		} catch (Exception ex) {
			log.error("error", ex);
		}
		return ConstantesWeb.Navegacion.PAGE_MANTENIMIENTO_DETALLE_ISLA_PRODUCTO;
	}
	
	@RequestMapping(value = "/findProductoDetalleIslasConsultaXIsla", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findProductoDetalleIslasConsultaXIsla(DetalleIslaDTO detalle, int rows, int page, HttpSession session, Model model) throws DetalleIslaProductoException{
    	log.info("-- Inicio findProductoDetalleIslasConsultaXIsla --");
    	Map<String, Object> map = new HashMap<String, Object>();
		try {
			log.info("procesando GET para RequestMapping de /findProductoDetalleIslasConsultaXIsla");
				if(detalle != null && detalle.getIdIsla()!=null){
					if( detalle.getIdIsla().getIdIsla()!=null){
						DetalleIslaProductoFilter filtro = new DetalleIslaProductoFilter();
						filtro.setIdDetalle(detalle);
						List<DetalleIslaProductoDTO> listaDetalleProducto = detalleislaproductoservice.findDetalleIslaProducto(filtro);
						
						int indiceInicial = -1;
						int indiceFinal = -1;
						Long contador = (long) 0;
						if(listaDetalleProducto!=null && listaDetalleProducto.size()!=0){
							contador = (long) listaDetalleProducto.size();
						}
						Long numeroDetalleIslaProducto=0L;
						for(DetalleIslaProductoDTO registro: listaDetalleProducto){
							numeroDetalleIslaProducto++;
							registro.setNumero(numeroDetalleIslaProducto);
						}
						Long numeroFilas = (contador / rows);
						if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}						
						if(numeroFilas<page){page = numeroFilas.intValue();}
			            if(page == 0){rows = 0;}
			            indiceInicial = (page - 1) * rows;
			            indiceFinal = indiceInicial + rows;
			            List<DetalleIslaProductoDTO> listaIslaDetalleProductoPaginada = listaDetalleProducto.subList(indiceInicial > listaDetalleProducto.size() ? listaDetalleProducto.size() : indiceInicial, indiceFinal > listaDetalleProducto.size() ? listaDetalleProducto.size() : indiceFinal);
						map.put("total", numeroFilas);
						map.put("pagina", page);
						map.put("registros", contador);
						map.put("filas", listaIslaDetalleProductoPaginada);
					}else if(detalle != null && detalle.getIdDetalleIsla()!=null){
						System.out.print("entra pssss");
					}else{
						map.put("total", 0);
						map.put("pagina", 0);
						map.put("registros", 0);
						map.put("filas", 0);
					}
				}
			log.info("-- Fin findProductoDetalleIslasConsultaXIsla --");
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new DetalleIslaProductoException(e.getMessage(),e);
		}
    	return map;
    }
	
	@RequestMapping(value = "/findProductoDetalleIslasConsultaXDetalle", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> findProductoDetalleIslasConsultaXDetalle(DetalleIslaDTO detalle, int rows, int page, HttpSession session, Model model) throws DetalleIslaProductoException{
    	log.info("-- Inicio findProductoDetalleIslasConsultaXDetalle --");
    	Map<String, Object> map = new HashMap<String, Object>();
		try {
			log.info("procesando GET para RequestMapping de /findProductoDetalleIslasConsultaXIsla");
				if(detalle != null){
					if( detalle.getIdDetalleIsla()!=null){
						DetalleIslaProductoFilter filtro = new DetalleIslaProductoFilter();
						filtro.setIdDetalle(detalle);
						List<DetalleIslaProductoDTO> listaDetalleProducto = detalleislaproductoservice.findDetalleIslaProducto(filtro);
						
						int indiceInicial = -1;
						int indiceFinal = -1;
						Long contador = (long) 0;
						if(listaDetalleProducto!=null && listaDetalleProducto.size()!=0){
							contador = (long) listaDetalleProducto.size();
						}
						Long numeroDetalleIslaProducto=0L;
						int lado1=0;
						int lado2=0;
						for(DetalleIslaProductoDTO registro: listaDetalleProducto){
							numeroDetalleIslaProducto++;
							registro.setNumero(numeroDetalleIslaProducto);
							if(registro.getLado().getDescripcion().equals(Constantes.LADO_1)){
								lado1++;
							}else if(registro.getLado().getDescripcion().equals(Constantes.LADO_2)){
								lado2++;
							}
						}
						map.put("lado1", lado1);
						map.put("lado2", lado2);
						
						Long numeroFilas = (contador / rows);
						if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}						
						if(numeroFilas<page){page = numeroFilas.intValue();}
			            if(page == 0){rows = 0;}
			            indiceInicial = (page - 1) * rows;
			            indiceFinal = indiceInicial + rows;
			            List<DetalleIslaProductoDTO> listaIslaDetalleProductoPaginada = listaDetalleProducto.subList(indiceInicial > listaDetalleProducto.size() ? listaDetalleProducto.size() : indiceInicial, indiceFinal > listaDetalleProducto.size() ? listaDetalleProducto.size() : indiceFinal);
						map.put("total", numeroFilas);
						map.put("pagina", page);
						map.put("registros", contador);
						map.put("filas", listaIslaDetalleProductoPaginada);
					}else{
						map.put("total", 0);
						map.put("pagina", 0);
						map.put("registros", 0);
						map.put("filas", 0);
					}
				}else{
					map.put("total", 0);
					map.put("pagina", 0);
					map.put("registros", 0);
					map.put("filas", 0);
				}
			log.info("-- Fin findProductoDetalleIslasConsultaXDetalle --");
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new DetalleIslaProductoException(e.getMessage(),e);
		}
    	return map;
    }
	
	@RequestMapping(value="/abrirBuscarProducto", method=RequestMethod.POST)
    public String   buscarProducto(String accion, ProductoFilter productoFilter, Model model, HttpSession session, String numeroLados){
    	try {
			 model.addAttribute("productoFilter", productoFilter);
			 List<MaestroColumnaDTO> listaLados = new ArrayList<MaestroColumnaDTO>();
			 if( numeroLados.toUpperCase().equals(Constantes.UN_LADO)){
				 listaLados = this.maestroColumnaServiceNeg.findByDominioAplicacionDescripcion(Constantes.DOMINIO_LADO , Constantes.APPLICACION, Constantes.LADO1);
				 model.addAttribute("listaLados",listaLados);
			 }else if(numeroLados.toUpperCase().equals(Constantes.LADO2)){
				 listaLados = this.maestroColumnaServiceNeg.findByDominioAplicacion(Constantes.DOMINIO_LADO, Constantes.APPLICACION);
				 model.addAttribute("listaLados",listaLados);
			 }
			 model.addAttribute("accionBuscarProducto",accion);
		} catch (Exception e) {
			log.error("Error en buscarProducto", e);
		}
		return ConstantesWeb.Navegacion.PAGE_ABRIR_BUSQUEDA_PRODUCTOS;
    }
    
	
	@RequestMapping(value="/buscarProducto", method= RequestMethod.POST)
	public @ResponseBody Map<String, Object> buscarProducto(int rows, int page, HttpSession session, HttpServletRequest request , Model model, String nombreCorto, String nombreLargo) throws DetalleIslaProductoException{
		Map<String, Object> retorno = new HashMap<String, Object>();
		ProductoFilter productoFilter = new ProductoFilter();
		if(nombreCorto.equals("") || nombreCorto==null ){
			nombreCorto = null;
		}
		if(nombreLargo.equals("") || nombreLargo==null){	
			nombreLargo = null;
		}
		productoFilter.setNombreCorto(nombreCorto);
		productoFilter.setNombreLargo(nombreLargo);
		try {
			List<ProductoDTO> listaProducto = productoService.buscarProducto(productoFilter);
			if(listaProducto==null){
				System.out.println("lista nula");
			}
			if(listaProducto!=null){
				if(listaProducto.size()>0){
					System.out.println("lista size " + listaProducto.size());
				}
			}
			int indiceInicial = -1;
			int indiceFinal = -1;
			Long contador = (long) 0;
			if(listaProducto!=null && listaProducto.size()!=0){
				contador = (long) listaProducto.size();
			}
			Long numeroFilas = (contador / rows);
			if ((contador % rows) > 0) {numeroFilas = numeroFilas + 1L;}
			if(numeroFilas<page){page = numeroFilas.intValue();}
            if(page == 0){rows = 0;}
            indiceInicial = (page - 1) * rows;
            indiceFinal = indiceInicial + rows;
            
            List<ProductoDTO> listaProductoPaginada = listaProducto.subList(indiceInicial > listaProducto.size() ? listaProducto.size() : indiceInicial, indiceFinal > listaProducto.size() ? listaProducto.size() : indiceFinal);
			retorno.put("total", numeroFilas);
			retorno.put("pagina", page);
			retorno.put("registros", contador);
			retorno.put("filas", listaProductoPaginada);
		} catch (Exception e) {
			log.error("Error en buscarProducto ", e);
			throw new DetalleIslaProductoException(e.getMessage(), e);
		}
		return retorno;
	}
	
	@RequestMapping(value="/guardarProducto", method=RequestMethod.POST)
	public @ResponseBody Map<String, Object> guardarProducto(Long idProducto, Long lado, Long idIsla , Long idDetalleIsla, Long idCompartimientoManguera, BigDecimal valorActualTotalizadorVentas, HttpSession session, HttpServletRequest request) throws DetalleIslaProductoException{
		Map<String,Object> retorno = new HashMap<String,Object>();
		try {
			UsuarioDTO usuarioDTO = new UsuarioDTO();
			CompartimientoDTO compartimientoDTO = null;
	        usuarioDTO.setCodigo(Constantes.getUsuario(request));
	        usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
	        DetalleIslaProductoDTO detalleIslaProductoDTO = new DetalleIslaProductoDTO();
			ProductoDTO productoDTO = new ProductoDTO();
			productoDTO.setIdProducto(idProducto);
			//PghDetalleIsla pghDetalleIsla = crudService.find(idDetalleIsla, PghDetalleIsla.class);
			DetalleIslaDTO detalleIslaDTO = new DetalleIslaDTO();
			IslaDTO islaDTO = new IslaDTO();
			islaDTO.setIdIsla(idIsla);
			detalleIslaDTO.setIdIsla(islaDTO);
			detalleIslaDTO.setIdDetalleIsla(idDetalleIsla);
			MaestroColumnaDTO maestroColumnaDTO = new MaestroColumnaDTO();
			maestroColumnaDTO.setIdMaestroColumna(lado);
			if(idCompartimientoManguera != null){
				compartimientoDTO = new CompartimientoDTO();
				compartimientoDTO.setIdCompartimiento(idCompartimientoManguera);
			}
			detalleIslaProductoDTO.setProductoDTO(productoDTO);
			detalleIslaProductoDTO.setLado(maestroColumnaDTO);
			detalleIslaProductoDTO.setIdDetalleIsla(detalleIslaDTO);
			detalleIslaProductoDTO.setValorActualTotalizadorVentas(valorActualTotalizadorVentas);
			detalleIslaProductoDTO.setValorInicialTotalizadorVentas(valorActualTotalizadorVentas);
			detalleIslaProductoDTO.setIdCompartimientoManguera(compartimientoDTO);
			retorno = detalleislaproductoservice.guardarDetalleIslaProducto(detalleIslaProductoDTO, usuarioDTO);
		} catch (Exception e) {
			log.error("Error en guardarProducto", e);
			throw new DetalleIslaProductoException(e.getMessage(), e);
		}
		return retorno;
	}
	
	 @RequestMapping(value="/eliminarProducto", method = RequestMethod.POST )
		public @ResponseBody Map<String, Object>  eliminarProducto(HttpServletRequest request, Long idDetalleIslaXProducto)throws DetalleIslaProductoException {
			  log.info("Procesando Eliminar Producto");
			  Map<String, Object> retorno = new HashMap<String, Object>();
			  try {
				  DetalleIslaProductoDTO detalleProd = new DetalleIslaProductoDTO();
				   UsuarioDTO usuarioDTO = new UsuarioDTO();
				   usuarioDTO.setCodigo(Constantes.getUsuario(request));
				   usuarioDTO.setTerminal(Inet4Address.getLocalHost().getHostAddress().toString());
				   detalleProd = detalleislaproductoservice.eliminarProducto(idDetalleIslaXProducto,usuarioDTO);
				   if( detalleProd != null){
					   retorno.put("Producto", detalleProd);
					   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.SUCCESS);
					   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_SUCCESS_DELETE);
				   }else{
					   retorno.put(ConstantesWeb.VV_RESULTADO, ConstantesWeb.VV_ERROR);
					   retorno.put(ConstantesWeb.VV_MENSAJE, ConstantesWeb.mensajes.MSG_OPERATION_ERROR_DELETE);
				   }
			} catch (Exception e) {
				log.error("error al eliminar Producto ", e);
				throw new DetalleIslaProductoException(e.getMessage(),e);
			}
			  return retorno;
		}
	 
	@RequestMapping(value = "/listarCompartimientosUnidadSupervisadaProductoManguera", method = RequestMethod.POST)
	public @ResponseBody  Map<String, Object> listarCompartimientosUnidadSupervisadaProductoManguera(Long idUnidadSupervisada, Long idProducto){
		List<GenericBeanDTO> result = null;
		Map<String,Object> resultado = new HashMap<String, Object>();
		try {
			result = nivelExistenciaCombustibleService.listarCompartimientosUnidadSupervisadaProductoMangueraBean(idUnidadSupervisada, idProducto);
			resultado.put("resultado", ConstantesWeb.SUCCESS);
		} catch (Exception ex) {
			log.error("Ocurró un error al procesar el RequestMapping /almacenamiento/listarCompartimientosUnidadSupervisadaProductoManguera", ex);
			resultado.put("resultado", ConstantesWeb.ERROR);
		}
		resultado.put("lista", result);
		return resultado;
	}
	
}
