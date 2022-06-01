package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "SIGUO_TT_CILINDRO_GNC")
@NamedQueries({
	@NamedQuery(name = "PghCilindroGncTmp.getNuevoItem", query = "select nvl(max(p.idItem), 0) + 1 from PghCilindroGncTmp p "),
	@NamedQuery(name = "PghCilindroGncTmp.findUltimoByIdCilindroGnc", query = "select p from PghCilindroGncTmp p where p.idCilindroGnc = :idCilindroGnc and p.flagUltimaVersion = :flagUltimaVersion"),
})
public class PghCilindroGncTmp extends AuditoriaGNC {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@NotNull
	@Column(name = "ID_ITEM", nullable = false)
	private Long idItem;
	
	@Column(name = "ID_CILINDRO_GNC")
	private Long idCilindroGnc;

    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    
    @Column(name = "NU_CILINDRO")
    private BigInteger numero;
    
    @Column(name = "CM_SERIE")
    private String numeroSerie;
    
    @Column(name = "ES_CILINDRO")
    private String estado;
    
    @JoinColumn(name = "ID_TIPO_ESTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoEstado;
    
    @Column(name = "FE_INSTALACION")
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
    
    @Column(name = "NU_CAPACIDAD")
    private BigDecimal capacidad;
    
    @Column(name = "NO_EMPRESA_CERTIFICADORA")
    private String empresaCertificadora;
    
    @Column(name = "DE_NORMA_DISENIO")
    private String normaDisenio;
    
    @Column(name = "NO_EMPRESA_CERT_REPRUEBA")
    private String empresaCertificadoraReprueba;
    
    @Column(name = "FE_REPRUEBA")
    @Temporal(TemporalType.DATE)
    private Date fechaReprueba;
    
    @Column(name = "NU_PRESION_REPRUEBA")
    private BigDecimal presionReprueba;
    
    @JoinColumn(name = "ID_TIPO_RESULTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoResultado;
    
    @Column(name = "FE_PROXIMA_REPRUEBA")
    @Temporal(TemporalType.DATE)
    private Date fechaProximaReprueba;
    
    @Column(name = "FE_CERTIF_FABRIC")
    @Temporal(TemporalType.DATE)
    private Date fechaCertificacionFabricacion;
    
    @Column(name = "NO_FABRICANTE")
    private String nombreFabricante;
    
    @Column(name = "ID_UNIDAD_PRESION_REPRUEBA")
    private Long idUnidadPresionReprueba;
    
	@Column(name = "FLAGFINALIZADO")
	private Integer flagFinalizado;
	 
    @Column(name = "ID_EVENTO")
    private Long idEvento;

    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;

    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;
    
	@Column(name = "ID_MODULO_TEMP")
	private Long idModuloTemp;

	@Override
	public int hashCode() {
		int hash = 0;
		hash += (idItem != null ? idItem.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		if (!(object instanceof PghCilindroGncTmp)) {
			return false;
		}
		PghCilindroGncTmp other = (PghCilindroGncTmp) object;
		if ((this.idItem == null && other.idItem != null)
				|| (this.idItem != null && !this.idItem
						.equals(other.idItem))) {
			return false;
		}
		return true;
	}

	public Integer getFlagFinalizado() {
		return flagFinalizado;
	}

	public void setFlagFinalizado(Integer flagFinalizado) {
		this.flagFinalizado = flagFinalizado;
	}

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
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

	public Long getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}

	public String getFlagUltimaVersion() {
		return flagUltimaVersion;
	}

	public void setFlagUltimaVersion(String flagUltimaVersion) {
		this.flagUltimaVersion = flagUltimaVersion;
	}

	public Long getIdCilindroGnc() {
		return idCilindroGnc;
	}

	public void setIdCilindroGnc(Long idCilindroGnc) {
		this.idCilindroGnc = idCilindroGnc;
	}

	public Long getIdModuloTemp() {
		return idModuloTemp;
	}

	public void setIdModuloTemp(Long idModuloTemp) {
		this.idModuloTemp = idModuloTemp;
	}

	public String getFlagSincronizado() {
		return flagSincronizado;
	}

	public void setFlagSincronizado(String flagSincronizado) {
		this.flagSincronizado = flagSincronizado;
	}

}
