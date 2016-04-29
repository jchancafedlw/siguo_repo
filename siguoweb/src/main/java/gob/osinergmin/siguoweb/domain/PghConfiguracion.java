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
@Table(name = "PGH_CONFIGURACION")
@NamedQueries({
    @NamedQuery(name = "PghConfiguracion.findAll", query = "SELECT p FROM PghConfiguracion p")})
public class PghConfiguracion extends Auditoria {
    private static final Long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_ACTIVIDAD", nullable = false)
    private Long idActividad;
    @Basic(optional = false)
    @Column(name = "MAXIMA_CAPACIDAD", nullable = false)
    private BigInteger maximaCapacidad;
    @Basic(optional = false)
    @Column(name = "MINIMA_CAPACIDAD", nullable = false)
    private Integer minimaCapacidad;
    @Column(name = "ID_UNIDAD_MEDIDA")
    private Long idUnidadMedida;
    @Basic(optional = false)
    @Column(name = "FLAG_DATOS_ARTEFACTO_NAVAL", nullable = false, length = 2)
    private String flagDatosArtefactoNaval;
    @Basic(optional = false)
    @Column(name = "FLAG_DATOS_SOLIDARIO", nullable = false, length = 2)
    private String flagDatosSolidario;
    @Basic(optional = false)
    @Column(name = "FLAG_DATOS_TRANSPORTE", nullable = false, length = 2)
    private String flagDatosTransporte;
    @Basic(optional = false)
    @Column(name = "FLAG_DATOS_GNV", nullable = false, length = 2)
    private String flagDatosGnv;

    public PghConfiguracion() {
    }

    public PghConfiguracion(Long idActividad) {
        this.idActividad = idActividad;
    }

    public PghConfiguracion(Long idActividad, BigInteger maximaCapacidad, Integer minimaCapacidad, String usuarioCreacion, String usuarioActualizacion, Date fechaCreacion, Date fechaActualizacion, String terminalActualizacion, String terminalCreacion, String flagDatosArtefactoNaval, String flagDatosSolidario, String flagDatosTransporte, String flagDatosGnv) {
        this.idActividad = idActividad;
        this.maximaCapacidad = maximaCapacidad;
        this.minimaCapacidad = minimaCapacidad;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.terminalActualizacion = terminalActualizacion;
        this.terminalCreacion = terminalCreacion;
        this.flagDatosArtefactoNaval = flagDatosArtefactoNaval;
        this.flagDatosSolidario = flagDatosSolidario;
        this.flagDatosTransporte = flagDatosTransporte;
        this.flagDatosGnv = flagDatosGnv;
    }

    public Long getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    public BigInteger getMaximaCapacidad() {
        return maximaCapacidad;
    }

    public void setMaximaCapacidad(BigInteger maximaCapacidad) {
        this.maximaCapacidad = maximaCapacidad;
    }

    public Integer getMinimaCapacidad() {
        return minimaCapacidad;
    }

    public void setMinimaCapacidad(Integer minimaCapacidad) {
        this.minimaCapacidad = minimaCapacidad;
    }

    public Long getIdUnidadMedida() {
        return idUnidadMedida;
    }

    public void setIdUnidadMedida(Long idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public String getFlagDatosArtefactoNaval() {
        return flagDatosArtefactoNaval;
    }

    public void setFlagDatosArtefactoNaval(String flagDatosArtefactoNaval) {
        this.flagDatosArtefactoNaval = flagDatosArtefactoNaval;
    }

    public String getFlagDatosSolidario() {
        return flagDatosSolidario;
    }

    public void setFlagDatosSolidario(String flagDatosSolidario) {
        this.flagDatosSolidario = flagDatosSolidario;
    }

    public String getFlagDatosTransporte() {
        return flagDatosTransporte;
    }

    public void setFlagDatosTransporte(String flagDatosTransporte) {
        this.flagDatosTransporte = flagDatosTransporte;
    }

    public String getFlagDatosGnv() {
        return flagDatosGnv;
    }

    public void setFlagDatosGnv(String flagDatosGnv) {
        this.flagDatosGnv = flagDatosGnv;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idActividad != null ? idActividad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghConfiguracion)) {
            return false;
        }
        PghConfiguracion other = (PghConfiguracion) object;
        if ((this.idActividad == null && other.idActividad != null) || (this.idActividad != null && !this.idActividad.equals(other.idActividad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghConfiguracion[ idActividad=" + idActividad + " ]";
    }
    
}
