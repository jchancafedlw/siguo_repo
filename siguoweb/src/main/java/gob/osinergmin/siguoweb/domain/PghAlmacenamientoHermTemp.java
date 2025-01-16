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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "PGH_ALMACENAMIENTO_TEMP")
@NamedQueries({ 
	@NamedQuery(name = "PghAlmacenamientoHermTemp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghAlmacenamientoHermTemp p "),
	@NamedQuery(name = "PghAlmacenamientoHermTemp.findUltimoByIdAlmacenamiento", query = "select p from PghAlmacenamientoHermTemp p where p.idItem = :idItem"),
	@NamedQuery(name = PghAlmacenamientoHermTemp.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO, query = "SELECT p FROM PghAlmacenamientoHermTemp p "
			+ "where p.idUnidadSupervisada=:idUnidadSupervisada and p.idAlmacenamiento is null "
			+ "and p.estado = 1 order by p.numero ")
})
public class PghAlmacenamientoHermTemp extends Auditoria {
	public static final String FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO = "PghAlmacenamientoHermTemp.findByUnidadSupervisadaEstado";

	private static final long serialVersionUID = 1L;
	
	@Id
    @Column(name = "ID_ITEM",nullable=false)
    private Long idItem;
    
	@Column(name = "ID_ALMACENAMIENTO", nullable = false)
	private Long idAlmacenamiento;
	
	@Column(name = "CAPACIDAD", nullable = false)
	private BigDecimal capacidad;
	
	@Column(name = "NUMERO")
	private BigInteger numero;
	
	@Column(name = "SISTEMA_REC_VAPORES", length = 2)
	private String sistemaRecVapores;

	@Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
	private Long idUnidadSupervisada;
	
	@Column(name = "ID_UNIDAD_MEDIDA")
	private Long idUnidadMedida;
	
	@Column(name = "ANIO_FABRICACION", nullable = false)
	private Short anioFabricacion;

	@Column(name = "NUMERO_SERIE", nullable = false, length = 30)
	private String numeroSerie;

	@Column(name = "OBSERVACIONES", length = 200)
	private String observaciones;

	@Column(name = "ESTADO", nullable = false, length = 2)
	private String estado;

	@Column(name = "TIPO", nullable = false)
	private Long tipo;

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
    private String espesor;
    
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
    
	@JoinColumn(name = "ID_TIPO_ESTADO")
	@ManyToOne(fetch = FetchType.LAZY)
	private MdiMaestroColumna idTipoEstado;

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


    @Column(name = "ID_EVENTO")
    private Long idEvento;
    
    @Column(name = "FLAGFINALIZADO")
    private String flagFinalizado;
    
    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;
    
    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;  
       
    @Column(name = "TUBERIA_ENTERRADA")
    private String tuberiaEnterrada;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idAlmacenamientoItem", fetch = FetchType.LAZY)
    //@OneToMany(mappedBy = "idItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PghCompartimientoHermTemp> pghCompartimientoListTemp;
    
    
    public PghAlmacenamientoHermTemp() {
	}
    
    
    public List<PghCompartimientoHermTemp> getPghCompartimientoListTemp() {
		return pghCompartimientoListTemp;
	}

	public void setPghCompartimientoListTemp(List<PghCompartimientoHermTemp> pghCompartimientoListTemp) {
		this.pghCompartimientoListTemp = pghCompartimientoListTemp;
	}

    public PghAlmacenamientoHermTemp(Long idAlmacenamiento) {
        this.idAlmacenamiento = idAlmacenamiento;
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

	public String getEspesor() {
		return espesor;
	}

	public void setEspesor(String espesor) {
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

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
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
	
	public String getTuberiaEnterrada() {
		return tuberiaEnterrada;
	}

	public void setTuberiaEnterrada(String tuberiaEnterrada) {
		this.tuberiaEnterrada = tuberiaEnterrada;
	}



	@Override
	public int hashCode() {
		int hash = 0;
		hash += (idItem != null ? idItem.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		if (!(object instanceof PghAlmacenamientoHermTemp)) {
			return false;
		}
		PghAlmacenamientoHermTemp other = (PghAlmacenamientoHermTemp) object;
		if ((this.idItem == null && other.idItem != null)
				|| (this.idItem != null && !this.idItem
						.equals(other.idItem))) {
			return false;
		}
		return true;
	}

}