/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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

/**
 *
 * @author lchancayauri
 */
@Entity
//@Table(name = "AUD_COMPARTIMIENTO" schema = "MODELO_SIGUO") 
@Table(name = "AUD_COMPARTIMIENTO")
@NamedQueries({
    @NamedQuery(name = "AudCompartimiento.findAll", query = "SELECT a FROM AudCompartimiento a")
    })
public class AudCompartimiento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_COMPARTIMIENTO")
    private Long idCompartimiento;
    @Column(name = "NUMERO")
    private BigInteger numero;
    @Column(name = "EXCLUSIVO")
    private String exclusivo;
    @Basic(optional = false)
    @Column(name = "ID_ALMACENAMIENTO")
    private long idAlmacenamiento;
    @Column(name = "CAPACIDAD")
    private BigDecimal capacidad;
    @Basic(optional = false)
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Column(name = "FECHA_ACTUALIZACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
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
    @Column(name = "POSICION")
    private Long posicion;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "SISTEMA_REC_VAPORES")
    private String sistemaRecVapores;
    @Column(name = "PRODUCTOS")
    private String productos;

    public AudCompartimiento() {
    }

    public AudCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public AudCompartimiento(Long idCompartimiento, long idAlmacenamiento, Date fechaCreacion, String usuarioCreacion, String terminalCreacion, String estado) {
        this.idCompartimiento = idCompartimiento;
        this.idAlmacenamiento = idAlmacenamiento;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
        this.estado = estado;
    }

    public Long getIdCompartimiento() {
        return idCompartimiento;
    }

    public void setIdCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public String getExclusivo() {
        return exclusivo;
    }

    public void setExclusivo(String exclusivo) {
        this.exclusivo = exclusivo;
    }

    public long getIdAlmacenamiento() {
        return idAlmacenamiento;
    }

    public void setIdAlmacenamiento(long idAlmacenamiento) {
        this.idAlmacenamiento = idAlmacenamiento;
    }

    public BigDecimal getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(BigDecimal capacidad) {
        this.capacidad = capacidad;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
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

    public Long getPosicion() {
        return posicion;
    }

    public void setPosicion(Long posicion) {
        this.posicion = posicion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getSistemaRecVapores() {
        return sistemaRecVapores;
    }

    public void setSistemaRecVapores(String sistemaRecVapores) {
        this.sistemaRecVapores = sistemaRecVapores;
    }

    public String getProductos() {
        return productos;
    }

    public void setProductos(String productos) {
        this.productos = productos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCompartimiento != null ? idCompartimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AudCompartimiento)) {
            return false;
        }
        AudCompartimiento other = (AudCompartimiento) object;
        if ((this.idCompartimiento == null && other.idCompartimiento != null) || (this.idCompartimiento != null && !this.idCompartimiento.equals(other.idCompartimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.AudCompartimiento[ idCompartimiento=" + idCompartimiento + " ]";
    }
    
}
