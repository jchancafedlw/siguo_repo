package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class ExportarExcelPermisoEvpDTO {
	
	private String codigoOsinermin;
	private String razonSocial;
	private String justificacionRegistro;
	private Date fechaInicio;
	private String justificacionAnulacion;
	private Date fechaFin;
	private String estado;
	
	private byte[] outArray;

	public String getCodigoOsinermin() {
		return codigoOsinermin;
	}

	public void setCodigoOsinermin(String codigoOsinermin) {
		this.codigoOsinermin = codigoOsinermin;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getJustificacionRegistro() {
		return justificacionRegistro;
	}

	public void setJustificacionRegistro(String justificacionRegistro) {
		this.justificacionRegistro = justificacionRegistro;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getJustificacionAnulacion() {
		return justificacionAnulacion;
	}

	public void setJustificacionAnulacion(String justificacionAnulacion) {
		this.justificacionAnulacion = justificacionAnulacion;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public byte[] getOutArray() {
		return outArray;
	}

	public void setOutArray(byte[] outArray) {
		this.outArray = outArray;
	}
	
}
