/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_PRODUCTO_X_UNIDAD_SUP")
@NamedQueries({
	@NamedQuery(name = "PghProductoXUnidadSup.findAll", query = "SELECT p FROM PghProductoXUnidadSup p") })
public class PghProductoXUnidadSup implements Serializable {

    private static final Long serialVersionUID = 1L;
    @EmbeddedId
    protected PghProductoXUnidadSupPK pghProductoXUnidadSupPK;
    @Basic(optional = false)
    @Column(name = "FECHA_ACTUALIZACION", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Basic(optional = false)
    @Column(name = "FECHA_CREACION", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Basic(optional = false)
    @Column(name = "USUARIO_CREACION", nullable = false, length = 38)
    private String usuarioCreacion;
    @Basic(optional = false)
    @Column(name = "USUARIO_ACTUALIZACION", nullable = false, length = 38)
    private String usuarioActualizacion;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @Basic(optional = false)
    @Column(name = "TERMINAL_CREACION", nullable = false, length = 38)
    private String terminalCreacion;
    @Basic(optional = false)
    @Column(name = "TERMINAL_ACTUALIZACION", nullable = false, length = 38)
    private String terminalActualizacion;

    public PghProductoXUnidadSup() {
    }

    public PghProductoXUnidadSup(PghProductoXUnidadSupPK pghProductoXUnidadSupPK) {
        this.pghProductoXUnidadSupPK = pghProductoXUnidadSupPK;
    }

    public PghProductoXUnidadSup(PghProductoXUnidadSupPK pghProductoXUnidadSupPK, Date fechaActualizacion, Date fechaCreacion, String usuarioCreacion, String usuarioActualizacion, String estado, String terminalCreacion, String terminalActualizacion) {
        this.pghProductoXUnidadSupPK = pghProductoXUnidadSupPK;
        this.fechaActualizacion = fechaActualizacion;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
        this.terminalActualizacion = terminalActualizacion;
    }
    
    public void setDatosAuditoria(UsuarioViewDTO usuarioDTO) {
	if (usuarioDTO != null) {
	    this.usuarioActualizacion = usuarioDTO.getCodigo();
	    this.terminalActualizacion = usuarioDTO.getTerminal();
	    this.usuarioCreacion = usuarioDTO.getCodigo();
	    this.terminalCreacion = usuarioDTO.getTerminal();
	}
    }

    public PghProductoXUnidadSup(Long idUnidadSupervisada, Long idProducto) {
        this.pghProductoXUnidadSupPK = new PghProductoXUnidadSupPK(idUnidadSupervisada, idProducto);
    }

    public PghProductoXUnidadSupPK getPghProductoXUnidadSupPK() {
        return pghProductoXUnidadSupPK;
    }

    public void setPghProductoXUnidadSupPK(PghProductoXUnidadSupPK pghProductoXUnidadSupPK) {
        this.pghProductoXUnidadSupPK = pghProductoXUnidadSupPK;
    }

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

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pghProductoXUnidadSupPK != null ? pghProductoXUnidadSupPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXUnidadSup)) {
            return false;
        }
        PghProductoXUnidadSup other = (PghProductoXUnidadSup) object;
        if ((this.pghProductoXUnidadSupPK == null && other.pghProductoXUnidadSupPK != null) || (this.pghProductoXUnidadSupPK != null && !this.pghProductoXUnidadSupPK.equals(other.pghProductoXUnidadSupPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghProductoXUnidadSup[ pghProductoXUnidadSupPK=" + pghProductoXUnidadSupPK + " ]";
    }

}
