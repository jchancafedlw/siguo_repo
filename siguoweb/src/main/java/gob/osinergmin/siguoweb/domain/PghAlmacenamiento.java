/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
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
import javax.persistence.CascadeType;

/**
 * 
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_ALMACENAMIENTO") //findByUnidad
@NamedQueries({ @NamedQuery(name = "PghAlmacenamiento.findAll", query = "SELECT p FROM PghAlmacenamiento p"),
				@NamedQuery(name = "PghAlmacenamiento.findByUnidad", query = "SELECT p FROM PghAlmacenamiento p where p.idUnidadSupervisada=:idUnidadSupervisada and p.estado=:estado order by p.fechaCreacion")})
public class PghAlmacenamiento extends Auditoria {
	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@Column(name = "ID_ALMACENAMIENTO", nullable = false)
	@SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_ALMACENAMIENTO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
	private Long idAlmacenamiento;
	@Basic(optional = false)
	@Column(name = "CAPACIDAD", nullable = false)
	//BigInteger
	private BigDecimal capacidad;
	@Basic(optional = false)
	@Column(name = "NUMERO")
	private BigInteger numero;
	@Basic(optional = false)
	@Column(name = "SISTEMA_REC_VAPORES", length = 2)
	private String sistemaRecVapores;
	@Basic(optional = false)
	@Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
	private Long idUnidadSupervisada;
	@Column(name = "ID_UNIDAD_MEDIDA")
	private Long idUnidadMedida;
	@Basic(optional = false)
	@Column(name = "ANIO_FABRICACION", nullable = false)
	private Short anioFabricacion;
	@Basic(optional = false)
	@Column(name = "NUMERO_SERIE", nullable = false, length = 30)
	private String numeroSerie;
	@Basic(optional = false)
	@Column(name = "OBSERVACIONES", length = 200)
	private String observaciones;
	@Basic(optional = false)
	@Column(name = "ESTADO", nullable = false, length = 2)
	private String estado;
	@Basic(optional = false)
	@Column(name = "TIPO", nullable = false)
	private Long tipo;
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	@JoinColumn(name = "ID_MES_FABRICACION")
	@ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idMesFabricacion;
    @Column(name = "LONGITUD")
    private BigDecimal longitud;
    @Column(name = "ID_UNIDAD_MEDIDA_LONGITUD")
    private Long idUnidadMedidaLongitud;
    @Column(name = "DIAMETRO")
    private BigDecimal diametro;
    @Column(name = "ID_UNIDAD_MEDIDA_DIAMETRO")
    private Long idUnidadMedidaDiametro;
    @Column(name = "ID_UBICACION_TANQUE")
    private Long idUbicacionTanque;
	
	//@OneToMany(mappedBy = "idAlmacenamiento", fetch = FetchType.LAZY)
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idAlmacenamiento", fetch = FetchType.LAZY)
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	private List<PghCompartimiento> pghCompartimientoList;

	public PghAlmacenamiento() {
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public BigDecimal getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(BigDecimal capacidad) {
		this.capacidad = capacidad;
	}

	public BigInteger getNumero() {
		return numero;
	}

	public void setNumero(BigInteger numero) {
		this.numero = numero;
	}

	public String getSistemaRecVapores() {
		return sistemaRecVapores;
	}

	public void setSistemaRecVapores(String sistemaRecVapores) {
		this.sistemaRecVapores = sistemaRecVapores;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public Long getIdUnidadMedida() {
		return idUnidadMedida;
	}

	public void setIdUnidadMedida(Long idUnidadMedida) {
		this.idUnidadMedida = idUnidadMedida;
	}

	public Short getAnioFabricacion() {
		return anioFabricacion;
	}

	public void setAnioFabricacion(Short anioFabricacion) {
		this.anioFabricacion = anioFabricacion;
	}

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getTipo() {
		return tipo;
	}

	public void setTipo(Long tipo) {
		this.tipo = tipo;
	}
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	public MdiMaestroColumna getIdMesFabricacion() {
        return idMesFabricacion;
    }

    public void setIdMesFabricacion(MdiMaestroColumna idMesFabricacion) {
        this.idMesFabricacion = idMesFabricacion;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public Long getIdUnidadMedidaLongitud() {
        return idUnidadMedidaLongitud;
    }

    public void setIdUnidadMedidaLongitud(Long idUnidadMedidaLongitud) {
        this.idUnidadMedidaLongitud = idUnidadMedidaLongitud;
    }

    public BigDecimal getDiametro() {
        return diametro;
    }

    public void setDiametro(BigDecimal diametro) {
        this.diametro = diametro;
    }

    public Long getIdUnidadMedidaDiametro() {
        return idUnidadMedidaDiametro;
    }

    public void setIdUnidadMedidaDiametro(Long idUnidadMedidaDiametro) {
        this.idUnidadMedidaDiametro = idUnidadMedidaDiametro;
    }

    public Long getIdUbicacionTanque() {
        return idUbicacionTanque;
    }

    public void setIdUbicacionTanque(Long idUbicacionTanque) {
        this.idUbicacionTanque = idUbicacionTanque;
    }
    /* OSINE_SFS-598 - RSIS 11 - Fin */
    
	public List<PghCompartimiento> getPghCompartimientoList() {
		return pghCompartimientoList;
	}

	public void setPghCompartimientoList(
			List<PghCompartimiento> pghCompartimientoList) {
		this.pghCompartimientoList = pghCompartimientoList;
	}

	@Override
	public int hashCode() {
		int hash = 0;
		hash += (idAlmacenamiento != null ? idAlmacenamiento.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		// TODO: Warning - this method won't work in the case the id fields are
		// not set
		if (!(object instanceof PghAlmacenamiento)) {
			return false;
		}
		PghAlmacenamiento other = (PghAlmacenamiento) object;
		if ((this.idAlmacenamiento == null && other.idAlmacenamiento != null)
				|| (this.idAlmacenamiento != null && !this.idAlmacenamiento
						.equals(other.idAlmacenamiento))) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "gob.osinergming.siguoweb.domain.PghAlmacenamiento[ idAlmacenamiento="
				+ idAlmacenamiento + " ]";
	}

}
