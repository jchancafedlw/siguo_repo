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
@Table(name = "PGH_PLACA")
@XmlRootElement
@NamedQueries({ @NamedQuery(name = "PghPlaca.findAll", query = "SELECT p FROM PghPlaca p"),
				@NamedQuery(name = "PghPlaca.findByUnidad", query = "SELECT p FROM PghPlaca p where p.idUnidadSupervisada=:idUnidadSupervisada and p.estado=:estado")})
public class PghPlaca extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_PLACA")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_PLACA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idPlaca;
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "NUMERO_PLACA")
    private String numeroPlaca;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private long idUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "TIPO_PLACA")
    private Long tipoPlaca;
    @Column(name = "PRINCIPAL")
    private String principal;    
    @Basic(optional = false)
    // @NotNull
    @Column(name = "FECHA_REGISTRO")
    @Temporal(TemporalType.TIMESTAMP)
    protected Date fechaRegistro;

	public PghPlaca() {
    }	

    public PghPlaca(Long idPlaca) {
        this.idPlaca = idPlaca;
    }

    public PghPlaca(Long idPlaca, String nombre, String numeroPlaca, Date fechaCreacion, long idUnidadSupervisada, String usuarioCreacion, String estado, String terminalCreacion) {
        this.idPlaca = idPlaca;
        this.nombre = nombre;
        this.numeroPlaca = numeroPlaca;
        this.fechaCreacion = fechaCreacion;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.usuarioCreacion = usuarioCreacion;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdPlaca() {
        return idPlaca;
    }

    public void setIdPlaca(Long idPlaca) {
        this.idPlaca = idPlaca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroPlaca() {
        return numeroPlaca;
    }

    public void setNumeroPlaca(String numeroPlaca) {
        this.numeroPlaca = numeroPlaca;
    }

    public long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getTipoPlaca() {
        return tipoPlaca;
    }

    public void setTipoPlaca(Long tipoPlaca) {
        this.tipoPlaca = tipoPlaca;
    }
    
    public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}
	
	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPlaca != null ? idPlaca.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghPlaca)) {
            return false;
        }
        PghPlaca other = (PghPlaca) object;
        if ((this.idPlaca == null && other.idPlaca != null) || (this.idPlaca != null && !this.idPlaca.equals(other.idPlaca))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.mdiws.domain.PghPlaca[ idPlaca=" + idPlaca + " ]";
    }
    
}
