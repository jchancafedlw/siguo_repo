/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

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
 * @author dmedrano
 */
@Entity
@Table(name = "PGH_DOCU_UNIDAD_SUPERVISADA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghDocuUnidadSupervisada.findAll", query = "SELECT p FROM PghDocuUnidadSupervisada p"),
    @NamedQuery(name = "PghDocuUnidadSupervisada.findAllByUnidad", query = "SELECT p FROM PghDocuUnidadSupervisada p where p.idUnidadSupervisada=:idUnidadSupervisada and p.estado=:estado")})
public class PghDocuUnidadSupervisada extends Auditoria{
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_DOCU_UNIDAD_SUP")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_DOCU_UNIDAD_SUP_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idDocuUnidadSup;
    @Basic(optional = false)
    @Column(name = "NUMERO")
    private String numero;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private long idUnidadSupervisada;
    @Column(name = "FECHA_INGRESO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaIngreso;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "PROCESO")
    private Long proceso;

    public PghDocuUnidadSupervisada() {
    }

    public PghDocuUnidadSupervisada(Long idDocuUnidadSup) {
        this.idDocuUnidadSup = idDocuUnidadSup;
    }

    public PghDocuUnidadSupervisada(Long idDocuUnidadSup, String numero, long idUnidadSupervisada, String usuarioCreacion, Date fechaCreacion, String estado, String terminalCreacion) {
        this.idDocuUnidadSup = idDocuUnidadSup;
        this.numero = numero;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdDocuUnidadSup() {
        return idDocuUnidadSup;
    }

    public void setIdDocuUnidadSup(Long idDocuUnidadSup) {
        this.idDocuUnidadSup = idDocuUnidadSup;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getProceso() {
        return proceso;
    }

    public void setProceso(Long proceso) {
        this.proceso = proceso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocuUnidadSup != null ? idDocuUnidadSup.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghDocuUnidadSupervisada)) {
            return false;
        }
        PghDocuUnidadSupervisada other = (PghDocuUnidadSupervisada) object;
        if ((this.idDocuUnidadSup == null && other.idDocuUnidadSup != null) || (this.idDocuUnidadSup != null && !this.idDocuUnidadSup.equals(other.idDocuUnidadSup))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.mdiws.domain.PghDocuUnidadSupervisada[ idDocuUnidadSup=" + idDocuUnidadSup + " ]";
    }
    
}
