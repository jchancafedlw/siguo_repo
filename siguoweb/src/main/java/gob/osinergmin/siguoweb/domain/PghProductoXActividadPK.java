/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author lchancayauri
 */
@Embeddable
public class PghProductoXActividadPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "ID_ACTIVIDAD", nullable = false)
    private Long idActividad;
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO", nullable = false)
    private Long idProducto;

    public PghProductoXActividadPK() {
    }

    public PghProductoXActividadPK(Long idActividad, Long idProducto) {
        this.idActividad = idActividad;
        this.idProducto = idProducto;
    }

    public Long getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (Long) idActividad;
        hash += (Long) idProducto;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXActividadPK)) {
            return false;
        }
        PghProductoXActividadPK other = (PghProductoXActividadPK) object;
        if (this.idActividad != other.idActividad) {
            return false;
        }
        if (this.idProducto != other.idProducto) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghProductoXActividadPK[ idActividad=" + idActividad + ", idProducto=" + idProducto + " ]";
    }
    
}
