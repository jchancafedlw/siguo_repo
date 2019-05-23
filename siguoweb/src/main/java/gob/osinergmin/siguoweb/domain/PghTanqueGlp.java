/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author BitMinds Consultors SAC
 */

@Entity
@Table(name = "PGH_TANQUE_GLP")

@NamedQueries({ @NamedQuery(name = "PghTanqueGlp.findAll", query = "SELECT p FROM PghTanqueGlp p"),
				@NamedQuery(name = "PghTanqueGlp.findByUnidad", query = "SELECT p FROM PghTanqueGlp p where p.idUnidadSupervisada=:idUnidadSupervisada and p.estado=:estado order by p.fechaCreacion"),
				@NamedQuery(name = "PghTanqueGlp.findByIdTanqueGlp", query = "SELECT p FROM PghTanqueGlp p where p.idTanqueGlp=:idTanqueGlp")
})

public class PghTanqueGlp extends Auditoria {
	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@Column(name = "ID_TANQUE_GLP", nullable = false)
	@SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_TANQUE_GLP_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
	private Long idTanqueGlp;
	@Column(name = "ID_UNIDAD_SUPERVISADA")
	private Long idUnidadSupervisada;
	@Column(name = "NUMERO")
	private BigInteger numero;
	@Column(name = "NUMERO_SERIE")
	private String numeroSerie;	
	@Column(name = "ESTADO")
	private String estado;
	@Column(name = "FECHA_INSTALACION")
    @Temporal(TemporalType.DATE)
	private Date fechaInstalacion;	
	@Column(name = "CAPACIDAD_TOTAL")
	private BigDecimal capacidadTotal;
	//@Column(name = "ID_UM_CAPACIDAD_TOTAL")
	//private Long idUmCapacidadTotal;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_MES_FABRICACION")
    private MdiMaestroColumna idMesFabricacion;
	@Column(name = "ANIO_FABRICACION")
	private Short anioFabricacion;
    @Column(name = "NOMBRE_FABRICANTE")
    private String nombreFabricante;
    @Column(name = "ID_TIPO_TANQUE")
    private Long idTipoTanque;
    @Column(name = "LONGITUD")
    private BigDecimal longitud;
	@Column(name = "ID_UM_LONGITUD")
	private Long idUmLongitud;
    @Column(name = "DIAMETRO_EXTERIOR")
    private BigDecimal diametroExterior;
	@Column(name = "ID_UM_DIAMETRO_EXTERIOR")
	private Long idUmDiametroExterior;
	@Column(name = "ID_TIPO_ACERO")
	private Long idTipoAcero;
    @Column(name = "ESPESOR")
    private BigDecimal espesor;
	@Column(name = "ID_UM_ESPESOR")
	private Long idUmEspesor;
	@Column(name = "ID_TIPO_INSTALACION")
	private Long idTipoInstalacion;
	@Column(name = "ID_NORMA_DISENIO_FABRICACION")
	private Long idNormaDisenioFabricacion;
    @Column(name = "PORCENTAJE_RADIOGRAFIADO")
    private BigDecimal porcentajeRadiografiado;
    @Column(name = "PRESION_PRUEBA_HIDROSTAT")
    private BigDecimal presionPruebaHidrostat;
    @Column(name = "MAX_PRESION_TRABAJO_ADMISIBLE")
    private BigDecimal maxPresionTrabajoAdmisible;
	@Column(name = "FECHA_CERTIFICACION")
    @Temporal(TemporalType.DATE)
	private Date fechaCertificacion;	
	@Column(name = "ID_TIPO_CERTIFICADOR")
	private Long idTipoCertificador;
    @Column(name = "NOMBRE_CERTIFICADOR")
    private String nombreCertificador;
	@Column(name = "NUMERO_CERTIFICADO")
	private String numeroCertificado;
	@Column(name = "EQUIPAMENTO_TANQUE_01")
	private String equipamentoTanque01;
	@Column(name = "EQUIPAMENTO_TANQUE_02")
	private String equipamentoTanque02;
	@Column(name = "EQUIPAMENTO_TANQUE_03")
	private String equipamentoTanque03;
	@Column(name = "EQUIPAMENTO_TANQUE_04")
	private String equipamentoTanque04;
	@Column(name = "EQUIPAMENTO_TANQUE_05")
	private String equipamentoTanque05;
	@Column(name = "EQUIPAMENTO_TANQUE_06")
	private String equipamentoTanque06;
	//@Column(name = "ID_TIPO_ESTADO")
	//private Long idTipoEstado;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_TIPO_ESTADO")
    private MdiMaestroColumna idTipoEstado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_UM_CAPACIDAD_TOTAL")
    private MdiUnidadMedida idUmCapacidadTotal;
    @Column(name = "ESPESOR_CABEZAL")
    private BigDecimal espesorCabezal;
	@Column(name = "ID_UM_ESPESOR_CABEZAL")
	private Long idUmEspesorCabezal;
	@Column(name = "ID_ORG_INSP_ACRED_INACAL")
	private Long idOrganismoInspeccionAcreditadoInacal;
	
