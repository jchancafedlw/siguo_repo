package gob.osinergmin.siguoweb.dto;

public class ProductoUnidadSupervisadaDTO {

    private Long idUnidadSupervisada;
    private Long idProducto;
    private String estado;

    public ProductoUnidadSupervisadaDTO(){
    	
    }
    
    public ProductoUnidadSupervisadaDTO(Long idUnidadSupervisada, Long idProducto){
		this.idUnidadSupervisada = idUnidadSupervisada;
		this.idProducto = idProducto;
	}
    
    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getIdProducto() {
	return idProducto;
    }

    public void setIdProducto(Long idProducto) {
	this.idProducto = idProducto;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }
}
