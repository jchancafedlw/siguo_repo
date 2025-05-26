/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.util.Constantes;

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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/*
 * @author AFC
 */
@Entity
@Table(name = "SIBAD_SOL_PRUEBA_INSP_PE_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghSolicitudPruebaRepruebaInspeccionPE.findByAllTanqueGLP", query = "SELECT e FROM PghSolicitudPruebaRepruebaInspeccionPE e WHERE e.idUnidadSupervisadaGLP = :idUnidadSupervisadaGLP and " + 
    																																									"(:estado is null or upper(e.estado) like :estado)"),
    @NamedQuery(name = "PghSolicitudPruebaRepruebaInspeccionPE.findByIDSolicitudOPrueba", query = "SELECT e FROM PghSolicitudPruebaRepruebaInspeccionPE e WHERE e.idSolicitudPruebaReprueba = :idSolicitudPruebaReprueba"), 
    
    @NamedQuery(name = "PghSolicitudPruebaRepruebaInspeccionPE.filterAll", query = "SELECT e FROM PghSolicitudPruebaRepruebaInspeccionPE e WHERE e.idUnidadSupervisadaGLP = :idUnidadSupervisadaGLP and " +
                                                                                                                                    " ((:flagInspeccion is null or upper(e.nroSolicitudUnidadSupervisa) like :flagInspeccion) or" +                                                                                                                             
                                                                                                                                    " (:flagInspeccion is null or (case when e.flagInspeccion = 'INSPRE' then 'INSPECCIÓN PREVENTIVA' "+
                                                                                                                                    " when e.flagInspeccion = 'INSA510I' then 'INSPECCIÓN API 510 DURANTE LA INSTALACIÓN' "+
                                                                                                                                    " when e.flagInspeccion = 'INSA510' then 'INSPECCIÓN API 510' "+
                                                                                                                                    " when e.flagInspeccion = 'INSA579' then 'INSPECCIÓN API 579-1/ASME FFS-1' end) like :flagInspeccion) or " +
                                                                                                                                    " (:flagInspeccion is null or upper(e.numeroSerieGLP) like :flagInspeccion)) and " +
                                                                                                                                    " (:estado is null or upper(e.estado) like :estado)"),
    //BUSCAR ULTIMO NUMERO DE SOLICITUD X TIPO PRUEBA
    @NamedQuery(name = "PghSolicitudPruebaRepruebaInspeccionPE.findByUltimoSOL", query = "SELECT a FROM PghSolicitudPruebaRepruebaInspeccionPE a WHERE a.idSolicitudPruebaReprueba = (SELECT max(a.idSolicitudPruebaReprueba)"+
																															" FROM PghSolicitudPruebaRepruebaInspeccionPE a WHERE (a.idUnidSupervTanque = :idUnidSupervTanque or"+
																															" a.idUnidSupervModulo = :idUnidSupervModulo or a.idUnidadSupervisadaGLP = :idUnidadSupervisadaGLP) and"+
    																														" a.tipoPrueba = :tipoPrueba)"),
})

public class PghSolicitudPruebaRepruebaInspeccionPE{
	
	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_SOLICITUD_PRUEBA_REPRUEBA")
    private Long idSolicitudPruebaReprueba;
    @Size(max = 10)
    
    @Column(name = "NRO_SOLICITUD_UNIDAD_SUPERVISA")
    private String nroSolicitudUnidadSupervisa;
    @Size(max = 32)
    
    @Column(name = "ID_TIPO_PRUEBA")
    private Long idTipoPrueba;
    @Size(max = 10)
    
    @Column(name = "TIPO_PRUEBA")
    private String tipoPrueba;
    @Size(max = 200)
    
    @Column(name = "ID_EMPRESA_ACREDITADA")
    private Long idEmpresaAcreditada;
    @Size(max = 10)
    
    @Column(name = "EMPRESA_ACREDITADA")
    private String empresaAcreditada;
    @Size(max = 256)
    
    @Column(name = "ID_UNIDAD_SUPERVISADA_GLP")
    private Long idUnidadSupervisadaGLP;
    
    @Column(name = "ID_UNID_SUPERV_TANQUE")
    private Long idUnidSupervTanque;
    @Size(max = 10)
    
    @Column(name = "EMPRESA_UO_TANQUE")
    private String empresaUOTanque;
    @Size(max = 200)
    
    @Column(name = "ID_UNID_SUPERV_MODULO")
    private Long idUnidSupervModulo;
    @Size(max = 10)
    
    @Column(name = "ID_COMPARTIMIENTO")
    private Long idCompartimiento;
    @Size(max = 10)
    
    @Column(name = "NUMERO_COMPARTIMIENTO")
    private Long numeroCompartimiento;
    @Size(max = 38)
    
    @Column(name = "ID_ALMACENAMIENTO")
    private Long idAlmacenamiento;
    @Size(max = 10)
    
    @Column(name = "NUMERO_TANQUE")
    private String numeroTanque;
    @Size(max = 50)
    
