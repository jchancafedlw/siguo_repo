/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_ISLA")
@NamedQueries({
    @NamedQuery(name = "PghIsla.findAll", query = "SELECT p FROM PghIsla p")})
public class PghIsla extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_ISLA", nullable = false)
    private Long idIsla;
    @Basic(optional = false)
    @Column(name = "CANTIDAD", nullable = false)
    private BigInteger cantidad;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private Long idUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "NUMERO", nullable = false)
    private BigInteger numero;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idIsla")
    private List<PghDetalleIsla> pghDetalleIslaList;

    public PghIsla() {
    }

    public PghIsla(Long idIsla) {
        this.idIsla = idIsla;
    }

    public PghIsla(Long idIsla, BigInteger cantidad, Long idUnidadSupervisada, Date fechaCreacion, Date fechaActualizacion, String usuarioActualizacion, String usuarioCreacion, BigInteger numero, String estado, String terminalCreacion, String terminalActualizacion) {
        this.idIsla = idIsla;
        this.cantidad = cantidad;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.usuarioCreacion = usuarioCreacion;
        this.numero = numero;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
        this.terminalActualizacion = terminalActualizacion;
    }

    public Long getIdIsla() {
        return idIsla;
    }

    public void setIdIsla(Long idIsla) {
        this.idIsla = idIsla;
    }

    public BigInteger getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigInteger cantidad) {
        this.cantidad = cantidad;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<PghDetalleIsla> getPghDetalleIslaList() {
        return pghDetalleIslaList;
    }

    public void setPghDetalleIslaList(List<PghDetalleIsla> pghDetalleIslaList) {
        this.pghDetalleIslaList = pghDetalleIslaList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idIsla != null ? idIsla.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghIsla)) {
            return false;
        }
        PghIsla other = (PghIsla) object;
        if ((this.idIsla == null && other.idIsla != null) || (this.idIsla != null && !this.idIsla.equals(other.idIsla))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghIsla[ idIsla=" + idIsla + " ]";
    }
    
}
