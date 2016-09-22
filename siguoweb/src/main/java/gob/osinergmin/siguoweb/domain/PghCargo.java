/**
* Resumen		
* Objeto			: PghCargo.java
* Descripción		: Clase Domain PghCargo
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

@Entity
@Table(name = "PGH_CARGO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghCargo.findAll", query = "SELECT p FROM PghCargo p"),
    @NamedQuery(name = "PghCargo.findByIdCargo", query = "SELECT p FROM PghCargo p WHERE p.idCargo = :idCargo"),
    @NamedQuery(name = "PghCargo.findByNombreCargo", query = "SELECT p FROM PghCargo p WHERE p.nombreCargo = :nombreCargo")})
public class PghCargo extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_CARGO")
    private Long idCargo;
    @Column(name = "NOMBRE_CARGO")
    private String nombreCargo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    @OneToMany(mappedBy = "idCargo", fetch = FetchType.LAZY)
    private List<PghPersonal> pghPersonalList;

    public PghCargo() {
    }

    public PghCargo(Long idCargo) {
        this.idCargo = idCargo;
    }

    public PghCargo(Long idCargo, String nombreCargo) {
		this.idCargo = idCargo;
		this.nombreCargo = nombreCargo;
	}

    public PghCargo(Long idCargo, String nombreCargo, String estado) {
		this.idCargo = idCargo;
		this.nombreCargo = nombreCargo;
		this.estado = estado;
	}

	public Long getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(Long idCargo) {
        this.idCargo = idCargo;
    }

    public String getNombreCargo() {
        return nombreCargo;
    }

    public void setNombreCargo(String nombreCargo) {
        this.nombreCargo = nombreCargo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    @XmlTransient
    @JsonIgnore
    public List<PghPersonal> getPghPersonalList() {
        return pghPersonalList;
    }

    public void setPghPersonalList(List<PghPersonal> pghPersonalList) {
        this.pghPersonalList = pghPersonalList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCargo != null ? idCargo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PghCargo)) {
            return false;
        }
        PghCargo other = (PghCargo) object;
        if ((this.idCargo == null && other.idCargo != null) || (this.idCargo != null && !this.idCargo.equals(other.idCargo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.PghCargo[ idCargo=" + idCargo + " ]";
    }
}
