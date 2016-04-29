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
public class AudProductoXUnidadSupPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO")
    private String idProducto;

    public AudProductoXUnidadSupPK() {
    }

    public AudProductoXUnidadSupPK(Long idUnidadSupervisada, String idProducto) {
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.idProducto = idProducto;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AudProductoXUnidadSupPK)) {
            return false;
        }
        AudProductoXUnidadSupPK other = (AudProductoXUnidadSupPK) object;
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
        return "gob.osinergmin.siguoweb.domain.AudProductoXUnidadSupPK[ idUnidadSupervisada=" + idUnidadSupervisada + ", idProducto=" + idProducto + " ]";
    }
    
}
