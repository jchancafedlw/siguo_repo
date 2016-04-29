package gob.osinergmin.siguoweb.dto;

import java.util.Date;


public class FotoDTO {

    private Long idFoto;
    private String nombreFoto;
    private String titulo;
    private Date fechaCaptura;
    private String proceso;
    private String documento;
    private Date fechaCreacion;
    private String usuarioCreacion;
    private Long numTrazabilidad;    

    public Long getNumTrazabilidad() {
		return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
		this.numTrazabilidad = numTrazabilidad;
	}

    public Long getIdFoto() {
	return idFoto;
    }

    public void setIdFoto(Long idFoto) {
	this.idFoto = idFoto;
    }

    public String getNombreFoto() {
        return nombreFoto;
    }

    public void setNombreFoto(String nombreFoto) {
        this.nombreFoto = nombreFoto;
    }

    public String getTitulo() {
	return titulo;
    }

    public void setTitulo(String titulo) {
	this.titulo = titulo;
    }

    public Date getFechaCaptura() {
	return fechaCaptura;
    }

    public void setFechaCaptura(Date date) {
	this.fechaCaptura = date;
    }

    public String getProceso() {
	return proceso;
    }

    public void setProceso(String proceso) {
	this.proceso = proceso;
    }

    public String getDocumento() {
	return documento;
    }

    public void setDocumento(String documento) {
	this.documento = documento;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

}
