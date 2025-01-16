package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import gob.osinergmin.siguoweb.util.Constantes;

@Entity
@Table(name = "PGH_PRODUCTO_COMPAR_TEMP")
@NamedQueries({
	@NamedQuery(name = "PghProductoXCompartimientoTemp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghProductoXCompartimientoTemp p "),
	@NamedQuery(name = "PghProductoXCompartimientoTemp.findUltimoByIdProductoCompartimiento", query = "select p from PghProductoXCompartimientoTemp p where p.idProductoXCompartimiento = :idProductoXCompartimiento and p.flagUltimaVersion = :flagUltimaVersion"),
	@NamedQuery(name = "PghProductoXCompartimientoTemp.findUltimoByIdCompartimientoItem", query = "select a from PghProductoXCompartimientoTemp a where a.idCompartimientoItem = :idCompartimientoItem and a.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' and a.flagUltimaVersion = '" + Constantes.FLAG_ULTIMA_VERSION + "'"),
	@NamedQuery(name = "PghProductoXCompartimientoTemp.findByCompartimientoProducto", query = "SELECT p FROM PghProductoXCompartimientoTemp p where p.idCompartimientoItem.idItem =:idCompartimientoItem and p.estado = '1' "),

})
public class PghProductoXCompartimientoTemp extends Auditoria {
	
	private static final long serialVersionUID = 1L;
	
	@Id
    @Column(name = "ID_ITEM", nullable=false)
    private Long idItem;
    
    @Column(name = "ID_PRODUCTO_X_COMPARTIMIENTO")
    private Long idProductoXCompartimiento;
	
	@Column(name = "CAPACIDAD")
    private BigDecimal capacidad;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "ID_TIPO_ESTADO")
    private Long idTipoEstado;

    @JoinColumn(name = "ID_COMPARTIMIENTO", referencedColumnName = "ID_COMPARTIMIENTO")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PghCompartimiento idCompartimiento;
    
    @Column(name = "ID_COMPARTIMIENTO_ITEM")
    private Long idCompartimientoItem;
    
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiProducto idProducto;
    
    @Column(name = "ID_EVENTO")
    private Long idEvento;
    
    @Column(name = "FLAGFINALIZADO")
    private String flagFinalizado;
    
    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;
    
    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;  
    
    public BigDecimal getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(BigDecimal capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(Long idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}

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

    public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdCompartimientoItem() {
		return idCompartimientoItem;
	}

	public void setIdCompartimientoItem(Long pghCompartimientoHermTemp) {
		this.idCompartimientoItem = pghCompartimientoHermTemp;
	}

	public Long getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}

	public String getFlagFinalizado() {
		return flagFinalizado;
	}

	public void setFlagFinalizado(String flagFinalizado) {
		this.flagFinalizado = flagFinalizado;
	}

	public String getFlagUltimaVersion() {
		return flagUltimaVersion;
	}

	public void setFlagUltimaVersion(String flagUltimaVersion) {
		this.flagUltimaVersion = flagUltimaVersion;
	}

	public String getFlagSincronizado() {
		return flagSincronizado;
	}

	public void setFlagSincronizado(String flagSincronizado) {
		this.flagSincronizado = flagSincronizado;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idItem != null ? idItem.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghProductoXCompartimientoTemp)) {
            return false;
        }
        PghProductoXCompartimientoTemp other = (PghProductoXCompartimientoTemp) object;
        if ((this.idItem == null && other.idItem != null) || (this.idItem != null && !this.idItem.equals(other.idItem))) {
            return false;
        }
        return true;
    }

}
