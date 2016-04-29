package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class TrazabilidadDTO {

    private Integer index;
    private String tipoCambio;
    private String datoAnterior;
    private String datoActual;
    private Date fechaActualizacion;
    private String usuarioActualizacion;

    public Integer getIndex() {
	return index;
    }

    public void setIndex(Integer index) {
	this.index = index;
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

    public Date getFechaActualizacion() {
	return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
	this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
	return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
	this.usuarioActualizacion = usuarioActualizacion;
    }

}
