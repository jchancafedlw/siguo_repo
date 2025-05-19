package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.util.Date;

public class PersonalModuloSeccionDTO implements Serializable{

	private static final long serialVersionUID = 1L;
    private Long idPersonalModuloSeccion;
    private Long idPersonal;
    private Long idModulo;
    private Long idSeccion;
    private Long idRol;
    private String estado;
    private String usuarioCreacion;
    private Date fechaCreacion;
    private String terminalCreacion;
    private String usuarioActualizacion;
    private Date fechaActualizacion;
    private String terminalActualizacion;
    private String tipoPermiso;

    public PersonalModuloSeccionDTO() {
    }

    public Long getIdPersonalModuloSeccion() {
        return idPersonalModuloSeccion;
    }

    public void setIdPersonalModuloSeccion(Long idPersonalModuloSeccion) {
        this.idPersonalModuloSeccion = idPersonalModuloSeccion;
    }

    public Long getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(Long idPersonal) {
        this.idPersonal = idPersonal;
    }

    public Long getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(Long idModulo) {
        this.idModulo = idModulo;
    }

    public Long getIdSeccion() {
        return idSeccion;
    }

    public void setIdSeccion(Long idSeccion) {
        this.idSeccion = idSeccion;
    }

    public String getEstado() {
        return estado;
    }
    
    public Long getIdRol() {
		return idRol;
	}

	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}

	public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }
    
	public String getTipoPermiso() {
		return tipoPermiso;
	}

	public void setTipoPermiso(String tipoPermiso) {
		this.tipoPermiso = tipoPermiso;
	}
    
}
