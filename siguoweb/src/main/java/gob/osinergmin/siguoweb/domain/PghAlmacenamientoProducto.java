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
@Table(name = "PGH_ALMACENAMIENTO_PRODUCTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghAlmacenamientoProducto.findAll", query = "SELECT p FROM PghAlmacenamientoProducto p"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByIdAlmacenamientoProducto", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.idAlmacenamientoProducto = :idAlmacenamientoProducto"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByCantidad", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.cantidad = :cantidad"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByUsuarioCreacion", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByFechaCreacion", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByTerminalCreacion", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByUsuarioActualizacion", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByFechaActualizacion", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByTerminalActualizacion", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghAlmacenamientoProducto.findByEstado", query = "SELECT p FROM PghAlmacenamientoProducto p WHERE p.estado = :estado")})
public class PghAlmacenamientoProducto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_ALMACENAMIENTO_PRODUCTO")
    private Long idAlmacenamientoProducto;
    @Column(name = "CANTIDAD")
    private Short cantidad;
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
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private Character estado;
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiProducto idProducto;
    @JoinColumn(name = "ID_ALMACENAMIENTO", referencedColumnName = "ID_ALMACENAMIENTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghAlmacenamiento idAlmacenamiento;

    public PghAlmacenamientoProducto() {
    }

    public PghAlmacenamientoProducto(Long idAlmacenamientoProducto) {
        this.idAlmacenamientoProducto = idAlmacenamientoProducto;
    }

    public PghAlmacenamientoProducto(Long idAlmacenamientoProducto, String usuarioCreacion, Date fechaCreacion, String terminalCreacion, Character estado) {
        this.idAlmacenamientoProducto = idAlmacenamientoProducto;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.estado = estado;
    }

    public Long getIdAlmacenamientoProducto() {
        return idAlmacenamientoProducto;
    }

    public void setIdAlmacenamientoProducto(Long idAlmacenamientoProducto) {
        this.idAlmacenamientoProducto = idAlmacenamientoProducto;
    }

    public Short getCantidad() {
        return cantidad;
    }

    public void setCantidad(Short cantidad) {
        this.cantidad = cantidad;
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

    public Character getEstado() {
        return estado;
    }

    public void setEstado(Character estado) {
        this.estado = estado;
    }

    public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }

    public PghAlmacenamiento getIdAlmacenamiento() {
        return idAlmacenamiento;
    }

    public void setIdAlmacenamiento(PghAlmacenamiento idAlmacenamiento) {
        this.idAlmacenamiento = idAlmacenamiento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAlmacenamientoProducto != null ? idAlmacenamientoProducto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghAlmacenamientoProducto)) {
            return false;
        }
        PghAlmacenamientoProducto other = (PghAlmacenamientoProducto) object;
        if ((this.idAlmacenamientoProducto == null && other.idAlmacenamientoProducto != null) || (this.idAlmacenamientoProducto != null && !this.idAlmacenamientoProducto.equals(other.idAlmacenamientoProducto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghAlmacenamientoProducto[ idAlmacenamientoProducto=" + idAlmacenamientoProducto + " ]";
    }
    
}
