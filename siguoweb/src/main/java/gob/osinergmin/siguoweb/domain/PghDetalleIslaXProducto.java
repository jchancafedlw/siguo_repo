/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.util.Date;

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
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jorojasb
 * modifique cristian 29-08
 */
@Entity
@Table(name = "PGH_DETALLE_ISLA_X_PRODUCTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghDetalleIslaXProducto.findAll", query = "SELECT p FROM PghDetalleIslaXProducto p"),
    @NamedQuery(name = "PghDetalleIslaXProducto.findByIdDetalleProductoxIdIsla", query = "SELECT po FROM PghDetalleIslaXProducto po LEFT JOIN po.idDetalleIsla p WHERE p.estado='1' and po.idDetalleIsla.idDetalleIsla in (select p.idDetalleIsla from PghDetalleIsla p where p.idIsla.idIsla=:idIsla)  and po.estado='1' order by po.idDetalleIsla, po.idLado.descripcion,po.idProducto.nombreCorto"),    
    @NamedQuery(name = "PghDetalleIslaXProducto.findByIdCantidadProductosAsocidadoxIdDetalleLado", query = "SELECT po FROM PghDetalleIslaXProducto po WHERE po.estado='1' and po.idDetalleIsla.idDetalleIsla=:idDetalleIsla and po.idLado.idMaestroColumna=:idLado order by po.idDetalleIsla"),
    @NamedQuery(name = "PghDetalleIslaXProducto.findByIdDetalleProductoxIdDetalleIsla", query = "SELECT p FROM PghDetalleIslaXProducto p WHERE p.idDetalleIsla.idDetalleIsla = :idDetalle and p.estado='1' order by p.idLado.descripcion , p.idProducto.nombreCorto "),
    @NamedQuery(name = "PghDetalleIslaXProducto.findByIdDetalleIslaXProducto", query = "SELECT p FROM PghDetalleIslaXProducto p WHERE p.idDetalleIslaXProducto = :idDetalleIslaXProducto"),
    @NamedQuery(name = "PghDetalleIslaXProducto.findByEstado", query = "SELECT p FROM PghDetalleIslaXProducto p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghDetalleIslaXProducto.findByIdLado", query = "SELECT p FROM PghDetalleIslaXProducto p WHERE p.idLado = :idLado")})
public class PghDetalleIslaXProducto extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_DETALLE_ISLA_X_PRODUCTO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_DETALLE_ISLA_X_PROD_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idDetalleIslaXProducto;
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_LADO")
    @ManyToOne(fetch=FetchType.LAZY)
    private MdiMaestroColumna idLado;
    @JoinColumn(name = "ID_PRODUCTO" , referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiProducto idProducto;
    @JoinColumn(name = "ID_DETALLE_ISLA", referencedColumnName = "ID_DETALLE_ISLA")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghDetalleIsla idDetalleIsla;
    @Column(name = "CA_VALOR_INICIAL_TOT_VENTAS", nullable = true)
    private BigDecimal valorInicialTotalizadorVentas;
    @Column(name = "CA_VALOR_ACTUAL_TOT_VENTAS", nullable = true)
    private BigDecimal valorActualTotalizadorVentas;
    @JoinColumn(name = "ID_COMPARTIMIENTO_MANGUERA", referencedColumnName = "ID_COMPARTIMIENTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghCompartimiento idCompartimientoManguera;
    
    public PghDetalleIslaXProducto() {
    }

    public PghDetalleIslaXProducto(Long idDetalleIslaXProducto) {
        this.idDetalleIslaXProducto = idDetalleIslaXProducto;
    }

    public PghDetalleIslaXProducto(Long idDetalleIslaXProducto, Date fechaCreacion, String terminalCreacion, String usuarioCreacion) {
        this.idDetalleIslaXProducto = idDetalleIslaXProducto;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.usuarioCreacion = usuarioCreacion;
    }

    public Long getIdDetalleIslaXProducto() {
        return idDetalleIslaXProducto;
    }

    public void setIdDetalleIslaXProducto(Long idDetalleIslaXProducto) {
        this.idDetalleIslaXProducto = idDetalleIslaXProducto;
    }

   public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MdiMaestroColumna getIdLado() {
		return idLado;
	}

	public void setIdLado(MdiMaestroColumna idLado) {
		this.idLado = idLado;
	}

	public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }

    public PghDetalleIsla getIdDetalleIsla() {
        return idDetalleIsla;
    }

    public void setIdDetalleIsla(PghDetalleIsla idDetalleIsla) {
        this.idDetalleIsla = idDetalleIsla;
    }

    public BigDecimal getValorInicialTotalizadorVentas() {
		return valorInicialTotalizadorVentas;
	}

	public void setValorInicialTotalizadorVentas(
			BigDecimal valorInicialTotalizadorVentas) {
		this.valorInicialTotalizadorVentas = valorInicialTotalizadorVentas;
	}

	public BigDecimal getValorActualTotalizadorVentas() {
		return valorActualTotalizadorVentas;
	}

	public void setValorActualTotalizadorVentas(
			BigDecimal valorActualTotalizadorVentas) {
		this.valorActualTotalizadorVentas = valorActualTotalizadorVentas;
	}

	public PghCompartimiento getIdCompartimientoManguera() {
		return idCompartimientoManguera;
	}

	public void setIdCompartimientoManguera(
			PghCompartimiento idCompartimientoManguera) {
		this.idCompartimientoManguera = idCompartimientoManguera;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleIslaXProducto != null ? idDetalleIslaXProducto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghDetalleIslaXProducto)) {
            return false;
        }
        PghDetalleIslaXProducto other = (PghDetalleIslaXProducto) object;
        if ((this.idDetalleIslaXProducto == null && other.idDetalleIslaXProducto != null) || (this.idDetalleIslaXProducto != null && !this.idDetalleIslaXProducto.equals(other.idDetalleIslaXProducto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghDetalleIslaXProducto[ idDetalleIslaXProducto=" + idDetalleIslaXProducto + " ]";
    }
    
}
