package gob.osinergmin.siguoweb.dto;

import javax.persistence.Column;

public class UnidadSupervisadaActividadViewDTO {
    
	private Long id;
	private String ruc;
	private String razonSocial;
	private String codOsinergmin;
	private String nroRegistro;
	private String estado;
	private Long idEstado;
	private String codActividad;
	private String actividad;
	private String direccion;
	private Long ubigeo;
	private Long idActividad;
	private Long idActividadPadre;
	//private Long idUniSupervisada;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public String getCodOsinergmin() {
		return codOsinergmin;
	}
	public void setCodOsinergmin(String codOsinergmin) {
		this.codOsinergmin = codOsinergmin;
	}
	public String getNroRegistro() {
		return nroRegistro;
	}
	public void setNroRegistro(String nroRegistro) {
		this.nroRegistro = nroRegistro;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getCodActividad() {
		return codActividad;
	}
	public void setCodActividad(String codActividad) {
		this.codActividad = codActividad;
	}
	public String getActividad() {
		return actividad;
	}
	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public Long getUbigeo() {
		return ubigeo;
	}
	public void setUbigeo(Long ubigeo) {
		this.ubigeo = ubigeo;
	}
	public Long getIdActividad() {
		return idActividad;
	}
	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}
	public Long getIdActividadPadre() {
		return idActividadPadre;
	}
	public void setIdActividadPadre(Long idActividadPadre) {
		this.idActividadPadre = idActividadPadre;
	}
//	public Long getIdUniSupervisada() {
//		return idUniSupervisada;
//	}
//	public void setIdUniSupervisada(Long idUniSupervisada) {
//		this.idUniSupervisada = idUniSupervisada;
//	}
	public Long getIdEstado() {
		return idEstado;
	}
	public void setIdEstado(Long idEstado) {
		this.idEstado = idEstado;
	}
   
	
}
