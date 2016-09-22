/**
* Resumen		
* Objeto			: PghRol.java
* Descripción		: Clase Domain PghRol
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
@Table(name = "PGH_ROL")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghRol.findAll", query = "SELECT p FROM PghRol p")
})
public class PghRol extends Auditoria {
	private static final long serialVersionUID = 1L;
	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ROL")
    private Long idRol;
    @Column(name = "NOMBRE_ROL")
    private String nombreRol;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    @OneToMany(mappedBy = "idRol", fetch = FetchType.LAZY)
    private List<PghPersonal> pghPersonalList;
    @Column(name = "IDENTIFICADOR_ROL")
    private String identificadorRol;

    public PghRol() {
    }

    public PghRol(Long idRol) {
        this.idRol = idRol;
    }

    public PghRol(Long idRol, String nombreRol, String identificadorRol) {
		this.idRol = idRol;
		this.nombreRol = nombreRol;
		this.identificadorRol = identificadorRol;
	}
    
    public PghRol(Long idRol, String nombreRol, String estado, String identificadorRol) {
		this.idRol = idRol;
		this.nombreRol = nombreRol;
		this.estado = estado;
		this.identificadorRol = identificadorRol;
	}

	public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getIdentificadorRol() {
        return identificadorRol;
    }

    public void setIdentificadorRol(String identificadorRol) {
        this.identificadorRol = identificadorRol;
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
        hash += (idRol != null ? idRol.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghRol)) {
            return false;
        }
        PghRol other = (PghRol) object;
        if ((this.idRol == null && other.idRol != null) || (this.idRol != null && !this.idRol.equals(other.idRol))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.PghRol[ idRol=" + idRol + " ]";
    }
}
