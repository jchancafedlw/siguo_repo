/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "PGH_PRODUCTO_X_LOCAL_GLP")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghProductoXLocalGlp.findAll", query = "SELECT p FROM PghProductoXLocalGlp p"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByIdProductoXLocalGlp", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.idProductoXLocalGlp = :idProductoXLocalGlp"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByTipoProducto", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.tipoProducto = :tipoProducto"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByCantidad", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.cantidad = :cantidad"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByEstado", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByUsuarioCreacion", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByFechaCreacion", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByTerminalCreacion", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByUsuarioActualizacion", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByFechaActualizacion", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghProductoXLocalGlp.findByTerminalActualizacion", query = "SELECT p FROM PghProductoXLocalGlp p WHERE p.terminalActualizacion = :terminalActualizacion")})
public class PghProductoXLocalGlp implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO_X_LOCAL_GLP")
    private Long idProductoXLocalGlp;
    @Column(name = "TIPO_PRODUCTO")
    private Long tipoProducto;
    @Column(name = "CANTIDAD")
    private Long cantidad;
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
    @OneToMany(mappedBy = "idProductoXLocalGlp", fetch = FetchType.LAZY)
    private List<PghProductoXLocalDetalle> pghProductoXLocalDetalleList;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;

    public PghProductoXLocalGlp() {
    }

    public PghProductoXLocalGlp(Long idProductoXLocalGlp) {
        this.idProductoXLocalGlp = idProductoXLocalGlp;
    }

    public PghProductoXLocalGlp(Long idProductoXLocalGlp, Character estado, String usuarioCreacion, Date fechaCreacion, String terminalCreacion) {
        this.idProductoXLocalGlp = idProductoXLocalGlp;
        this.estado = estado;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdProductoXLocalGlp() {
        return idProductoXLocalGlp;
    }

    public void setIdProductoXLocalGlp(Long idProductoXLocalGlp) {
        this.idProductoXLocalGlp = idProductoXLocalGlp;
    }

    public Long getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(Long tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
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

    @XmlTransient
    public List<PghProductoXLocalDetalle> getPghProductoXLocalDetalleList() {
        return pghProductoXLocalDetalleList;
    }

    public void setPghProductoXLocalDetalleList(List<PghProductoXLocalDetalle> pghProductoXLocalDetalleList) {
        this.pghProductoXLocalDetalleList = pghProductoXLocalDetalleList;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProductoXLocalGlp != null ? idProductoXLocalGlp.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXLocalGlp)) {
            return false;
        }
        PghProductoXLocalGlp other = (PghProductoXLocalGlp) object;
        if ((this.idProductoXLocalGlp == null && other.idProductoXLocalGlp != null) || (this.idProductoXLocalGlp != null && !this.idProductoXLocalGlp.equals(other.idProductoXLocalGlp))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghProductoXLocalGlp[ idProductoXLocalGlp=" + idProductoXLocalGlp + " ]";
    }
    
}
