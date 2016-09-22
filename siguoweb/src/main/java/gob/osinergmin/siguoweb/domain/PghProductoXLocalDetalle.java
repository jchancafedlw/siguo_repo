/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "PGH_PRODUCTO_X_LOCAL_DETALLE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghProductoXLocalDetalle.findAll", query = "SELECT p FROM PghProductoXLocalDetalle p"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByIdProductoXLocalDetalle", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.idProductoXLocalDetalle = :idProductoXLocalDetalle"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByEstado", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByUsuarioCreacion", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByFechaCreacion", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByTerminalCreacion", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByUsuarioActualizacion", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByFechaActualizacion", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghProductoXLocalDetalle.findByTerminalActualizacion", query = "SELECT p FROM PghProductoXLocalDetalle p WHERE p.terminalActualizacion = :terminalActualizacion")})
public class PghProductoXLocalDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO_X_LOCAL_DETALLE")
    private Long idProductoXLocalDetalle;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private Character estado;
    @Basic(optional = false)
    @Column(name = "USUARIO_CREACION")
    private String usuarioCreacion;
    @Basic(optional = false)
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Basic(optional = false)
    @Column(name = "TERMINAL_CREACION")
    private String terminalCreacion;
    @Column(name = "USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;
    @Column(name = "FECHA_ACTUALIZACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Column(name = "TERMINAL_ACTUALIZACION")
    private String terminalActualizacion;
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiProducto idProducto;
    @JoinColumn(name = "ID_PRODUCTO_X_LOCAL_GLP", referencedColumnName = "ID_PRODUCTO_X_LOCAL_GLP")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghProductoXLocalGlp idProductoXLocalGlp;

    public PghProductoXLocalDetalle() {
    }

    public PghProductoXLocalDetalle(Long idProductoXLocalDetalle) {
        this.idProductoXLocalDetalle = idProductoXLocalDetalle;
    }

    public PghProductoXLocalDetalle(Long idProductoXLocalDetalle, Character estado, String usuarioCreacion, Date fechaCreacion, String terminalCreacion) {
        this.idProductoXLocalDetalle = idProductoXLocalDetalle;
        this.estado = estado;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdProductoXLocalDetalle() {
        return idProductoXLocalDetalle;
    }

    public void setIdProductoXLocalDetalle(Long idProductoXLocalDetalle) {
        this.idProductoXLocalDetalle = idProductoXLocalDetalle;
    }

    public Character getEstado() {
        return estado;
    }

    public void setEstado(Character estado) {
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

    public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }

    public PghProductoXLocalGlp getIdProductoXLocalGlp() {
        return idProductoXLocalGlp;
    }

    public void setIdProductoXLocalGlp(PghProductoXLocalGlp idProductoXLocalGlp) {
        this.idProductoXLocalGlp = idProductoXLocalGlp;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProductoXLocalDetalle != null ? idProductoXLocalDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXLocalDetalle)) {
            return false;
        }
        PghProductoXLocalDetalle other = (PghProductoXLocalDetalle) object;
        if ((this.idProductoXLocalDetalle == null && other.idProductoXLocalDetalle != null) || (this.idProductoXLocalDetalle != null && !this.idProductoXLocalDetalle.equals(other.idProductoXLocalDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghProductoXLocalDetalle[ idProductoXLocalDetalle=" + idProductoXLocalDetalle + " ]";
    }
    
}
