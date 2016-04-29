package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class RegistroHidrocarburoViewDTO {

    private Long idRegistroHidrocarburo;
    private String numeroRegistroHidrocarburo;
    private Date fechaEmision;
    private Date fechaAprobacion;
    private Long idEstadoProceso;
    private String estadoProcesoDescripcion;
    private String estado;
    private Long idUnidadSupervisada;
    private String nroExpedienteSiged;
    
    private Long numTrazabilidad;
    private Boolean addInicioSuspension;
    
    private Date fechaCreacion;
    private String usuarioCreacion;

    public RegistroHidrocarburoViewDTO() {
    }
    
    public Boolean getAddInicioSuspension() {
        return addInicioSuspension;
    }

    public void setAddInicioSuspension(Boolean addInicioSuspension) {
        this.addInicioSuspension = addInicioSuspension;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getIdRegistroHidrocarburo() {
	return idRegistroHidrocarburo;
    }

    public void setIdRegistroHidrocarburo(Long idRegistroHidrocarburo) {
	this.idRegistroHidrocarburo = idRegistroHidrocarburo;
    }

    public String getNumeroRegistroHidrocarburo() {
	return numeroRegistroHidrocarburo;
    }

    public void setNumeroRegistroHidrocarburo(String numeroRegistroHidrocarburo) {
	this.numeroRegistroHidrocarburo = numeroRegistroHidrocarburo;
    }

    public Date getFechaEmision() {
	return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
	this.fechaEmision = fechaEmision;
    }

    public Date getFechaAprobacion() {
	return fechaAprobacion;
    }

    public void setFechaAprobacion(Date fechaAprobacion) {
	this.fechaAprobacion = fechaAprobacion;
    }

    public Long getIdEstadoProceso() {
        return idEstadoProceso;
    }

    public void setIdEstadoProceso(Long idEstadoProceso) {
        this.idEstadoProceso = idEstadoProceso;
    }

    public String getEstadoProcesoDescripcion() {
        return estadoProcesoDescripcion;
    }

    public void setEstadoProcesoDescripcion(String estadoProcesoDescripcion) {
        this.estadoProcesoDescripcion = estadoProcesoDescripcion;
    }

    public String getEstado() {
	return estado;
    }
    
    public void setEstado(String estado) {
	this.estado = estado;
    }

    public Long getNumTrazabilidad() {
	return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
	this.numTrazabilidad = numTrazabilidad;
    }

    public String getNroExpedienteSiged() {
        return nroExpedienteSiged;
    }

    public void setNroExpedienteSiged(String nroExpedienteSiged) {
        this.nroExpedienteSiged = nroExpedienteSiged;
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
