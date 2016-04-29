package gob.osinergmin.siguoweb.dto;

public class UnidadMedidaViewDTO {
    private Long idUnidadMedida;
    private String codigo;
    private String nombreLargo;
    private String nombreCorto;
    private String estado;
    
    //Dioses
    private String descripcion;
    private String abreviatura;

    public Long getIdUnidadMedida() {
	return idUnidadMedida;
    }

    public void setIdUnidadMedida(Long idUnidadMedida) {
	this.idUnidadMedida = idUnidadMedida;
    }

    public String getCodigo() {
	return codigo;
    }

    public void setCodigo(String codigo) {
	this.codigo = codigo;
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

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public String getAbreviatura() {
	return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
	this.abreviatura = abreviatura;
    }

    public String getDescripcion() {
	return descripcion;
    }

    public void setDescripcion(String descripcion) {
	this.descripcion = descripcion;
    }
}
