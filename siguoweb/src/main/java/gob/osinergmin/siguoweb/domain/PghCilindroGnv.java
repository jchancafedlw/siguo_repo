package gob.osinergmin.siguoweb.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author BitMinds Consultors SAC
 */

@Entity
@Table(name = "PGH_CILINDRO_GNV")

@NamedQueries({
        @NamedQuery(
                name = "PghCilindroGnv.findAll",
                query = "SELECT p FROM PghCilindroGnv p"),
        @NamedQuery(
                name = "PghCilindroGnv.findByIdUnidadSupervisada",
                query = "SELECT p FROM PghCilindroGnv p " +
                        "WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado order by p.fechaCreacion"),
        @NamedQuery(
                name = "PghCilindroGnv.findByIdModulo",
                query = "SELECT p FROM PghCilindroGnv  p " +
                        "WHERE p.idModulo.idModulo = :idModulo and p.estado = :estado order by p.fechaCreacion"),
        @NamedQuery(
                name = "PghCilindroGnv.getNuevoNumero",
                query = "SELECT nvl(max(p.numero), 0) + 1 FROM PghCilindroGnv p " +
                        "WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado"),
        @NamedQuery(
        		name = "PghCilindroGnv.findUnidadesSupervisadas", 
        		query = "select distinct idUnidadSupervisada.idUnidadSupervisada from PghCilindroGnv a where a.estado = :estadoRegistro"),
})