    @Column(name = "NUMERO_SERIE")
    private String numeroSerie;
    
    @Column(name = "ESTADO")
    private String estado;
    @Size(max = 1)
    
    @Column(name = "FECHA_SOLICITUD")
    private Date fechaSolicitud;
    
    @Column(name = "FECHA_CREACION")
    private Date fechaCreacion;
	
	@Column(name = "ID_RESULTADO_PRUEBA_REPRUEBA")
    private Long idResultadoPruebaReprueba;
    
	@Column(name = "FECHA_INICIO")
    private Date fechaInicio;
	
	@Column(name = "FECHA_INSP_EXTERNA")
    private Date fechaExterna;
	
	
	@Column(name = "FECHA_FIN")
    private Date fechaFin;
	
	@Column(name = "RESULTADO_PRUEBA")
    private String resultadoPrueba;
    @Size(max = 1)
    
    @Column(name = "FECHA_PROXIMA_PRUEBA")
    private Date fechaProxPrueba;
	    
    @Column(name = "ID_MODULO")
    private Long idModulo;
    @Size(max = 10)
    
    @Column(name = "ID_CILINDRO_GNV")
    private Long idCilindroGNV;
    
    @Column(name = "NUMERO_MODULO")
    private Long modulo;
    
    @Column(name = "NUMERO_CILINDRO")
    private Long cilindro;
    
    @Column(name = "FECHA_EMISION_CERTIFICADO")
	private Date fechaEmisionCertificado;
    
    @Column(name = "ID_PERSONA_JURIDICA")
    private Long idPersonaJuridica;
    
    @Column(name = "NUMERO_CERTIFICADO")
    private String numeroCertificado;
    @Size(max = 32)
    
    @Column(name = "NUMERO_INFORME")
    private String numeroInforme;
    @Size(max = 32)
    
    @Column(name = "FLAG_INFORME_INDICE_RIESGO")
    private String flagInformeIndiceRiesgo;
    
    // PRUEBA TANQUE GLP
    @Column(name = "ID_TANQUE_GLP")
    private Long idTanqueGLP;
    
    @Column(name = "NUMERO_SERIE_GLP")
    private String numeroSerieGLP;
    		 
    @Column(name = "FLAG_INSPECCION")
    private String flagInspeccion;
    
    @Column(name = "ID_CILINDRO_GNC")
    private Long idCilindroGNC;
    
    public PghSolicitudPruebaRepruebaInspeccionPE() {
    }
    
    public PghSolicitudPruebaRepruebaInspeccionPE(Long idSolicitudPruebaReprueba) {
        this.idSolicitudPruebaReprueba = idSolicitudPruebaReprueba;
    }

	public Long getIdSolicitudPruebaReprueba() {
		return idSolicitudPruebaReprueba;
	}

	public void setIdSolicitudPruebaReprueba(Long idSolicitudPruebaReprueba) {
		this.idSolicitudPruebaReprueba = idSolicitudPruebaReprueba;
	}

	public String getNroSolicitudUnidadSupervisa() {
		return nroSolicitudUnidadSupervisa;
	}

	public void setNroSolicitudUnidadSupervisa(String nroSolicitudUnidadSupervisa) {
		this.nroSolicitudUnidadSupervisa = nroSolicitudUnidadSupervisa;
	}

	public Long getIdTipoPrueba() {
		return idTipoPrueba;
	}

	public void setIdTipoPrueba(Long idTipoPrueba) {
		this.idTipoPrueba = idTipoPrueba;
	}

	public String getTipoPrueba() {
		return tipoPrueba;
	}

	public void setTipoPrueba(String tipoPrueba) {
		this.tipoPrueba = tipoPrueba;
	}

	public Long getIdEmpresaAcreditada() {
		return idEmpresaAcreditada;
	}

	public void setIdEmpresaAcreditada(Long idEmpresaAcreditada) {
		this.idEmpresaAcreditada = idEmpresaAcreditada;
	}

	public String getEmpresaAcreditada() {
		return empresaAcreditada;
	}

	public void setEmpresaAcreditada(String empresaAcreditada) {
		this.empresaAcreditada = empresaAcreditada;
	}

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public Long getNumeroCompartimiento() {
		return numeroCompartimiento;
	}

	public void setNumeroCompartimiento(Long numeroCompartimiento) {
		this.numeroCompartimiento = numeroCompartimiento;
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public String getNumeroTanque() {
		return numeroTanque;
	}

	public void setNumeroTanque(String numeroTanque) {
		this.numeroTanque = numeroTanque;
	}
	
	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	
	public Date getFechaExterna() {
		return fechaExterna;
	}

	public void setFechaExterna(Date fechaExterna) {
		this.fechaExterna = fechaExterna;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}

	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}
	
	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

    
	//---------------------------
	
	public Long getIdUnidSupervTanque() {
		return idUnidSupervTanque;
	}

	public void setIdUnidSupervTanque(Long idUnidSupervTanque) {
		this.idUnidSupervTanque = idUnidSupervTanque;
	}

