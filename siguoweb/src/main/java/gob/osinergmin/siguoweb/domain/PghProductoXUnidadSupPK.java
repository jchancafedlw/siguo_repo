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
public class PghProductoXUnidadSupPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private Long idUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO", nullable = false)
    private Long idProducto;

    public PghProductoXUnidadSupPK() {
    }

    public PghProductoXUnidadSupPK(Long idUnidadSupervisada, Long idProducto) {
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.idProducto = idProducto;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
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
        hash += (Long) idUnidadSupervisada;
        hash += (Long) idProducto;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXUnidadSupPK)) {
            return false;
        }
        PghProductoXUnidadSupPK other = (PghProductoXUnidadSupPK) object;
        if (this.idUnidadSupervisada != other.idUnidadSupervisada) {
            return false;
        }
        if (this.idProducto != other.idProducto) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghProductoXUnidadSupPK[ idUnidadSupervisada=" + idUnidadSupervisada + ", idProducto=" + idProducto + " ]";
    }
    
}
