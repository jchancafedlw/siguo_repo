/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cgonzalezt
 */
@Entity
@Table(name = "PGH_DETALLE_ISLA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghDetalleIsla.findAll", query = "SELECT p FROM PghDetalleIsla p"),
    @NamedQuery(name = "PghDetalleIsla.findByIdDetallexIdIsla", query = "SELECT p FROM PghDetalleIsla p WHERE p.idIsla.idIsla = :idIsla and p.estado='1' order by p.idDetalleIsla"),
    @NamedQuery(name = "PghDetalleIsla.findByIdDetalleIsla", query = "SELECT p FROM PghDetalleIsla p WHERE p.idDetalleIsla = :idDetalleIsla and p.estado='1'"),
    @NamedQuery(name = "PghDetalleIsla.findByNroManguerasLado1", query = "SELECT p FROM PghDetalleIsla p WHERE p.nroManguerasLado1 = :nroManguerasLado1"),
    @NamedQuery(name = "PghDetalleIsla.findByUsuarioCreacion", query = "SELECT p FROM PghDetalleIsla p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghDetalleIsla.findByFechaCreacion", query = "SELECT p FROM PghDetalleIsla p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghDetalleIsla.findByTerminalCreacion", query = "SELECT p FROM PghDetalleIsla p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghDetalleIsla.findByUsuarioActualizacion", query = "SELECT p FROM PghDetalleIsla p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghDetalleIsla.findByFechaActualizacion", query = "SELECT p FROM PghDetalleIsla p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghDetalleIsla.findByTerminalActualizacion", query = "SELECT p FROM PghDetalleIsla p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghDetalleIsla.findByEstado", query = "SELECT p FROM PghDetalleIsla p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghDetalleIsla.findByNumero", query = "SELECT p FROM PghDetalleIsla p WHERE p.numero = :numero"),
    @NamedQuery(name = "PghDetalleIsla.findByTipoDespacho", query = "SELECT p FROM PghDetalleIsla p WHERE p.tipoDespacho = :tipoDespacho"),
    @NamedQuery(name = "PghDetalleIsla.findByEstadoElectrico", query = "SELECT p FROM PghDetalleIsla p WHERE p.estadoElectrico = :estadoElectrico"),
    @NamedQuery(name = "PghDetalleIsla.findByEstadoMecanico", query = "SELECT p FROM PghDetalleIsla p WHERE p.estadoMecanico = :estadoMecanico"),
    @NamedQuery(name = "PghDetalleIsla.findByNroManguerasLado2", query = "SELECT p FROM PghDetalleIsla p WHERE p.nroManguerasLado2 = :nroManguerasLado2"),
    @NamedQuery(name = "PghDetalleIsla.findCantidadTipoDespachoActivos", 
    query = "SELECT p FROM PghDetalleIsla p "+ 
    "WHERE p.tipoDespacho.idMaestroColumna = :idtipodespacho "+
    "and p.idIsla.idIsla = :idisla "+
    "and p.estado='1'"
    		)	
    
})

public class PghDetalleIsla extends Auditoria {
	private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_DETALLE_ISLA")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_DETALLE_ISLA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idDetalleIsla;
    
    @Column(name = "NRO_MANGUERAS_LADO_1")
    private Long nroManguerasLado1;
  
    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    
    @Column(name = "NUMERO")
    private Long numero;
    
    @JoinColumn(name = "TIPO_DESPACHO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna tipoDespacho;
    
    @Column(name = "ESTADO_ELECTRICO")
    private String estadoElectrico;
    
    @Column(name = "ESTADO_MECANICO")
    private String estadoMecanico;
    
    @Column(name = "NRO_MANGUERAS_LADO_2")
    private Long nroManguerasLado2;
    
    @OneToMany(mappedBy = "idDetalleIsla", fetch = FetchType.LAZY)
    private List<PghDetalleIslaXProducto> pghDetalleIslaXProductoList;
    
    @JoinColumn(name = "ID_ISLA", referencedColumnName = "ID_ISLA")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghIsla idIsla;

    @Column(name = "DE_MARCA")
    private String marca;
    
    @Column(name = "DE_MODELO")
    private String modelo;
    
    @Column(name = "DE_SERIE")
    private String serie;
    
    public PghDetalleIsla() {
    }

    public PghDetalleIsla(Long idDetalleIsla) {
        this.idDetalleIsla = idDetalleIsla;
    }

    public PghDetalleIsla(Long idDetalleIsla, String estado) {
        this.idDetalleIsla = idDetalleIsla;
        this.estado = estado;
    }

    public Long getIdDetalleIsla() {
        return idDetalleIsla;
    }

    public void setIdDetalleIsla(Long idDetalleIsla) {
        this.idDetalleIsla = idDetalleIsla;
    }

    public Long getNroManguerasLado1() {
        return nroManguerasLado1;
    }

    public void setNroManguerasLado1(Long nroManguerasLado1) {
        this.nroManguerasLado1 = nroManguerasLado1;
    }

    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getNumero() {
        return numero;
    }

    public void setNumero(Long numero) {
        this.numero = numero;
    }

    public MdiMaestroColumna getTipoDespacho() {
        return tipoDespacho;
    }

    public void setTipoDespacho(MdiMaestroColumna tipoDespacho) {
        this.tipoDespacho = tipoDespacho;
    }

    public String getEstadoElectrico() {
        return estadoElectrico;
    }

    public void setEstadoElectrico(String estadoElectrico) {
        this.estadoElectrico = estadoElectrico;
    }

    public String getEstadoMecanico() {
        return estadoMecanico;
    }

    public void setEstadoMecanico(String estadoMecanico) {
        this.estadoMecanico = estadoMecanico;
    }

    public Long getNroManguerasLado2() {
        return nroManguerasLado2;
    }

    public void setNroManguerasLado2(Long nroManguerasLado2) {
        this.nroManguerasLado2 = nroManguerasLado2;
    }

    public PghIsla getIdIsla() {
        return idIsla;
    }

    public void setIdIsla(PghIsla idIsla) {
        this.idIsla = idIsla;
    }

    public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleIsla != null ? idDetalleIsla.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghDetalleIsla)) {
            return false;
        }
        PghDetalleIsla other = (PghDetalleIsla) object;
        if ((this.idDetalleIsla == null && other.idDetalleIsla != null) || (this.idDetalleIsla != null && !this.idDetalleIsla.equals(other.idDetalleIsla))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "prueba.PghDetalleIsla[ idDetalleIsla=" + idDetalleIsla + " ]";
    }
    
}
