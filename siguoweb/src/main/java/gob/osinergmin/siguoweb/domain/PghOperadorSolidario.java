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

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_OPERADOR_SOLIDARIO")
@NamedQueries({
    @NamedQuery(name = "PghOperadorSolidario.findAll", query = "SELECT p FROM PghOperadorSolidario p")})
public class PghOperadorSolidario extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_OPERADOR_SOLIDARIO", nullable = false)
    private Long idOperadorSolidario;
    @Basic(optional = false)
    @Column(name = "GRUPO", nullable = false)
    private BigInteger grupo;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private Long idUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;

    public PghOperadorSolidario() {
    }

    public PghOperadorSolidario(Long idOperadorSolidario) {
        this.idOperadorSolidario = idOperadorSolidario;
    }

    public PghOperadorSolidario(Long idOperadorSolidario, BigInteger grupo, Long idUnidadSupervisada, String usuarioCreacion, String usuarioActualizacion, Date fechaCreacion, Date fechaActualizacion, String estado, String terminalCreacion, String terminalActualizacion) {
        this.idOperadorSolidario = idOperadorSolidario;
        this.grupo = grupo;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
        this.terminalActualizacion = terminalActualizacion;
    }

    public Long getIdOperadorSolidario() {
        return idOperadorSolidario;
    }

    public void setIdOperadorSolidario(Long idOperadorSolidario) {
        this.idOperadorSolidario = idOperadorSolidario;
    }

    public BigInteger getGrupo() {
        return grupo;
    }

    public void setGrupo(BigInteger grupo) {
        this.grupo = grupo;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idOperadorSolidario != null ? idOperadorSolidario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghOperadorSolidario)) {
            return false;
        }
        PghOperadorSolidario other = (PghOperadorSolidario) object;
        if ((this.idOperadorSolidario == null && other.idOperadorSolidario != null) || (this.idOperadorSolidario != null && !this.idOperadorSolidario.equals(other.idOperadorSolidario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghOperadorSolidario[ idOperadorSolidario=" + idOperadorSolidario + " ]";
    }
    
}
