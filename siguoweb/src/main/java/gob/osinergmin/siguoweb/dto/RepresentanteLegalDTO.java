package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class RepresentanteLegalDTO {

	private Integer index;
	private Long idRepresentanteLegal;
	private Long tipoIdentificacion; // maestro columna
	private String numeroIdentificacion;
	private String nombre;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String correo;
	private String telefono;
	private String cargo;
	private String nacionalidad;
	private String activo;
	private Long idEmpresaSupervisada;
	private Date fechaCreacion;
	private String usuarioCreacion;

	private String codigoTipoIdentificacion;
	private String nombreCompleto;
	private String codigoYNumeroIdentificacion;
	
	private Long numTrazabilidad;    

    public Long getNumTrazabilidad() {
		return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
		this.numTrazabilidad = numTrazabilidad;
	}

	public Long getIdRepresentanteLegal() {
		return idRepresentanteLegal;
	}

	public void setIdRepresentanteLegal(Long idRepresentanteLegal) {
		this.idRepresentanteLegal = idRepresentanteLegal;
	}

	public Long getTipoIdentificacion() {
		return tipoIdentificacion;
	}

	public void setTipoIdentificacion(Long tipoIdentificacion) {
		this.tipoIdentificacion = tipoIdentificacion;
	}

	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}

	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidoPaterno() {
		return apellidoPaterno;
	}

	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}

	public String getApellidoMaterno() {
		return apellidoMaterno;
	}

	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}

	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}

	public String getNombreCompleto() {
		return getNombre() + " " + getApellidoPaterno() + " "
				+ getApellidoMaterno();
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getCodigoYNumeroIdentificacion() {
		return codigoTipoIdentificacion + " : " + numeroIdentificacion;
	}

	public void setCodigoYNumeroIdentificacion(
			String codigoYNumeroIdentificacion) {
		this.codigoYNumeroIdentificacion = codigoYNumeroIdentificacion;
	}

	public String getCodigoTipoIdentificacion() {
		return codigoTipoIdentificacion;
	}

	public void setCodigoTipoIdentificacion(String codigoTipoIdentificacion) {
		this.codigoTipoIdentificacion = codigoTipoIdentificacion;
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
	
	
}
