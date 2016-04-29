/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_CONTRATO_COMERCIAL")
@NamedQueries({
    @NamedQuery(name = "PghContratoComercial.findAll", query = "SELECT p FROM PghContratoComercial p")})
public class PghContratoComercial extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @Basic(optional = false)
    @Column(name = "DURACION", nullable = false)
    private BigInteger duracion;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION", nullable = false, length = 200)
    private String descripcion;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_CONTRATO_COMERCIAL", nullable = false)
    private Long idContratoComercial;
    @Basic(optional = false)
    @Column(name = "FECHA_FIN", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Basic(optional = false)
    @Column(name = "FECHA_INICIO", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicio;
    @Basic(optional = false)
    @Column(name = "OBSERVACIONES", nullable = false, length = 500)
    private String observaciones;
    @Basic(optional = false)
    @Column(name = "ES_RENOVACION", nullable = false, length = 2)
    private String esRenovacion;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private Long idUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "VERSION", nullable = false)
    private Long version;
    @Basic(optional = false)
    @Column(name = "TIPO_CONTRATO", nullable = false)
    private Long tipoContrato;
    @Basic(optional = false)
    @Column(name = "ID_MEDIDA", nullable = false)
    private Long idMedida;

    public PghContratoComercial() {
    }

    public PghContratoComercial(Long idContratoComercial) {
        this.idContratoComercial = idContratoComercial;
    }

    public PghContratoComercial(Long idContratoComercial, BigInteger duracion, String descripcion, Date fechaFin, Date fechaInicio, String observaciones, String esRenovacion, Date fechaActualizacion, Date fechaCreacion, String usuarioCreacion, String usuarioActualizacion, String estado, Long idUnidadSupervisada, String terminalActualizacion, String terminalCreacion, Long version, Long tipoContrato, Long idMedida) {
        this.idContratoComercial = idContratoComercial;
        this.duracion = duracion;
        this.descripcion = descripcion;
        this.fechaFin = fechaFin;
        this.fechaInicio = fechaInicio;
        this.observaciones = observaciones;
        this.esRenovacion = esRenovacion;
        this.fechaActualizacion = fechaActualizacion;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.estado = estado;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.terminalActualizacion = terminalActualizacion;
        this.terminalCreacion = terminalCreacion;
        this.version = version;
        this.tipoContrato = tipoContrato;
        this.idMedida = idMedida;
    }

    public BigInteger getDuracion() {
        return duracion;
    }

    public void setDuracion(BigInteger duracion) {
        this.duracion = duracion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getIdContratoComercial() {
        return idContratoComercial;
    }

    public void setIdContratoComercial(Long idContratoComercial) {
        this.idContratoComercial = idContratoComercial;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEsRenovacion() {
        return esRenovacion;
    }

    public void setEsRenovacion(String esRenovacion) {
        this.esRenovacion = esRenovacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(Long tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public Long getIdMedida() {
        return idMedida;
    }

    public void setIdMedida(Long idMedida) {
        this.idMedida = idMedida;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContratoComercial != null ? idContratoComercial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghContratoComercial)) {
            return false;
        }
        PghContratoComercial other = (PghContratoComercial) object;
        if ((this.idContratoComercial == null && other.idContratoComercial != null) || (this.idContratoComercial != null && !this.idContratoComercial.equals(other.idContratoComercial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghContratoComercial[ idContratoComercial=" + idContratoComercial + " ]";
    }
    
}
