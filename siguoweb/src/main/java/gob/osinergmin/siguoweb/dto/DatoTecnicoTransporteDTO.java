package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class DatoTecnicoTransporteDTO {
	public String numeroInforme;
	public Date fechaInforme;
	public Date fechaCreacion;
	public String usuarioCreacion;
	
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
	public String getNumeroInforme() {
		return numeroInforme;
	}
	public void setNumeroInforme(String numeroInforme) {
		this.numeroInforme = numeroInforme;
	}
	public Date getFechaInforme() {
		return fechaInforme;
	}
	public void setFechaInforme(Date fechaInforme) {
		this.fechaInforme = fechaInforme;
	}
	public double getCapacidad() {
		return capacidad;
	}
	public void setCapacidad(double capacidad) {
		this.capacidad = capacidad;
	}
	public String getUnidadMedida() {
		return unidadMedida;
	}
	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
	public double capacidad;
	public String unidadMedida;
}
