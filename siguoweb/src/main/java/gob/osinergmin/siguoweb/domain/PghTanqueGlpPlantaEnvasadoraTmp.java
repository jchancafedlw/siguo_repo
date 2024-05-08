package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "PGH_TT_TANQUE_GLP_PE")

@NamedQueries({ 
	@NamedQuery(name = "PghTanqueGlpPlantaEnvasadoraTmp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghTanqueGlpPlantaEnvasadoraTmp p "),
	@NamedQuery(name = "PghTanqueGlpPlantaEnvasadoraTmp.findUltimoByIdTanqueGlpPlantaEnv", query = "select p from PghTanqueGlpPlantaEnvasadoraTmp p where p.idTanqueGlpPlantaEnv = :idTanqueGlpPlantaEnv and p.flagUltimaVersion = :flagUltimaVersion"),
})

public class PghTanqueGlpPlantaEnvasadoraTmp extends GenericoDomain implements Serializable {
	
	private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ITEM", nullable = false)
    private Long idItem;
    
    @Column(name = "ID_TANQUE_GLP_PE")
    private Long idTanqueGlpPlantaEnv;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "NU_TANQUE")
    private Integer numero;
    
    @Column(name = "NU_SERIE")
    private String numeroSerie;
    
    @Column(name = "ID_ESTADO_TANQUE")
    private Long idEstadoTanque;

    @Column(name = "FE_INSTALACION")
    @Temporal(TemporalType.DATE)
    private Date fechaInstalacion;
    
    @Column(name = "CAPACIDAD_TOTAL")
    private BigDecimal capacidadTotal;
    
    @Column(name = "ID_MES_FABRICACION")
    private Long idMesFabricacion;
    
    @Column(name = "ANIO_FABRICACION")
    private Integer anioFabricacion;
    
    @Column(name = "NO_FABRICANTE")
    private String nombreFabricante;
    
    @Column(name = "ID_TIPO_TANQUE")
    private Long idTipoTanque; 
    
    @Column(name = "AREA_SUPERFICIE_EXT_TANQUE")
    private BigDecimal areaSuperficieExternaTanque;
    
    @Column(name = "ID_TIPO_CABEZAL")
    private Long idTipoCabezal;
    
    @Column(name = "LONGITUD_TOTAL")
    private BigDecimal longitudTotal;
    
    @Column(name = "DIAMETRO_EXTERIOR")
    private BigDecimal diametroExterior;
    
    @Column(name = "MATERIAL_CUERPO")
    private String materialCuerpo;
    
    @Column(name = "MATERIAL_CABEZAL")
    private String materialCabezal;
    
    @Column(name = "ESPESOR_NOMINAL_CUERPO")
    private BigDecimal espesorNominalCuerpo;
    
    @Column(name = "ESPESOR_NOMINAL_CABEZAL")
    private BigDecimal espesorNominalCabezal;
    
    @Column(name = "ID_FORMA_MONTAJE")
    private Long idFormaMontaje;
    
    @Column(name = "ID_NORMA_DISENO_FAB")
    private Long idNormaDisenoFabricacion;
    
    @Column(name = "ID_RADIOGR_LONGITUDINAL")
    private Long idRadiagrafiadoLongitudinal;
    
    @Column(name = "ID_RADIOGR_CIRCUNFERENCIAL")
    private Long idRadiagrafiadoCircunferencial;
    
    @Column(name = "PRESION_DISENO")
    private BigDecimal presionDiseno;
    
    @Column(name = "FE_CERTIFICACION")
    @Temporal(TemporalType.DATE)
    private Date fechaCertificacion;
    
    @Column(name = "ID_CERTIFICADO_POR")
    private Long idCertificadoPor;
    
    @Column(name = "NO_INSPECTOR")
    private String nombreInspector;
    
    @Column(name = "NO_ORG_ACREDITADO_INACAL")
    private String nombreOrganismoAcreditadoInacal;
    
    @Column(name = "CERTIFICADO_CONFORMIDAD")
    private String certificadoConformidad;

    @Column(name = "ID_EVENTO")
    private Long idEvento;
    
    @Column(name = "FL_FINALIZADO")
    private String flagFinalizado;
    
    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;
    
    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;  
    
    @Column(name = "ES_REGISTRO")
    private String estadoRegistro;

    //AFC
    @Column(name = "UM_AREA_SUPERFICIE_EXT_TANQUE")
    private Long idUMAreaSuperficieExterna;
    
    @Column(name = "TIPO_DIAMETRO_EXTERIOR")
    private Long idTtipoDiametroExterior;
    
    @Column(name = "DIAMETRO_CUERPO")
    private BigDecimal diametroCuerpo;
    
    @Column(name = "TIPO_DIAMETRO_CUERPO")
    private Long idTipoDiametroCuerpo;
    
    //AFC  
    
	public Long getIdTanqueGlpPlantaEnv() {
		return idTanqueGlpPlantaEnv;
	}

	public void setIdTanqueGlpPlantaEnv(Long idTanqueGlpPlantaEnv) {
		this.idTanqueGlpPlantaEnv = idTanqueGlpPlantaEnv;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Long getIdEstadoTanque() {
		return idEstadoTanque;
	}

	public void setIdEstadoTanque(Long idEstadoTanque) {
		this.idEstadoTanque = idEstadoTanque;
	}

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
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

	public Long getIdMesFabricacion() {
		return idMesFabricacion;
	}

	public void setIdMesFabricacion(Long idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}

	public Integer getAnioFabricacion() {
		return anioFabricacion;
	}

	public void setAnioFabricacion(Integer anioFabricacion) {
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

	public BigDecimal getAreaSuperficieExternaTanque() {
		return areaSuperficieExternaTanque;
	}

	public void setAreaSuperficieExternaTanque(
			BigDecimal areaSuperficieExternaTanque) {
		this.areaSuperficieExternaTanque = areaSuperficieExternaTanque;
	}

	public Long getIdTipoCabezal() {
		return idTipoCabezal;
	}

	public void setIdTipoCabezal(Long idTipoCabezal) {
		this.idTipoCabezal = idTipoCabezal;
	}

	public BigDecimal getLongitudTotal() {
		return longitudTotal;
	}

	public void setLongitudTotal(BigDecimal longitudTotal) {
		this.longitudTotal = longitudTotal;
	}

	public BigDecimal getDiametroExterior() {
		return diametroExterior;
	}

	public void setDiametroExterior(BigDecimal diametroExterior) {
		this.diametroExterior = diametroExterior;
	}

	public String getMaterialCuerpo() {
		return materialCuerpo;
	}

	public void setMaterialCuerpo(String materialCuerpo) {
		this.materialCuerpo = materialCuerpo;
	}

	public String getMaterialCabezal() {
		return materialCabezal;
	}

	public void setMaterialCabezal(String materialCabezal) {
		this.materialCabezal = materialCabezal;
	}

	public BigDecimal getEspesorNominalCuerpo() {
		return espesorNominalCuerpo;
	}

	public void setEspesorNominalCuerpo(BigDecimal espesorNominalCuerpo) {
		this.espesorNominalCuerpo = espesorNominalCuerpo;
	}

	public BigDecimal getEspesorNominalCabezal() {
		return espesorNominalCabezal;
	}

	public void setEspesorNominalCabezal(BigDecimal espesorNominalCabezal) {
		this.espesorNominalCabezal = espesorNominalCabezal;
	}

	public Long getIdFormaMontaje() {
		return idFormaMontaje;
	}

	public void setIdFormaMontaje(Long idFormaMontaje) {
		this.idFormaMontaje = idFormaMontaje;
	}

	public Long getIdNormaDisenoFabricacion() {
		return idNormaDisenoFabricacion;
	}

	public void setIdNormaDisenoFabricacion(Long idNormaDisenoFabricacion) {
		this.idNormaDisenoFabricacion = idNormaDisenoFabricacion;
	}

	public Long getIdRadiagrafiadoLongitudinal() {
		return idRadiagrafiadoLongitudinal;
	}

	public void setIdRadiagrafiadoLongitudinal(Long idRadiagrafiadoLongitudinal) {
		this.idRadiagrafiadoLongitudinal = idRadiagrafiadoLongitudinal;
	}

	public Long getIdRadiagrafiadoCircunferencial() {
		return idRadiagrafiadoCircunferencial;
	}

	public void setIdRadiagrafiadoCircunferencial(
			Long idRadiagrafiadoCircunferencial) {
		this.idRadiagrafiadoCircunferencial = idRadiagrafiadoCircunferencial;
	}

	public BigDecimal getPresionDiseno() {
		return presionDiseno;
	}

	public void setPresionDiseno(BigDecimal presionDiseno) {
		this.presionDiseno = presionDiseno;
	}

	public Date getFechaCertificacion() {
		return fechaCertificacion;
	}

	public void setFechaCertificacion(Date fechaCertificacion) {
		this.fechaCertificacion = fechaCertificacion;
	}

	public Long getIdCertificadoPor() {
		return idCertificadoPor;
	}

	public void setIdCertificadoPor(Long idCertificadoPor) {
		this.idCertificadoPor = idCertificadoPor;
	}

	public String getNombreInspector() {
		return nombreInspector;
	}

	public void setNombreInspector(String nombreInspector) {
		this.nombreInspector = nombreInspector;
	}

	public String getNombreOrganismoAcreditadoInacal() {
		return nombreOrganismoAcreditadoInacal;
	}

	public void setNombreOrganismoAcreditadoInacal(
			String nombreOrganismoAcreditadoInacal) {
		this.nombreOrganismoAcreditadoInacal = nombreOrganismoAcreditadoInacal;
	}

	public String getCertificadoConformidad() {
		return certificadoConformidad;
	}

	public void setCertificadoConformidad(String certificadoConformidad) {
		this.certificadoConformidad = certificadoConformidad;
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

	//AFC
	public Long getIdUMAreaSuperficieExterna() {
		return idUMAreaSuperficieExterna;
	}

	public void setIdUMAreaSuperficieExterna(Long idUMAreaSuperficieExterna) {
		this.idUMAreaSuperficieExterna = idUMAreaSuperficieExterna;
	}

	public Long getIdTtipoDiametroExterior() {
		return idTtipoDiametroExterior;
	}

	public void setIdTtipoDiametroExterior(Long idTtipoDiametroExterior) {
		this.idTtipoDiametroExterior = idTtipoDiametroExterior;
	}

	public BigDecimal getDiametroCuerpo() {
		return diametroCuerpo;
	}

	public void setDiametroCuerpo(BigDecimal diametroCuerpo) {
		this.diametroCuerpo = diametroCuerpo;
	}

	public Long getIdTipoDiametroCuerpo() {
		return idTipoDiametroCuerpo;
	}

	public void setIdTipoDiametroCuerpo(Long idTipoDiametroCuerpo) {
		this.idTipoDiametroCuerpo = idTipoDiametroCuerpo;
	}

	//AFC
		
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idItem != null ? idItem.hashCode() : 0);
        return hash;
    }

	@Override
    public boolean equals(Object object) {
        if (!(object instanceof PghTanqueGlpPlantaEnvasadoraTmp)) {
            return false;
        }
        PghTanqueGlpPlantaEnvasadoraTmp other = (PghTanqueGlpPlantaEnvasadoraTmp) object;
        if ((this.idItem == null && other.idItem != null)
                || (this.idItem != null && !this.idItem
                .equals(other.idItem))) {
            return false;
        }
        return true;
    }

}
