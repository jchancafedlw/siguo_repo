/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_PRODUCTO_X_COMPARTIMIENTO")

@XmlRootElement

@NamedQueries({
	@NamedQuery(name = "PghProductoXCompartimiento.findAll", query = "SELECT p FROM PghProductoXCompartimiento p"),
	//@NamedQuery(name = "PghProductoXCompartimiento.findByCompartimiento", query = "SELECT p FROM PghProductoXCompartimiento p where p.pghCompartimiento.idCompartimiento=:idCompartimiento and p.estado=:estado "),
	//@NamedQuery(name = "PghProductoXCompartimiento.deleteByCompartimiento", query = "DELETE FROM PghProductoXCompartimiento p where p.pghCompartimiento.idCompartimiento=:idCompartimiento "),
	@NamedQuery(name = "PghProductoXCompartimiento.findByCompartimientoProducto", query = "SELECT p FROM PghProductoXCompartimiento p where p.idCompartimiento.idCompartimiento=:idCompartimiento and p.estado = '1' ")})
public class PghProductoXCompartimiento extends Auditoria {
	
	private static final long serialVersionUID = 1L;
    
	@Id
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO_X_COMPARTIMIENTO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_PROD_X_COMPARTIMIENTO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idProductoXCompartimiento;
	@Column(name = "CAPACIDAD")
    private Integer capacidad;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    // REQF-002 - Inicio
    @Column(name = "ID_TIPO_ESTADO")
    private Long idTipoEstado;
    // REQF-002 - Fin
    @JoinColumn(name = "ID_COMPARTIMIENTO", referencedColumnName = "ID_COMPARTIMIENTO")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PghCompartimiento idCompartimiento;
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiProducto idProducto;

    public PghProductoXCompartimiento() {
    }

    public PghProductoXCompartimiento(Long idProductoXCompartimiento) {
        this.idProductoXCompartimiento = idProductoXCompartimiento;
    }

    public PghProductoXCompartimiento(Long idProductoXCompartimiento,  String estado) {
        this.idProductoXCompartimiento = idProductoXCompartimiento;
        this.estado = estado;
    }
    
    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    // REQF-002 - BITMINDS - Inicio
    public Long getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(Long idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}
    // REQF-002 - BITMINDS - Fin
	public Long getIdProductoXCompartimiento() {
        return idProductoXCompartimiento;
    }

    public void setIdProductoXCompartimiento(Long idProductoXCompartimiento) {
        this.idProductoXCompartimiento = idProductoXCompartimiento;
    }

    public PghCompartimiento getIdCompartimiento() {
        return idCompartimiento;
    }

    public void setIdCompartimiento(PghCompartimiento idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProductoXCompartimiento != null ? idProductoXCompartimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXCompartimiento)) {
            return false;
        }
        PghProductoXCompartimiento other = (PghProductoXCompartimiento) object;
        if ((this.idProductoXCompartimiento == null && other.idProductoXCompartimiento != null) || (this.idProductoXCompartimiento != null && !this.idProductoXCompartimiento.equals(other.idProductoXCompartimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghProductoXCompartimiento[ idProductoXCompartimiento=" + idProductoXCompartimiento + " ]";
    }

}
