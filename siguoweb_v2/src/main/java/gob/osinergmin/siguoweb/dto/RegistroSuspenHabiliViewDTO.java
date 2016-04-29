package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class RegistroSuspenHabiliViewDTO {

    private Long idRegistroSuspenHabil;
    private Date fechaRealizacion;
    private String observacion;
    private String proceso;
    private String estado;
    private String accion;
    private RegistroHidrocarburoViewDTO idRegistroHidrocarburo;

    public Long getIdRegistroSuspenHabil() {
	return idRegistroSuspenHabil;
    }

    public void setIdRegistroSuspenHabil(Long idRegistroSuspenHabil) {
	this.idRegistroSuspenHabil = idRegistroSuspenHabil;
    }

    public String getObservacion() {
	return observacion;
    }

    public void setObservacion(String observacion) {
	this.observacion = observacion;
    }

    public String getProceso() {
	return proceso;
    }

    public void setProceso(String proceso) {
	this.proceso = proceso;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public RegistroHidrocarburoViewDTO getIdRegistroHidrocarburo() {
	return idRegistroHidrocarburo;
    }

    public void setIdRegistroHidrocarburo(RegistroHidrocarburoViewDTO idRegistroHidrocarburo) {
	this.idRegistroHidrocarburo = idRegistroHidrocarburo;
    }

    public Date getFechaRealizacion() {
        return fechaRealizacion;
    }

    public void setFechaRealizacion(Date fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }
    
}
