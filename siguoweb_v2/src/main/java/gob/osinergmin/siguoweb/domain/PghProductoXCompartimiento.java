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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_PRODUCTO_X_COMPARTIMIENTO")
@NamedQueries({
	@NamedQuery(name = "PghProductoXCompartimiento.findAll", query = "SELECT p FROM PghProductoXCompartimiento p"),
	@NamedQuery(name = "PghProductoXCompartimiento.findByCompartimiento", query = "SELECT p FROM PghProductoXCompartimiento p where p.pghCompartimiento.idCompartimiento=:idCompartimiento and p.estado=:estado "),
	@NamedQuery(name = "PghProductoXCompartimiento.deleteByCompartimiento", query = "DELETE FROM PghProductoXCompartimiento p where p.pghCompartimiento.idCompartimiento=:idCompartimiento ")})
public class PghProductoXCompartimiento extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @EmbeddedId
    protected PghProductoXCompartimientoPK pghProductoXCompartimientoPK;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @Basic(optional = false)
    @Column(name = "CAPACIDAD", nullable = false)
    private Integer capacidad;
    @JoinColumn(name = "ID_COMPARTIMIENTO", referencedColumnName = "ID_COMPARTIMIENTO", nullable = false, insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private PghCompartimiento pghCompartimiento;

    public PghProductoXCompartimiento() {
    }

    public PghProductoXCompartimiento(PghProductoXCompartimientoPK pghProductoXCompartimientoPK) {
	this.pghProductoXCompartimientoPK = pghProductoXCompartimientoPK;
    }

    public PghProductoXCompartimiento(PghProductoXCompartimientoPK pghProductoXCompartimientoPK, Date fechaActualizacion, Date fechaCreacion,
	    String usuarioCreacion, String usuarioActualizacion, String estado, Integer capacidad, String terminalActualizacion,
	    String terminalCreacion) {
	this.pghProductoXCompartimientoPK = pghProductoXCompartimientoPK;
	this.fechaActualizacion = fechaActualizacion;
	this.fechaCreacion = fechaCreacion;
	this.usuarioCreacion = usuarioCreacion;
	this.usuarioActualizacion = usuarioActualizacion;
	this.estado = estado;
	this.capacidad = capacidad;
	this.terminalActualizacion = terminalActualizacion;
	this.terminalCreacion = terminalCreacion;
    }

    public PghProductoXCompartimiento(Long idCompartimiento, Long idProducto) {
	this.pghProductoXCompartimientoPK = new PghProductoXCompartimientoPK(idCompartimiento, idProducto);
    }

    public PghProductoXCompartimientoPK getPghProductoXCompartimientoPK() {
	return pghProductoXCompartimientoPK;
    }

    public void setPghProductoXCompartimientoPK(PghProductoXCompartimientoPK pghProductoXCompartimientoPK) {
	this.pghProductoXCompartimientoPK = pghProductoXCompartimientoPK;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public Integer getCapacidad() {
	return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
	this.capacidad = capacidad;
    }

    public PghCompartimiento getPghCompartimiento() {
	return pghCompartimiento;
    }

    public void setPghCompartimiento(PghCompartimiento pghCompartimiento) {
	this.pghCompartimiento = pghCompartimiento;
    }

    @Override
    public int hashCode() {
	int hash = 0;
	hash += (pghProductoXCompartimientoPK != null ? pghProductoXCompartimientoPK.hashCode() : 0);
	return hash;
    }

    @Override
    public boolean equals(Object object) {
	// TODO: Warning - this method won't work in the case the id fields are not set
	if (!(object instanceof PghProductoXCompartimiento)) {
	    return false;
	}
	PghProductoXCompartimiento other = (PghProductoXCompartimiento) object;
	if ((this.pghProductoXCompartimientoPK == null && other.pghProductoXCompartimientoPK != null)
		|| (this.pghProductoXCompartimientoPK != null && !this.pghProductoXCompartimientoPK.equals(other.pghProductoXCompartimientoPK))) {
	    return false;
	}
	return true;
    }

    @Override
    public String toString() {
	return "gob.osinergming.siguoweb.domain.PghProductoXCompartimiento[ pghProductoXCompartimientoPK=" + pghProductoXCompartimientoPK + " ]";
    }

}