public class PghCilindroGnv extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_CILINDRO_GNV", nullable = false)
    @SequenceGenerator(name = "PGH_CILINDRO_GNV_SEQ", sequenceName = "PGH_CILINDRO_GNV_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_CILINDRO_GNV_SEQ")
    private Long idCilindroGnv;
    @JoinColumn(name = "ID_MODULO", referencedColumnName = "ID_MODULO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghCilindroGnvModulo idModulo;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @Column(name = "NUMERO")
    private BigInteger numero;
    @Column(name = "NUMERO_SERIE")
    private String numeroSerie;
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_TIPO_ESTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoEstado;
    @Column(name = "FECHA_INSTALACION")
    @Temporal(TemporalType.DATE)
    private Date fechaInstalacion;
    @JoinColumn(name = "ID_PAIS_FABRICACION")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idPaisFabricacion;
    @JoinColumn(name = "ID_TIPO_CILINDRO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoCilindro;
    @JoinColumn(name = "ID_TIPO_MATERIAL")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoMaterial;
    @Column(name = "CAPACIDAD")
    private BigDecimal capacidad;
    @JoinColumn(name = "ID_UM_CAPACIDAD")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadMedida idUmCapacidad;
    @Column(name = "EMPRESA_CERTIFICADORA")
    private String empresaCertificadora;
    @Column(name = "NORMA_DISENIO")
    private String normaDisenio;
    @Column(name = "EMPRESA_CERTIFICADORA_REPRUEBA")
    private String empresaCertificadoraReprueba;
    @Column(name = "FECHA_REPRUEBA")
    @Temporal(TemporalType.DATE)
    private Date fechaReprueba;
    @Column(name = "PRESION_REPRUEBA")
    private BigDecimal presionReprueba;
    @JoinColumn(name = "ID_TIPO_RESULTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoResultado;
    @Column(name = "FECHA_PROXIMA_REPRUEBA")
    @Temporal(TemporalType.DATE)
    private Date fechaProximaReprueba;
    @Column(name = "FECHA_CERTIF_FABRIC")
    @Temporal(TemporalType.DATE)
    private Date fechaCertificacionFabricacion;
    @Column(name = "NO_FABRICANTE")
    private String nombreFabricante;
    @Column(name = "ID_UNIDAD_PRESION_REPRUEBA")
    private Long idUnidadPresionReprueba;
    
    @Column(name = "PRESION_TRABAJO")
	private BigDecimal presionTrabajo;
    
    @Column(name = "ID_UM_PRESION_TRABAJO")
	private Long idUnidadPresionTrabajo;
    
    @Column(name = "EXPEDIENTE_INGRESO")
	private String nroExpedienteIngreso;
    
    public PghCilindroGnv() {
    }

    public PghCilindroGnv(Long idCilindroGnv) {
        this.idCilindroGnv = idCilindroGnv;
    }

    public Long getIdCilindroGnv() {
        return idCilindroGnv;
    }

    public void setIdCilindroGnv(Long idCilindroGnv) {
        this.idCilindroGnv = idCilindroGnv;
    }

    public PghCilindroGnvModulo getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(PghCilindroGnvModulo idModulo) {
        this.idModulo = idModulo;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MdiMaestroColumna getIdTipoEstado() {
        return idTipoEstado;
    }

    public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
        this.idTipoEstado = idTipoEstado;
    }

    public Date getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(Date fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public MdiMaestroColumna getIdPaisFabricacion() {
        return idPaisFabricacion;
    }

    public void setIdPaisFabricacion(MdiMaestroColumna idPaisFabricacion) {
        this.idPaisFabricacion = idPaisFabricacion;
    }

    public MdiMaestroColumna getIdTipoCilindro() {
        return idTipoCilindro;
    }

    public void setIdTipoCilindro(MdiMaestroColumna idTipoCilindro) {
        this.idTipoCilindro = idTipoCilindro;
    }

    public MdiMaestroColumna getIdTipoMaterial() {
        return idTipoMaterial;
    }

    public void setIdTipoMaterial(MdiMaestroColumna idTipoMaterial) {
        this.idTipoMaterial = idTipoMaterial;
    }

    public BigDecimal getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(BigDecimal capacidad) {
        this.capacidad = capacidad;
    }

    public MdiUnidadMedida getIdUmCapacidad() {
        return idUmCapacidad;
    }

    public void setIdUmCapacidad(MdiUnidadMedida idUmCapacidad) {
        this.idUmCapacidad = idUmCapacidad;
    }

    public String getEmpresaCertificadora() {
        return empresaCertificadora;
    }

    public void setEmpresaCertificadora(String empresaCertificadora) {
        this.empresaCertificadora = empresaCertificadora;
    }

    public String getNormaDisenio() {
        return normaDisenio;
    }

    public void setNormaDisenio(String normaDisenio) {
        this.normaDisenio = normaDisenio;
    }

    public String getEmpresaCertificadoraReprueba() {
        return empresaCertificadoraReprueba;
    }

    public void setEmpresaCertificadoraReprueba(String empresaCertificadoraReprueba) {
        this.empresaCertificadoraReprueba = empresaCertificadoraReprueba;
    }

    public Date getFechaReprueba() {
        return fechaReprueba;
    }

    public void setFechaReprueba(Date fechaReprueba) {
        this.fechaReprueba = fechaReprueba;
    }

    public BigDecimal getPresionReprueba() {
        return presionReprueba;
    }

    public void setPresionReprueba(BigDecimal presionReprueba) {
        this.presionReprueba = presionReprueba;
    }

    public MdiMaestroColumna getIdTipoResultado() {
        return idTipoResultado;
    }

    public void setIdTipoResultado(MdiMaestroColumna idTipoResultado) {
        this.idTipoResultado = idTipoResultado;
    }

    public Date getFechaProximaReprueba() {
        return fechaProximaReprueba;
    }

    public void setFechaProximaReprueba(Date fechaProximaReprueba) {
        this.fechaProximaReprueba = fechaProximaReprueba;
    }

    public Date getFechaCertificacionFabricacion() {
		return fechaCertificacionFabricacion;
	}

	public void setFechaCertificacionFabricacion(Date fechaCertificacionFabricacion) {
		this.fechaCertificacionFabricacion = fechaCertificacionFabricacion;
	}

	public Long getIdUnidadPresionReprueba() {
		return idUnidadPresionReprueba;
	}

	public void setIdUnidadPresionReprueba(Long idUnidadPresionReprueba) {
		this.idUnidadPresionReprueba = idUnidadPresionReprueba;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public BigDecimal getPresionTrabajo() {
		return presionTrabajo;
	}

	public void setPresionTrabajo(BigDecimal presionTrabajo) {
		this.presionTrabajo = presionTrabajo;
	}

	public Long getIdUnidadPresionTrabajo() {
		return idUnidadPresionTrabajo;
	}

	public void setIdUnidadPresionTrabajo(Long idUnidadPresionTrabajo) {
		this.idUnidadPresionTrabajo = idUnidadPresionTrabajo;
	}

	public String getNroExpedienteIngreso() {
		return nroExpedienteIngreso;
	}

	public void setNroExpedienteIngreso(String nroExpedienteIngreso) {
		this.nroExpedienteIngreso = nroExpedienteIngreso;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idCilindroGnv != null ? idCilindroGnv.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are
        // not set
        if (!(object instanceof PghCilindroGnv)) {
            return false;
        }
        PghCilindroGnv other = (PghCilindroGnv) object;
        if ((this.idCilindroGnv == null && other.idCilindroGnv != null)
                || (this.idCilindroGnv != null && !this.idCilindroGnv
                .equals(other.idCilindroGnv))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCilindroGnv[ idCilindroGnv=" + idCilindroGnv + " ]";
    }
}


