package gob.osinergmin.siguoweb.dto;

import java.util.List;

public class ProductosDTO {

    List<ProductoViewDTO> productos;

    public List<ProductoViewDTO> getProductos() {
	return productos;
    }

    public void setProductos(List<ProductoViewDTO> productos) {
	this.productos = productos;
    }

}
