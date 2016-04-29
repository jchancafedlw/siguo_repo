package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghProductoXActividad;
import gob.osinergmin.siguoweb.dto.ProductoActividadViewDTO;

import java.util.ArrayList;
import java.util.List;

public class ProductoXActividadBuilder {

    public static ProductoActividadViewDTO getProductoActividadDTO(PghProductoXActividad productoXActividad) {
	ProductoActividadViewDTO productoActividadDTO = null;
	if (productoXActividad != null) {
	    productoActividadDTO = new ProductoActividadViewDTO();
	    productoActividadDTO.setIdActividad(productoXActividad.getPghProductoXActividadPK().getIdActividad());
	    productoActividadDTO.setIdProducto(productoXActividad.getPghProductoXActividadPK().getIdProducto());
	}
	return productoActividadDTO;
    }

    public static List<ProductoActividadViewDTO> getListProductoActividadDTO(List<PghProductoXActividad> listaProductoXActividad) {
	List<ProductoActividadViewDTO> listaProductoActividadDTO = new ArrayList<ProductoActividadViewDTO>();
	ProductoActividadViewDTO productoActividadDTO = null;
	for (PghProductoXActividad productoXActividad : listaProductoXActividad) {
	    productoActividadDTO = getProductoActividadDTO(productoXActividad);
	    listaProductoActividadDTO.add(productoActividadDTO);
	}
	return listaProductoActividadDTO;
    }
}