	public String getEmpresaUOTanque() {
		return empresaUOTanque;
	}

	public void setEmpresaUOTanque(String empresaUOTanque) {
		this.empresaUOTanque = empresaUOTanque;
	}

	public Long getIdUnidSupervModulo() {
		return idUnidSupervModulo;
	}

	public void setIdUnidSupervModulo(Long idUnidSupervModulo) {
		this.idUnidSupervModulo = idUnidSupervModulo;
	}

	public Long getIdResultadoPruebaReprueba() {
		return idResultadoPruebaReprueba;
	}

	public void setIdResultadoPruebaReprueba(Long idResultadoPruebaReprueba) {
		this.idResultadoPruebaReprueba = idResultadoPruebaReprueba;
	}

	public Long getIdModulo() {
		return idModulo;
	}

	public void setIdModulo(Long idModulo) {
		this.idModulo = idModulo;
	}

	public Long getIdCilindroGNV() {
		return idCilindroGNV;
	}

	public void setIdCilindroGNV(Long idCilindroGNV) {
		this.idCilindroGNV = idCilindroGNV;
	}

	public Long getModulo() {
		return modulo;
	}

	public void setModulo(Long modulo) {
		this.modulo = modulo;
	}

	public Long getCilindro() {
		return cilindro;
	}

	public void setCilindro(Long cilindro) {
		this.cilindro = cilindro;
	}
	
	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getResultadoPrueba() {
		return resultadoPrueba;
	}

	public void setResultadoPrueba(String resultadoPrueba) {
		this.resultadoPrueba = resultadoPrueba;
	}

	public Date getFechaProxPrueba() {
		return fechaProxPrueba;
	}

	public void setFechaProxPrueba(Date fechaProxPrueba) {
		this.fechaProxPrueba = fechaProxPrueba;
	}

	public Date getFechaEmisionCertificado() {
		return fechaEmisionCertificado;
	}

	public void setFechaEmisionCertificado(Date fechaEmisionCertificado) {
		this.fechaEmisionCertificado = fechaEmisionCertificado;
	}
	
	public String getNumeroCertificado() {
		return numeroCertificado;
	}

	public void setNumeroCertificado(String numeroCertificado) {
		this.numeroCertificado = numeroCertificado;
	}

	public String getNumeroInforme() {
		return numeroInforme;
	}

	public void setNumeroInforme(String numeroInforme) {
		this.numeroInforme = numeroInforme;
	}
	
	public String getFlagInformeIndiceRiesgo() {
		return flagInformeIndiceRiesgo;
	}

	public void setFlagInformeIndiceRiesgo(String flagInformeIndiceRiesgo) {
		this.flagInformeIndiceRiesgo = flagInformeIndiceRiesgo;
	}
	
	//--------------------------
	
	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Long getIdPersonaJuridica() {
		return idPersonaJuridica;
	}

	public void setIdPersonaJuridica(Long idPersonaJuridica) {
		this.idPersonaJuridica = idPersonaJuridica;
	}

	public Long getIdUnidadSupervisadaGLP() {
		return idUnidadSupervisadaGLP;
	}

	public void setIdUnidadSupervisadaGLP(Long idUnidadSupervisadaGLP) {
		this.idUnidadSupervisadaGLP = idUnidadSupervisadaGLP;
	}

	public Long getIdTanqueGLP() {
		return idTanqueGLP;
	}

	public void setIdTanqueGLP(Long idTanqueGLP) {
		this.idTanqueGLP = idTanqueGLP;
	}

	public String getNumeroSerieGLP() {
		return numeroSerieGLP;
	}

	public void setNumeroSerieGLP(String numeroSerieGLP) {
		this.numeroSerieGLP = numeroSerieGLP;
	}

	public String getFlagInspeccion() {
		return flagInspeccion;
	}

	public void setFlagInspeccion(String flagInspeccion) {
		this.flagInspeccion = flagInspeccion;
	}

	public Long getIdCilindroGNC() {
		return idCilindroGNC;
	}

	public void setIdCilindroGNC(Long idCilindroGNC) {
		this.idCilindroGNC = idCilindroGNC;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idSolicitudPruebaReprueba != null ? idSolicitudPruebaReprueba.hashCode() : 0);
        return hash;
    }

	@Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghSolicitudPruebaRepruebaInspeccionPE)) {
            return false;
        }
        PghSolicitudPruebaRepruebaInspeccionPE other = (PghSolicitudPruebaRepruebaInspeccionPE) object;
        if ((this.idSolicitudPruebaReprueba == null && other.idSolicitudPruebaReprueba != null) || (this.idSolicitudPruebaReprueba != null && !this.idSolicitudPruebaReprueba.equals(other.idSolicitudPruebaReprueba))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.sibad.domain.PghSolicitudPruebaRepruebaInspeccion[ idSolicitudPruebaReprueba=" + idSolicitudPruebaReprueba + " ]";
    }
}
