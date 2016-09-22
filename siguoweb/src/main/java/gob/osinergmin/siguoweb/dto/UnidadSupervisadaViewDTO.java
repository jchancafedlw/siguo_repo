package gob.osinergmin.siguoweb.dto;
import java.util.Date;

public class UnidadSupervisadaViewDTO {
    private String codigoOsinergmin;
    private String nombreUnidad;
    private Long idUnidadSupervisada; 
    private Long idActividad;
    private Long idEmpresaSupervisada;
    private Long tipoUnidad;
    private String estado;
    private String direccion;
    private String zona;
    private String utm;
    private String resolucionDirectoral;
    private String observaciones;
    private String ruc;
    private String nombreActividad;
    private Long numTrazabilidad;
    /* OSINE_SFS-598 - RSIS 06 - Inicio */
    private Long tipoEstablecimiento;
    private String nombreComercial;
    /* OSINE_SFS-598 - RSIS 06 - Fin */
    private Date fechaActualizacion;
    private Date fechaCreacion;
    private String usuarioActualizacion;
    private String usuarioCreacion;
    private String activo;
    private String terminalActualizacion;
    private String terminalCreacion;
    private Long idTipoActividad;
    private Long idZona;
    private Long idTipoDireccionActividad;
    private Long idEtapa;
    
    public Long getIdEtapa() {
        return idEtapa;
    }

    public void setIdEtapa(Long idEtapa) {
        this.idEtapa = idEtapa;
    }

    public Long getIdEmpresaSupervisada() {
    	return idEmpresaSupervisada;
    }

    public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
    	this.idEmpresaSupervisada = idEmpresaSupervisada;
    }

    public Long getIdActividad() {
    	return idActividad;
    }

    public void setIdActividad(Long idActividad) {
    	this.idActividad = idActividad;
    }

    public Long getIdUnidadSupervisada() {
    	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
    	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getTipoUnidad() {
    	return tipoUnidad;
    }

    public void setTipoUnidad(Long tipoUnidad) {
    	this.tipoUnidad = tipoUnidad;
    }

    public String getEstado() {
    	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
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

    public String getCodigoOsinergmin() {
    	return codigoOsinergmin;
    }

    public void setCodigoOsinergmin(String codigoOsinergmin) {
    	this.codigoOsinergmin = codigoOsinergmin;
    }

    public String getRuc() {
    	return ruc;
    }

    public void setRuc(String ruc) {
    	this.ruc = ruc;
    }

    public String getNombreUnidad() {
    	return nombreUnidad;
    }

    public void setNombreUnidad(String nombreUnidad) {
    	this.nombreUnidad = nombreUnidad;
    }

    /* OSINE_SFS-598 - RSIS 06 - Inicio */
    public String getNombreComercial() {
		return nombreComercial;
	}

	public Long getTipoEstablecimiento() {
		return tipoEstablecimiento;
	}

	public void setTipoEstablecimiento(Long tipoEstablecimiento) {
		this.tipoEstablecimiento = tipoEstablecimiento;
	}

	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}
	/* OSINE_SFS-598 - RSIS 06 - Fin */
	
	public Date getFechaActualizacion() {
		return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
    	this.fechaActualizacion = fechaActualizacion;
    }

    public Date getFechaCreacion() {
    	return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
    	this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioActualizacion() {
    	return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
    	this.usuarioActualizacion = usuarioActualizacion;
    }

    public String getUsuarioCreacion() {
    	return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
    	this.usuarioCreacion = usuarioCreacion;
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

    public String getNombreActividad() {
    	return nombreActividad;
    }

    public void setNombreActividad(String nombreActividad) {
    	this.nombreActividad = nombreActividad;
    }

    public Long getNumTrazabilidad() {
    	return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
    	this.numTrazabilidad = numTrazabilidad;
    }

    public String getObservaciones() {
    	return observaciones;
    }

    public void setObservaciones(String observaciones) {
    	this.observaciones = observaciones;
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
}
