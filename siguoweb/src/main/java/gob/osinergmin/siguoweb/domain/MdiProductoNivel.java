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
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "MDI_PRODUCTO_NIVEL")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiProductoNivel.findAll", query = "SELECT m FROM MdiProductoNivel m"),
    @NamedQuery(name = "MdiProductoNivel.findByIdProducto", query = "SELECT m FROM MdiProductoNivel m WHERE m.mdiProductoNivelPK.idProducto = :idProducto"),
    @NamedQuery(name = "MdiProductoNivel.findByNivel", query = "SELECT m FROM MdiProductoNivel m WHERE m.mdiProductoNivelPK.nivel = :nivel"),
    @NamedQuery(name = "MdiProductoNivel.findByNombre", query = "SELECT m FROM MdiProductoNivel m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MdiProductoNivel.findByDescripcion", query = "SELECT m FROM MdiProductoNivel m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "MdiProductoNivel.findByFechaCreacion", query = "SELECT m FROM MdiProductoNivel m WHERE m.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "MdiProductoNivel.findByUsuarioCreacion", query = "SELECT m FROM MdiProductoNivel m WHERE m.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "MdiProductoNivel.findByTerminalCreacion", query = "SELECT m FROM MdiProductoNivel m WHERE m.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "MdiProductoNivel.findByFechaActualizacion", query = "SELECT m FROM MdiProductoNivel m WHERE m.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "MdiProductoNivel.findByUsuarioActualizacion", query = "SELECT m FROM MdiProductoNivel m WHERE m.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "MdiProductoNivel.findByTerminalActualizacion", query = "SELECT m FROM MdiProductoNivel m WHERE m.terminalActualizacion = :terminalActualizacion")})
public class MdiProductoNivel implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected MdiProductoNivelPK mdiProductoNivelPK;
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Basic(optional = false)
    @Column(name = "USUARIO_CREACION")
    private String usuarioCreacion;
    @Basic(optional = false)
    @Column(name = "TERMINAL_CREACION")
    private String terminalCreacion;
    @Column(name = "FECHA_ACTUALIZACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Column(name = "USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;
    @Column(name = "TERMINAL_ACTUALIZACION")
    private String terminalActualizacion;
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiProducto mdiProducto;

    public MdiProductoNivel() {
    }

    public MdiProductoNivel(MdiProductoNivelPK mdiProductoNivelPK) {
        this.mdiProductoNivelPK = mdiProductoNivelPK;
    }

    public MdiProductoNivel(MdiProductoNivelPK mdiProductoNivelPK, String nombre, String descripcion, Date fechaCreacion, String usuarioCreacion, String terminalCreacion) {
        this.mdiProductoNivelPK = mdiProductoNivelPK;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
    }

    public MdiProductoNivel(long idProducto, int nivel) {
        this.mdiProductoNivelPK = new MdiProductoNivelPK(idProducto, nivel);
    }

    public MdiProductoNivelPK getMdiProductoNivelPK() {
        return mdiProductoNivelPK;
    }

    public void setMdiProductoNivelPK(MdiProductoNivelPK mdiProductoNivelPK) {
        this.mdiProductoNivelPK = mdiProductoNivelPK;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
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

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public MdiProducto getMdiProducto() {
        return mdiProducto;
    }

    public void setMdiProducto(MdiProducto mdiProducto) {
        this.mdiProducto = mdiProducto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (mdiProductoNivelPK != null ? mdiProductoNivelPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiProductoNivel)) {
            return false;
        }
        MdiProductoNivel other = (MdiProductoNivel) object;
        if ((this.mdiProductoNivelPK == null && other.mdiProductoNivelPK != null) || (this.mdiProductoNivelPK != null && !this.mdiProductoNivelPK.equals(other.mdiProductoNivelPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiProductoNivel[ mdiProductoNivelPK=" + mdiProductoNivelPK + " ]";
    }
    
}
