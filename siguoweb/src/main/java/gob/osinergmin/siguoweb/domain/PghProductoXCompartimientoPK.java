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
public class PghProductoXCompartimientoPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	@Basic(optional = false)
    @Column(name = "ID_COMPARTIMIENTO", nullable = false)
	private Long idCompartimiento;
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO", nullable = false)
    private Long idProducto;

    public PghProductoXCompartimientoPK() {
    }

    public PghProductoXCompartimientoPK(Long idCompartimiento, Long idProducto) {
        this.idCompartimiento = idCompartimiento;
        this.idProducto = idProducto;
    }

    public Long getIdCompartimiento() {
        return idCompartimiento;
    }

    public void setIdCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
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
        hash += (Long) idCompartimiento;
        hash += (Long) idProducto;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXCompartimientoPK)) {
            return false;
        }
        PghProductoXCompartimientoPK other = (PghProductoXCompartimientoPK) object;
        if (this.idCompartimiento != other.idCompartimiento) {
            return false;
        }
        if (this.idProducto != other.idProducto) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghProductoXCompartimientoPK[ idCompartimiento=" + idCompartimiento + ", idProducto=" + idProducto + " ]";
    }
    
}
