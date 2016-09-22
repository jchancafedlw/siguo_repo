/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "PGH_SISTEMA_APERTURA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghSistemaApertura.findAll", query = "SELECT p FROM PghSistemaApertura p"),
    @NamedQuery(name = "PghSistemaApertura.findByIdSistemaApertura", query = "SELECT p FROM PghSistemaApertura p WHERE p.idSistemaApertura = :idSistemaApertura"),
    @NamedQuery(name = "PghSistemaApertura.findByIdTipoApertura", query = "SELECT p FROM PghSistemaApertura p WHERE p.idTipoApertura = :idTipoApertura"),
    @NamedQuery(name = "PghSistemaApertura.findByEstado", query = "SELECT p FROM PghSistemaApertura p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghSistemaApertura.findByFechaCreacion", query = "SELECT p FROM PghSistemaApertura p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghSistemaApertura.findByTerminalCreacion", query = "SELECT p FROM PghSistemaApertura p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghSistemaApertura.findByUsuarioCreacion", query = "SELECT p FROM PghSistemaApertura p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghSistemaApertura.findByFechaActualizacion", query = "SELECT p FROM PghSistemaApertura p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghSistemaApertura.findByTerminalActualizacion", query = "SELECT p FROM PghSistemaApertura p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghSistemaApertura.findByUsuarioActualizacion", query = "SELECT p FROM PghSistemaApertura p WHERE p.usuarioActualizacion = :usuarioActualizacion")})
public class PghSistemaApertura implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_SISTEMA_APERTURA")
    private Long idSistemaApertura;
    @Column(name = "ID_TIPO_APERTURA")
    private Long idTipoApertura;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private Character estado;
    @Basic(optional = false)
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Basic(optional = false)
    @Column(name = "TERMINAL_CREACION")
    private String terminalCreacion;
    @Basic(optional = false)
    @Column(name = "USUARIO_CREACION")
    private String usuarioCreacion;
    @Column(name = "FECHA_ACTUALIZACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Column(name = "TERMINAL_ACTUALIZACION")
    private String terminalActualizacion;
    @Column(name = "USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;
    @JoinColumn(name = "ID_VALVULA_ACTUACION", referencedColumnName = "ID_VALVULA_ACTUACION")
    @ManyToOne(optional = false)
    private PghValvulaActuacion idValvulaActuacion;

    public PghSistemaApertura() {
    }

    public PghSistemaApertura(Long idSistemaApertura) {
        this.idSistemaApertura = idSistemaApertura;
    }

    public PghSistemaApertura(Long idSistemaApertura, Character estado, Date fechaCreacion, String terminalCreacion, String usuarioCreacion) {
        this.idSistemaApertura = idSistemaApertura;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.usuarioCreacion = usuarioCreacion;
    }

    public Long getIdSistemaApertura() {
        return idSistemaApertura;
    }

    public void setIdSistemaApertura(Long idSistemaApertura) {
        this.idSistemaApertura = idSistemaApertura;
    }

    public Long getIdTipoApertura() {
        return idTipoApertura;
    }

    public void setIdTipoApertura(Long idTipoApertura) {
        this.idTipoApertura = idTipoApertura;
    }

    public Character getEstado() {
        return estado;
    }

    public void setEstado(Character estado) {
        this.estado = estado;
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

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public PghValvulaActuacion getIdValvulaActuacion() {
        return idValvulaActuacion;
    }

    public void setIdValvulaActuacion(PghValvulaActuacion idValvulaActuacion) {
        this.idValvulaActuacion = idValvulaActuacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSistemaApertura != null ? idSistemaApertura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghSistemaApertura)) {
            return false;
        }
        PghSistemaApertura other = (PghSistemaApertura) object;
        if ((this.idSistemaApertura == null && other.idSistemaApertura != null) || (this.idSistemaApertura != null && !this.idSistemaApertura.equals(other.idSistemaApertura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghSistemaApertura[ idSistemaApertura=" + idSistemaApertura + " ]";
    }
    
}
