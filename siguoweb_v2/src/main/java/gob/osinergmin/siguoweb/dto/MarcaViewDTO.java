package gob.osinergmin.siguoweb.dto;

public class MarcaViewDTO {

    private Long idMarca;
    private String signo;
    private String color;
    private Long idUnidadSupervisada;
    private String estado;

    public Long getIdMarca() {
	return idMarca;
    }

    public void setIdMarca(Long idMarca) {
	this.idMarca = idMarca;
    }

    public String getSigno() {
	return signo;
    }

    public void setSigno(String signo) {
	this.signo = signo;
    }

    public String getColor() {
	return color;
    }

    public void setColor(String color) {
	this.color = color;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

}
