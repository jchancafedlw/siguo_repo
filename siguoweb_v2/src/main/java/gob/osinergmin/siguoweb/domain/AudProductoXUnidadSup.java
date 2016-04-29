/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "AUD_PRODUCTO_X_UNIDAD_SUP")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AudProductoXUnidadSup.findAll", query = "SELECT a FROM AudProductoXUnidadSup a")
    })
public class AudProductoXUnidadSup implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected AudProductoXUnidadSupPK audProductoXUnidadSupPK;
    @Column(name = "FECHA_ACTUALIZACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Basic(optional = false)
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Basic(optional = false)
    @Column(name = "USUARIO_CREACION")
    private String usuarioCreacion;
    @Column(name = "USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;
    @Basic(optional = false)
    @Column(name = "TERMINAL_CREACION")
    private String terminalCreacion;
    @Column(name = "TERMINAL_ACTUALIZACION")
    private String terminalActualizacion;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "ID_AUDITORIA")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "AUD_PRODUCTO_X_UNIDAD_SUP_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idAuditoria;
    @Column(name = "CANTIDAD")
    private BigInteger cantidad;

    public AudProductoXUnidadSup() {
    }

    public AudProductoXUnidadSup(AudProductoXUnidadSupPK audProductoXUnidadSupPK) {
        this.audProductoXUnidadSupPK = audProductoXUnidadSupPK;
    }

    public AudProductoXUnidadSup(AudProductoXUnidadSupPK audProductoXUnidadSupPK, Date fechaCreacion, String usuarioCreacion, String terminalCreacion, String estado) {
        this.audProductoXUnidadSupPK = audProductoXUnidadSupPK;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
        this.estado = estado;
    }

    public AudProductoXUnidadSup(Long idUnidadSupervisada, String idProducto) {
        this.audProductoXUnidadSupPK = new AudProductoXUnidadSupPK(idUnidadSupervisada, idProducto);
    }

    public AudProductoXUnidadSupPK getAudProductoXUnidadSupPK() {
        return audProductoXUnidadSupPK;
    }

    public void setAudProductoXUnidadSupPK(AudProductoXUnidadSupPK audProductoXUnidadSupPK) {
        this.audProductoXUnidadSupPK = audProductoXUnidadSupPK;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(Long idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public BigInteger getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigInteger cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (audProductoXUnidadSupPK != null ? audProductoXUnidadSupPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AudProductoXUnidadSup)) {
            return false;
        }
        AudProductoXUnidadSup other = (AudProductoXUnidadSup) object;
        if ((this.audProductoXUnidadSupPK == null && other.audProductoXUnidadSupPK != null) || (this.audProductoXUnidadSupPK != null && !this.audProductoXUnidadSupPK.equals(other.audProductoXUnidadSupPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.AudProductoXUnidadSup[ audProductoXUnidadSupPK=" + audProductoXUnidadSupPK + " ]";
    }
    
}
