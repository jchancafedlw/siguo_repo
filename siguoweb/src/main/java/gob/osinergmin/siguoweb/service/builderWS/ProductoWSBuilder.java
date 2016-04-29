package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

/**
 * Convierte de ProductoDTO a ProductoViewDTO
 * @author eortiz
 *
 */
public class ProductoWSBuilder {

	/**
	 * Convierte de ProductoDTO a ProductoViewDTO
	 * @param productoDTO ProductoDTO a convertir
	 * @return ProductoViewDTO convertido
	 */
    public static ProductoViewDTO getProductoViewDTO(ProductoDTO productoDTO) {
		ProductoViewDTO productoView = null;
		if (productoDTO != null) {
		    productoView = new ProductoViewDTO();
		    productoView.setCodigo(productoDTO.getCodigo());
		    productoView.setDedicado(productoDTO.getDedicado());
		    productoView.setEstado(productoDTO.getEstado());
		    productoView.setIdProducto(productoDTO.getIdProducto());
		    productoView.setNivel(productoDTO.getNivel());
		    productoView.setNombreCorto(productoDTO.getNombreCorto());
		    productoView.setNombreLargo(productoDTO.getNombreLargo());
		}
		return productoView;
    }

    /**
     * Convierte lista ProductoDTO a lista ProductoViewDTO
     * @param listaProductoDto  lista ProductoDTO a convertir
     * @return lista ProductoViewDTO convertido
     */
    public static List<ProductoViewDTO> getListProductoView(List<ProductoDTO> listaProductoDto) {
		List<ProductoViewDTO> listaProductoView = null;
		if (!CollectionUtils.isEmpty(listaProductoDto)) {
			listaProductoView = new ArrayList<ProductoViewDTO>();
		    for (ProductoDTO productoWSDTO : listaProductoDto) {
				ProductoViewDTO productoView = getProductoViewDTO(productoWSDTO);
				listaProductoView.add(productoView);
		    }
		}
		return listaProductoView;
    }
}
