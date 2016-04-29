/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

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
@Table(name = "PGH_EMPRESA_BANDERA")
@NamedQueries({
    @NamedQuery(name = "PghEmpresaBandera.findAll", query = "SELECT p FROM PghEmpresaBandera p")})
public class PghEmpresaBandera extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_EMPRESA_BANDERA", nullable = false)
    private Long idEmpresaBandera;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private Long idUnidadSupervisada;
    @Column(name = "ID_EMPRESA_SUPERVISADA")
    private Long idEmpresaSupervisada;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;

    public PghEmpresaBandera() {
    }

    public PghEmpresaBandera(Long idEmpresaBandera) {
        this.idEmpresaBandera = idEmpresaBandera;
    }

    public PghEmpresaBandera(Long idEmpresaBandera, Long idUnidadSupervisada, String usuarioActualizacion, String usuarioCreacion, Date fechaCreacion, Date fechaActualizacion, String estado, String terminalActualizacion, String terminalCreacion) {
        this.idEmpresaBandera = idEmpresaBandera;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.usuarioActualizacion = usuarioActualizacion;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.estado = estado;
        this.terminalActualizacion = terminalActualizacion;
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdEmpresaBandera() {
        return idEmpresaBandera;
    }

    public void setIdEmpresaBandera(Long idEmpresaBandera) {
        this.idEmpresaBandera = idEmpresaBandera;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Long getIdEmpresaSupervisada() {
        return idEmpresaSupervisada;
    }

    public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
        this.idEmpresaSupervisada = idEmpresaSupervisada;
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
        hash += (idEmpresaBandera != null ? idEmpresaBandera.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghEmpresaBandera)) {
            return false;
        }
        PghEmpresaBandera other = (PghEmpresaBandera) object;
        if ((this.idEmpresaBandera == null && other.idEmpresaBandera != null) || (this.idEmpresaBandera != null && !this.idEmpresaBandera.equals(other.idEmpresaBandera))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghEmpresaBandera[ idEmpresaBandera=" + idEmpresaBandera + " ]";
    }
    
}
