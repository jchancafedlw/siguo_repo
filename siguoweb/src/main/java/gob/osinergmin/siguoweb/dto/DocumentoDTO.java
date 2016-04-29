package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class DocumentoDTO {

    private Long idDocumento;
    private String numeroExpediente;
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

    public String getDocumento() {
	return documento;
    }

    public void setDocumento(String documento) {
	this.documento = documento;
    }

    public Long getIdDocumento() {
	return idDocumento;
    }

    public void setIdDocumento(Long idDocumento) {
	this.idDocumento = idDocumento;
    }

    public String getNumeroExpediente() {
	return numeroExpediente;
    }

    public void setNumeroExpediente(String numeroExpediente) {
	this.numeroExpediente = numeroExpediente;
    }

    public String getProceso() {
	return proceso;
    }

    public void setProceso(String proceso) {
	this.proceso = proceso;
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
