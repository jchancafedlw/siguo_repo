package gob.osinergmin.siguoweb.dto;

import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;

import java.util.Date;
import java.util.List;

public class UnidadSupervisadaDTO {

    private Long idUnidadSupervisada;
    private String codigoOsinergmin;
    private String estado;
    private Date fechaCreacion;
    private String nombreActividad;
    private String usuarioCreacion;
    private Long numTrazabilidad; 

    //Dioses
    private Date fechaActualizacion;
    private String usuarioActualizacion;
    private String activo;
    private String terminalActualizacion;
    private String terminalCreacion;
    private String nombreUnidad;
    private Long idActividad;
    private Long idEmpresaSupervisada;
    private Long tipoUnidad;
    private String direccion;
    private String zona;
    private String utm;
    private String resolucionDirectoral;
    private String observaciones;
    private String ruc;
    private Long idTipoActividad;
    private Long idZona;
    private Long idTipoDireccionActividad;
    private Long idEtapa;
    private List<RociadorDTO> listaRociador;
    
    
    public List<RociadorDTO> getListaRociador() {
		return listaRociador;
	}

	public void setListaRociador(List<RociadorDTO> listaRociador) {
		this.listaRociador = listaRociador;
	}

	public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public String getNombreUnidad() {
        return nombreUnidad;
    }

    public void setNombreUnidad(String nombreUnidad) {
        this.nombreUnidad = nombreUnidad;
    }

    public Long getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    public Long getIdEmpresaSupervisada() {
        return idEmpresaSupervisada;
    }

    public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
        this.idEmpresaSupervisada = idEmpresaSupervisada;
    }

    public Long getTipoUnidad() {
        return tipoUnidad;
    }

    public void setTipoUnidad(Long tipoUnidad) {
        this.tipoUnidad = tipoUnidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getUtm() {
        return utm;
    }

    public void setUtm(String utm) {
        this.utm = utm;
    }

    public String getResolucionDirectoral() {
        return resolucionDirectoral;
    }

    public void setResolucionDirectoral(String resolucionDirectoral) {
        this.resolucionDirectoral = resolucionDirectoral;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public Long getIdTipoActividad() {
        return idTipoActividad;
    }

    public void setIdTipoActividad(Long idTipoActividad) {
        this.idTipoActividad = idTipoActividad;
    }

    public Long getIdZona() {
        return idZona;
    }

    public void setIdZona(Long idZona) {
        this.idZona = idZona;
    }

    public Long getIdTipoDireccionActividad() {
        return idTipoDireccionActividad;
    }

    public void setIdTipoDireccionActividad(Long idTipoDireccionActividad) {
        this.idTipoDireccionActividad = idTipoDireccionActividad;
    }

    public Long getIdEtapa() {
        return idEtapa;
    }

    public void setIdEtapa(Long idEtapa) {
        this.idEtapa = idEtapa;
    }

    public Long getNumTrazabilidad() {
	return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
	this.numTrazabilidad = numTrazabilidad;
    }
    
    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getCodigoOsinergmin() {
	return codigoOsinergmin;
    }

    public void setCodigoOsinergmin(String codigoOsinergmin) {
	this.codigoOsinergmin = codigoOsinergmin;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getNombreActividad() {
	return nombreActividad;
    }

    public void setNombreActividad(String nombreActividad) {
	this.nombreActividad = nombreActividad;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }
    
    
}
