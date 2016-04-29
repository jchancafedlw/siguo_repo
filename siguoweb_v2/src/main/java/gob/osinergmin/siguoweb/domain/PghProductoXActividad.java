/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;


import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_PRODUCTO_X_ACTIVIDAD")
@NamedQueries({
    @NamedQuery(name = "PghProductoXActividad.findAll", query = "SELECT p FROM PghProductoXActividad p"),
    @NamedQuery(name = "PghProductoXActividad.findByActividad", query = "SELECT p FROM PghProductoXActividad p where p.pghProductoXActividadPK.idActividad=:idActividad and p.estado=:estado")})
public class PghProductoXActividad extends Auditoria {
    
    private static final Long serialVersionUID = 1L;
    @EmbeddedId
    protected PghProductoXActividadPK pghProductoXActividadPK;
    
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;

    public PghProductoXActividad() {
    }

    public PghProductoXActividad(PghProductoXActividadPK pghProductoXActividadPK) {
        this.pghProductoXActividadPK = pghProductoXActividadPK;
    }

    public PghProductoXActividad(PghProductoXActividadPK pghProductoXActividadPK, String usuarioCreacion, String terminalCreacion, Date fechaCreacion, String usuarioActualizacion, String terminalActualizacion, Date fechaActualizacion, String estado) {
        this.pghProductoXActividadPK = pghProductoXActividadPK;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
        this.fechaCreacion = fechaCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.terminalActualizacion = terminalActualizacion;
        this.fechaActualizacion = fechaActualizacion;
        this.estado = estado;
    }

    public PghProductoXActividad(Long idActividad, Long idProducto) {
        this.pghProductoXActividadPK = new PghProductoXActividadPK(idActividad, idProducto);
    }

    public PghProductoXActividadPK getPghProductoXActividadPK() {
        return pghProductoXActividadPK;
    }

    public void setPghProductoXActividadPK(PghProductoXActividadPK pghProductoXActividadPK) {
        this.pghProductoXActividadPK = pghProductoXActividadPK;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pghProductoXActividadPK != null ? pghProductoXActividadPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXActividad)) {
            return false;
        }
        PghProductoXActividad other = (PghProductoXActividad) object;
        if ((this.pghProductoXActividadPK == null && other.pghProductoXActividadPK != null) || (this.pghProductoXActividadPK != null && !this.pghProductoXActividadPK.equals(other.pghProductoXActividadPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghProductoXActividad[ pghProductoXActividadPK=" + pghProductoXActividadPK + " ]";
    }
    
}
