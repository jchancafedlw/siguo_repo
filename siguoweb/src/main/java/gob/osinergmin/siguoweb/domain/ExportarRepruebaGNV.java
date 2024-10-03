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
import java.util.Date;

@Entity
@Table(name = "SIGUO_EXPORT_REPRUEBA_GNV_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ExportarRepruebaGNV.findByExpAll", query = "SELECT e FROM ExportarRepruebaGNV e"),
    @NamedQuery(name = "ExportarRepruebaGNV.findByFiltro", query = "SELECT e FROM ExportarRepruebaGNV e WHERE e.codigoOsinergmin like :codigoOsinergmin and "
																		 + "e.registroHidrocarburo LIKE :registroHidrocarburo and "
																		 + "e.direccionOperativa LIKE :direccionOperativa and "
																		 + "e.nroSerie LIKE :nroSerie and "
																		 + "e.ruc LIKE :ruc and e.departamento LIKE :departamento and " 
																		 + "e.provincia LIKE :provincia and e.distrito LIKE :distrito and " 
																		 + "e.razonSocial LIKE :razonSocial and e.tipoPrueba LIKE :tipoPrueba and "
																		// + "e.estado LIKE :estado and TO_DATE(e.fechaProximaReprueba,'DD/MM/YY') < :fechaProximaReprueba")
																		+ "e.estado LIKE :estado")				
})

public class ExportarRepruebaGNV {

	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_SOLICITUD_PRUEBA_REPRUEBA")
    private Long idSolicitudPruebaReprueba;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "CODIGO_OSINERGMIN")
    private String codigoOsinergmin;
    
    @Column(name = "REGISTRO_HIDROCARBURO")
    private String registroHidrocarburo;
    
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
    
    @Column(name = "NRO_SOLICITUD_UNIDAD_SUPERVISA")
    private String nroSolicitudUS;
    
    @Column(name = "NUMERO_MODULO")
    private Long nroModulo;
    
    @Column(name = "NUMERO_SERIE")
    private String nroSerie;
    
    @Column(name = "FECHA_REPRUEBA")
    private Date fechaReprueba;
    
    @Column(name = "RESULTADO_PRUEBA")
    private String resultado;
    
    @Column(name = "NUMERO_CERTIFICADO")
    private String nroCertificado;
    
    @Column(name = "FECHA_EMISION_CERTIFICADO")
    private Date fechaEmisionCertificado;
    
    @Column(name = "NOMBRE_INSPECTOR")
    private String inspector;
    
    @Column(name = "FECHA_PROXIMA_REPRUEBA")
    private Date fechaProximaReprueba;
    
    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "ESTADO")
    private String estado;
    
	public ExportarRepruebaGNV() {
		
	}

	public Long getIdSolicitudPruebaReprueba() {
		return idSolicitudPruebaReprueba;
	}

	public void setIdSolicitudPruebaReprueba(Long idSolicitudPruebaReprueba) {
		this.idSolicitudPruebaReprueba = idSolicitudPruebaReprueba;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public String getEstado() {
		return estado;
	}
	
	public void setEstado(String estado) {
		this.estado = estado;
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
	
	public String getNroSolicitudUS() {
		return nroSolicitudUS;
	}

	public void setNroSolicitudUS(String nroSolicitudUS) {
		this.nroSolicitudUS = nroSolicitudUS;
	}

	public Long getNroModulo() {
		return nroModulo;
	}

	public void setNroModulo(Long nroModulo) {
		this.nroModulo = nroModulo;
	}

	public String getNroSerie() {
		return nroSerie;
	}

	public void setNroSerie(String nroSerie) {
		this.nroSerie = nroSerie;
	}

	public Date getFechaReprueba() {
		return fechaReprueba;
	}

	public void setFechaReprueba(Date fechaReprueba) {
		this.fechaReprueba = fechaReprueba;
	}

	public String getResultado() {
		return resultado;
	}

	public void setResultado(String resultado) {
		this.resultado = resultado;
	}

	public String getNroCertificado() {
		return nroCertificado;
	}

	public void setNroCertificado(String nroCertificado) {
		this.nroCertificado = nroCertificado;
	}

	public Date getFechaEmisionCertificado() {
		return fechaEmisionCertificado;
	}

	public void setFechaEmisionCertificado(Date fechaEmisionCertificado) {
		this.fechaEmisionCertificado = fechaEmisionCertificado;
	}

	public String getInspector() {
		return inspector;
	}

	public void setInspector(String inspector) {
		this.inspector = inspector;
	}

	public Date getFechaProximaReprueba() {
		return fechaProximaReprueba;
	}

	public void setFechaProximaReprueba(Date fechaProximaReprueba) {
		this.fechaProximaReprueba = fechaProximaReprueba;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idSolicitudPruebaReprueba != null ? idSolicitudPruebaReprueba.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ExportarRepruebaGNV)) {
            return false;
        }
        ExportarRepruebaGNV other = (ExportarRepruebaGNV) object;
        if ((this.idSolicitudPruebaReprueba == null && other.idSolicitudPruebaReprueba != null) || (this.idSolicitudPruebaReprueba != null && !this.idSolicitudPruebaReprueba.equals(other.idSolicitudPruebaReprueba))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.ExportarRepruebaGNV[ idSolicitudPruebaReprueba=" + idSolicitudPruebaReprueba + " ]";
    }  


}
