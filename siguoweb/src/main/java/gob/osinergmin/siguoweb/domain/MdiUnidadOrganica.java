/**
* Resumen		
* Objeto			: MdiUnidadOrganica.java
* Descripción		: Clase del modelo de dominio MdiUnidadOrganica
* Fecha de Creación	: 23/07/2016
* PR de Creación	: 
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
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "MDI_UNIDAD_ORGANICA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiUnidadOrganica.findAll", query = "SELECT m FROM MdiUnidadOrganica m"),
    @NamedQuery(name = "MdiUnidadOrganica.findByIdUnidadOrganica", query = "SELECT m FROM MdiUnidadOrganica m WHERE m.idUnidadOrganica = :idUnidadOrganica")})
public class MdiUnidadOrganica extends Auditoria {
	private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_ORGANICA")
    private Long idUnidadOrganica;
    @Column(name = "ID_UNIDAD_ORGANICA_SUPERIOR")
    private Long idUnidadOrganicaSuperior;
    @Column(name = "SEDE")
    private Long sede;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "DETALLE")
    private String detalle;
    @Basic(optional = false)
    @Column(name = "COD_DEP_SIGA")
    private String codDepSiga;
    @Column(name = "ID_TIPO_UNIDAD_ORGANICA")
    private Long idTipoUnidadOrganica;
    @Basic(optional = false)
    @Column(name = "SIGLA")
    private String sigla;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "NIVEL")
    private Long nivel;
    @Column(name = "NOMBRE_NIVEL")
    private Long nombreNivel;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUnidadOrganica", fetch = FetchType.LAZY)
    private List<PghOrgaActiModuSecc> pghOrgaActiModuSeccList;
    @OneToMany(mappedBy = "idUnidadOrganica", fetch = FetchType.LAZY)
    private List<PghPersonalUnidadOrganica> pghPersonalUnidadOrganicaList;

    public MdiUnidadOrganica() {
    }

    public MdiUnidadOrganica(Long idUnidadOrganica) {
        this.idUnidadOrganica = idUnidadOrganica;
    }

    public MdiUnidadOrganica(Long idUnidadOrganica, String descripcion, String detalle, String codDepSiga, String sigla, String estado) {
        this.idUnidadOrganica = idUnidadOrganica;
        this.descripcion = descripcion;
        this.detalle = detalle;
        this.codDepSiga = codDepSiga;
        this.sigla = sigla;
        this.estado = estado;
    }
    
    public List<PghPersonalUnidadOrganica> getPghPersonalUnidadOrganicaList() {
		return pghPersonalUnidadOrganicaList;
	}

	public void setPghPersonalUnidadOrganicaList(List<PghPersonalUnidadOrganica> pghPersonalUnidadOrganicaList) {
		this.pghPersonalUnidadOrganicaList = pghPersonalUnidadOrganicaList;
	}

    public Long getIdUnidadOrganica() {
        return idUnidadOrganica;
    }

    public void setIdUnidadOrganica(Long idUnidadOrganica) {
        this.idUnidadOrganica = idUnidadOrganica;
    }

    public Long getIdUnidadOrganicaSuperior() {
        return idUnidadOrganicaSuperior;
    }

    public void setIdUnidadOrganicaSuperior(Long idUnidadOrganicaSuperior) {
        this.idUnidadOrganicaSuperior = idUnidadOrganicaSuperior;
    }

    public Long getSede() {
        return sede;
    }

    public void setSede(Long sede) {
        this.sede = sede;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getCodDepSiga() {
        return codDepSiga;
    }

    public void setCodDepSiga(String codDepSiga) {
        this.codDepSiga = codDepSiga;
    }

    public Long getIdTipoUnidadOrganica() {
        return idTipoUnidadOrganica;
    }

    public void setIdTipoUnidadOrganica(Long idTipoUnidadOrganica) {
        this.idTipoUnidadOrganica = idTipoUnidadOrganica;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getNivel() {
        return nivel;
    }

    public void setNivel(Long nivel) {
        this.nivel = nivel;
    }

    public Long getNombreNivel() {
        return nombreNivel;
    }

    public void setNombreNivel(Long nombreNivel) {
        this.nombreNivel = nombreNivel;
    }

    @XmlTransient
    public List<PghOrgaActiModuSecc> getPghOrgaActiModuSeccList() {
        return pghOrgaActiModuSeccList;
    }

    public void setPghOrgaActiModuSeccList(List<PghOrgaActiModuSecc> pghOrgaActiModuSeccList) {
        this.pghOrgaActiModuSeccList = pghOrgaActiModuSeccList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadOrganica != null ? idUnidadOrganica.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof MdiUnidadOrganica)) {
            return false;
        }
        MdiUnidadOrganica other = (MdiUnidadOrganica) object;
        if ((this.idUnidadOrganica == null && other.idUnidadOrganica != null) || (this.idUnidadOrganica != null && !this.idUnidadOrganica.equals(other.idUnidadOrganica))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiUnidadOrganica";
    }    
}
