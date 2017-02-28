/**
* Resumen		
* Objeto			: PghCertificadoTanque.java
* Descripción		: Clase del modelo de dominio Pgh_Certificado_Tanque.
* Fecha de Creación	: 25/07/2016.
* PR de Creación	: OSINE_SFS-480-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
*
*/ 
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import org.codehaus.jackson.annotate.JsonIgnore;

@Entity
@Table(name = "PGH_CERTIFICADO_TANQUE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghCertificadoTanque.findAll", query = "SELECT p FROM PghCertificadoTanque p"),
    @NamedQuery(name = "PghCertificadoTanque.findByIdCertificadoTanque", query = "SELECT p FROM PghCertificadoTanque p WHERE p.idCertificadoTanque = :idCertificadoTanque"),
    @NamedQuery(name = "PghCertificadoTanque.findByNumeroCertificado", query = "SELECT p FROM PghCertificadoTanque p WHERE p.numeroCertificado = :numeroCertificado")})
public class PghCertificadoTanque extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_CERTIFICADO_TANQUE")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_CERTIFICADO_TANQUE_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCertificadoTanque;
    @Column(name = "NUMERO_CERTIFICADO")
    private String numeroCertificado;
    @JoinColumn(name = "ID_ENTIDAD_CERTIFICADORA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idEntidadCertificadora;
    @Column(name = "FECHA_EMISION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;
    @Column(name = "FECHA_ULTIMA_INSPECCION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaUltimaInspeccion;
    @Column(name = "FECHA_PROXIMA_INSPECCION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProximaInspeccion;
    @Column(name = "VIDA_UTIL")
    private Double vidaUtil;
    @Column(name = "ID_UNIDAD_MEDIDA_VIDA_UTIL")
    private Long idUnidadMedidaVidaUtil;
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "ID_TIPO_CERTIFICADO_TANQUE")
    private Long idTipoCertificadoTanque;
    @Column(name = "ID_TANQUE")
    private Long idTanque;
    @Column( name = "ESPESOR_TAPA_ACTUAL")
    private BigDecimal espesorTapaActual;
    @Column( name = "ESPESOR_CUERPO_ACTUAL")
    private BigDecimal espesorCuerpoActual;
    @OneToMany(mappedBy = "idCertificadoTanque", fetch = FetchType.LAZY)
    private List<MdiDocumentoAdjunto> mdiDocumentoAdjuntoList;

    public PghCertificadoTanque() {
    }
    
    public PghCertificadoTanque(Long idCertificadoTanque, Long idTanque, Long idTipoCertificadoTanque, String numeroCertificado, Long idEntidad,
    		String entidadDescripcion, Date fechaEmision, Double vidaUtil, Long idUMVidaUtil, String estado, Date fechaUltimaInspeccion, Date fechaProximaInspeccion,
    		Long idDocumentoAdjunto, String nombreArchivo, String rutaAlfresco){
    	this.idCertificadoTanque = idCertificadoTanque;
    	this.idTanque = idTanque;
    	this.idTipoCertificadoTanque = idTipoCertificadoTanque;
    	this.numeroCertificado = numeroCertificado;
    	this.idEntidadCertificadora= new MdiMaestroColumna(idEntidad,entidadDescripcion);
    	this.fechaEmision = fechaEmision;
    	this.vidaUtil = vidaUtil;
    	this.idUnidadMedidaVidaUtil = idUMVidaUtil;
    	this.estado = estado;
    	this.fechaUltimaInspeccion = fechaUltimaInspeccion;
    	this.fechaProximaInspeccion = fechaProximaInspeccion;
    	List<MdiDocumentoAdjunto> adjunto = new ArrayList<MdiDocumentoAdjunto>();
    	MdiDocumentoAdjunto documento = new MdiDocumentoAdjunto();
    	documento.setIdDocumentoAdjunto(idDocumentoAdjunto);
    	documento.setNombreArchivo(nombreArchivo);
    	documento.setRutaAlfresco(rutaAlfresco);
    	adjunto.add(documento);
    	this.mdiDocumentoAdjuntoList= adjunto;
    }
    
    public PghCertificadoTanque(Long idCertificadoTanque, Long idTanque, Long idTipoCertificadoTanque, String numeroCertificado, Long idEntidad,
    		String entidadDescripcion, Date fechaEmision, Double vidaUtil, Long idUMVidaUtil, String estado, Date fechaUltimaInspeccion, Date fechaProximaInspeccion,
    		Long idDocumentoAdjunto, String nombreArchivo, String rutaAlfresco,BigDecimal espesorTapaActual,BigDecimal espesorCuerpoActual){
    	this.idCertificadoTanque = idCertificadoTanque;
    	this.idTanque = idTanque;
    	this.idTipoCertificadoTanque = idTipoCertificadoTanque;
    	this.numeroCertificado = numeroCertificado;
    	this.idEntidadCertificadora= new MdiMaestroColumna(idEntidad,entidadDescripcion);
    	this.fechaEmision = fechaEmision;
    	this.vidaUtil = vidaUtil;
    	this.idUnidadMedidaVidaUtil = idUMVidaUtil;
    	this.estado = estado;
    	this.fechaUltimaInspeccion = fechaUltimaInspeccion;
    	this.fechaProximaInspeccion = fechaProximaInspeccion;
    	List<MdiDocumentoAdjunto> adjunto = new ArrayList<MdiDocumentoAdjunto>();
    	MdiDocumentoAdjunto documento = new MdiDocumentoAdjunto();
    	documento.setIdDocumentoAdjunto(idDocumentoAdjunto);
    	documento.setNombreArchivo(nombreArchivo);
    	documento.setRutaAlfresco(rutaAlfresco);
    	adjunto.add(documento);
    	this.mdiDocumentoAdjuntoList= adjunto;
    	this.espesorTapaActual = espesorTapaActual;
    	this.espesorCuerpoActual = espesorCuerpoActual;
    }
    
    public PghCertificadoTanque(Long idCertificadoTanque) {
        this.idCertificadoTanque = idCertificadoTanque;
    }

    public PghCertificadoTanque(Long idCertificadoTanque, Date fechaCreacion, String terminalCreacion, String usuarioCreacion) {
        this.idCertificadoTanque = idCertificadoTanque;
    }

    public Long getIdCertificadoTanque() {
        return idCertificadoTanque;
    }

    public void setIdCertificadoTanque(Long idCertificadoTanque) {
        this.idCertificadoTanque = idCertificadoTanque;
    }

    public String getNumeroCertificado() {
        return numeroCertificado;
    }

    public void setNumeroCertificado(String numeroCertificado) {
        this.numeroCertificado = numeroCertificado;
    }

    public MdiMaestroColumna getIdEntidadCertificadora() {
        return idEntidadCertificadora;
    }

    public void setIdEntidadCertificadora(MdiMaestroColumna idEntidadCertificadora) {
        this.idEntidadCertificadora = idEntidadCertificadora;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaUltimaInspeccion() {
        return fechaUltimaInspeccion;
    }

    public void setFechaUltimaInspeccion(Date fechaUltimaInspeccion) {
        this.fechaUltimaInspeccion = fechaUltimaInspeccion;
    }

    public Date getFechaProximaInspeccion() {
        return fechaProximaInspeccion;
    }

    public void setFechaProximaInspeccion(Date fechaProximaInspeccion) {
        this.fechaProximaInspeccion = fechaProximaInspeccion;
    }

    public Double getVidaUtil() {
        return vidaUtil;
    }

    public void setVidaUtil(Double vidaUtil) {
        this.vidaUtil = vidaUtil;
    }

    public Long getIdUnidadMedidaVidaUtil() {
        return idUnidadMedidaVidaUtil;
    }

    public void setIdUnidadMedidaVidaUtil(Long idUnidadMedidaVidaUtil) {
        this.idUnidadMedidaVidaUtil = idUnidadMedidaVidaUtil;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdTipoCertificadoTanque() {
        return idTipoCertificadoTanque;
    }

    public void setIdTipoCertificadoTanque(Long idTipoCertificadoTanque) {
        this.idTipoCertificadoTanque = idTipoCertificadoTanque;
    }

    public Long getIdTanque() {
        return idTanque;
    }

    public void setIdTanque(Long idTanque) {
        this.idTanque = idTanque;
    }
    
    public BigDecimal getEspesorTapaActual() {
		return espesorTapaActual;
	}

	public void setEspesorTapaActual(BigDecimal espesorTapaActual) {
		this.espesorTapaActual = espesorTapaActual;
	}

	public BigDecimal getEspesorCuerpActual() {
		return espesorCuerpoActual;
	}

	public void setEspesorCuerpActual(BigDecimal espesorCuerpActual) {
		this.espesorCuerpoActual = espesorCuerpActual;
	}

	@XmlTransient
    //@JsonIgnore
    public List<MdiDocumentoAdjunto> getMdiDocumentoAdjuntoList() {
        return mdiDocumentoAdjuntoList;
    }

    public void setMdiDocumentoAdjuntoList(List<MdiDocumentoAdjunto> mdiDocumentoAdjuntoList) {
        this.mdiDocumentoAdjuntoList = mdiDocumentoAdjuntoList;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCertificadoTanque != null ? idCertificadoTanque.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghCertificadoTanque)) {
            return false;
        }
        PghCertificadoTanque other = (PghCertificadoTanque) object;
        if ((this.idCertificadoTanque == null && other.idCertificadoTanque != null) || (this.idCertificadoTanque != null && !this.idCertificadoTanque.equals(other.idCertificadoTanque))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghCertificadoTanque[ idCertificadoTanque=" + idCertificadoTanque + " ]";
    }
    
}
