/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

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

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_CERTIFICADO_CONFORMIDAD")
@NamedQueries({
    @NamedQuery(name = "PghCertificadoConformidad.findAll", query = "SELECT p FROM PghCertificadoConformidad p")})
public class PghCertificadoConformidad extends Auditoria {
    private static final Long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @Column(name = "ID_CERTIFICADO_CONFORMIDAD", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_CERTIFICADO_CONFORMIDD_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCertificadoConformidad;
    @Basic(optional = false)
    @Column(name = "CODIGO_CERTIFICADO", nullable = false, length = 30)
    private String codigoCertificado;
    @Basic(optional = false)
    @Column(name = "FECHA_VENCIMIENTO", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaVencimiento;
    @Basic(optional = false)
    @Column(name = "FECHA_EMISION", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private Long idUnidadSupervisada;
    
    
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    
    @Column(name = "ID_PLANTA")
    private Long idPlanta;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "CAPACIDAD_TOTAL", nullable = false, precision = 10, scale = 2)
    private BigDecimal capacidadTotal;
    @Basic(optional = false)
    @Column(name = "NOMBRE_FIRMANTE", nullable = false, length = 100)
    private String nombreFirmante;
    @Basic(optional = false)
    @Column(name = "DNI_FIRMANTE", nullable = false, length = 10)
    private String dniFirmante;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION", nullable = false, length = 300)
    private String descripcion;

    public PghCertificadoConformidad() {
    }

    public PghCertificadoConformidad(Long idCertificadoConformidad) {
        this.idCertificadoConformidad = idCertificadoConformidad;
    }

    public PghCertificadoConformidad(Long idCertificadoConformidad, String codigoCertificado, Date fechaVencimiento, Date fechaEmision, Long idUnidadSupervisada, Date fechaActualizacion, Date fechaCreacion, String usuarioCreacion, String usuarioActualizacion, String estado, String terminalActualizacion, String terminalCreacion, BigDecimal capacidadTotal, String nombreFirmante, String dniFirmante, String descripcion) {
        this.idCertificadoConformidad = idCertificadoConformidad;
        this.codigoCertificado = codigoCertificado;
        this.fechaVencimiento = fechaVencimiento;
        this.fechaEmision = fechaEmision;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.fechaActualizacion = fechaActualizacion;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.estado = estado;
        this.terminalActualizacion = terminalActualizacion;
        this.terminalCreacion = terminalCreacion;
        this.capacidadTotal = capacidadTotal;
        this.nombreFirmante = nombreFirmante;
        this.dniFirmante = dniFirmante;
        this.descripcion = descripcion;
    }

    public Long getIdCertificadoConformidad() {
        return idCertificadoConformidad;
    }

    public void setIdCertificadoConformidad(Long idCertificadoConformidad) {
        this.idCertificadoConformidad = idCertificadoConformidad;
    }

    public String getCodigoCertificado() {
        return codigoCertificado;
    }

    public void setCodigoCertificado(String codigoCertificado) {
        this.codigoCertificado = codigoCertificado;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdPlanta() {
        return idPlanta;
    }

    public void setIdPlanta(Long idPlanta) {
        this.idPlanta = idPlanta;
    }

    public BigDecimal getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(BigDecimal capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public String getNombreFirmante() {
        return nombreFirmante;
    }

    public void setNombreFirmante(String nombreFirmante) {
        this.nombreFirmante = nombreFirmante;
    }

    public String getDniFirmante() {
        return dniFirmante;
    }

    public void setDniFirmante(String dniFirmante) {
        this.dniFirmante = dniFirmante;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCertificadoConformidad != null ? idCertificadoConformidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghCertificadoConformidad)) {
            return false;
        }
        PghCertificadoConformidad other = (PghCertificadoConformidad) object;
        if ((this.idCertificadoConformidad == null && other.idCertificadoConformidad != null) || (this.idCertificadoConformidad != null && !this.idCertificadoConformidad.equals(other.idCertificadoConformidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCertificadoConformidad[ idCertificadoConformidad=" + idCertificadoConformidad + " ]";
    }
    
}
