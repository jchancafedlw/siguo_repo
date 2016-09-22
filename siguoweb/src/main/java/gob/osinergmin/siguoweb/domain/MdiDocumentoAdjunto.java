/**
* Resumen
* Objeto			: MdiDocumentoAdjunto.java
* Descripción		: Objeto del modelo de dominio Mdi_Documento_Adjunto.
* Fecha de Creación	: 05/08/2016.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.domain.MdiLocador;
import  gob.osinergmin.siguoweb.domain.PghCertificadoTanque;

import javax.validation.constraints.NotNull;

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
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "MDI_DOCUMENTO_ADJUNTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiDocumentoAdjunto.findAll", query = "SELECT m FROM MdiDocumentoAdjunto m"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByIdDocumentoAdjunto", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.idDocumentoAdjunto = :idDocumentoAdjunto"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByNombreArchivo", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByTitulo", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.titulo = :titulo"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByComentario", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.comentario = :comentario"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByFechaCarga", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.fechaCarga = :fechaCarga"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByFechaDocumento", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.fechaDocumento = :fechaDocumento"),
    @NamedQuery(name = "MdiDocumentoAdjunto.findByRutaAlfresco", query = "SELECT m FROM MdiDocumentoAdjunto m WHERE m.rutaAlfresco = :rutaAlfresco")})
public class MdiDocumentoAdjunto extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_DOCUMENTO_ADJUNTO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "MDI_DOCUMENTO_ADJUNTO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idDocumentoAdjunto;
    @Column(name = "NOMBRE_ARCHIVO")
    private String nombreArchivo;
    @Column(name = "TITULO")
    private String titulo;
    @Column(name = "COMENTARIO")
    private String comentario;
    @Column(name = "FECHA_CARGA")
    @Temporal(TemporalType.DATE)
    private Date fechaCarga;
    @Column(name = "FECHA_DOCUMENTO")
    @Temporal(TemporalType.DATE)
    private Date fechaDocumento;
    @Basic(optional = false)
    @Column(name = "TIPO_DOCUMENTO_CARGA")
    private long tipoDocumentoCarga;
    @Column(name = "FECHA_CAPTURA")
    @Temporal(TemporalType.DATE)
    private Date fechaCaptura;
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    @Column(name = "RUTA_ALFRESCO")
    private String rutaAlfresco;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "TIPO_PROCESO")
    private Long tipoProceso;
    @Column(name = "NRO_DOCUMENTO")
    private String nroDocumento;
    @Column(name = "FOTO_PRINCIPAL")
    private String fotoPrincipal;
    @JoinColumn(name = "ID_CERTIFICADO_TANQUE", referencedColumnName = "ID_CERTIFICADO_TANQUE")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghCertificadoTanque idCertificadoTanque;
    @JoinColumn(name = "ID_LOCADOR", referencedColumnName = "ID_LOCADOR")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiLocador idLocador;

    public MdiDocumentoAdjunto() {
    }

    public MdiDocumentoAdjunto(Long idDocumentoAdjunto) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
    }

    public MdiDocumentoAdjunto(Long idDocumentoAdjunto, String usuarioCreacion, Date fechaCreacion, String terminalCreacion, long tipoDocumentoCarga, String estado) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.tipoDocumentoCarga = tipoDocumentoCarga;
        this.estado = estado;
    }

    public Long getIdDocumentoAdjunto() {
        return idDocumentoAdjunto;
    }

    public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(Date fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public Date getFechaDocumento() {
        return fechaDocumento;
    }

    public void setFechaDocumento(Date fechaDocumento) {
        this.fechaDocumento = fechaDocumento;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public long getTipoDocumentoCarga() {
        return tipoDocumentoCarga;
    }

    public void setTipoDocumentoCarga(long tipoDocumentoCarga) {
        this.tipoDocumentoCarga = tipoDocumentoCarga;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public Date getFechaCaptura() {
        return fechaCaptura;
    }

    public void setFechaCaptura(Date fechaCaptura) {
        this.fechaCaptura = fechaCaptura;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getRutaAlfresco() {
        return rutaAlfresco;
    }

    public void setRutaAlfresco(String rutaAlfresco) {
        this.rutaAlfresco = rutaAlfresco;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getTipoProceso() {
        return tipoProceso;
    }

    public void setTipoProceso(Long tipoProceso) {
        this.tipoProceso = tipoProceso;
    }

    public String getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public String getFotoPrincipal() {
        return fotoPrincipal;
    }

    public void setFotoPrincipal(String fotoPrincipal) {
        this.fotoPrincipal = fotoPrincipal;
    }

    public PghCertificadoTanque getIdCertificadoTanque() {
        return idCertificadoTanque;
    }

    public void setIdCertificadoTanque(PghCertificadoTanque idCertificadoTanque) {
        this.idCertificadoTanque = idCertificadoTanque;
    }

    public MdiLocador getIdLocador() {
        return idLocador;
    }

    public void setIdLocador(MdiLocador idLocador) {
        this.idLocador = idLocador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocumentoAdjunto != null ? idDocumentoAdjunto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiDocumentoAdjunto)) {
            return false;
        }
        MdiDocumentoAdjunto other = (MdiDocumentoAdjunto) object;
        if ((this.idDocumentoAdjunto == null && other.idDocumentoAdjunto != null) || (this.idDocumentoAdjunto != null && !this.idDocumentoAdjunto.equals(other.idDocumentoAdjunto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiDocumentoAdjunto[ idDocumentoAdjunto=" + idDocumentoAdjunto + " ]";
    }
    
}
