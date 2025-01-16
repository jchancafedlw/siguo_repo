package gob.osinergmin.siguoweb.dto;

public class ProductoViewDTO {

	private Long idItem;
    private Long idProducto;
    private String dedicado;
    private String nombreLargo;
    private String nombreCorto;
    private String codigo;
    private Integer nivel;
    private String estado;
    
    private Boolean seleccionado;
    
    public Boolean getSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(Boolean seleccionado) {
        this.seleccionado = seleccionado;
    }

    public Long getIdProducto() {
	return idProducto;
    }

    public void setIdProducto(Long idProducto) {
	this.idProducto = idProducto;
    }

    public String getDedicado() {
	return dedicado;
    }

    public void setDedicado(String dedicado) {
	this.dedicado = dedicado;
    }

    public String getNombreLargo() {
	return nombreLargo;
    }

    public void setNombreLargo(String nombreLargo) {
	this.nombreLargo = nombreLargo;
    }

    public String getNombreCorto() {
	return nombreCorto;
    }

    public void setNombreCorto(String nombreCorto) {
	this.nombreCorto = nombreCorto;
    }

    public String getCodigo() {
	return codigo;
    }

    public void setCodigo(String codigo) {
	this.codigo = codigo;
    }

    public Integer getNivel() {
	return nivel;
    }

    public void setNivel(Integer nivel) {
	this.nivel = nivel;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}
    
}
