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
@Table(name = "SIGUO_FILTRO_SOL_NO_ASOC_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FiltroSolicitudesNoAsoc.findByFilterAll", query = "SELECT f FROM FiltroSolicitudesNoAsoc f where f.tipoPrueba <>:fecD or f.tipoPrueba is null "),                                   
    @NamedQuery(name = "FiltroSolicitudesNoAsoc.findByFilterIdActividad", query = "SELECT f FROM FiltroSolicitudesNoAsoc f where (f.tipoPrueba <>:fecD or f.tipoPrueba is null)  and f.idActividad =:idAgenteInstalacion and upper(f.codigoOsinergmin) LIKE :codigoOsinerg and upper(f.ruc) LIKE :ruc and upper(f.razonSocial) LIKE :nombreUnidad and upper(f.registroHidrocarburo) LIKE :registroHidrocarburos and upper(f.distrito) LIKE :distrito and upper(f.provincia) LIKE :provincia and upper(f.departamento) LIKE :departamento"),
    @NamedQuery(name = "FiltroSolicitudesNoAsoc.findByFilterUnidSup", query = "SELECT f FROM FiltroSolicitudesNoAsoc f where (f.tipoPrueba <>:fecD or f.tipoPrueba is null) and upper(f.codigoOsinergmin) LIKE :codigoOsinerg and upper(f.ruc) LIKE :ruc and upper(f.razonSocial) LIKE :nombreUnidad and upper(f.registroHidrocarburo) LIKE :registroHidrocarburos and upper(f.distrito) LIKE :distrito and upper(f.provincia) LIKE :provincia and upper(f.departamento) LIKE :departamento"),

})

public class FiltroSolicitudesNoAsoc {
	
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

	public FiltroSolicitudesNoAsoc() {
		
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
 	
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadSupervisada != null ? idUnidadSupervisada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof FiltroSolicitudesNoAsoc)) {
            return false;
        }
        FiltroSolicitudesNoAsoc other = (FiltroSolicitudesNoAsoc) object;
        if ((this.idUnidadSupervisada == null && other.idUnidadSupervisada != null) || (this.idUnidadSupervisada != null && !this.idUnidadSupervisada.equals(other.idUnidadSupervisada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.FiltroSolicitudesNoAsoc[ idUnidadSupervisada=" + idUnidadSupervisada + " ]";
    }  


}
