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
@Table(name = "SIGUO_EXPORT_INSP_TAN_GNL_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ExportarInspeccionTanqueGnl.findByFiltro", query = "SELECT e FROM ExportarInspeccionTanqueGnl e WHERE e.codigoOsinergmin like :codigoOsinergmin and "
																		 + "e.registroHidrocarburo LIKE :registroHidrocarburo and "
																		 + "e.direccionOperativa LIKE :direccionOperativa and "
																		 + "e.numeroSerieTanque LIKE :numeroSerieTanque and "
																		 + "e.ruc LIKE :ruc and e.departamento LIKE :departamento and " 
																		 + "e.provincia LIKE :provincia and e.distrito LIKE :distrito and " 
																		 + "e.razonSocial LIKE :razonSocial and "
																		 + "e.estadoInspeccion LIKE :estadoInspeccion "
																		 // and TO_DATE(e.fechaProximaReprueba,'DD/MM/YY') < :fechaProximaReprueba"
																		 )
})

public class ExportarInspeccionTanqueGnl {

	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_INSP_TANQUE_GNL")
    private Long idInspeccionTanqueGnl;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "CODIGO_OSINERGMIN")
    private String codigoOsinergmin;
    
    @Column(name = "REGISTRO_HIDROCARBURO")
    private String registroHidrocarburo;
    
    @Column(name = "RUC")
    private String ruc;
    
    @Column(name = "RAZON_SOCIAL")
    private String razonSocial;

    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;

    @Column(name = "ACTIVIDAD")
    private String actividad;
    
    @Column(name = "AGENTE_O_INSTALACION")
    private String agenteInstalacion;
    
    @Column(name = "DIRECCION_OPERATIVA")
    private String direccionOperativa;

    @Column(name = "DISTRITO")
    private String distrito;
    
    @Column(name = "PROVINCIA")
    private String provincia;
    
    @Column(name = "DEPARTAMENTO")
    private String departamento;
    
    @Column(name = "NUMERO_TANQUE")
    private Integer numeroTanque;

    @Column(name = "NUMERO_SERIE")
    private String numeroSerieTanque;
    
    @Column(name = "TIPO_INSPECCION")
    private String tipoInspeccion;
    
    @Column(name = "REALIZADO_A")
    private String realizadoA;
    
    @Column(name = "FECHA_INSPECCION")
    private Date fechaInspeccion;
    
    @Column(name = "FECHA_MAX_PROX_CONTROL")
    private Date fechaMaximoProximoControl;
    
    @Column(name = "RESULTADO_INSPECCION")
    private String resultadoInspeccion;
    
    @Column(name = "OBSERVACION")
    private String observacion;
    
    @Column(name = "REALIZADA_POR")
    private String realizadaPor;
    
    @Column(name = "NOMBRE_INSPECTOR")
    private String nombreInspector;

    @Column(name = "ES_INSPECCION")
    private String estadoInspeccion;
    
    @Column(name = "ES_INSPECCION_DESCRIPCION")
    private String estadoInspeccionDescripcion;

	public ExportarInspeccionTanqueGnl() {
		
	}

	public Long getIdInspeccionTanqueGnl() {
		return idInspeccionTanqueGnl;
	}


	public void setIdInspeccionTanqueGnl(Long idInspeccionTanqueGnl) {
		this.idInspeccionTanqueGnl = idInspeccionTanqueGnl;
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


	public void setRegistroHidrocarburo(String registroHidrocarburo) {
		this.registroHidrocarburo = registroHidrocarburo;
	}


	public String getRuc() {
		return ruc;
	}


	public void setRuc(String ruc) {
		this.ruc = ruc;
	}


	public String getRazonSocial() {
		return razonSocial;
	}


	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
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


	public Integer getNumeroTanque() {
		return numeroTanque;
	}


	public void setNumeroTanque(Integer numeroTanque) {
		this.numeroTanque = numeroTanque;
	}


	public String getNumeroSerieTanque() {
		return numeroSerieTanque;
	}


	public void setNumeroSerieTanque(String numeroSerieTanque) {
		this.numeroSerieTanque = numeroSerieTanque;
	}


	public String getTipoInspeccion() {
		return tipoInspeccion;
	}


	public void setTipoInspeccion(String tipoInspeccion) {
		this.tipoInspeccion = tipoInspeccion;
	}


	public String getRealizadoA() {
		return realizadoA;
	}


	public void setRealizadoA(String realizadoA) {
		this.realizadoA = realizadoA;
	}


	public Date getFechaInspeccion() {
		return fechaInspeccion;
	}


	public void setFechaInspeccion(Date fechaInspeccion) {
		this.fechaInspeccion = fechaInspeccion;
	}


	public Date getFechaMaximoProximoControl() {
		return fechaMaximoProximoControl;
	}


	public void setFechaMaximoProximoControl(Date fechaMaximoProximoControl) {
		this.fechaMaximoProximoControl = fechaMaximoProximoControl;
	}


	public String getResultadoInspeccion() {
		return resultadoInspeccion;
	}


	public void setResultadoInspeccion(String resultadoInspeccion) {
		this.resultadoInspeccion = resultadoInspeccion;
	}


	public String getObservacion() {
		return observacion;
	}


	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}


	public String getRealizadaPor() {
		return realizadaPor;
	}


	public void setRealizadaPor(String realizadaPor) {
		this.realizadaPor = realizadaPor;
	}


	public String getNombreInspector() {
		return nombreInspector;
	}


	public void setNombreInspector(String nombreInspector) {
		this.nombreInspector = nombreInspector;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public String getEstadoInspeccion() {
		return estadoInspeccion;
	}

	public void setEstadoInspeccion(String estadoInspeccion) {
		this.estadoInspeccion = estadoInspeccion;
	}

	public String getEstadoInspeccionDescripcion() {
		return estadoInspeccionDescripcion;
	}

	public void setEstadoInspeccionDescripcion(String estadoInspeccionDescripcion) {
		this.estadoInspeccionDescripcion = estadoInspeccionDescripcion;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idInspeccionTanqueGnl != null ? idInspeccionTanqueGnl.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ExportarInspeccionTanqueGnl)) {
            return false;
        }
        ExportarInspeccionTanqueGnl other = (ExportarInspeccionTanqueGnl) object;
        if ((this.idInspeccionTanqueGnl == null && other.idInspeccionTanqueGnl != null) || (this.idInspeccionTanqueGnl != null && !this.idInspeccionTanqueGnl.equals(other.idInspeccionTanqueGnl))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.ExportarInspeccionTanqueGnl[ idSolicitudPruebaReprueba=" + idInspeccionTanqueGnl + " ]";
    }  


}
