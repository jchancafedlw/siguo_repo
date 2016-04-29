package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class PlacaDTO {


    private Long idUnidadSupervisada;
    private Long idPlaca;
    private String numeroPlaca;
    private String nombreTipoPlaca;
    private Date fechaCreacion;
    private String usuarioCreacion;
    private Long numTrazabilidad;
    
    //Dioses
    private String nombre;
    private String estado;
    private Date fechaRegistro;
    private String principal;    
    private MaestroColumnaViewDTO tipoPlaca = new MaestroColumnaViewDTO();
    
    public MaestroColumnaViewDTO getTipoPlaca() {
        return tipoPlaca;
    }

    public void setTipoPlaca(MaestroColumnaViewDTO tipoPlaca) {
        this.tipoPlaca = tipoPlaca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getPrincipal() {
        return principal;
    }

    public void setPrincipal(String principal) {
        this.principal = principal;
    }    
   
    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getNumTrazabilidad() {
	return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
	this.numTrazabilidad = numTrazabilidad;
    }

    public String getNumeroPlaca() {
	return numeroPlaca;
    }

    public void setNumeroPlaca(String numeroPlaca) {
	this.numeroPlaca = numeroPlaca;
    }

    public Long getIdPlaca() {
	return idPlaca;
    }

    public void setIdPlaca(Long idPlaca) {
	this.idPlaca = idPlaca;
    }

    public String getNombreTipoPlaca() {
	return nombreTipoPlaca;
    }

    public void setNombreTipoPlaca(String nombreTipoPlaca) {
	this.nombreTipoPlaca = nombreTipoPlaca;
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
