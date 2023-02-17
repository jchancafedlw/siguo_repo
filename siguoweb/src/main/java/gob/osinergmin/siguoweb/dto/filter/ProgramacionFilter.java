package gob.osinergmin.siguoweb.dto.filter;

import java.util.Date;

import gob.osinergmin.siguoweb.domain.BasePaginatorFilter;


public class ProgramacionFilter extends BasePaginatorFilter{

	private Long idProgramacion;
	private Long idCompartimiento;
	private Long idUnidadSupervisada;
	private String tipoRevision;
	private String numeroProgramacion;
	private Long unidadAlmacenamiento;
	private String estado;
	private Date fechaActual;
	private Long IdResultadoRevision;
	private String resultadoRevision;
	
	public Long getIdResultadoRevision() {
		return IdResultadoRevision;
	}

	public void setIdResultadoRevision(Long idResultadoRevision) {
		IdResultadoRevision = idResultadoRevision;
	}

	public Long getIdProgramacion() {
		return idProgramacion;
	}

	public void setIdProgramacion(Long idProgramacion) {
		this.idProgramacion = idProgramacion;
	}

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getTipoRevision() {
		return tipoRevision;
	}

	public void setTipoRevision(String tipoRevision) {
		this.tipoRevision = tipoRevision;
	}

	public String getNumeroProgramacion() {
		return numeroProgramacion;
	}

	public void setNumeroProgramacion(String numeroProgramacion) {
		this.numeroProgramacion = numeroProgramacion;
	}

	public Long getUnidadAlmacenamiento() {
		return unidadAlmacenamiento;
	}

	public void setUnidadAlmacenamiento(Long unidadAlmacenamiento) {
		this.unidadAlmacenamiento = unidadAlmacenamiento;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaActual() {
		return fechaActual;
	}

	public void setFechaActual(Date fechaActual) {
		this.fechaActual = fechaActual;
	}

	public String getResultadoRevision() {
		return resultadoRevision;
	}

	public void setResultadoRevision(String resultadoRevision) {
		this.resultadoRevision = resultadoRevision;
	}
	
	
			
}
