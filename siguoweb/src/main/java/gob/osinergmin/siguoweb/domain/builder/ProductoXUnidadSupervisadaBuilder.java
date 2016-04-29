package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghProductoXUnidadSup;
import gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO;

import java.util.ArrayList;
import java.util.List;

public class ProductoXUnidadSupervisadaBuilder {

    public static ProductoUnidadSupervisadaDTO getProductoUnidadSupervisadaDTO(PghProductoXUnidadSup productoXUnidadSup) {
	ProductoUnidadSupervisadaDTO productoUnidadSupervisadaDTO = null;
	if (productoXUnidadSup != null) {
	    productoUnidadSupervisadaDTO = new ProductoUnidadSupervisadaDTO();
	    productoUnidadSupervisadaDTO.setIdUnidadSupervisada(productoXUnidadSup.getPghProductoXUnidadSupPK().getIdUnidadSupervisada());
	    productoUnidadSupervisadaDTO.setIdProducto(productoXUnidadSup.getPghProductoXUnidadSupPK().getIdProducto());
	    productoUnidadSupervisadaDTO.setEstado(productoXUnidadSup.getEstado());
	}
	return productoUnidadSupervisadaDTO;
    }

    public static List<ProductoUnidadSupervisadaDTO> getListProductoUnidadSupervisadaDTO(List<PghProductoXUnidadSup> listaProductoXUnidadSup) {
	List<ProductoUnidadSupervisadaDTO> listaProductoActividadDTO = new ArrayList<ProductoUnidadSupervisadaDTO>();
	ProductoUnidadSupervisadaDTO productoUnidadSupevisadaDTO = null;
	for (PghProductoXUnidadSup productoXUnidadSup : listaProductoXUnidadSup) {
	    productoUnidadSupevisadaDTO = getProductoUnidadSupervisadaDTO(productoXUnidadSup);
	    listaProductoActividadDTO.add(productoUnidadSupevisadaDTO);
	}
	return listaProductoActividadDTO;
    }
    
}
