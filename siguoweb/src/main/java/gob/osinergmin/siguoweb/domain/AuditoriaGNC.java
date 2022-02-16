package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

@MappedSuperclass
public abstract class AuditoriaGNC implements Serializable {

    private static final long serialVersionUID = -7570308418621556060L;

    @Basic(optional = false)
    // @NotNull
    @Size(min = 1, max = 38)
    @Column(name = "US_CREACION", updatable = false)
    protected String usuarioCreacion;

    @Basic(optional = false)
    // @NotNull
    @Column(name = "FE_CREACION", updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    protected Date fechaCreacion;

    @Basic(optional = false)
    // @NotNull
    @Size(min = 1, max = 38)
    @Column(name = "IP_CREACION", updatable = false)
    protected String terminalCreacion;

    @Size(max = 38)
    @Column(name = "US_ACTUALIZACION", insertable = false)
    protected String usuarioActualizacion;

    @Column(name = "FE_ACTUALIZACION", insertable = false)
    @Temporal(TemporalType.TIMESTAMP)
    protected Date fechaActualizacion;

    @Size(max = 38)
    @Column(name = "IP_ACTUALIZACION", insertable = false)
    protected String terminalActualizacion;

    // @Basic(optional = false)
    // // @NotNull
    // @Column(name = "VERSION", insertable = false,updatable = false)
    // protected Long version;

    public Date getFechaCreacion() {
	return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
	this.fechaCreacion = fechaCreacion;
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

    public String getUsuarioCreacion() {
	return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
	this.usuarioCreacion = usuarioCreacion;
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

    @PrePersist
    void createdAt() {
	this.fechaCreacion = new Date();    
    }

    @PreUpdate
    void updatedAt() {
	this.fechaActualizacion = new Date();
    }

    /**
     * Establece los datos de auditoria
     * @param usuarioDTO
     */
    public void setDatosAuditoria(UsuarioViewDTO usuarioDTO) {
	if (usuarioDTO != null) {
	    this.usuarioActualizacion = usuarioDTO.getCodigo();
	    this.terminalActualizacion = usuarioDTO.getTerminal();
	    this.usuarioCreacion = usuarioDTO.getCodigo();
	    this.terminalCreacion = usuarioDTO.getTerminal();
	}
    }
    
    /* OSINE_SFS-598 - RSIS 18 - Inicio */
    /**
     * Establece los datos de auditoria
     * @param usuarioDTO
     */
    public void setDatosAuditoria(UsuarioDTO usuarioDTO){
        if(usuarioDTO!=null){
           this.usuarioActualizacion=usuarioDTO.getCodigo();
           this.terminalActualizacion=usuarioDTO.getTerminal();    	   
           this.usuarioCreacion=usuarioDTO.getCodigo();
           this.terminalCreacion=usuarioDTO.getTerminal();       
        }     
    }
    /* OSINE_SFS-598 - RSIS 18 - Fin */
}
