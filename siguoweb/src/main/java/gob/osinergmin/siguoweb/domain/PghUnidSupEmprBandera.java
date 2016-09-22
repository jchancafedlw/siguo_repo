/**
* Resumen		
* Objeto			: PghUnidSupEmprBandera.java
* Descripción		: Clase Domain PghUnidSupEmprBandera
* Fecha de Creación	: 13/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 05
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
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
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "PGH_UNID_SUP_EMPR_BANDERA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghUnidSupEmprBandera.findAll", query = "SELECT p FROM PghUnidSupEmprBandera p WHERE p.estado = '1' ORDER BY p.idEmpresaBandera.rzonScial "),
    @NamedQuery(name = "PghUnidSupEmprBandera.findByIdUnidadSupervisada", query = "SELECT p FROM PghUnidSupEmprBandera p WHERE p.estado = '1' and p.idUnidadSupervisada = :idUnidadSupervisada ORDER BY p.idEmpresaBandera.rzonScial"),
    @NamedQuery(name = "PghUnidSupEmprBandera.findByidUnidSupEmprBandera", query = "SELECT p FROM PghUnidSupEmprBandera p WHERE p.idUnidSupEmprBandera = :idUnidSupEmprBandera ORDER BY p.idEmpresaBandera.rzonScial")})
public class PghUnidSupEmprBandera extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_UNID_SUP_EMPR_BANDERA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Column(name = "ID_UNID_SUP_EMPR_BANDERA")
    private Long idUnidSupEmprBandera;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Basic(optional = false)    
    @JoinColumn(name = "ID_EMPRESA_BANDERA", referencedColumnName = "ID_EMPRESA_BANDERA")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghEmpresaBandera idEmpresaBandera;
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;

    public PghUnidSupEmprBandera() {
    }

    public PghUnidSupEmprBandera(Long idUnidSupEmprBandera) {
        this.idUnidSupEmprBandera = idUnidSupEmprBandera;
    }

    public Long getIdUnidSupEmprBandera() {
        return idUnidSupEmprBandera;
    }

    public void setIdUnidSupEmprBandera(Long idUnidSupEmprBandera) {
        this.idUnidSupEmprBandera = idUnidSupEmprBandera;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public PghEmpresaBandera getIdEmpresaBandera() {
        return idEmpresaBandera;
    }

    public void setIdEmpresaBandera(PghEmpresaBandera idEmpresaBandera) {
        this.idEmpresaBandera = idEmpresaBandera;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidSupEmprBandera != null ? idUnidSupEmprBandera.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghUnidSupEmprBandera)) {
            return false;
        }
        PghUnidSupEmprBandera other = (PghUnidSupEmprBandera) object;
        if ((this.idUnidSupEmprBandera == null && other.idUnidSupEmprBandera != null) || (this.idUnidSupEmprBandera != null && !this.idUnidSupEmprBandera.equals(other.idUnidSupEmprBandera))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
    	return "gob.osinergmin.siguoweb.domain.PghUnidSupEmprBandera [ idUnidSupEmprBandera=" + idUnidSupEmprBandera + " ]";
    } 
}
