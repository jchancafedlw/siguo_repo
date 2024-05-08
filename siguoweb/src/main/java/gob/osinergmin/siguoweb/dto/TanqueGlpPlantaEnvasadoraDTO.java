package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class TanqueGlpPlantaEnvasadoraDTO extends GenericDTO implements Serializable{
	
	private static final long serialVersionUID = 1L;
    
    private Long idTanqueGlpPlantaEnv;
    private Long idUnidadSupervisada;
    private Integer numero;
    private String numeroSerie;
    private Long idEstadoTanque;
    private String estadoTanque;
    private String fechaInstalacion;
    private BigDecimal capacidadTotal;
    private Long idMesFabricacion;
    private String mesFabricacion;
    private Integer anioFabricacion;
    private String nombreFabricante;
    private Long idTipoTanque;
    private String tipoTanque; 
    private BigDecimal areaSuperficieExternaTanque;
    private Long idTipoCabezal;
    private String tipoCabezal;
    private BigDecimal longitudTotal;
    private BigDecimal diametroExterior;
    private String materialCuerpo;
    private String materialCabezal;
    private BigDecimal espesorNominalCuerpo;
    private BigDecimal espesorNominalCabezal;
    private Long idFormaMontaje;
    private String formaMontaje;
    private Long idNormaDisenoFabricacion;
    private String normaDisenoFabricacion;
    private Long idRadiagrafiadoLongitudinal;
    private String radiagrafiadoLongitudinal;
    private Long idRadiagrafiadoCircunferencial;
    private String radiagrafiadoCircunferencial;
    private BigDecimal presionDiseno;
    private String fechaCertificacion;
    private Long idCertificadoPor;
    private String certificadoPor;
    private String nombreInspector;
    private String nombreOrganismoAcreditadoInacal;
    private String certificadoConformidad;
    private String estadoRegistro;
    //AFC
    private Long idUMAreaSuperficieExterna;  
    private String umAreaSuperficieExterna;  
    private Long idTtipoDiametroExterior;
    private String tipoDiametroExterior;
    private BigDecimal diametroCuerpo;
    private Long idTipoDiametroCuerpo;
    private String tipoDiametroCuerpo;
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
	public String getFechaInstalacion() {
		return fechaInstalacion;
	}
	public void setFechaInstalacion(String fechaInstalacion) {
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
	public String getMesFabricacion() {
		return mesFabricacion;
	}
	public void setMesFabricacion(String mesFabricacion) {
		this.mesFabricacion = mesFabricacion;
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
	public String getTipoTanque() {
		return tipoTanque;
	}
	public void setTipoTanque(String tipoTanque) {
		this.tipoTanque = tipoTanque;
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
	public String getTipoCabezal() {
		return tipoCabezal;
	}
	public void setTipoCabezal(String tipoCabezal) {
		this.tipoCabezal = tipoCabezal;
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
	public String getFormaMontaje() {
		return formaMontaje;
	}
	public void setFormaMontaje(String formaMontaje) {
		this.formaMontaje = formaMontaje;
	}
	public Long getIdNormaDisenoFabricacion() {
		return idNormaDisenoFabricacion;
	}
	public void setIdNormaDisenoFabricacion(Long idNormaDisenoFabricacion) {
		this.idNormaDisenoFabricacion = idNormaDisenoFabricacion;
	}
	public String getNormaDisenoFabricacion() {
		return normaDisenoFabricacion;
	}
	public void setNormaDisenoFabricacion(String normaDisenoFabricacion) {
		this.normaDisenoFabricacion = normaDisenoFabricacion;
	}
	public Long getIdRadiagrafiadoLongitudinal() {
		return idRadiagrafiadoLongitudinal;
	}
	public void setIdRadiagrafiadoLongitudinal(Long idRadiagrafiadoLongitudinal) {
		this.idRadiagrafiadoLongitudinal = idRadiagrafiadoLongitudinal;
	}
	public String getRadiagrafiadoLongitudinal() {
		return radiagrafiadoLongitudinal;
	}
	public void setRadiagrafiadoLongitudinal(String radiagrafiadoLongitudinal) {
		this.radiagrafiadoLongitudinal = radiagrafiadoLongitudinal;
	}
	public Long getIdRadiagrafiadoCircunferencial() {
		return idRadiagrafiadoCircunferencial;
	}
	public void setIdRadiagrafiadoCircunferencial(
			Long idRadiagrafiadoCircunferencial) {
		this.idRadiagrafiadoCircunferencial = idRadiagrafiadoCircunferencial;
	}
	public String getRadiagrafiadoCircunferencial() {
		return radiagrafiadoCircunferencial;
	}
	public void setRadiagrafiadoCircunferencial(String radiagrafiadoCircunferencial) {
		this.radiagrafiadoCircunferencial = radiagrafiadoCircunferencial;
	}
	public BigDecimal getPresionDiseno() {
		return presionDiseno;
	}
	public void setPresionDiseno(BigDecimal presionDiseno) {
		this.presionDiseno = presionDiseno;
	}
	public String getFechaCertificacion() {
		return fechaCertificacion;
	}
	public void setFechaCertificacion(String fechaCertificacion) {
		this.fechaCertificacion = fechaCertificacion;
	}
	public Long getIdCertificadoPor() {
		return idCertificadoPor;
	}
	public void setIdCertificadoPor(Long idCertificadoPor) {
		this.idCertificadoPor = idCertificadoPor;
	}
	public String getCertificadoPor() {
		return certificadoPor;
	}
	public void setCertificadoPor(String certificadoPor) {
		this.certificadoPor = certificadoPor;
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
	public String getEstadoTanque() {
		return estadoTanque;
	}
	public void setEstadoTanque(String estadoTanque) {
		this.estadoTanque = estadoTanque;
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
	//AFC  
	public Long getIdUMAreaSuperficieExterna() {
		return idUMAreaSuperficieExterna;
	}
	public void setIdUMAreaSuperficieExterna(Long idUMAreaSuperficieExterna) {
		this.idUMAreaSuperficieExterna = idUMAreaSuperficieExterna;
	}
	public String getUmAreaSuperficieExterna() {
		return umAreaSuperficieExterna;
	}
	public void setUmAreaSuperficieExterna(String umAreaSuperficieExterna) {
		this.umAreaSuperficieExterna = umAreaSuperficieExterna;
	}
	public Long getIdTtipoDiametroExterior() {
		return idTtipoDiametroExterior;
	}
	public void setIdTtipoDiametroExterior(Long idTtipoDiametroExterior) {
		this.idTtipoDiametroExterior = idTtipoDiametroExterior;
	}
	public String getTipoDiametroExterior() {
		return tipoDiametroExterior;
	}
	public void setTipoDiametroExterior(String tipoDiametroExterior) {
		this.tipoDiametroExterior = tipoDiametroExterior;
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
	public String getTipoDiametroCuerpo() {
		return tipoDiametroCuerpo;
	}
	public void setTipoDiametroCuerpo(String tipoDiametroCuerpo) {
		this.tipoDiametroCuerpo = tipoDiametroCuerpo;
	}
	
	//AFC

}
