/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.util.Date;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_MAESTRO_X_ACTIVIDAD")
@NamedQueries({
    @NamedQuery(name = "PghMaestroXActividad.findAll", query = "SELECT p FROM PghMaestroXActividad p")})
public class PghMaestroXActividad extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @EmbeddedId
    protected PghMaestroXActividadPK pghMaestroXActividadPK;

    public PghMaestroXActividad() {
    }

    public PghMaestroXActividad(PghMaestroXActividadPK pghMaestroXActividadPK) {
        this.pghMaestroXActividadPK = pghMaestroXActividadPK;
    }

    public PghMaestroXActividad(PghMaestroXActividadPK pghMaestroXActividadPK, String usuarioCreacion, String terminalCreacion, Date fechaCreacion, String usuarioActualizacion, String terminalActualizacion, Date fechaActualizacion) {
        this.pghMaestroXActividadPK = pghMaestroXActividadPK;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
        this.fechaCreacion = fechaCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.terminalActualizacion = terminalActualizacion;
        this.fechaActualizacion = fechaActualizacion;
    }

    public PghMaestroXActividad(Long idActividad, Long idMaestroColumna) {
        this.pghMaestroXActividadPK = new PghMaestroXActividadPK(idActividad, idMaestroColumna);
    }

    public PghMaestroXActividadPK getPghMaestroXActividadPK() {
        return pghMaestroXActividadPK;
    }

    public void setPghMaestroXActividadPK(PghMaestroXActividadPK pghMaestroXActividadPK) {
        this.pghMaestroXActividadPK = pghMaestroXActividadPK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pghMaestroXActividadPK != null ? pghMaestroXActividadPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghMaestroXActividad)) {
            return false;
        }
        PghMaestroXActividad other = (PghMaestroXActividad) object;
        if ((this.pghMaestroXActividadPK == null && other.pghMaestroXActividadPK != null) || (this.pghMaestroXActividadPK != null && !this.pghMaestroXActividadPK.equals(other.pghMaestroXActividadPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghMaestroXActividad[ pghMaestroXActividadPK=" + pghMaestroXActividadPK + " ]";
    }
    
}
