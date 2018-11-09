package gob.osinergmin.siguoweb.domain;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "SIGUO_FILTRO_TIPO_SOL_ESTAD_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FiltroTipoSolicitudXEstadoPhGnvGlp.findByFilterXEstado", query = "SELECT f FROM FiltroTipoSolicitudXEstadoPhGnvGlp f  where f.estado =:estado and f.tipoPrueba =:tipoRevisionSolicitud"),                           
    @NamedQuery(name = "FiltroTipoSolicitudXEstadoPhGnvGlp.findByFilterIdActividad", query = "SELECT f FROM FiltroTipoSolicitudXEstadoPhGnvGlp f where f.idActividad = :idAgenteInstalacion and f.estado = :estado and f.tipoPrueba = :tipoRevisionSolicitud and upper(f.codigoOsinergmin) LIKE :codigoOsinerg and upper(f.ruc) LIKE :ruc and upper(f.razonSocial) LIKE :nombreUnidad and upper(f.registroHidrocarburo) LIKE :registroHidrocarburos and upper(f.distrito) LIKE :distrito and upper(f.provincia) LIKE :provincia and upper(f.departamento) LIKE :departamento"),
    @NamedQuery(name = "FiltroTipoSolicitudXEstadoPhGnvGlp.findByFilterUnidSup", query = "SELECT f FROM FiltroTipoSolicitudXEstadoPhGnvGlp f where f.estado =:estado and f.tipoPrueba =:tipoRevisionSolicitud and upper(f.codigoOsinergmin) LIKE :codigoOsinerg and upper(f.ruc) LIKE :ruc and upper(f.razonSocial) LIKE :nombreUnidad and upper(f.registroHidrocarburo) LIKE :registroHidrocarburos and upper(f.distrito) LIKE :distrito and upper(f.provincia) LIKE :provincia and upper(f.departamento) LIKE :departamento"),
	
})
public class FiltroTipoSolicitudXEstadoPhGnvGlp {

	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "CODIGO_OSINERGMIN")
    private String codigoOsinergmin;
    
    @Column(name = "REGISTRO_HIDROCARBURO")
    private String registroHidrocarburo;
    
    @Column(name = "ACTIVIDAD")
    private String actividad;

    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;
    
    @Column(name = "TIPO_PRUEBA")
    private String tipoPrueba;
       
    @Column(name = "AGENTE_O_INSTALACION")
    private String agenteInstalacion;
    
    @Column(name = "DIRECCION_OPERATIVA")
    private String direccionOperativa;
    
    @Column(name = "RUC")
    private String ruc;
    
    @Column(name = "RAZON_SOCIAL")
    private String razonSocial;

    @Column(name = "DISTRITO")
    private String distrito;
    
    @Column(name = "PROVINCIA")
    private String provincia;
    
    @Column(name = "DEPARTAMENTO")
    private String departamento;
    
    @Column(name = "ESTADO")
    private String estado;


	public FiltroTipoSolicitudXEstadoPhGnvGlp() {
		
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getCodigoOsinergmin() {
		return codigoOsinergmin;
	}

	public void setCodigoOsinergmin(String codigoOsinergmin) {
		this.codigoOsinergmin = codigoOsinergmin;
	}

	public String getRegistroHidrocarburo() {
		return registroHidrocarburo;
	}

	public void setRegistroHidrocarburo(String reistroHidrocarburo) {
		this.registroHidrocarburo = reistroHidrocarburo;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public String getAgenteInstalacion() {
		return agenteInstalacion;
	}

	public void setAgenteInstalacion(String agenteInstalacion) {
		this.agenteInstalacion = agenteInstalacion;
	}

	public String getDireccionOperativa() {
		return direccionOperativa;
	}

	public void setDireccionOperativa(String direccionOperativa) {
		this.direccionOperativa = direccionOperativa;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getTipoPrueba() {
		return tipoPrueba;
	}

	public void setTipoPrueba(String tipoPrueba) {
		this.tipoPrueba = tipoPrueba;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}
		
	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadSupervisada != null ? idUnidadSupervisada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof FiltroTipoSolicitudXEstadoPhGnvGlp)) {
            return false;
        }
        FiltroTipoSolicitudXEstadoPhGnvGlp other = (FiltroTipoSolicitudXEstadoPhGnvGlp) object;
        if ((this.idUnidadSupervisada == null && other.idUnidadSupervisada != null) || (this.idUnidadSupervisada != null && !this.idUnidadSupervisada.equals(other.idUnidadSupervisada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.FiltroTipoSolicitudXEstadoPhGnvGlp[ idUnidadSupervisada=" + idUnidadSupervisada + " ]";
    }  
	
}
