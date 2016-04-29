package gob.osinergmin.siguoweb.dto;

import java.math.BigInteger;
import java.util.Date;

public class DetalleUnidadSupervisadaDTO {

    private Long idDetalleUnidadSupervisada;
    private String diferenciada;
    private String puntoTransferencia;
    private String sistemaEnfriamiento;
    private String numeroResolucionDicapi;
    private Long idUnidadSupervisada;
    private Long tipoTransporte;
    private String numeroInformeTecnico;
    private Date fechaInformeTecnico;
    private Date fechaResolucionDicapi;
    private BigInteger capacidad;
    private Long idUnidadMedida;
    private Long ubicacionBocasLlenado;
    private Long ubicacionEquipoDespacho;
    private Long tipoDespachoGnv;
    private String estado;
    private String esEstrategica;

    private String nombreUnidadMedida;
    private String descripcionCapacidadUnidadMedida;
    private Long numTrazabilidad;
    
    private Date fechaCreacion;
    private String usuarioCreacion;

    public String getDescripcionCapacidadUnidadMedida() {
	String descripcion = "";
	if(capacidad != null){
	    descripcion = capacidad+ " "+nombreUnidadMedida; 
	}
        return descripcion;
    }

    public void setDescripcionCapacidadUnidadMedida(String descripcionCapacidadUnidadMedida) {
        this.descripcionCapacidadUnidadMedida = descripcionCapacidadUnidadMedida;
    }
    
    public Date getFechaResolucionDicapi() {
	return fechaResolucionDicapi;
    }

    public void setFechaResolucionDicapi(Date fechaResolucionDicapi) {
	this.fechaResolucionDicapi = fechaResolucionDicapi;
    }

    public String getEsEstrategica() {
	return esEstrategica;
    }

    public void setEsEstrategica(String esEstrategica) {
	this.esEstrategica = esEstrategica;
    }

    public Long getIdDetalleUnidadSupervisada() {
	return idDetalleUnidadSupervisada;
    }

    public void setIdDetalleUnidadSupervisada(Long idDetalleUnidadSupervisada) {
	this.idDetalleUnidadSupervisada = idDetalleUnidadSupervisada;
    }

    public String getDiferenciada() {
	return diferenciada;
    }

    public void setDiferenciada(String diferenciada) {
	this.diferenciada = diferenciada;
    }

    public String getPuntoTransferencia() {
	return puntoTransferencia;
    }

    public void setPuntoTransferencia(String puntoTransferencia) {
	this.puntoTransferencia = puntoTransferencia;
    }

    public String getSistemaEnfriamiento() {
	return sistemaEnfriamiento;
    }

    public void setSistemaEnfriamiento(String sistemaEnfriamiento) {
	this.sistemaEnfriamiento = sistemaEnfriamiento;
    }

    public String getNumeroResolucionDicapi() {
	return numeroResolucionDicapi;
    }

    public void setNumeroResolucionDicapi(String numeroResolucionDicapi) {
	this.numeroResolucionDicapi = numeroResolucionDicapi;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getTipoTransporte() {
	return tipoTransporte;
    }

    public void setTipoTransporte(Long tipoTransporte) {
	this.tipoTransporte = tipoTransporte;
    }

    public String getNumeroInformeTecnico() {
	return numeroInformeTecnico;
    }

    public void setNumeroInformeTecnico(String numeroInformeTecnico) {
	this.numeroInformeTecnico = numeroInformeTecnico;
    }

    public Date getFechaInformeTecnico() {
	return fechaInformeTecnico;
    }

    public void setFechaInformeTecnico(Date fechaInformeTecnico) {
	this.fechaInformeTecnico = fechaInformeTecnico;
    }

    public BigInteger getCapacidad() {
	return capacidad;
    }

    public void setCapacidad(BigInteger capacidad) {
	this.capacidad = capacidad;
    }

    public Long getIdUnidadMedida() {
	return idUnidadMedida;
    }

    public void setIdUnidadMedida(Long idUnidadMedida) {
	this.idUnidadMedida = idUnidadMedida;
    }

    public Long getUbicacionBocasLlenado() {
	return ubicacionBocasLlenado;
    }

    public void setUbicacionBocasLlenado(Long ubicacionBocasLlenado) {
	this.ubicacionBocasLlenado = ubicacionBocasLlenado;
    }

    public Long getUbicacionEquipoDespacho() {
	return ubicacionEquipoDespacho;
    }

    public void setUbicacionEquipoDespacho(Long ubicacionEquipoDespacho) {
	this.ubicacionEquipoDespacho = ubicacionEquipoDespacho;
    }

    public Long getTipoDespachoGnv() {
	return tipoDespachoGnv;
    }

    public void setTipoDespachoGnv(Long tipoDespachoGnv) {
	this.tipoDespachoGnv = tipoDespachoGnv;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public String getNombreUnidadMedida() {
	return nombreUnidadMedida;
    }

    public void setNombreUnidadMedida(String nombreUnidadMedida) {
	this.nombreUnidadMedida = nombreUnidadMedida;
    }

    public Long getNumTrazabilidad() {
	return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
	this.numTrazabilidad = numTrazabilidad;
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
