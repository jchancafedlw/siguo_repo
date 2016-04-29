/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "AUD_TRAZABILIDAD")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AudTrazabilidad.findAll", query = "SELECT a FROM AudTrazabilidad a")
    })
public class AudTrazabilidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_TRAZABILIDAD")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "AUD_TRAZABILIDAD_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idTrazabilidad;
    @Column(name = "NOM_TABLA")
    private String nomTabla;
    @Column(name = "NOM_COLUMNA")
    private String nomColumna;
    @Column(name = "REF_ID")
    private Long refId;
    @Column(name = "TIPO_CAMBIO")
    private String tipoCambio;
    @Column(name = "DATO_ANTERIOR")
    private String datoAnterior;
    @Column(name = "DATO_ACTUAL")
    private String datoActual;
    @Column(name = "FECHA_MODIFICACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModificacion;
    @Column(name = "USUARIO_MODIFICADOR")
    private String usuarioModificador;

    public AudTrazabilidad() {
    }

    public AudTrazabilidad(Long idTrazabilidad) {
        this.idTrazabilidad = idTrazabilidad;
    }

    public Long getIdTrazabilidad() {
        return idTrazabilidad;
    }

    public void setIdTrazabilidad(Long idTrazabilidad) {
        this.idTrazabilidad = idTrazabilidad;
    }

    public String getNomTabla() {
        return nomTabla;
    }

    public void setNomTabla(String nomTabla) {
        this.nomTabla = nomTabla;
    }

    public String getNomColumna() {
        return nomColumna;
    }

    public void setNomColumna(String nomColumna) {
        this.nomColumna = nomColumna;
    }

    public Long getRefId() {
        return refId;
    }

    public void setRefId(Long refId) {
        this.refId = refId;
    }

    public String getTipoCambio() {
        return tipoCambio;
    }

    public void setTipoCambio(String tipoCambio) {
        this.tipoCambio = tipoCambio;
    }

    public String getDatoAnterior() {
        return datoAnterior;
    }

    public void setDatoAnterior(String datoAnterior) {
        this.datoAnterior = datoAnterior;
    }

    public String getDatoActual() {
        return datoActual;
    }

    public void setDatoActual(String datoActual) {
        this.datoActual = datoActual;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioModificador() {
        return usuarioModificador;
    }

    public void setUsuarioModificador(String usuarioModificador) {
        this.usuarioModificador = usuarioModificador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTrazabilidad != null ? idTrazabilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AudTrazabilidad)) {
            return false;
        }
        AudTrazabilidad other = (AudTrazabilidad) object;
        if ((this.idTrazabilidad == null && other.idTrazabilidad != null) || (this.idTrazabilidad != null && !this.idTrazabilidad.equals(other.idTrazabilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.AudTrazabilidad[ idTrazabilidad=" + idTrazabilidad + " ]";
    }
    
}
