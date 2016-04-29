/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dto;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CertificadoConformidadDTO {

    private Long idCertificadoConformidad;
    private Long idUnidadSupervisada;
    private Long capacidadTotal;
    private Date fechaEmision;
    private Date fechaVencimiento;
    private Date fechaCreacion;
    private String usuarioCreacion;

    private String nombrePlanta;
    private String nombreFirmante;
    private String fechaVigencia;
    private String descripcionCapacidadTotalUnidadMedida;
    
    private Long numTrazabilidad;
    
    //Dioses
    private String codigoCertificado;
    private Long idPlanta;
    private String dniFirmante;
    private String descripcion;

    public String getCodigoCertificado() {
        return codigoCertificado;
    }

    public void setCodigoCertificado(String codigoCertificado) {
        this.codigoCertificado = codigoCertificado;
    }

    public Long getIdPlanta() {
        return idPlanta;
    }

    public void setIdPlanta(Long idPlanta) {
        this.idPlanta = idPlanta;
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

    public Long getNumTrazabilidad() {
		return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
		this.numTrazabilidad = numTrazabilidad;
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

    public Long getIdCertificadoConformidad() {
	return idCertificadoConformidad;
    }

    public void setIdCertificadoConformidad(Long idCertificadoConformidad) {
	this.idCertificadoConformidad = idCertificadoConformidad;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getCapacidadTotal() {
	return capacidadTotal ;
    }
    
    public String getCapacitadMedida(){
    	return capacidadTotal+ "KG";
    }

    public void setCapacidadTotal(Long capacidadTotal) {
	this.capacidadTotal = capacidadTotal;
    }

    public Date getFechaEmision() {
	return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
	this.fechaEmision = fechaEmision;
    }

    public Date getFechaVencimiento() {
	return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
	this.fechaVencimiento = fechaVencimiento;
    }

    public Date getFechaCreacion() {
	return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
	this.fechaCreacion = fechaCreacion;
    }

    public String getNombrePlanta() {
	return nombrePlanta;
    }

    public void setNombrePlanta(String nombrePlanta) {
	this.nombrePlanta = nombrePlanta;
    }

    public String getNombreFirmante() {
	return nombreFirmante;
    }

    public void setNombreFirmante(String nombreFirmante) {
	this.nombreFirmante = nombreFirmante;
    }

    public String getFechaVigencia() {
	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
	return formatoDeFecha.format(fechaEmision) + " -  " + formatoDeFecha.format(fechaVencimiento);
    }

    public void setFechaVigencia(String fechaVigencia) {
	this.fechaVigencia = fechaVigencia;
    }

    public String getUsuarioCreacion() {
	return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
	this.usuarioCreacion = usuarioCreacion;
    }

}
