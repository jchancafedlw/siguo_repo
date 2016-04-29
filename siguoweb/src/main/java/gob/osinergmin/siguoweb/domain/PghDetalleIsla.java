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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_DETALLE_ISLA")
@NamedQueries({
    @NamedQuery(name = "PghDetalleIsla.findAll", query = "SELECT p FROM PghDetalleIsla p")})
public class PghDetalleIsla extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_DETALLE_ISLA", nullable = false)
    private Long idDetalleIsla;
    @Basic(optional = false)
    @Column(name = "NUMERO", nullable = false)
    private BigInteger numero;
    @Basic(optional = false)
    @Column(name = "LADOS_ATENCION", nullable = false)
    private short ladosAtencion;
    @Basic(optional = false)
    //@Column(name = "NUMERO_MANGUERAS", nullable = false)
    @Column(name = "NRO_MANGUERAS", nullable = false)
    private BigInteger numeroMangueras;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @Basic(optional = false)
    @Column(name = "TIPO_DESPACHO", nullable = false)
    private Long tipoDespacho;
    @JoinColumn(name = "ID_ISLA", referencedColumnName = "ID_ISLA", nullable = false)
    @ManyToOne(optional = false)
    private PghIsla idIsla;

    public PghDetalleIsla() {
    }

    public PghDetalleIsla(Long idDetalleIsla) {
        this.idDetalleIsla = idDetalleIsla;
    }

    public PghDetalleIsla(Long idDetalleIsla, BigInteger numero, short ladosAtencion, BigInteger numeroMangueras, String usuarioCreacion, String usuarioActualizacion, Date fechaCreacion, Date fechaActualizacion, String estado, String terminalActualizacion, String terminalCreacion, Long tipoDespacho) {
        this.idDetalleIsla = idDetalleIsla;
        this.numero = numero;
        this.ladosAtencion = ladosAtencion;
        this.numeroMangueras = numeroMangueras;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.estado = estado;
        this.terminalActualizacion = terminalActualizacion;
        this.terminalCreacion = terminalCreacion;
        this.tipoDespacho = tipoDespacho;
    }

    public Long getIdDetalleIsla() {
        return idDetalleIsla;
    }

    public void setIdDetalleIsla(Long idDetalleIsla) {
        this.idDetalleIsla = idDetalleIsla;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public short getLadosAtencion() {
        return ladosAtencion;
    }

    public void setLadosAtencion(short ladosAtencion) {
        this.ladosAtencion = ladosAtencion;
    }

    public BigInteger getNumeroMangueras() {
        return numeroMangueras;
    }

    public void setNumeroMangueras(BigInteger numeroMangueras) {
        this.numeroMangueras = numeroMangueras;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getTipoDespacho() {
        return tipoDespacho;
    }

    public void setTipoDespacho(Long tipoDespacho) {
        this.tipoDespacho = tipoDespacho;
    }

    public PghIsla getIdIsla() {
        return idIsla;
    }

    public void setIdIsla(PghIsla idIsla) {
        this.idIsla = idIsla;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleIsla != null ? idDetalleIsla.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghDetalleIsla)) {
            return false;
        }
        PghDetalleIsla other = (PghDetalleIsla) object;
        if ((this.idDetalleIsla == null && other.idDetalleIsla != null) || (this.idDetalleIsla != null && !this.idDetalleIsla.equals(other.idDetalleIsla))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghDetalleIsla[ idDetalleIsla=" + idDetalleIsla + " ]";
    }
    
}
