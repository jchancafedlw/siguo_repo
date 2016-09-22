/**
* Resumen                        
* Objeto                         : PghAlmacenamientoAgua.java
* Descripción                    : Clase del modelo del dominio de PghAlmacenamientoAgua
* Fecha de Creación              : 15/08/2016.
* PR de Creación                 : OSINE_SFS-598-RSIS25
* Autor                          : Victor Rojas Barboza
*
*/

/* OSINE_SFS-598 - RSIS25 - Inicio */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jorojasb
 */
@Entity
@Table(name = "PGH_ALMACENAMIENTO_AGUA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghAlmacenamientoAgua.findAll", query = "SELECT p FROM PghAlmacenamientoAgua p"),
    @NamedQuery(name = "PghAlmacenamientoAgua.findByIdAlmacenamientoAgua", query = "SELECT p FROM PghAlmacenamientoAgua p WHERE p.idAlmacenamientoAgua = :idAlmacenamientoAgua"),
    @NamedQuery(name = "PghAlmacenamientoAgua.findByIdTipoMaterial", query = "SELECT p FROM PghAlmacenamientoAgua p WHERE p.idTipoMaterial = :idTipoMaterial"),
    @NamedQuery(name = "PghAlmacenamientoAgua.findByCapacidadAlmacenamiento", query = "SELECT p FROM PghAlmacenamientoAgua p WHERE p.capacidadAlmacenamiento = :capacidadAlmacenamiento"),
    @NamedQuery(name = "PghAlmacenamientoAgua.findByEstado", query = "SELECT p FROM PghAlmacenamientoAgua p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghAlmacenamientoAgua.findByIdUnidadMedidaAlmaAgua", query = "SELECT p FROM PghAlmacenamientoAgua p WHERE p.idUnidadMedidaAlmaAgua = :idUnidadMedidaAlmaAgua"),
    @NamedQuery(name = "PghAlmacenamientoAgua.findByUnidadSupervisada", query = "SELECT p FROM PghAlmacenamientoAgua p WHERE p.estado = '1' and p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada order by p.idAlmacenamientoAgua")})
public class PghAlmacenamientoAgua extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ALMACENAMIENTO_AGUA")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_ALMACENAMIENTO_AGUA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idAlmacenamientoAgua;
    @JoinColumn(name = "ID_TIPO_MATERIAL")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoMaterial;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "CAPACIDAD_ALMACENAMIENTO")
    private BigDecimal capacidadAlmacenamiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "ID_UNIDAD_MEDIDA_ALMA_AGUA")
    private Long idUnidadMedidaAlmaAgua;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;

    public PghAlmacenamientoAgua() {
    }

    public PghAlmacenamientoAgua(Long idAlmacenamientoAgua) {
        this.idAlmacenamientoAgua = idAlmacenamientoAgua;
    }

    public PghAlmacenamientoAgua(Long idAlmacenamientoAgua, String estado, Date fechaCreacion, String terminalCreacion, String usuarioCreacion) {
        this.idAlmacenamientoAgua = idAlmacenamientoAgua;
        this.estado = estado;
    }

    public Long getIdAlmacenamientoAgua() {
        return idAlmacenamientoAgua;
    }

    public void setIdAlmacenamientoAgua(Long idAlmacenamientoAgua) {
        this.idAlmacenamientoAgua = idAlmacenamientoAgua;
    }

    public BigDecimal getCapacidadAlmacenamiento() {
        return capacidadAlmacenamiento;
    }

    public void setCapacidadAlmacenamiento(BigDecimal capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }

    public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public MdiMaestroColumna getIdTipoMaterial() {
		return idTipoMaterial;
	}

	public void setIdTipoMaterial(MdiMaestroColumna idTipoMaterial) {
		this.idTipoMaterial = idTipoMaterial;
	}

	public Long getIdUnidadMedidaAlmaAgua() {
		return idUnidadMedidaAlmaAgua;
	}

	public void setIdUnidadMedidaAlmaAgua(Long idUnidadMedidaAlmaAgua) {
		this.idUnidadMedidaAlmaAgua = idUnidadMedidaAlmaAgua;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idAlmacenamientoAgua != null ? idAlmacenamientoAgua.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghAlmacenamientoAgua)) {
            return false;
        }
        PghAlmacenamientoAgua other = (PghAlmacenamientoAgua) object;
        if ((this.idAlmacenamientoAgua == null && other.idAlmacenamientoAgua != null) || (this.idAlmacenamientoAgua != null && !this.idAlmacenamientoAgua.equals(other.idAlmacenamientoAgua))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghAlmacenamientoAgua[ idAlmacenamientoAgua=" + idAlmacenamientoAgua + " ]";
    }
    
}
