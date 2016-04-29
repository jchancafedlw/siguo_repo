/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author lchancayauri
 */
@Embeddable
public class PghMaestroXActividadPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "ID_ACTIVIDAD", nullable = false)
    private Long idActividad;
    @Basic(optional = false)
    @Column(name = "ID_MAESTRO_COLUMNA", nullable = false)
    private Long idMaestroColumna;

    public PghMaestroXActividadPK() {
    }

    public PghMaestroXActividadPK(Long idActividad, Long idMaestroColumna) {
        this.idActividad = idActividad;
        this.idMaestroColumna = idMaestroColumna;
    }

    public Long getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    public Long getIdMaestroColumna() {
        return idMaestroColumna;
    }

    public void setIdMaestroColumna(Long idMaestroColumna) {
        this.idMaestroColumna = idMaestroColumna;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (Long) idActividad;
        hash += (Long) idMaestroColumna;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghMaestroXActividadPK)) {
            return false;
        }
        PghMaestroXActividadPK other = (PghMaestroXActividadPK) object;
        if (this.idActividad != other.idActividad) {
            return false;
        }
        if (this.idMaestroColumna != other.idMaestroColumna) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghMaestroXActividadPK[ idActividad=" + idActividad + ", idMaestroColumna=" + idMaestroColumna + " ]";
    }
    
}
