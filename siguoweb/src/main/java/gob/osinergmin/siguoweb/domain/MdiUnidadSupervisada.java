/**
* Resumen                        
* Objeto                         : MdiUnidadSupervisada.java
* Descripción                    : Clase que contiene el mapeo de la entidad mdi_unidad_supervisada
* Fecha de Creación              : 
* PR de Creación                 : OSINE_SFS-598
* Autor                          : Victor Rojas Barboza
*
*/

/* OSINE_SFS-598 - RSIS24 - Inicio */

package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "MDI_UNIDAD_SUPERVISADA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiUnidadSupervisada.findAll", query = "SELECT m FROM MdiUnidadSupervisada m"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByCodigoOsinergmin", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.codigoOsinergmin = :codigoOsinergmin"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByNombreUnidad", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.nombreUnidad = :nombreUnidad"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByFechaActualizacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByFechaCreacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByIdUnidadSupervisada", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.idUnidadSupervisada = :idUnidadSupervisada"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByUsuarioActualizacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByUsuarioCreacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByTerminalActualizacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByTerminalCreacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByIdTipoUnidad", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.idTipoUnidad = :idTipoUnidad"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByEstado", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.estado = :estado"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByDireccion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.direccion = :direccion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByZona", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.zona = :zona"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByUtm", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.utm = :utm"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByResolucionDirectoral", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.resolucionDirectoral = :resolucionDirectoral"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByIdTipoActividad", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.idTipoActividad = :idTipoActividad"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByObservacion", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.observacion = :observacion"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByIdZona", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.idZona = :idZona"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByIdTipoDireccionActividad", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.idTipoDireccionActividad = :idTipoDireccionActividad"),
    @NamedQuery(name = "MdiUnidadSupervisada.findByIdEtapa", query = "SELECT m FROM MdiUnidadSupervisada m WHERE m.idEtapa = :idEtapa"),
	@NamedQuery(name = MdiUnidadSupervisada.FIND_BY_NAME_AND_CODIGO, query = "SELECT t FROM MdiUnidadSupervisada t " +
																			 "WHERE " +
																			 "( " +
																			 "UPPER(CONVERT(t.nombreUnidad, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreUnidadSupervisada, 'US7ASCII')) || '%' " +
																			 "OR (:nombreUnidadSupervisada IS NULL OR UPPER(t.codigoOsinergmin) LIKE '%' || UPPER(:nombreUnidadSupervisada) || '%') " +
																			 ") " +
																		   	 "AND (:estadoUnidadSupervisada IS NULL OR t.estado = '' || :estadoUnidadSupervisada) "
																		   	 )
})
public class MdiUnidadSupervisada extends Auditoria {
	
	public static final String FIND_BY_NAME_AND_CODIGO = "MdiUnidadSupervisada.findByNameAndCodigo";

