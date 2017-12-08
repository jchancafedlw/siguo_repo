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

import org.springframework.format.annotation.DateTimeFormat;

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
    // REQF-002 - BITMINDS - Inicio
	@Column(name = "FECHA_INSTALACION", nullable = false)
    @Temporal(TemporalType.DATE)
	private Date fechaInstalacion;
    @Column(name = "NOMBRE_FABRICANTE")
    private String nombreFabricante;
    @Column(name = "ID_TIPO_TANQUE")
    private Long idTipoTanque;
    @Column(name = "EJE_MAYOR")
    private BigDecimal ejeMayor;
    @Column(name = "ID_UNIDAD_EJE_MAYOR")
    private Long idUnidadEjeMayor;
    @Column(name = "EJE_MENOR")
    private BigDecimal ejeMenor;
    @Column(name = "ID_UNIDAD_EJE_MENOR")
    private Long idUnidadEjeMenor;
    @Column(name = "PROFUNDIDAD")
    private BigDecimal profundidad;
    @Column(name = "ID_UNIDAD_PROFUNDIDAD")
    private Long idUnidadProfundidad;
    @Column(name = "LADO")
    private BigDecimal lado;
    @Column(name = "ID_UNIDAD_LADO")
    private Long idUnidadLado;
    @Column(name = "ALTO")
    private BigDecimal alto;
    @Column(name = "ID_UNIDAD_ALTO")
    private Long idUnidadAlto;
    @Column(name = "ANCHO")
    private BigDecimal ancho;
    @Column(name = "ID_UNIDAD_ANCHO")
    private Long idUnidadAncho;
    @Column(name = "ID_MATERIAL")
    private Long idMaterial;
    @Column(name = "ESPESOR")
    private BigDecimal espesor;
    @Column(name = "ID_UNIDAD_ESPESOR")
    private Long idUnidadEspesor;
    @Column(name = "ID_PARED")
    private Long idPared;
    @Column(name = "PROTECCION_PINTURA")
    private Long proteccionPintura;
    @Column(name = "PROTECCION_CATODICA")
    private Long proteccionCatodica;
    @Column(name = "PROTECCION_REVESTIMIENTO")
    private Long proteccionRevestimiento;
	@Column(name = "F_PROX_PRUEB_HERMETICIDAD", nullable = false)
    @Temporal(TemporalType.DATE)
	private Date fechaProxPruebHermeticidad;
	@JoinColumn(name = "ID_TIPO_ESTADO")
	@ManyToOne(fetch = FetchType.LAZY)
	private MdiMaestroColumna idTipoEstado;
	// REQF-002 - BITMINDS - Fin  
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
    
    // REQF-002 - BITMINDS - Inicio
	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(Date fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public Long getIdTipoTanque() {
		return idTipoTanque;
	}

	public void setIdTipoTanque(Long idTipoTanque) {
		this.idTipoTanque = idTipoTanque;
	}

	public Long getIdMaterial() {
		return idMaterial;
	}

	public void setIdMaterial(Long idMaterial) {
		this.idMaterial = idMaterial;
	}

	public BigDecimal getEspesor() {
		return espesor;
	}

	public void setEspesor(BigDecimal espesor) {
		this.espesor = espesor;
	}

	public Long getIdUnidadEspesor() {
		return idUnidadEspesor;
	}

	public void setIdUnidadEspesor(Long idUnidadEspesor) {
		this.idUnidadEspesor = idUnidadEspesor;
	}

	public Long getIdPared() {
		return idPared;
	}

	public void setIdPared(Long idPared) {
		this.idPared = idPared;
	}

	public Long getProteccionPintura() {
		return proteccionPintura;
	}

	public void setProteccionPintura(Long proteccionPintura) {
		this.proteccionPintura = proteccionPintura;
	}

	public Long getProteccionCatodica() {
		return proteccionCatodica;
	}

	public void setProteccionCatodica(Long proteccionCatodica) {
		this.proteccionCatodica = proteccionCatodica;
	}

	public Long getProteccionRevestimiento() {
		return proteccionRevestimiento;
	}

	public void setProteccionRevestimiento(Long proteccionRevestimiento) {
		this.proteccionRevestimiento = proteccionRevestimiento;
	}

	public Date getFechaProxPruebHermeticidad() {
		return fechaProxPruebHermeticidad;
	}

	public void setFechaProxPruebHermeticidad(Date fechaProxPruebHermeticidad) {
		this.fechaProxPruebHermeticidad = fechaProxPruebHermeticidad;
	}
	
	public BigDecimal getEjeMayor() {
		return ejeMayor;
	}

	public void setEjeMayor(BigDecimal ejeMayor) {
		this.ejeMayor = ejeMayor;
	}

	public Long getIdUnidadEjeMayor() {
		return idUnidadEjeMayor;
	}

	public void setIdUnidadEjeMayor(Long idUnidadEjeMayor) {
		this.idUnidadEjeMayor = idUnidadEjeMayor;
	}

	public BigDecimal getEjeMenor() {
		return ejeMenor;
	}

	public void setEjeMenor(BigDecimal ejeMenor) {
		this.ejeMenor = ejeMenor;
	}

	public Long getIdUnidadEjeMenor() {
		return idUnidadEjeMenor;
	}

	public void setIdUnidadEjeMenor(Long idUnidadEjeMenor) {
		this.idUnidadEjeMenor = idUnidadEjeMenor;
	}

	public BigDecimal getProfundidad() {
		return profundidad;
	}

	public void setProfundidad(BigDecimal profundidad) {
		this.profundidad = profundidad;
	}

	public Long getIdUnidadProfundidad() {
		return idUnidadProfundidad;
	}

	public void setIdUnidadProfundidad(Long idUnidadProfundidad) {
		this.idUnidadProfundidad = idUnidadProfundidad;
	}

	public BigDecimal getLado() {
		return lado;
	}

	public void setLado(BigDecimal lado) {
		this.lado = lado;
	}

	public Long getIdUnidadLado() {
		return idUnidadLado;
	}

	public void setIdUnidadLado(Long idUnidadLado) {
		this.idUnidadLado = idUnidadLado;
	}

	public BigDecimal getAlto() {
		return alto;
	}

	public void setAlto(BigDecimal alto) {
		this.alto = alto;
	}

	public Long getIdUnidadAlto() {
		return idUnidadAlto;
	}

	public void setIdUnidadAlto(Long idUnidadAlto) {
		this.idUnidadAlto = idUnidadAlto;
	}

	public BigDecimal getAncho() {
		return ancho;
	}

	public void setAncho(BigDecimal ancho) {
		this.ancho = ancho;
	}

	public Long getIdUnidadAncho() {
		return idUnidadAncho;
	}

	public void setIdUnidadAncho(Long idUnidadAncho) {
		this.idUnidadAncho = idUnidadAncho;
	}

	public MdiMaestroColumna getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}

	// REQF-002 - BITMINDS - Fin
	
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
