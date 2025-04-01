package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TanqueGlpConsumidorDirectoDTO extends GenericDTO implements Serializable{
	
	private static final long serialVersionUID = 1L;
    
    private Long idTanqueGlpConsumidorDir;
    private Long idUnidadSupervisada;
    private Integer numero;
    private String numeroSerie;
    private Long idEstadoTanque;
    private String estadoTanque;
    private Long idMesFabricacion;
    private String mesFabricacion;
    private Integer anioFabricacion;
    private String nombreFabricante;
    private String fechaInstalacion;
    private Long idFormaMontaje;
    private String formaMontaje;
    private String codigoFabricacion;
    private BigDecimal capacidadTanque;
    private Long idTipoTanque;
    private String tipoTanque;
    private Long idTipoCabezal;
    private String tipoCabezal;
    private String materialCabezal;
    private BigDecimal espesorNominalCabezal;
    private BigDecimal longitudTotalCuerpo;
    private String materialCuerpo;
    private BigDecimal espesorCuerpo;
    private BigDecimal presionDisenoCuerpo;
    private BigDecimal presionPruebaHidrostatica;
    private String certificadoConformidad;
    private String empresaCertificacion;
    private String fechaCertificacion;
    private String certificadorAutorizacionReporteDatos;
    private String nombreFabricanteReporteDatos;
    private String agenciaAutorizadaNbReporteDatos;
    private String inspectorAuotorizadoReporteDatos;
    private String fechaInspeccionReporteDatos;
    private String estadoRegistro;
    private BigDecimal diametroExterior;//afc
    private String numeroCertificadoCI;
    private String organismoInsperccionCI;
    private String codigoInsperccionCI;
    private String fechaCertificacionCI;
    private Integer anioCertificacionCI;
    private String fabricacionCI;
    private BigDecimal vidaRemaneteCI;
    private String fechaInspeccionExternaCI;
    private String fechaInspeccionInternaCI;
    private String flagDistanciaSeg; 

	private Long idPropTanque;
	private String propTanque;
    
	public Long getIdTanqueGlpConsumidorDir() {
		return idTanqueGlpConsumidorDir;
	}

	public void setIdTanqueGlpConsumidorDir(Long idTanqueGlpConsumidorDir) {
		this.idTanqueGlpConsumidorDir = idTanqueGlpConsumidorDir;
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

	public String getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(String fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}

	public Long getIdFormaMontaje() {
		return idFormaMontaje;
	}

	public void setIdFormaMontaje(Long idFormaMontaje) {
		this.idFormaMontaje = idFormaMontaje;
	}

	public String getCodigoFabricacion() {
		return codigoFabricacion;
	}

	public void setCodigoFabricacion(String codigoFabricacion) {
		this.codigoFabricacion = codigoFabricacion;
	}

	public BigDecimal getCapacidadTanque() {
		return capacidadTanque;
	}

	public void setCapacidadTanque(BigDecimal capacidadTanque) {
		this.capacidadTanque = capacidadTanque;
	}

	public Long getIdTipoTanque() {
		return idTipoTanque;
	}

	public void setIdTipoTanque(Long idTipoTanque) {
		this.idTipoTanque = idTipoTanque;
	}

	public Long getIdTipoCabezal() {
		return idTipoCabezal;
	}

	public void setIdTipoCabezal(Long idTipoCabezal) {
		this.idTipoCabezal = idTipoCabezal;
	}

	public String getMaterialCabezal() {
		return materialCabezal;
	}

	public void setMaterialCabezal(String materialCabezal) {
		this.materialCabezal = materialCabezal;
	}

	public BigDecimal getEspesorNominalCabezal() {
		return espesorNominalCabezal;
	}

	public void setEspesorNominalCabezal(BigDecimal espesorNominalCabezal) {
		this.espesorNominalCabezal = espesorNominalCabezal;
	}

	public BigDecimal getLongitudTotalCuerpo() {
		return longitudTotalCuerpo;
	}

	public void setLongitudTotalCuerpo(BigDecimal longitudTotalCuerpo) {
		this.longitudTotalCuerpo = longitudTotalCuerpo;
	}

	public String getMaterialCuerpo() {
		return materialCuerpo;
	}

	public void setMaterialCuerpo(String materialCuerpo) {
		this.materialCuerpo = materialCuerpo;
	}

	public BigDecimal getEspesorCuerpo() {
		return espesorCuerpo;
	}

	public void setEspesorCuerpo(BigDecimal espesorCuerpo) {
		this.espesorCuerpo = espesorCuerpo;
	}

	public BigDecimal getPresionDisenoCuerpo() {
		return presionDisenoCuerpo;
	}

	public void setPresionDisenoCuerpo(BigDecimal presionDisenoCuerpo) {
		this.presionDisenoCuerpo = presionDisenoCuerpo;
	}

	public BigDecimal getPresionPruebaHidrostatica() {
		return presionPruebaHidrostatica;
	}

	public void setPresionPruebaHidrostatica(BigDecimal presionPruebaHidrostatica) {
		this.presionPruebaHidrostatica = presionPruebaHidrostatica;
	}

	public String getCertificadoConformidad() {
		return certificadoConformidad;
	}

	public void setCertificadoConformidad(String certificadoConformidad) {
		this.certificadoConformidad = certificadoConformidad;
	}

	public String getEmpresaCertificacion() {
		return empresaCertificacion;
	}

	public void setEmpresaCertificacion(String empresaCertificacion) {
		this.empresaCertificacion = empresaCertificacion;
	}

	public String getFechaCertificacion() {
		return fechaCertificacion;
	}

	public void setFechaCertificacion(String fechaCertificacion) {
		this.fechaCertificacion = fechaCertificacion;
	}

	public String getCertificadorAutorizacionReporteDatos() {
		return certificadorAutorizacionReporteDatos;
	}

	public void setCertificadorAutorizacionReporteDatos(
			String certificadorAutorizacionReporteDatos) {
		this.certificadorAutorizacionReporteDatos = certificadorAutorizacionReporteDatos;
	}

	public String getNombreFabricanteReporteDatos() {
		return nombreFabricanteReporteDatos;
	}

	public void setNombreFabricanteReporteDatos(String nombreFabricanteReporteDatos) {
		this.nombreFabricanteReporteDatos = nombreFabricanteReporteDatos;
	}

	public String getAgenciaAutorizadaNbReporteDatos() {
		return agenciaAutorizadaNbReporteDatos;
	}

	public void setAgenciaAutorizadaNbReporteDatos(
			String agenciaAutorizadaNbReporteDatos) {
		this.agenciaAutorizadaNbReporteDatos = agenciaAutorizadaNbReporteDatos;
	}

	public String getInspectorAuotorizadoReporteDatos() {
		return inspectorAuotorizadoReporteDatos;
	}

	public void setInspectorAuotorizadoReporteDatos(
			String inspectorAuotorizadoReporteDatos) {
		this.inspectorAuotorizadoReporteDatos = inspectorAuotorizadoReporteDatos;
	}

	public String getFechaInspeccionReporteDatos() {
		return fechaInspeccionReporteDatos;
	}

	public void setFechaInspeccionReporteDatos(String fechaInspeccionReporteDatos) {
		this.fechaInspeccionReporteDatos = fechaInspeccionReporteDatos;
	}

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}

	public String getFormaMontaje() {
		return formaMontaje;
	}

	public void setFormaMontaje(String formaMontaje) {
		this.formaMontaje = formaMontaje;
	}

	public String getTipoTanque() {
		return tipoTanque;
	}

	public void setTipoTanque(String tipoTanque) {
		this.tipoTanque = tipoTanque;
	}

	public String getTipoCabezal() {
		return tipoCabezal;
	}

	public void setTipoCabezal(String tipoCabezal) {
		this.tipoCabezal = tipoCabezal;
	}

	public String getEstadoTanque() {
		return estadoTanque;
	}

	public void setEstadoTanque(String estadoTanque) {
		this.estadoTanque = estadoTanque;
	}

	public String getMesFabricacion() {
		return mesFabricacion;
	}

	public void setMesFabricacion(String mesFabricacion) {
		this.mesFabricacion = mesFabricacion;
	}
	
	//AFC
	public BigDecimal getDiametroExterior() {
		return diametroExterior;
	}

	public void setDiametroExterior(BigDecimal diametroExterior) {
		this.diametroExterior = diametroExterior;
	}

	public String getNumeroCertificadoCI() {
		return numeroCertificadoCI;
	}

	public void setNumeroCertificadoCI(String numeroCertificadoCI) {
		this.numeroCertificadoCI = numeroCertificadoCI;
	}

	public String getOrganismoInsperccionCI() {
		return organismoInsperccionCI;
	}

	public void setOrganismoInsperccionCI(String organismoInsperccionCI) {
		this.organismoInsperccionCI = organismoInsperccionCI;
	}

	public String getCodigoInsperccionCI() {
		return codigoInsperccionCI;
	}

	public void setCodigoInsperccionCI(String codigoInsperccionCI) {
		this.codigoInsperccionCI = codigoInsperccionCI;
	}

	public String getFechaCertificacionCI() {
		return fechaCertificacionCI;
	}

	public void setFechaCertificacionCI(String fechaCertificacionCI) {
		this.fechaCertificacionCI = fechaCertificacionCI;
	}

	public Integer getAnioCertificacionCI() {
		return anioCertificacionCI;
	}

	public void setAnioCertificacionCI(Integer anioCertificacionCI) {
		this.anioCertificacionCI = anioCertificacionCI;
	}

	public String getFabricacionCI() {
		return fabricacionCI;
	}

	public void setFabricacionCI(String fabricacionCI) {
		this.fabricacionCI = fabricacionCI;
	}

	public BigDecimal getVidaRemaneteCI() {
		return vidaRemaneteCI;
	}

	public void setVidaRemaneteCI(BigDecimal vidaRemaneteCI) {
		this.vidaRemaneteCI = vidaRemaneteCI;
	}

	public String getFechaInspeccionExternaCI() {
		return fechaInspeccionExternaCI;
	}

	public void setFechaInspeccionExternaCI(String fechaInspeccionExternaCI) {
		this.fechaInspeccionExternaCI = fechaInspeccionExternaCI;
	}

	public String getFechaInspeccionInternaCI() {
		return fechaInspeccionInternaCI;
	}

	public void setFechaInspeccionInternaCI(String fechaInspeccionInternaCI) {
		this.fechaInspeccionInternaCI = fechaInspeccionInternaCI;
	}

	public String getFlagDistanciaSeg() {
		return flagDistanciaSeg;
	}

	public void setFlagDistanciaSeg(String flagDistanciaSeg) {
		this.flagDistanciaSeg = flagDistanciaSeg;
	}

	public Long getIdPropTanque() {
		return idPropTanque;
	}

	public void setIdPropTanque(Long idPropTanque) {
		this.idPropTanque = idPropTanque;
	}

	public String getPropTanque() {
		return propTanque;
	}

	public void setPropTanque(String propTanque) {
		this.propTanque = propTanque;
	}
	
	
	//AFC

}
