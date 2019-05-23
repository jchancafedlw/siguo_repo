package gob.osinergmin.siguoweb.dto;


import java.io.Serializable;
import java.util.Date;

public class PermisoRicMasivoDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	private Long idPermisoRicMasivo;
	private UnidadSupervisadaDTO idUnidadSupervisada;
	private Date fechaInicio;
	private Date fechaFin;
	private String justificacionRegistro;
	private String justificacionAnulacion;
	private String estado;
	
	public Long getIdPermisoRicMasivo() {
		return idPermisoRicMasivo;
	}
	public void setIdPermisoRicMasivo(Long idPermisoRicMasivo) {
		this.idPermisoRicMasivo = idPermisoRicMasivo;
	}
	public UnidadSupervisadaDTO getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(UnidadSupervisadaDTO idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getJustificacionRegistro() {
		return justificacionRegistro;
	}
	public void setJustificacionRegistro(String justificacionRegistro) {
		this.justificacionRegistro = justificacionRegistro;
	}
	public String getJustificacionAnulacion() {
		return justificacionAnulacion;
	}
	public void setJustificacionAnulacion(String justificacionAnulacion) {
		this.justificacionAnulacion = justificacionAnulacion;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
}
