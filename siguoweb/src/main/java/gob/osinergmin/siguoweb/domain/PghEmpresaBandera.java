/**
* Resumen		
* Objeto			: PghEmpresaBandera.java
* Descripción		: Clase del modelo de dominio PghEmpresaBandera
* Fecha de Creación	: 13/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author mdiosesf
 */
@Entity
@Table(name = "PGH_EMPRESA_BANDERA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghEmpresaBandera.findAll", query = "SELECT p FROM PghEmpresaBandera p WHERE p.estado ='1'"),  
    @NamedQuery(name = "PghEmpresaBandera.findByIdEmpresaBandera", query = "SELECT p FROM PghEmpresaBandera p WHERE p.idEmpresaBandera = :idEmpresaBandera AND p.estado ='1'")})

public class PghEmpresaBandera extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_EMPRESA_BANDERA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Basic(optional = false)
    @Column(name = "ID_EMPRESA_BANDERA")
    private Long idEmpresaBandera;
    @Column(name = "RZON_SCIAL")
    private String rzonScial;
    @Column(name = "DIRECCION")
    private String direccion;
    @Column(name = "TELEFONO")
    private String telefono;
    @Column(name = "RUC")
    private String ruc;
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "FAX")
    private String fax;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "RPRSNTNTE_LGAL_NOMBRE")
    private String rprsntnteLgalNombre;
    @Column(name = "RPRSNTNTE_LGAL_DNI")
    private String rprsntnteLgalDni;
    @Column(name = "RPRSNTNTE_TCNCO")
    private String rprsntnteTcnco;
    @Column(name = "DMCLIO_LGAL")
    private String dmclioLgal;    
    @Column(name = "ID_DEPARTAMENTO")
    private String idDepartamento;
    @Column(name = "ID_PROVINCIA")
    private String idProvincia;
    @Column(name = "ID_DISTRITO")
    private String idDistrito;
    
    @OneToMany(mappedBy = "idEmpresaBandera", fetch = FetchType.LAZY)
    private List<PghUnidSupEmprBandera> pghUnidSupeEmprBanderaList;
    
    public PghEmpresaBandera() {
    }

    public PghEmpresaBandera(Long idEmpresaBandera) {
        this.idEmpresaBandera = idEmpresaBandera;
    }  

	public Long getIdEmpresaBandera() {
        return idEmpresaBandera;
    }

    public void setIdEmpresaBandera(Long idEmpresaBandera) {
        this.idEmpresaBandera = idEmpresaBandera;
    }

    public String getRzonScial() {
        return rzonScial;
    }

    public void setRzonScial(String rzonScial) {
        this.rzonScial = rzonScial;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRprsntnteLgalNombre() {
        return rprsntnteLgalNombre;
    }

    public void setRprsntnteLgalNombre(String rprsntnteLgalNombre) {
        this.rprsntnteLgalNombre = rprsntnteLgalNombre;
    }

    public String getRprsntnteLgalDni() {
        return rprsntnteLgalDni;
    }

    public void setRprsntnteLgalDni(String rprsntnteLgalDni) {
        this.rprsntnteLgalDni = rprsntnteLgalDni;
    }

    public String getRprsntnteTcnco() {
        return rprsntnteTcnco;
    }

    public void setRprsntnteTcnco(String rprsntnteTcnco) {
        this.rprsntnteTcnco = rprsntnteTcnco;
    }

    public String getDmclioLgal() {
        return dmclioLgal;
    }

    public void setDmclioLgal(String dmclioLgal) {
        this.dmclioLgal = dmclioLgal;
    }

	public String getIdDepartamento() {
		return idDepartamento;
	}

	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}

	public String getIdProvincia() {
		return idProvincia;
	}

	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}

	public String getIdDistrito() {
		return idDistrito;
	}

	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}
	
	public List<PghUnidSupEmprBandera> getPghUnidSupeEmprBanderaList() {
		return pghUnidSupeEmprBanderaList;
	}

	public void setPghUnidSupeEmprBanderaList(List<PghUnidSupEmprBandera> pghUnidSupeEmprBanderaList) {
		this.pghUnidSupeEmprBanderaList = pghUnidSupeEmprBanderaList;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idEmpresaBandera != null ? idEmpresaBandera.hashCode() : 0);
        return hash;
    }
	
    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghEmpresaBandera)) {
            return false;
        }
        PghEmpresaBandera other = (PghEmpresaBandera) object;
        if ((this.idEmpresaBandera == null && other.idEmpresaBandera != null) || (this.idEmpresaBandera != null && !this.idEmpresaBandera.equals(other.idEmpresaBandera))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
    	return "gob.osinergming.siguoweb.domain.PghEmpresaBandera[ idEmpresaBandera=" + idEmpresaBandera + " ]";
    }
}
