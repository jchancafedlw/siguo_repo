package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "NPS_VW_EXP_FICHA_TEC_TANQ_GLP")
@NamedQueries({
    @NamedQuery(name = "ExportarFichaTecnicaTanquesGlp.findAll", query = "SELECT us FROM ExportarFichaTecnicaTanquesGlp us"),
    @NamedQuery(name = "ExportarFichaTecnicaTanquesGlp.findByFiltro", query = "SELECT us FROM ExportarFichaTecnicaTanquesGlp us WHERE 1=1 AND "
    		+ " us.registroHidrocarburo LIKE :registroHidrocarburo AND "
			 + " us.codigoOsinergmin LIKE :codigoOsinergmin AND "
			 + " us.direccionOperativa LIKE :direccionOperativa AND "
			 + " us.ruc LIKE :ruc AND "
			 + " us.departamento LIKE :departamento AND " 
			 + " us.provincia LIKE :provincia AND "
			 + " us.numeroSerieTanque LIKE :numeroSerieTanque AND "
			 + " us.distrito LIKE :distrito AND " 
			 + " us.razonSocial LIKE :razonSocial "
    		) 
})
public class ExportarFichaTecnicaTanquesGlp {
	
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name ="ID_ITEM")
	private Long idItem;
	
	@Column(name ="ID_UNIDAD_SUPERVISADA")
	private Long idUnidadSupervisada;
	
	@Column(name ="CO_OSINERGMIN")
	private String codigoOsinergmin;
	
    @Column(name = "RUC")
    private String ruc;
	
	@Column(name ="DE_REGISTRO_HIDROCARBURO")
	private String registroHidrocarburo;
	
	@Column(name ="DE_ESTADO_RHO")
	private String estadoRHO;
	
	@Column(name ="DE_RAZON_SOCIAL")
	private String razonSocial;
	
	@Column(name ="ID_AGENTE_ACTIVIDAD")
	private Long idAgenteActividad;
	
	@Column(name ="DE_AGENTE_ACTIVIDAD")
	private String descripcionAgenteActividad;
	
    @Column(name = "DIRECCION_OPERATIVA")
    private String direccionOperativa;

    @Column(name = "DISTRITO")
    private String distrito;
    
    @Column(name = "PROVINCIA")
    private String provincia;
    
    @Column(name = "DEPARTAMENTO")
    private String departamento;
	
	@Column(name ="NU_TANQUE_TAN")
	private String numeroTanque;
	
	@Column(name ="NU_SERIE_TAN")
	private String numeroSerieTanque;
	
	@Column(name ="DE_ESTADO_TANQUE")
	private String estadoTanque;
	
	@Column(name ="DE_MES_FABRICACION")
	private String mesFabricacionTanque;
	
	@Column(name ="NU_ANIO_FABRICACION")
	private String anioFabricacionTanque;
	
	@Column(name ="NO_FABRICANTE")
	private String nombreFabricanteTanque;
	
	@Column(name ="FE_INSTALACION")
	private Date fechaInstalacionTanque;
	
	@Column(name ="DE_CUENTA_SIST_REDUNDANTE")
	private String cuentaSistemaRedundanteTanque;
	
	@Column(name ="ID_FORMA_MONTAJE")
	private Integer idFormaMontajeTanque;
	
	@Column(name ="DE_FORMA_MONTAJE")
	private String formaMontajeTanque;
	
	@Column(name ="DE_PROPIETARIO_TANQUE")
	private String propietarioTanque;
	
	@Column(name ="CO_ASME_FAB")
	private String codigoAsmeSeccionDivisionEdicion;
	
	@Column(name ="NU_CAPACIDAD_TANQUE_FAB")
	private BigDecimal capacidadTanqueFabricacion;
	
	@Column(name ="ID_TIPO_TANQUE_FAB")
	private Long idTipoTanqueFabricacion;
	
	@Column(name ="DE_TIPO_TANQUE_FAB")
	private String tipoTanqueFabricacion;
	
	@Column(name ="NU_PRESION_DISENO_CUERPO_FAB")
	private BigDecimal maximoPresionTrabajoAdmisible;
	
	@Column(name ="NU_PRESION_PRUE_HIDRO_FAB")
	private BigDecimal presionPruebaHidrostatica;
	
	@Column(name ="DE_MATERIAL_CUER")
	private String materialCuerpo;
	
	@Column(name ="NU_ESPESOR_NOMINAL_CUER")
	private BigDecimal espesorNominalCuerpo;
	
	@Column(name ="NU_LONGITUD_TOTAL_CUER")
	private BigDecimal longitudTotalCuerpo;
	
	@Column(name ="NU_DIAMETRO_INTERIOR_CUER")
	private BigDecimal diametroInteriorCuerpo;
	
	@Column(name ="DE_MATERIAL_CAB")
	private String materialCabezal;
	
	@Column(name ="NU_ESPESOR_NOMINAL_CAB")
	private BigDecimal espesorNominalCabezal;
	
	@Column(name ="DE_NRO_CERT_CONFORM_CC")
	private String numeroCertificadoCertConformidad;
	
	@Column(name ="DE_ORG_CERTIFICACION_CC")
	private String organismoCertConformidad;
	
	@Column(name ="FE_CERTIFICACION_CC")
	private Date fechaCertConformidad;
	
	@Column(name ="DE_CERTIFICADO_AUT_FAB_RD")
	private String numeroCerticadoAutorizacionFabricanteReporteDato;
	
	@Column(name ="DE_AGENCIA_AUT_NB_RD")
	private String agenciaAutorizadaNationaBoardReporteDato;
	
	@Column(name ="DE_INSPECTOR_AUT_RD")
	private String inspeccionAutorizadoReporteDato;
	
	@Column(name ="FE_INSPECCION_RD")
	private Date fechaInspeccionReporteDato;
	
	@Column(name ="DE_NRO_CERTIFICADO_CI")
	private String numeroCertificadoInspeccion;
	
	@Column(name ="DE_ORGANISMO_INSPECCION_CI")
	private String organismoInspeccionCertificadoInspeccion;
	
	@Column(name ="CO_INSPECCION_CI")
	private String codigoInspeccionCertificadoInspeccion;
	
	@Column(name ="FE_CERTIFICACION_CI")
	private Date fechaCertificacionCertificadoInspeccion;
	
	@Column(name ="NU_VIDA_REMANENTE_CI")
	private Integer vidaRemanenteCertificadoInspeccion;
	
	@Column(name ="FE_PROX_INS_EXTERNA_CI")
	private Date fechaProximaInspeccionExternaCertificadoInspeccion;
	
	@Column(name ="FE_PROX_INS_INTERNA_CI")
	private Date fechaProximaInspeccionInternaCertificadoInspeccion;
	
	@Column(name ="DE_INFORMACION_ENVIADA")
	private String informacionEnviada;

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getCodigoOsinergmin() {
		return codigoOsinergmin;
	}

	public void setCodigoOsinergmin(String codigoOsinergmin) {
		this.codigoOsinergmin = codigoOsinergmin;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getRegistroHidrocarburo() {
		return registroHidrocarburo;
	}

	public void setRegistroHidrocarburo(String registroHidrocarburo) {
		this.registroHidrocarburo = registroHidrocarburo;
	}

	public String getEstadoRHO() {
		return estadoRHO;
	}

	public void setEstadoRHO(String estadoRHO) {
		this.estadoRHO = estadoRHO;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public Long getIdAgenteActividad() {
		return idAgenteActividad;
	}

	public void setIdAgenteActividad(Long idAgenteActividad) {
		this.idAgenteActividad = idAgenteActividad;
	}

	public String getDescripcionAgenteActividad() {
		return descripcionAgenteActividad;
	}

	public void setDescripcionAgenteActividad(String descripcionAgenteActividad) {
		this.descripcionAgenteActividad = descripcionAgenteActividad;
	}

	public String getDireccionOperativa() {
		return direccionOperativa;
	}

	public void setDireccionOperativa(String direccionOperativa) {
		this.direccionOperativa = direccionOperativa;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public String getNumeroTanque() {
		return numeroTanque;
	}

	public void setNumeroTanque(String numeroTanque) {
		this.numeroTanque = numeroTanque;
	}

	public String getNumeroSerieTanque() {
		return numeroSerieTanque;
	}

	public void setNumeroSerieTanque(String numeroSerieTanque) {
		this.numeroSerieTanque = numeroSerieTanque;
	}

	public String getEstadoTanque() {
		return estadoTanque;
	}

	public void setEstadoTanque(String estadoTanque) {
		this.estadoTanque = estadoTanque;
	}

	public String getMesFabricacionTanque() {
		return mesFabricacionTanque;
	}

	public void setMesFabricacionTanque(String mesFabricacionTanque) {
		this.mesFabricacionTanque = mesFabricacionTanque;
	}

	public String getAnioFabricacionTanque() {
		return anioFabricacionTanque;
	}

	public void setAnioFabricacionTanque(String anioFabricacionTanque) {
		this.anioFabricacionTanque = anioFabricacionTanque;
	}

	public String getNombreFabricanteTanque() {
		return nombreFabricanteTanque;
	}

	public void setNombreFabricanteTanque(String nombreFabricanteTanque) {
		this.nombreFabricanteTanque = nombreFabricanteTanque;
	}

	public Date getFechaInstalacionTanque() {
		return fechaInstalacionTanque;
	}

	public void setFechaInstalacionTanque(Date fechaInstalacionTanque) {
		this.fechaInstalacionTanque = fechaInstalacionTanque;
	}

	public String getCuentaSistemaRedundanteTanque() {
		return cuentaSistemaRedundanteTanque;
	}

	public void setCuentaSistemaRedundanteTanque(String cuentaSistemaRedundanteTanque) {
		this.cuentaSistemaRedundanteTanque = cuentaSistemaRedundanteTanque;
	}

	public Integer getIdFormaMontajeTanque() {
		return idFormaMontajeTanque;
	}

	public void setIdFormaMontajeTanque(Integer idFormaMontajeTanque) {
		this.idFormaMontajeTanque = idFormaMontajeTanque;
	}

	public String getFormaMontajeTanque() {
		return formaMontajeTanque;
	}

	public void setFormaMontajeTanque(String formaMontajeTanque) {
		this.formaMontajeTanque = formaMontajeTanque;
	}

	public String getPropietarioTanque() {
		return propietarioTanque;
	}

	public void setPropietarioTanque(String propietarioTanque) {
		this.propietarioTanque = propietarioTanque;
	}

	public String getCodigoAsmeSeccionDivisionEdicion() {
		return codigoAsmeSeccionDivisionEdicion;
	}

	public void setCodigoAsmeSeccionDivisionEdicion(String codigoAsmeSeccionDivisionEdicion) {
		this.codigoAsmeSeccionDivisionEdicion = codigoAsmeSeccionDivisionEdicion;
	}

	public BigDecimal getCapacidadTanqueFabricacion() {
		return capacidadTanqueFabricacion;
	}

	public void setCapacidadTanqueFabricacion(BigDecimal capacidadTanqueFabricacion) {
		this.capacidadTanqueFabricacion = capacidadTanqueFabricacion;
	}

	public Long getIdTipoTanqueFabricacion() {
		return idTipoTanqueFabricacion;
	}

	public void setIdTipoTanqueFabricacion(Long idTipoTanqueFabricacion) {
		this.idTipoTanqueFabricacion = idTipoTanqueFabricacion;
	}

	public String getTipoTanqueFabricacion() {
		return tipoTanqueFabricacion;
	}

	public void setTipoTanqueFabricacion(String tipoTanqueFabricacion) {
		this.tipoTanqueFabricacion = tipoTanqueFabricacion;
	}

	public BigDecimal getMaximoPresionTrabajoAdmisible() {
		return maximoPresionTrabajoAdmisible;
	}

	public void setMaximoPresionTrabajoAdmisible(BigDecimal maximoPresionTrabajoAdmisible) {
		this.maximoPresionTrabajoAdmisible = maximoPresionTrabajoAdmisible;
	}

	public BigDecimal getPresionPruebaHidrostatica() {
		return presionPruebaHidrostatica;
	}

	public void setPresionPruebaHidrostatica(BigDecimal presionPruebaHidrostatica) {
		this.presionPruebaHidrostatica = presionPruebaHidrostatica;
	}

	public String getMaterialCuerpo() {
		return materialCuerpo;
	}

	public void setMaterialCuerpo(String materialCuerpo) {
		this.materialCuerpo = materialCuerpo;
	}

	public BigDecimal getEspesorNominalCuerpo() {
		return espesorNominalCuerpo;
	}

	public void setEspesorNominalCuerpo(BigDecimal espesorNominalCuerpo) {
		this.espesorNominalCuerpo = espesorNominalCuerpo;
	}

	public BigDecimal getLongitudTotalCuerpo() {
		return longitudTotalCuerpo;
	}

	public void setLongitudTotalCuerpo(BigDecimal longitudTotalCuerpo) {
		this.longitudTotalCuerpo = longitudTotalCuerpo;
	}

	public BigDecimal getDiametroInteriorCuerpo() {
		return diametroInteriorCuerpo;
	}

	public void setDiametroInteriorCuerpo(BigDecimal diametroInteriorCuerpo) {
		this.diametroInteriorCuerpo = diametroInteriorCuerpo;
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

	public String getNumeroCertificadoCertConformidad() {
		return numeroCertificadoCertConformidad;
	}

	public void setNumeroCertificadoCertConformidad(String numeroCertificadoCertConformidad) {
		this.numeroCertificadoCertConformidad = numeroCertificadoCertConformidad;
	}

	public String getOrganismoCertConformidad() {
		return organismoCertConformidad;
	}

	public void setOrganismoCertConformidad(String organismoCertConformidad) {
		this.organismoCertConformidad = organismoCertConformidad;
	}

	public Date getFechaCertConformidad() {
		return fechaCertConformidad;
	}

	public void setFechaCertConformidad(Date fechaCertConformidad) {
		this.fechaCertConformidad = fechaCertConformidad;
	}

	public String getNumeroCerticadoAutorizacionFabricanteReporteDato() {
		return numeroCerticadoAutorizacionFabricanteReporteDato;
	}

	public void setNumeroCerticadoAutorizacionFabricanteReporteDato(
			String numeroCerticadoAutorizacionFabricanteReporteDato) {
		this.numeroCerticadoAutorizacionFabricanteReporteDato = numeroCerticadoAutorizacionFabricanteReporteDato;
	}

	public String getAgenciaAutorizadaNationaBoardReporteDato() {
		return agenciaAutorizadaNationaBoardReporteDato;
	}

	public void setAgenciaAutorizadaNationaBoardReporteDato(String agenciaAutorizadaNationaBoardReporteDato) {
		this.agenciaAutorizadaNationaBoardReporteDato = agenciaAutorizadaNationaBoardReporteDato;
	}

	public String getInspeccionAutorizadoReporteDato() {
		return inspeccionAutorizadoReporteDato;
	}

	public void setInspeccionAutorizadoReporteDato(String inspeccionAutorizadoReporteDato) {
		this.inspeccionAutorizadoReporteDato = inspeccionAutorizadoReporteDato;
	}

	public Date getFechaInspeccionReporteDato() {
		return fechaInspeccionReporteDato;
	}

	public void setFechaInspeccionReporteDato(Date fechaInspeccionReporteDato) {
		this.fechaInspeccionReporteDato = fechaInspeccionReporteDato;
	}

	public String getNumeroCertificadoInspeccion() {
		return numeroCertificadoInspeccion;
	}

	public void setNumeroCertificadoInspeccion(String numeroCertificadoInspeccion) {
		this.numeroCertificadoInspeccion = numeroCertificadoInspeccion;
	}

	public String getOrganismoInspeccionCertificadoInspeccion() {
		return organismoInspeccionCertificadoInspeccion;
	}

	public void setOrganismoInspeccionCertificadoInspeccion(String organismoInspeccionCertificadoInspeccion) {
		this.organismoInspeccionCertificadoInspeccion = organismoInspeccionCertificadoInspeccion;
	}

	public String getCodigoInspeccionCertificadoInspeccion() {
		return codigoInspeccionCertificadoInspeccion;
	}

	public void setCodigoInspeccionCertificadoInspeccion(String codigoInspeccionCertificadoInspeccion) {
		this.codigoInspeccionCertificadoInspeccion = codigoInspeccionCertificadoInspeccion;
	}

	public Date getFechaCertificacionCertificadoInspeccion() {
		return fechaCertificacionCertificadoInspeccion;
	}

	public void setFechaCertificacionCertificadoInspeccion(Date fechaCertificacionCertificadoInspeccion) {
		this.fechaCertificacionCertificadoInspeccion = fechaCertificacionCertificadoInspeccion;
	}

	public Integer getVidaRemanenteCertificadoInspeccion() {
		return vidaRemanenteCertificadoInspeccion;
	}

	public void setVidaRemanenteCertificadoInspeccion(Integer vidaRemanenteCertificadoInspeccion) {
		this.vidaRemanenteCertificadoInspeccion = vidaRemanenteCertificadoInspeccion;
	}

	public Date getFechaProximaInspeccionExternaCertificadoInspeccion() {
		return fechaProximaInspeccionExternaCertificadoInspeccion;
	}

	public void setFechaProximaInspeccionExternaCertificadoInspeccion(
			Date fechaProximaInspeccionExternaCertificadoInspeccion) {
		this.fechaProximaInspeccionExternaCertificadoInspeccion = fechaProximaInspeccionExternaCertificadoInspeccion;
	}

	public Date getFechaProximaInspeccionInternaCertificadoInspeccion() {
		return fechaProximaInspeccionInternaCertificadoInspeccion;
	}

	public void setFechaProximaInspeccionInternaCertificadoInspeccion(
			Date fechaProximaInspeccionInternaCertificadoInspeccion) {
		this.fechaProximaInspeccionInternaCertificadoInspeccion = fechaProximaInspeccionInternaCertificadoInspeccion;
	}

	public String getInformacionEnviada() {
		return informacionEnviada;
	}

	public void setInformacionEnviada(String informacionEnviada) {
		this.informacionEnviada = informacionEnviada;
	}

}