	public PghTanqueGlp() {
	}

	public Long getIdTanqueGlp() {
		return idTanqueGlp;
	}

	public void setIdTanqueGlp(Long idTanqueGlp) {
		this.idTanqueGlp = idTanqueGlp;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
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

	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(Date fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}

	public BigDecimal getCapacidadTotal() {
		return capacidadTotal;
	}

	public void setCapacidadTotal(BigDecimal capacidadTotal) {
		this.capacidadTotal = capacidadTotal;
	}
	/*
	public Long getIdUmCapacidadTotal() {
		return idUmCapacidadTotal;
	}

	public void setIdUmCapacidadTotal(Long idUmCapacidadTotal) {
		this.idUmCapacidadTotal = idUmCapacidadTotal;
	}
	*/
	public Short getAnioFabricacion() {
		return anioFabricacion;
	}

	public void setAnioFabricacion(Short anioFabricacion) {
		this.anioFabricacion = anioFabricacion;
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

	public BigDecimal getLongitud() {
		return longitud;
	}

	public void setLongitud(BigDecimal longitud) {
		this.longitud = longitud;
	}

	public Long getIdUmLongitud() {
		return idUmLongitud;
	}

	public void setIdUmLongitud(Long idUmLongitud) {
		this.idUmLongitud = idUmLongitud;
	}

	public BigDecimal getDiametroExterior() {
		return diametroExterior;
	}

	public void setDiametroExterior(BigDecimal diametroExterior) {
		this.diametroExterior = diametroExterior;
	}

	public Long getIdUmDiametroExterior() {
		return idUmDiametroExterior;
	}

	public void setIdUmDiametroExterior(Long idUmDiametroExterior) {
		this.idUmDiametroExterior = idUmDiametroExterior;
	}

	public Long getIdTipoAcero() {
		return idTipoAcero;
	}

	public void setIdTipoAcero(Long idTipoAcero) {
		this.idTipoAcero = idTipoAcero;
	}

	public BigDecimal getEspesor() {
		return espesor;
	}

	public void setEspesor(BigDecimal espesor) {
		this.espesor = espesor;
	}

	public Long getIdUmEspesor() {
		return idUmEspesor;
	}

	public void setIdUmEspesor(Long idUmEspesor) {
		this.idUmEspesor = idUmEspesor;
	}

	public Long getIdTipoInstalacion() {
		return idTipoInstalacion;
	}

	public void setIdTipoInstalacion(Long idTipoInstalacion) {
		this.idTipoInstalacion = idTipoInstalacion;
	}

	public Long getIdNormaDisenioFabricacion() {
		return idNormaDisenioFabricacion;
	}

	public void setIdNormaDisenioFabricacion(Long idNormaDisenioFabricacion) {
		this.idNormaDisenioFabricacion = idNormaDisenioFabricacion;
	}

	public BigDecimal getPorcentajeRadiografiado() {
		return porcentajeRadiografiado;
	}

	public void setPorcentajeRadiografiado(BigDecimal porcentajeRadiografiado) {
		this.porcentajeRadiografiado = porcentajeRadiografiado;
	}

	public BigDecimal getPresionPruebaHidrostat() {
		return presionPruebaHidrostat;
	}

	public void setPresionPruebaHidrostat(BigDecimal presionPruebaHidrostat) {
		this.presionPruebaHidrostat = presionPruebaHidrostat;
	}

	public BigDecimal getMaxPresionTrabajoAdmisible() {
		return maxPresionTrabajoAdmisible;
	}

	public void setMaxPresionTrabajoAdmisible(BigDecimal maxPresionTrabajoAdmisible) {
		this.maxPresionTrabajoAdmisible = maxPresionTrabajoAdmisible;
	}

	public Date getFechaCertificacion() {
		return fechaCertificacion;
	}

	public void setFechaCertificacion(Date fechaCertificacion) {
		this.fechaCertificacion = fechaCertificacion;
	}

	public Long getIdTipoCertificador() {
		return idTipoCertificador;
	}

	public void setIdTipoCertificador(Long idTipoCertificador) {
		this.idTipoCertificador = idTipoCertificador;
	}

	public String getNombreCertificador() {
		return nombreCertificador;
	}

	public void setNombreCertificador(String nombreCertificador) {
		this.nombreCertificador = nombreCertificador;
	}

	public String getNumeroCertificado() {
		return numeroCertificado;
	}

	public void setNumeroCertificado(String numeroCertificado) {
		this.numeroCertificado = numeroCertificado;
	}

	public String getEquipamentoTanque01() {
		return equipamentoTanque01;
	}

	public void setEquipamentoTanque01(String equipamentoTanque01) {
		this.equipamentoTanque01 = equipamentoTanque01;
	}

	public String getEquipamentoTanque02() {
		return equipamentoTanque02;
	}

	public void setEquipamentoTanque02(String equipamentoTanque02) {
		this.equipamentoTanque02 = equipamentoTanque02;
	}

	public String getEquipamentoTanque03() {
		return equipamentoTanque03;
	}

	public void setEquipamentoTanque03(String equipamentoTanque03) {
		this.equipamentoTanque03 = equipamentoTanque03;
	}

	public String getEquipamentoTanque04() {
		return equipamentoTanque04;
	}

	public void setEquipamentoTanque04(String equipamentoTanque04) {
		this.equipamentoTanque04 = equipamentoTanque04;
	}

	public String getEquipamentoTanque05() {
		return equipamentoTanque05;
	}

	public void setEquipamentoTanque05(String equipamentoTanque05) {
		this.equipamentoTanque05 = equipamentoTanque05;
	}

	public String getEquipamentoTanque06() {
		return equipamentoTanque06;
	}

	public void setEquipamentoTanque06(String equipamentoTanque06) {
		this.equipamentoTanque06 = equipamentoTanque06;
	}
	/*
	public Long getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(Long idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}
	*/
	public MdiMaestroColumna getIdMesFabricacion() {
		return idMesFabricacion;
	}

	public void setIdMesFabricacion(MdiMaestroColumna idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}

	public MdiMaestroColumna getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}


	public MdiUnidadMedida getIdUmCapacidadTotal() {
		return idUmCapacidadTotal;
	}

	public void setIdUmCapacidadTotal(MdiUnidadMedida idUmCapacidadTotal) {
		this.idUmCapacidadTotal = idUmCapacidadTotal;
	}

	public BigDecimal getEspesorCabezal() {
		return espesorCabezal;
	}

	public void setEspesorCabezal(BigDecimal espesorCabezal) {
		this.espesorCabezal = espesorCabezal;
	}

	public Long getIdUmEspesorCabezal() {
		return idUmEspesorCabezal;
	}

	public void setIdUmEspesorCabezal(Long idUmEspesorCabezal) {
		this.idUmEspesorCabezal = idUmEspesorCabezal;
	}

	public Long getIdOrganismoInspeccionAcreditadoInacal() {
		return idOrganismoInspeccionAcreditadoInacal;
	}

	public void setIdOrganismoInspeccionAcreditadoInacal(
			Long idOrganismoInspeccionAcreditadoInacal) {
		this.idOrganismoInspeccionAcreditadoInacal = idOrganismoInspeccionAcreditadoInacal;
	}

	@Override
	public int hashCode() {
		int hash = 0;
		hash += (idTanqueGlp != null ? idTanqueGlp.hashCode() : 0);
		return hash;
	}
	
	@Override
	public boolean equals(Object object) {
		// TODO: Warning - this method won't work in the case the id fields are
		// not set
		if (!(object instanceof PghTanqueGlp)) {
			return false;
		}
		PghTanqueGlp other = (PghTanqueGlp) object;
		if ((this.idTanqueGlp == null && other.idTanqueGlp != null)
				|| (this.idTanqueGlp != null && !this.idTanqueGlp
						.equals(other.idTanqueGlp))) {
			return false;
		}
		return true;
	}
	
	@Override
	public String toString() {
		return "gob.osinergming.siguoweb.domain.PghTanqueGlp[ idTanqueGlp=" + idTanqueGlp + " ]";
	}

}
