/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "SIGUO_UNIDAD_ACTIVIDAD_DGH_VW")
@XmlRootElement
@NamedQueries({
		})

public class PghUnidadActividadV {

	@Id
	@Basic(optional = false)
	@NotNull
	@Column(name = "ID")
	private Long id;

	@Column(name = "RUC")
	private String ruc;

	@Column(name = "RAZON")
	private String razonSocial;

	@Column(name = "CODIGO_OSINERG")
	private String codOsinergmin;

	@Column(name = "NRO_REGISTRO")
	private String nroRegistro;

	@Column(name = "ESTADO_PROCESO")
	private String estado;

	@Column(name = "ID_ESTADO_PROCESO")
	private Long idEstado;

	@Column(name = "CODIGO_ACT")
	private String codActividad;

	@Column(name = "ACTIVIDAD")
	private String actividad;

	@Column(name = "DIRECCION")
	private String direccion;

	@Column(name = "UBIGEO")
	private Long ubigeo;

	@Column(name = "ID_ACTIVIDAD")
	private Long idActividad;
	
	@Column(name = "ID_ACTIVIDAD_PADRE")
	private Long idActividadPadre;
	
//	@Column(name = "ID_UNIDAD_SUPERVISADA")
//	private Long idUniSupervisada;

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

//
//	public Long getIdUniSupervisada() {
//		return idUniSupervisada;
//	}
//
//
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
