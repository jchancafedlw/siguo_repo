/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
 * 
 */
@Entity
@Table(name = "MDI_REGISTRO_HIDROCARBURO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiRegistroHidrocarburo.findAll", query = "SELECT m FROM MdiRegistroHidrocarburo m"),
	@NamedQuery(name = "MdiRegistroHidrocarburo.findById", query = "SELECT m FROM MdiRegistroHidrocarburo m where m.idRegistroHidrocarburo = :idRegistroHidrocarburo"),
	@NamedQuery(name = "MdiRegistroHidrocarburo.findByIdSuper", query = "SELECT m FROM MdiRegistroHidrocarburo m where m.idUniSupervisada = :idUniSupervisada"),

	})
public class MdiRegistroHidrocarburo extends Auditoria {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
    @Basic(optional = false)
    @Column(name = "ID_REGISTRO_HIDROCARBURO", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "MDI_REGISTRO_HIDROCARBURO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idRegistroHidrocarburo;
    @Basic(optional = false)
    @Column(name = "NUMERO_REGISTRO_HIDROCARBURO", nullable = false, length = 20)
    private String numeroRegistroHidrocarburo;
    @Column(name = "FECHA_EMISION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;
    @Column(name = "FECHA_APROBACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAprobacion;
    @ManyToOne
    @JoinColumn(name = "ESTADO_PROCESO")  
    private MdiMaestroColumna estadoProceso;
    
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false)
    private String estado;
    @Basic(optional = false)
    @Column(name = "NRO_EXPEDIENTE_SIGED", nullable = false)
    private String nroExpedienteSiged;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUniSupervisada;

    public MdiRegistroHidrocarburo() {
    }

    public MdiRegistroHidrocarburo(Long idRegistroHidrocarburo) {
        this.idRegistroHidrocarburo = idRegistroHidrocarburo;
    }

    public MdiRegistroHidrocarburo(Long idRegistroHidrocarburo, String usuarioCreacion, Date fechaCreacion, String terminalCreacion, String estado) {
        this.idRegistroHidrocarburo = idRegistroHidrocarburo;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.estado = estado;
    }

    public Long getIdRegistroHidrocarburo() {
        return idRegistroHidrocarburo;
    }

    public void setIdRegistroHidrocarburo(Long idRegistroHidrocarburo) {
        this.idRegistroHidrocarburo = idRegistroHidrocarburo;
    }

    public String getNumeroRegistroHidrocarburo() {
        return numeroRegistroHidrocarburo;
    }

    public void setNumeroRegistroHidrocarburo(String numeroRegistroHidrocarburo) {
        this.numeroRegistroHidrocarburo = numeroRegistroHidrocarburo;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(Date fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }


    public MdiMaestroColumna getEstadoProceso() {
        return estadoProceso;
    }

    public void setEstadoProceso(MdiMaestroColumna estadoProceso) {
        this.estadoProceso = estadoProceso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdUniSupervisada() {
		return idUniSupervisada;
	}

	public void setIdUniSupervisada(Long idUniSupervisada) {
		this.idUniSupervisada = idUniSupervisada;
	}

	public String getNroExpedienteSiged() {
        return nroExpedienteSiged;
    }

    public void setNroExpedienteSiged(String nroExpedienteSiged) {
        this.nroExpedienteSiged = nroExpedienteSiged;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRegistroHidrocarburo != null ? idRegistroHidrocarburo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiRegistroHidrocarburo)) {
            return false;
        }
        MdiRegistroHidrocarburo other = (MdiRegistroHidrocarburo) object;
        if ((this.idRegistroHidrocarburo == null && other.idRegistroHidrocarburo != null) || (this.idRegistroHidrocarburo != null && !this.idRegistroHidrocarburo.equals(other.idRegistroHidrocarburo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.mdiws.domain.MdiRegistroHidrocarburo[ idRegistroHidrocarburo=" + idRegistroHidrocarburo + " ]";
    }
    
}