    private static final long serialVersionUID = 1L;
    @Size(max = 12)
    @Column(name = "CODIGO_OSINERGMIN")
    private String codigoOsinergmin;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "NOMBRE_UNIDAD")
    private String nombreUnidad;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    @Column(name = "ID_TIPO_UNIDAD")
    private Long idTipoUnidad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    @Size(max = 250)
    @Column(name = "DIRECCION")
    private String direccion;
    @Column(name = "ZONA")
    private String zona;
    @Size(max = 100)
    @Column(name = "UTM")
    private String utm;
    @Size(max = 10)
    @Column(name = "RESOLUCION_DIRECTORAL")
    private String resolucionDirectoral;
    @Column(name = "ID_TIPO_ACTIVIDAD")
    private Long idTipoActividad;
    @Size(max = 1180)
    @Column(name = "OBSERVACION")
    private String observacion;
    @Column(name = "ID_ZONA")
    private Long idZona;
    @Column(name = "ID_TIPO_DIRECCION_ACTIVIDAD")
    private Long idTipoDireccionActividad;
    @Column(name = "ID_ETAPA")
    private Long idEtapa;
   
    @OneToMany(mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghIsla> pghIslaList;
    @OneToMany(mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghContratoComercial> pghContratoComercialList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghPlaca> pghPlacaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghMarca> pghMarcaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghBombaIncendio> pghBombaIncendioList;
    @OneToMany(mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghOperadorSolidario> pghOperadorSolidarioList;
    
    @OneToMany(mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghTanque> pghTanqueList;
    @JoinColumn(name = "ID_EMPRESA_SUPERVISADA", referencedColumnName = "ID_EMPRESA_SUPERVISADA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiEmpresaSupervisada idEmpresaSupervisada;
    @JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiActividad idActividad;
    
    /* OSINE_SFS-598 - RSIS 28 - Inicio */
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghRociador> pghRociadorList;
    /* OSINE_SFS-598 - RSIS 28 - Fin */
    
    @OneToMany(mappedBy = "idUnidadSupervisada", fetch = FetchType.LAZY)
    private List<PghPermisoRicMasivo> pghPermisoRicMasivoList;
    
    public MdiUnidadSupervisada() {
    }

    public MdiUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public MdiUnidadSupervisada(Long idUnidadSupervisada, String nombreUnidad, Date fechaCreacion, String usuarioCreacion, String terminalCreacion, String estado) {
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.nombreUnidad = nombreUnidad;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
        this.estado = estado;
    }
    
    public GenericBeanDTO getGenericBeanDTO(){
    	GenericBeanDTO genericBeanDTO = new GenericBeanDTO();
    	genericBeanDTO.setValue(idUnidadSupervisada.toString());
    	genericBeanDTO.setLabel(nombreUnidad + " (" + codigoOsinergmin + ")");
    	return genericBeanDTO;
    }
    
    public String getCodigoOsinergmin() {
        return codigoOsinergmin;
    }

    public void setCodigoOsinergmin(String codigoOsinergmin) {
        this.codigoOsinergmin = codigoOsinergmin;
    }

    public String getNombreUnidad() {
        return nombreUnidad;
    }

    public void setNombreUnidad(String nombreUnidad) {
        this.nombreUnidad = nombreUnidad;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdTipoUnidad() {
        return idTipoUnidad;
    }

    public void setIdTipoUnidad(Long idTipoUnidad) {
        this.idTipoUnidad = idTipoUnidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getUtm() {
        return utm;
    }

    public void setUtm(String utm) {
        this.utm = utm;
    }

    public String getResolucionDirectoral() {
        return resolucionDirectoral;
    }

    public void setResolucionDirectoral(String resolucionDirectoral) {
        this.resolucionDirectoral = resolucionDirectoral;
    }

    public Long getIdTipoActividad() {
        return idTipoActividad;
    }

    public void setIdTipoActividad(Long idTipoActividad) {
        this.idTipoActividad = idTipoActividad;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Long getIdZona() {
        return idZona;
    }

    public void setIdZona(Long idZona) {
        this.idZona = idZona;
    }

    public Long getIdTipoDireccionActividad() {
        return idTipoDireccionActividad;
    }

    public void setIdTipoDireccionActividad(Long idTipoDireccionActividad) {
        this.idTipoDireccionActividad = idTipoDireccionActividad;
    }

    public Long getIdEtapa() {
        return idEtapa;
    }

    public void setIdEtapa(Long idEtapa) {
        this.idEtapa = idEtapa;
    }

    

    @XmlTransient
    public List<PghIsla> getPghIslaList() {
        return pghIslaList;
    }

    public void setPghIslaList(List<PghIsla> pghIslaList) {
        this.pghIslaList = pghIslaList;
    }

    

    @XmlTransient
    public List<PghContratoComercial> getPghContratoComercialList() {
        return pghContratoComercialList;
    }

    public void setPghContratoComercialList(List<PghContratoComercial> pghContratoComercialList) {
        this.pghContratoComercialList = pghContratoComercialList;
    }

   

    @XmlTransient
    public List<PghPlaca> getPghPlacaList() {
        return pghPlacaList;
    }

    public void setPghPlacaList(List<PghPlaca> pghPlacaList) {
        this.pghPlacaList = pghPlacaList;
    }

    @XmlTransient
    public List<PghMarca> getPghMarcaList() {
        return pghMarcaList;
    }

    public void setPghMarcaList(List<PghMarca> pghMarcaList) {
        this.pghMarcaList = pghMarcaList;
    }

    @XmlTransient
    public List<PghBombaIncendio> getPghBombaIncendioList() {
        return pghBombaIncendioList;
    }

    public void setPghBombaIncendioList(List<PghBombaIncendio> pghBombaIncendioList) {
        this.pghBombaIncendioList = pghBombaIncendioList;
    }

    @XmlTransient
    public List<PghOperadorSolidario> getPghOperadorSolidarioList() {
        return pghOperadorSolidarioList;
    }

    public void setPghOperadorSolidarioList(List<PghOperadorSolidario> pghOperadorSolidarioList) {
        this.pghOperadorSolidarioList = pghOperadorSolidarioList;
    }
    
    
    @XmlTransient
    public List<PghTanque> getPghTanqueList() {
        return pghTanqueList;
    }

    public void setPghTanqueList(List<PghTanque> pghTanqueList) {
        this.pghTanqueList = pghTanqueList;
    }

    public MdiEmpresaSupervisada getIdEmpresaSupervisada() {
        return idEmpresaSupervisada;
    }

    public void setIdEmpresaSupervisada(MdiEmpresaSupervisada idEmpresaSupervisada) {
        this.idEmpresaSupervisada = idEmpresaSupervisada;
    }

    public MdiActividad getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(MdiActividad idActividad) {
        this.idActividad = idActividad;
    }

    @XmlTransient
	public List<PghPermisoRicMasivo> getPghPermisoRicMasivoList() {
		return pghPermisoRicMasivoList;
	}

	public void setPghPermisoRicMasivoList(
			List<PghPermisoRicMasivo> pghPermisoRicMasivoList) {
		this.pghPermisoRicMasivoList = pghPermisoRicMasivoList;
	}
	
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadSupervisada != null ? idUnidadSupervisada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiUnidadSupervisada)) {
            return false;
        }
        MdiUnidadSupervisada other = (MdiUnidadSupervisada) object;
        if ((this.idUnidadSupervisada == null && other.idUnidadSupervisada != null) || (this.idUnidadSupervisada != null && !this.idUnidadSupervisada.equals(other.idUnidadSupervisada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada[ idUnidadSupervisada=" + idUnidadSupervisada + " ]";
    }
}

/* OSINE_SFS-598 - RSIS24  - Fin */
