/**
* Resumen                        
* Objeto                         : PghEquipoContraIncendio.java
* Descripción                    : Clase que contiene el mapeo de la entidad PghEquipoContraIncendio
* Fecha de Creación              : 24/08/2016
* PR de Creación                 : OSINE_SFS-598-RSIS24
* Autor                          : Victor Rojas Barboza
*
*/

package gob.osinergmin.siguoweb.domain;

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
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jorojasb
 */
@Entity
@Table(name = "PGH_EQUIPO_CONTRA_INCENDIO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghEquipoContraIncendio.findAll", query = "SELECT p FROM PghEquipoContraIncendio p WHERE p.estado = '1'"),
    @NamedQuery(name = "PghEquipoContraIncendio.findByIdEquipoContraIncendio", query = "SELECT p FROM PghEquipoContraIncendio p WHERE p.estado = '1' AND p.idEquipoContraIncendio = :idEquipoContraIncendio"),
    @NamedQuery(name = "PghEquipoContraIncendio.findByIdUnidadSupervisada", query = "SELECT p FROM PghEquipoContraIncendio p WHERE p.estado = '1' AND p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada")})

public class PghEquipoContraIncendio extends Auditoria {
	private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_EQUIPO_CONTRA_INCENDIO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_EQUIPO_CONTRA_INCENDIO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idEquipoContraIncendio;
    @Column(name = "GABINETE_MANGUERAS_CLASE_III")
    private Long gabineteManguerasClaseIii;
    @Column(name = "CONEXION_BOMBEROS")
    private Long conexionBomberos;
    @Column(name = "GABINETE_MANGUERAS_CLASE_II")
    private Long gabineteManguerasClaseIi;
    @Column(name = "GABINETE_MANGUERAS_CLASE_I")
    private Long gabineteManguerasClaseI;
    @Column(name = "HIDRANTES_PLANTA")
    private Long hidrantesPlanta;
    @Column(name = "MONITORES_AGUA")
    private Long monitoresAgua;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;

    public PghEquipoContraIncendio() {
    }

    public PghEquipoContraIncendio(Long idEquipoContraIncendio) {
        this.idEquipoContraIncendio = idEquipoContraIncendio;
    }

    public PghEquipoContraIncendio(Long idEquipoContraIncendio, String estado) {
        this.idEquipoContraIncendio = idEquipoContraIncendio;
        this.estado = estado;
    }

    public Long getIdEquipoContraIncendio() {
        return idEquipoContraIncendio;
    }

    public void setIdEquipoContraIncendio(Long idEquipoContraIncendio) {
        this.idEquipoContraIncendio = idEquipoContraIncendio;
    }

    public static long getSerialversionuid() {
		return serialVersionUID;
	}
    
	public Long getGabineteManguerasClaseIii() {
		return gabineteManguerasClaseIii;
	}

	public void setGabineteManguerasClaseIii(Long gabineteManguerasClaseIii) {
		this.gabineteManguerasClaseIii = gabineteManguerasClaseIii;
	}

	public Long getConexionBomberos() {
		return conexionBomberos;
	}

	public void setConexionBomberos(Long conexionBomberos) {
		this.conexionBomberos = conexionBomberos;
	}

	public Long getGabineteManguerasClaseIi() {
		return gabineteManguerasClaseIi;
	}

	public void setGabineteManguerasClaseIi(Long gabineteManguerasClaseIi) {
		this.gabineteManguerasClaseIi = gabineteManguerasClaseIi;
	}

	public Long getGabineteManguerasClaseI() {
		return gabineteManguerasClaseI;
	}

	public void setGabineteManguerasClaseI(Long gabineteManguerasClaseI) {
		this.gabineteManguerasClaseI = gabineteManguerasClaseI;
	}

	public Long getHidrantesPlanta() {
		return hidrantesPlanta;
	}

	public void setHidrantesPlanta(Long hidrantesPlanta) {
		this.hidrantesPlanta = hidrantesPlanta;
	}

	public Long getMonitoresAgua() {
		return monitoresAgua;
	}

	public void setMonitoresAgua(Long monitoresAgua) {
		this.monitoresAgua = monitoresAgua;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEquipoContraIncendio != null ? idEquipoContraIncendio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PghEquipoContraIncendio)) {
            return false;
        }
        PghEquipoContraIncendio other = (PghEquipoContraIncendio) object;
        if ((this.idEquipoContraIncendio == null && other.idEquipoContraIncendio != null) || (this.idEquipoContraIncendio != null && !this.idEquipoContraIncendio.equals(other.idEquipoContraIncendio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghEquipoContraIncendio[ idEquipoContraIncendio=" + idEquipoContraIncendio + " ]";
    }    
}
