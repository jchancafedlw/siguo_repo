package gob.osinergmin.siguoweb.dto;

public class ProductoCompartimientoViewDTO {
	private Long idCompartimiento;	
	private ProductoViewDTO producto = new ProductoViewDTO();
	private String estado;
	private Integer capacidad;	
	
	public ProductoCompartimientoViewDTO(){		
	}

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public ProductoViewDTO getProducto() {
		return producto;
	}

	public void setProducto(ProductoViewDTO producto) {
		this.producto = producto;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(Integer capacidad) {
		this.capacidad = capacidad;
	}		
	
	
}
