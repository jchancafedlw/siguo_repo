package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class AudTrazabilidadDTO {

    private Long idTrazabilidad;
    private String nomTabla;
    private String nomColumna;
    private Long refId;
    private String tipoCambio;
    private String datoAnterior;
    private String datoActual;
    private Date fechaModificacion;
    private String usuarioModificador;

    public Long getIdTrazabilidad() {
	return idTrazabilidad;
    }

    public void setIdTrazabilidad(Long idTrazabilidad) {
	this.idTrazabilidad = idTrazabilidad;
    }

    public String getNomTabla() {
	return nomTabla;
    }

    public void setNomTabla(String nomTabla) {
	this.nomTabla = nomTabla;
    }

    public String getNomColumna() {
	return nomColumna;
    }

    public void setNomColumna(String nomColumna) {
	this.nomColumna = nomColumna;
    }

    public Long getRefId() {
	return refId;
    }

    public void setRefId(Long refId) {
	this.refId = refId;
    }

    public String getTipoCambio() {
	return tipoCambio;
    }

    public void setTipoCambio(String tipoCambio) {
	this.tipoCambio = tipoCambio;
    }

    public String getDatoAnterior() {
	return datoAnterior;
    }

    public void setDatoAnterior(String datoAnterior) {
	this.datoAnterior = datoAnterior;
    }

    public String getDatoActual() {
	return datoActual;
    }

    public void setDatoActual(String datoActual) {
	this.datoActual = datoActual;
    }

    public Date getFechaModificacion() {
	return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
	this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioModificador() {
	return usuarioModificador;
    }

    public void setUsuarioModificador(String usuarioModificador) {
	this.usuarioModificador = usuarioModificador;
    }

}
