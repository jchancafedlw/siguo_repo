package gob.osinergmin.siguoweb.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "SIBAD_UNIDAD_SUPERVISADA_VW")
@NamedQueries({
    @NamedQuery(name = "MdiUnidadSupervisadaV.findAll", query = "SELECT us FROM MdiUnidadSupervisadaV us WHERE us.idUnidadSupervisada = :idUnidadSupervisada")
})

public class MdiUnidadSupervisadaV {

    @Id
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "RUC")
    private String ruc;
    
    @Column(name = "NOMBRE_UNIDAD")
    private String nombreUnidad;  
    
    @Column(name = "CODIGO_OSINERGMIN")
    private String codigoOsinergmin;
    
    @Column(name = "DIRECCION")
    private String direccion;  
    
    @Column(name = "NUMERO_REGISTRO_HIDROCARBURO")
    private String nroRegistroHidrocarburo;
    
    @Column(name = "ID_EMPRESA_SUPERVISADA")
    private Long idEmpresaSupervisada;
    
    @Column(name = "NUMERO_IDENTIFICACION")
    private String numeroIdentificacion;   
    
    @Column(name = "RAZON_SOCIAL")
    private String razonSocial;
    
    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;
    
    @Column(name = "ACTIVAR_SCOP_TANQUE_GLP")
    private String activarScopGlp;

    @Column(name = "CODIGO")
    private String codigo;
    
	public MdiUnidadSupervisadaV() {
		
	}

	public MdiUnidadSupervisadaV(Long idUnidadSupervisada, String ruc, String nombreUnidad, String codigoOsinergmin, String direccion, String nroRegistroHidrocarburo,
			Long idEmpresaSupervisada, String numeroIdentificacion, String razonSocial, Long idActividad, String activarScopGlp) {
		
		this.idUnidadSupervisada = idUnidadSupervisada;
		this.ruc = ruc;
		this.nombreUnidad = nombreUnidad;
		this.codigoOsinergmin = codigoOsinergmin;
		this.direccion = direccion;
		this.nroRegistroHidrocarburo = nroRegistroHidrocarburo;
		this.idEmpresaSupervisada = idEmpresaSupervisada;
		this.numeroIdentificacion = numeroIdentificacion;
		this.razonSocial = razonSocial;
		this.idActividad = idActividad;
		this.activarScopGlp = activarScopGlp;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getNombreUnidad() {
		return nombreUnidad;
	}

	public void setNombreUnidad(String nombreUnidad) {
		this.nombreUnidad = nombreUnidad;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNroRegistroHidrocarburo() {
		return nroRegistroHidrocarburo;
	}

	public void setNroRegistroHidrocarburo(String nroRegistroHidrocarburo) {
		this.nroRegistroHidrocarburo = nroRegistroHidrocarburo;
	}

	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}

	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}

	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}

	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}   
    	
	public String getCodigoOsinergmin() {
		return codigoOsinergmin;
	}

	public void setCodigoOsinergmin(String codigoOsinergmin) {
		this.codigoOsinergmin = codigoOsinergmin;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public String getActivarScopGlp() {
		return activarScopGlp;
	}

	public void setActivarScopGlp(String activarScopGlp) {
		this.activarScopGlp = activarScopGlp;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadSupervisada != null ? idUnidadSupervisada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof MdiUnidadSupervisadaV)) {
            return false;
        }
        MdiUnidadSupervisadaV other = (MdiUnidadSupervisadaV) object;
        if ((this.idUnidadSupervisada == null && other.idUnidadSupervisada != null) || (this.idUnidadSupervisada != null && !this.idUnidadSupervisada.equals(other.idUnidadSupervisada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinerg.sibad.domain.MdiUnidadSupervisadaV[ idUnidadSupervisada=" + idUnidadSupervisada + " ]";
    }
    
}
