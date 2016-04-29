package gob.osinergmin.siguoweb.controller_old;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


/**
 * Clase controladora de mantenimiento de Producto
 * @author Erick Ortiz Gil
 * @version 1.0 31/10/2013	
 * @see
 */
@Controller("productoController")
@RequestMapping("/mantenimiento/producto")
public class ProductoController {
	private static final Logger LOG = LoggerFactory
			.getLogger(ProductoController.class);
	//inyectar servicios
	
	/**
	 * 
	 * @param model
	 * @param request
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public String getList(Model model, HttpServletRequest request,
			HttpSession session) {
		LOG.info("procesando GET para RequestMapping /list");
		/*UsuarioOsinerg user = (UsuarioOsinerg) session
				.getAttribute("usuarioOsinerg");*/		
		return "mantenimientos/productos/busqueda";
	}
	
//	@RequestMapping(value = "/find", method = RequestMethod.GET)
//	public @ResponseBody
//	Map<String, Object> list(String nombreCorto, String nombreLargo, int rows, int page,
//			HttpSession session) {
//		Map<String, Object> listaResultado = new HashMap<String, Object>();
//		/*UsuarioOsinerg user = (UsuarioOsinerg) session
//				.getAttribute("usuarioOsinerg");*/
//		if (true) {//user != null) {
//			try {
//				LOG.info("procesando GET para RequestMapping de /find");
//				LOG.debug("buscando producto con filtros: " +
//						"nombreCorto = " + nombreCorto + ", " +
//						"nombreLargo = " + nombreLargo + ", " +
//						"rows = " + rows + ", " +
//						"page = " + page);
//				
//				List<ProductoDTO> productoList = new ArrayList<ProductoDTO>();
//				// creamos el filtro de busqueda
//				
//				for(int i=0; i<10;i++){
//					ProductoDTO pr = new ProductoDTO();
//					pr.setCodigo("100"+(i+1));
//					pr.setId(1L);
//					pr.setNombreCorto("Gas"+(i+1));
//					pr.setNombreLargo("Gasolina "+(i+1));
//					pr.setActivo("SI");
//					pr.setDedicado("SI");
////					pr.setTipo("TIPO"+(i+1));
////					pr.setGrupo("GRUPO"+(i+1));
//					productoList.add(pr);
//				}				
//				
//				listaResultado.put("total", 10);
//				listaResultado.put("pagina", page);
//				listaResultado.put("registros", 20);
//				listaResultado.put("filas", productoList);
//			} catch (RuntimeException ex) {
//				/*LOG.error(PropertyUtils.getProperty(ex.getCodigoException()),
//						ex);
//				throw new RuntimeException(ex);*/
//				
//			} 
//		}
//		return listaResultado;
//	}
//	
//	/*@RequestMapping(value = "/detalle", method = RequestMethod.GET)
//	public String getDetalle(Model model, HttpServletRequest request,
//			HttpSession session){		
//		LOG.info("procesando GET para RequestMapping /detalle");
//		return "mantenimientos/unidadesMedida/detalle";
//	}*/
//	
//	@RequestMapping(value = "/detalle/{id}", method = RequestMethod.GET)
//	public String detalle(@PathVariable("id") Long idProducto,
//												 Model model,
//												 HttpSession session){				
//		LOG.info("procesando GET para RequestMapping de /detalle idUnidadMedida: " + idProducto);
//				
//		ProductoDTO producto = null;				
//		producto = new ProductoDTO();		
//		//buscar unidad de medida
//		producto.setCodigo(idProducto+"");
//		producto.setActivo("SI");
//		producto.setDedicado("SI");
//		producto.setId(1L);
//		producto.setNombreCorto("GAS"+idProducto);
//		producto.setNombreLargo("GASOLINA "+idProducto);
////		producto.setTipo("TIPO"+idProducto);
////		producto.setGrupo("GRUPO"+idProducto);
//		
//		model.addAttribute("productoDetalle", producto);
//		
//		//fin busqueda unidad
//		return "mantenimientos/productos/detalle";
//	}
//	
//	@RequestMapping(value = "/editar/{id}", method = RequestMethod.GET)
//	public String editar(@PathVariable("id") Long idProducto,
//												 Model model,
//												 HttpSession session){				
//		LOG.info("procesando GET para RequestMapping de /editar idProducto: " + idProducto);
//				
//		ProductoDTO producto = null;				
//		producto = new ProductoDTO();		
//		//buscar unidad de medida
//		producto.setCodigo(idProducto+"");
//		producto.setActivo("SI");
//		producto.setDedicado("SI");
//		producto.setId(1L);
//		producto.setNombreCorto("GAS"+idProducto);
//		producto.setNombreLargo("GASOLINA "+idProducto);	
////		producto.setTipo("TIPO"+idProducto);
////		producto.setGrupo("GRUPO"+idProducto);		
//		
//		model.addAttribute("estados", getEstados());
//		model.addAttribute("producto", producto);		
//		
//		//fin busqueda unidad
//		return "mantenimientos/productos/edicion";
//	}
//	
//	@RequestMapping(value = "/crear", method = RequestMethod.GET)
//	public String crear(Model model, HttpSession session){				
//		LOG.info("procesando GET para RequestMapping de /crear producto");
//		model.addAttribute("estados", getEstados());
//		model.addAttribute("producto", new ProductoDTO());
//		//fin busqueda unidad
//		return "mantenimientos/productos/creacion";
//	}
//	
//	/**
//	 * Retorna la lista de estados del combo Estados.
//	 * @return
//	 */
//	public List<EstadoDTO> getEstados(){
//		List<EstadoDTO> listaEstados = new ArrayList<EstadoDTO>();
//		EstadoDTO estado = new EstadoDTO();
//		estado.setEstado("SI");
//		listaEstados.add(estado);
//		estado = new EstadoDTO();
//		estado.setEstado("NO");
//		listaEstados.add(estado);
//		return listaEstados;
//	}
//	
//	public class EstadoDTO{
//		private String estado;
//
//		public String getEstado() {
//			return estado;
//		}
//
//		public void setEstado(String estado) {
//			this.estado = estado;
//		}
//		
//	}
	
	
}
