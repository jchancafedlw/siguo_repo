package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class DocuUnidadSupervisadaViewDTO {
	private Long idDocuUnidadSup;	
	private String numero;
	private Long idUnidadSupervisada;
	private Date fechaIngreso;
	private String estado;
	private MaestroColumnaViewDTO proceso = new MaestroColumnaViewDTO();
	
	private Date fechaCreacion;
	private String usuarioCreacion;
	
	private Integer index;
	
	private Long numTrazabilidad;

	public DocuUnidadSupervisadaViewDTO(){		
	}

	public Long getIdDocuUnidadSup() {
		return idDocuUnidadSup;
	}

	public void setIdDocuUnidadSup(Long idDocuUnidadSup) {
		this.idDocuUnidadSup = idDocuUnidadSup;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public Date getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MaestroColumnaViewDTO getProceso() {
		return proceso;
	}

	public void setProceso(MaestroColumnaViewDTO proceso) {
		this.proceso = proceso;
	}
	
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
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

	public Long getNumTrazabilidad() {
	    return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
	    this.numTrazabilidad = numTrazabilidad;
	}
	
}
