/**
             * Resumen
* Objeto			: MdiActividad.java
* Descripción		: Objeto del modelo de dominio Mdi_Actividad.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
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
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 *
 * @author mdiosesf
 */
@Entity
@Table(name = "MDI_ACTIVIDAD")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiActividad.findAll", query = "SELECT m FROM MdiActividad m"),
        // REQF-007 - BITMINDS - Inicio
        @NamedQuery(
                name = "MdiActividad.findByIdActividad",
                query = "SELECT m FROM MdiActividad m " +
                        "WHERE m.idActividad = :idActividad AND m.estado=:estado"),
        @NamedQuery(
                name = "MdiActividad.findByIdActividadPadre",
                query = "SELECT m FROM MdiActividad m " +
                        "WHERE m.idActividadPadre = :idActividadPadre AND m.estado=:estado"),
        @NamedQuery(
                name = "MdiActividad.findBySector",
                query = "SELECT m FROM MdiActividad m " +
                        "WHERE m.idActividadPadre IS NULL AND m.estado=:estado"),
        // REQF-007 - BITMINDS - Fin
        
		// SYCTEL-ASS
        @NamedQuery(name = "MdiActividad.findAll2", query = "SELECT m FROM MdiActividad m WHERE m.estado=:estado order by m.nombre"),
        @NamedQuery(name = "MdiActividad.countAll", query = "SELECT count(m.idActividad) FROM MdiActividad m WHERE m.estado=:estado"),
      
})
public class MdiActividad extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Column(name = "CODIGO")
    private String codigo;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;    
    @Column(name = "NOMBRE")
    private String nombre;    
    @Column(name = "NIVEL")
    private Integer nivel;
    @Column(name = "ES_MAYOR")
    private String esMayor;
    @Column(name = "ETAPA")
    private Long etapa;
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "SOLICITA_USUARIO_SCOP")
    private String solicitaUsuarioScop;
    @Column(name = "ID_TIPO_DIRECCION")
    private Long idTipoDireccion;
    @Column(name = "CODIGO_SUBACTIVIDAD")
    private Long codigoSubactividad;
    @Column(name = "NOMBRE_CORTO")
    private String nombreCorto;
    @Column(name = "FLAG_GABINETE")
    private String flagGabinete;
    @Column(name = "AMBITO")
    private String ambito;   
    @OneToMany(mappedBy = "idActividadPadre", fetch = FetchType.LAZY)
    private List<MdiActividad> mdiActividadList;
    @Column(name = "ID_ACTIVIDAD_PADRE")
    private Long idActividadPadre;
    @Column(name = "PLAZO_DESCARGO") 
    private Long plazoDescargo;
    // SYCTEL-ASS	
    @Column(name = "ORDEN_NPS")
    private Integer ordenNps;
	// FIN SYCTEL-ASS
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idActividad", fetch = FetchType.LAZY)
    private List<PghOrgaActiModuSecc> pghOrgaActiModuSeccList;
    
    public MdiActividad() {
    }

    public MdiActividad(Long idActividad) {
        this.idActividad = idActividad;
    }   
    
    public MdiActividad(String codigo, Long idActividad, String nombre) {
		this.codigo = codigo;
		this.idActividad = idActividad;
		this.nombre = nombre;
	}

	public List<PghOrgaActiModuSecc> getPghOrgaActiModuSeccList() {
		return pghOrgaActiModuSeccList;
	}

	public void setPghOrgaActiModuSeccList(List<PghOrgaActiModuSecc> pghOrgaActiModuSeccList) {
		this.pghOrgaActiModuSeccList = pghOrgaActiModuSeccList;
	}

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public String getEsMayor() {
        return esMayor;
    }

    public void setEsMayor(String esMayor) {
        this.esMayor = esMayor;
    }

    public Long getEtapa() {
        return etapa;
    }

    public void setEtapa(Long etapa) {
        this.etapa = etapa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getSolicitaUsuarioScop() {
        return solicitaUsuarioScop;
    }

    public void setSolicitaUsuarioScop(String solicitaUsuarioScop) {
        this.solicitaUsuarioScop = solicitaUsuarioScop;
    }

    public Long getIdTipoDireccion() {
        return idTipoDireccion;
    }

    public void setIdTipoDireccion(Long idTipoDireccion) {
        this.idTipoDireccion = idTipoDireccion;
    }

    public Long getCodigoSubactividad() {
        return codigoSubactividad;
    }

    public void setCodigoSubactividad(Long codigoSubactividad) {
        this.codigoSubactividad = codigoSubactividad;
    }

    public String getNombreCorto() {
        return nombreCorto;
    }

    public void setNombreCorto(String nombreCorto) {
        this.nombreCorto = nombreCorto;
    }

    public String getFlagGabinete() {
        return flagGabinete;
    }

    public void setFlagGabinete(String flagGabinete) {
        this.flagGabinete = flagGabinete;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    @XmlTransient
    @JsonIgnore
    public List<MdiActividad> getMdiActividadList() {
        return mdiActividadList;
    }

    public void setMdiActividadList(List<MdiActividad> mdiActividadList) {
        this.mdiActividadList = mdiActividadList;
    }

    public Long getIdActividadPadre() {
        return idActividadPadre;
    }

    public void setIdActividadPadre(Long idActividadPadre) {
        this.idActividadPadre = idActividadPadre;
    }
    
    public Long getPlazoDescargo() { 
		return plazoDescargo;
	}

	public void setPlazoDescargo(Long plazoDescargo) {
		this.plazoDescargo = plazoDescargo;
	} 

    public Integer getOrdenNps() {
		return ordenNps;
	}

	public void setOrdenNps(Integer ordenNps) {
		this.ordenNps = ordenNps;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idActividad != null ? idActividad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof MdiActividad)) {
            return false;
        }
        MdiActividad other = (MdiActividad) object;
        if ((this.idActividad == null && other.idActividad != null) || (this.idActividad != null && !this.idActividad.equals(other.idActividad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.MdiActividad[ idActividad=" + idActividad + " ]";
    }  
}
