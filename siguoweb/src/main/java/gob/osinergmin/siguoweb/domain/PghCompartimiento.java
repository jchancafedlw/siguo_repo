/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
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

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_COMPARTIMIENTO")
@NamedQueries({
    @NamedQuery(name = "PghCompartimiento.findAll", query = "SELECT p FROM PghCompartimiento p"),
    @NamedQuery(name = "PghCompartimiento.findByUnidad", query = "SELECT p FROM PghCompartimiento p " +
    																		  //" p.pghProductoXCompartimientoList pcl " +
    																		  " where " +
    																		  " p.idAlmacenamiento.idAlmacenamiento=:idAlmacenamiento and " +
    																		  " p.estado=:estado " +
    																		  " order by p.fechaCreacion")
    })
public class PghCompartimiento extends Auditoria {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_COMPARTIMIENTO", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_COMPARTIMIENTO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCompartimiento;
    @Basic(optional = false)
    @Column(name = "NUMERO", nullable = false)
    private BigInteger numero;
    @Basic(optional = false)
    @Column(name = "EXCLUSIVO", length = 1)
    private String exclusivo;
    @Column(name = "SISTEMA_REC_VAPORES", length = 1)
    private String sistemaRecVapores;             
	@Basic(optional = false)
    @Column(name = "CAPACIDAD", nullable = false)
    private BigDecimal capacidad;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @Basic(optional = false)
    @Column(name = "POSICION", nullable = false)
    private Long posicion;
    @JoinColumn(name = "ID_ALMACENAMIENTO", referencedColumnName = "ID_ALMACENAMIENTO", nullable = false)
    //@ManyToOne(optional = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PghAlmacenamiento idAlmacenamiento;
    //@OneToMany(cascade = CascadeType.ALL, mappedBy = "pghCompartimiento")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCompartimiento" , fetch = FetchType.LAZY)
    private List<PghProductoXCompartimiento> pghProductoXCompartimientoList;
    /* OSINE_SFS-598 - RSIS 26 - Inicio */
    @JoinColumn(name = "ID_UNID_MEDI_COMPARTIMIENTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadMedida idUnidMediCompartimiento;
    // REQF-002 - BITMINDS - Inicio
    @JoinColumn(name = "ID_TIPO_ESTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoEstado;
    // REQF-002 - BITMINDS - Fin
    
    public MdiUnidadMedida getIdUnidMediCompartimiento() {
		return idUnidMediCompartimiento;
	}
	public void setIdUnidMediCompartimiento(MdiUnidadMedida idUnidMediCompartimiento) {
		this.idUnidMediCompartimiento = idUnidMediCompartimiento;
	}
	/* OSINE_SFS-598 - RSIS 26 - Fin */
    public PghCompartimiento() {
    }

    public PghCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public PghCompartimiento(Long idCompartimiento, BigInteger numero, String exclusivo, BigDecimal capacidad, Date fechaCreacion, Date fechaActualizacion, String usuarioCreacion, String usuarioActualizacion, String estado, String terminalCreacion, String terminalActualizacion, Long posicion) {
        this.idCompartimiento = idCompartimiento;
        this.numero = numero;
        this.exclusivo = exclusivo;
        this.capacidad = capacidad;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
        this.terminalActualizacion = terminalActualizacion;
        this.posicion = posicion;
    }
    
    public String getSistemaRecVapores() {
		return sistemaRecVapores;
	}

	public void setSistemaRecVapores(String sistemaRecVapores) {
		this.sistemaRecVapores = sistemaRecVapores;
	}

    public Long getIdCompartimiento() {
        return idCompartimiento;
    }

    public void setIdCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public String getExclusivo() {
        return exclusivo;
    }

    public void setExclusivo(String exclusivo) {
        this.exclusivo = exclusivo;
    }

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

    public Long getPosicion() {
        return posicion;
    }

    public void setPosicion(Long posicion) {
        this.posicion = posicion;
    }

    public PghAlmacenamiento getIdAlmacenamiento() {
        return idAlmacenamiento;
    }

    public void setIdAlmacenamiento(PghAlmacenamiento idAlmacenamiento) {
        this.idAlmacenamiento = idAlmacenamiento;
    }

    public List<PghProductoXCompartimiento> getPghProductoXCompartimientoList() {
        return pghProductoXCompartimientoList;
    }

    public void setPghProductoXCompartimientoList(List<PghProductoXCompartimiento> pghProductoXCompartimientoList) {
        this.pghProductoXCompartimientoList = pghProductoXCompartimientoList;
    }

    // REQF-002 - BITMINDS - Inicio
    public MdiMaestroColumna getIdTipoEstado() {
        return idTipoEstado;
    }

    public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
        this.idTipoEstado = idTipoEstado;
    }
    // REQF-002 - BITMINDS - Fin

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCompartimiento != null ? idCompartimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghCompartimiento)) {
            return false;
        }
        PghCompartimiento other = (PghCompartimiento) object;
        if ((this.idCompartimiento == null && other.idCompartimiento != null) || (this.idCompartimiento != null && !this.idCompartimiento.equals(other.idCompartimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCompartimiento[ idCompartimiento=" + idCompartimiento + " ]";
    }
    
}
