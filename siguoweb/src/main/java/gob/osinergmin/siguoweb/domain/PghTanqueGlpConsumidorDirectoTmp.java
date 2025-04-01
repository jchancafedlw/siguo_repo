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
@Table(name = "PGH_TT_TANQUE_GLP_CD")

@NamedQueries({ 
	@NamedQuery(name = "PghTanqueGlpConsumidorDirectoTmp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghTanqueGlpConsumidorDirectoTmp p "),
	@NamedQuery(name = "PghTanqueGlpConsumidorDirectoTmp.findUltimoByIdTanqueGlpConsumidorDir", query = "select p from PghTanqueGlpConsumidorDirectoTmp p where p.idTanqueGlpConsumidorDir = :idTanqueGlpConsumidorDir and p.flagUltimaVersion = :flagUltimaVersion"),
})

public class PghTanqueGlpConsumidorDirectoTmp extends GenericoDomain implements Serializable {
	
	private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ITEM", nullable = false)
    private Long idItem;
    
    @Column(name = "ID_TANQUE_GLP_CD")
    private Long idTanqueGlpConsumidorDir;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
   
    @Column(name = "NU_TANQUE", updatable = false)
    private Integer numero;
    
    @Column(name = "NU_SERIE")
    private String numeroSerie;
    
    @Column(name = "ID_ESTADO_TANQUE")
    private Long idEstadoTanque;
    
    @Column(name = "ID_MES_FABRICACION")
    private Long idMesFabricacion;
    
    @Column(name = "ANIO_FABRICACION")
    private Integer anioFabricacion;

    @Column(name = "NO_FABRICANTE")
    private String nombreFabricante;

    @Column(name = "FE_INSTALACION")
    @Temporal(TemporalType.DATE)
    private Date fechaInstalacion;
    
    @Column(name = "ID_FORMA_MONTAJE")
    private Long idFormaMontaje;

    @Column(name = "CO_FABRICACION")
    private String codigoFabricacion;
    
    @Column(name = "CAPACIDAD_TANQUE")
    private BigDecimal capacidadTanque;
    
    @Column(name = "ID_TIPO_TANQUE")
    private Long idTipoTanque;
    
    @Column(name = "ID_TIPO_CABEZAL")
    private Long idTipoCabezal;
    
    @Column(name = "MATERIAL_CABEZAL")
    private String materialCabezal;
    
    @Column(name = "ESPESOR_NOMINAL_CABEZAL")
    private BigDecimal espesorNominalCabezal;
    
    @Column(name = "LONGITUD_TOTAL_CUERPO")
    private BigDecimal longitudTotalCuerpo;
    
    @Column(name = "MATERIAL_CUERPO")
    private String materialCuerpo;

    @Column(name = "ESPESOR_CUERPO")
    private BigDecimal espesorCuerpo;
    
    @Column(name = "PRESION_DISENO_CUERPO")
    private BigDecimal presionDisenoCuerpo;
    
    @Column(name = "PRESION_PRUEBA_HIDROSTATICA")
    private BigDecimal presionPruebaHidrostatica;
   
    @Column(name = "CERTIFICADO_CONFORMIDAD")
    private String certificadoConformidad;
    
    @Column(name = "EMPRESA_CERTIFICACION")
    private String empresaCertificacion;
    
    @Column(name = "FE_CERTIFICACION")
    @Temporal(TemporalType.DATE)
    private Date fechaCertificacion;
    
    
    @Column(name = "CERTIFICADO_AUT_FAB_RD")
    private String certificadorAutorizacionReporteDatos;
    
    @Column(name = "NO_FABRICANTE_RD")
    private String nombreFabricanteReporteDatos;
    
    @Column(name = "AGENCIA_AUT_NB_RD")
    private String agenciaAutorizadaNbReporteDatos;
    
    @Column(name = "INSPECTOR_AUT_RD")
    private String inspectorAuotorizadoReporteDatos;
    
    @Column(name = "FE_INSPECCION_RD")
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccionReporteDatos;
    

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
    
    //afc
    @Column(name = "DIAMETRO_EXTERIOR")
    private BigDecimal diametroExterior;
    
    @Column(name = "NUMERO_CERTIFICADO_CI")
    private String numeroCertificadoCI;

    @Column(name = "ORGANISMO_INSPECCION_CI")
    private String organismoInsperccionCI;
    
    @Column(name = "CODIGO_INSPECCION_CI")
    private String codigoInsperccionCI;
    
    @Column(name = "FECHA_CERTIFICACION_CI")
    @Temporal(TemporalType.DATE)
    private Date fechaCertificacionCI;
    
    @Column(name = "ANIO_FABRICACION_CI")
    private Integer anioCertificacionCI;
    
    @Column(name = "FABRICACION_CI")
    private String fabricacionCI;
    
    @Column(name = "VIDA_REMANENTE_CI")
    private BigDecimal vidaRemaneteCI;
    
    @Column(name = "FECHA_PROX_INS_EXTERNA_CI")
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccionExternaCI;
    
    @Column(name = "FECHA_PROX_INS_INTERNA_CI")
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccionInternaCI;
    
	@Column(name = "ID_PROP_TANQUE")
	private Long idPropTanque;

    @Column(name = "FLAG_DISTANCIA_SEG")
    private String flagDistanciaSeg;
    //afc
    
    
	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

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

	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(Date fechaInstalacion) {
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

	public Date getFechaCertificacion() {
		return fechaCertificacion;
	}

	public void setFechaCertificacion(Date fechaCertificacion) {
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

	public Date getFechaInspeccionReporteDatos() {
		return fechaInspeccionReporteDatos;
	}

	public void setFechaInspeccionReporteDatos(Date fechaInspeccionReporteDatos) {
		this.fechaInspeccionReporteDatos = fechaInspeccionReporteDatos;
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

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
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

	public Date getFechaCertificacionCI() {
		return fechaCertificacionCI;
	}

	public void setFechaCertificacionCI(Date fechaCertificacionCI) {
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

	public Date getFechaInspeccionExternaCI() {
		return fechaInspeccionExternaCI;
	}

	public void setFechaInspeccionExternaCI(Date fechaInspeccionExternaCI) {
		this.fechaInspeccionExternaCI = fechaInspeccionExternaCI;
	}

	public Date getFechaInspeccionInternaCI() {
		return fechaInspeccionInternaCI;
	}

	public void setFechaInspeccionInternaCI(Date fechaInspeccionInternaCI) {
		this.fechaInspeccionInternaCI = fechaInspeccionInternaCI;
	}

	
	public Long getIdPropTanque() {
		return idPropTanque;
	}

	public void setIdPropTanque(Long idPropTanque) {
		this.idPropTanque = idPropTanque;
	}

	public String getFlagDistanciaSeg() {
		return flagDistanciaSeg;
	}

	public void setFlagDistanciaSeg(String flagDistanciaSeg) {
		this.flagDistanciaSeg = flagDistanciaSeg;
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
        if (!(object instanceof PghTanqueGlpConsumidorDirectoTmp)) {
            return false;
        }
        PghTanqueGlpConsumidorDirectoTmp other = (PghTanqueGlpConsumidorDirectoTmp) object;
        if ((this.idItem == null && other.idItem != null)
                || (this.idItem != null && !this.idItem
                .equals(other.idItem))) {
            return false;
        }
        return true;
    }

}
