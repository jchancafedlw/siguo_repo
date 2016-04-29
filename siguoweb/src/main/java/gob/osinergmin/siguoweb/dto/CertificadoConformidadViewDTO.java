package gob.osinergmin.siguoweb.dto;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CertificadoConformidadViewDTO {

    private Long idCertificadoConformidad;
    private String codigoCertificado;
    private Date fechaVencimiento;
    private Date fechaEmision;
    private Long idUnidadSupervisada;
    private Date fechaActualizacion;
    private Date fechaCreacion;
    private String estado;
    private Long idPlanta;
    private BigDecimal capacidadTotal;
    private String nombreFirmante;
    private String dniFirmante;
    private String descripcion;
    
    private String nombrePlanta;
    private String signoPlanta;
    private String colorPlanta;
    
    ////////////
    private String fechaVigencia;
    private String descripcionCapacidadTotalUnidadMedida;
    
    private Long numTrazabilidad;  
    private String usuarioCreacion;
    //////////////

    public Long getIdCertificadoConformidad() {
	return idCertificadoConformidad;
    }

    public void setIdCertificadoConformidad(Long idCertificadoConformidad) {
	this.idCertificadoConformidad = idCertificadoConformidad;
    }

    public String getCodigoCertificado() {
	return codigoCertificado;
    }

    public void setCodigoCertificado(String codigoCertificado) {
	this.codigoCertificado = codigoCertificado;
    }

    public Date getFechaVencimiento() {
	return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
	this.fechaVencimiento = fechaVencimiento;
    }

    public Date getFechaEmision() {
	return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
	this.fechaEmision = fechaEmision;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Date getFechaActualizacion() {
	return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
	this.fechaActualizacion = fechaActualizacion;
    }

    public Date getFechaCreacion() {
	return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
	this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public Long getIdPlanta() {
	return idPlanta;
    }

    public void setIdPlanta(Long idPlanta) {
	this.idPlanta = idPlanta;
    }

    public BigDecimal getCapacidadTotal() {
	return capacidadTotal;
    }

    public void setCapacidadTotal(BigDecimal capacidadTotal) {
	this.capacidadTotal = capacidadTotal;
    }

    public String getNombreFirmante() {
	return nombreFirmante;
    }

    public void setNombreFirmante(String nombreFirmante) {
	this.nombreFirmante = nombreFirmante;
    }

    public String getDniFirmante() {
	return dniFirmante;
    }

    public void setDniFirmante(String dniFirmante) {
	this.dniFirmante = dniFirmante;
    }

    public String getDescripcion() {
	return descripcion;
    }

    public void setDescripcion(String descripcion) {
	this.descripcion = descripcion;
    }

    public String getNombrePlanta() {
        return nombrePlanta;
    }

    public void setNombrePlanta(String nombrePlanta) {
        this.nombrePlanta = nombrePlanta;
    }

    public String getSignoPlanta() {
        return signoPlanta;
    }

    public void setSignoPlanta(String signoPlanta) {
        this.signoPlanta = signoPlanta;
    }

    public String getColorPlanta() {
        return colorPlanta;
    }

    public void setColorPlanta(String colorPlanta) {
        this.colorPlanta = colorPlanta;
    }

    public String getFechaVigencia() {
	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
	return formatoDeFecha.format(fechaEmision) + " -  " + formatoDeFecha.format(fechaVencimiento);
    }

    public void setFechaVigencia(String fechaVigencia) {
        this.fechaVigencia = fechaVigencia;
    }

    public String getDescripcionCapacidadTotalUnidadMedida() {
	String descripcion = "";
	if(capacidadTotal != null){
	    descripcion = capacidadTotal + " KILOGRAMOS"; 
	}
	return descripcion;
    }

    public void setDescripcionCapacidadTotalUnidadMedida(String descripcionCapacidadTotalUnidadMedida) {
        this.descripcionCapacidadTotalUnidadMedida = descripcionCapacidadTotalUnidadMedida;
    }

    public Long getNumTrazabilidad() {
        return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
        this.numTrazabilidad = numTrazabilidad;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }
    
    
    
}
