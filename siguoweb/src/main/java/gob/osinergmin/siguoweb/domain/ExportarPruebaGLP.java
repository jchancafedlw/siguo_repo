
package gob.osinergmin.siguoweb.domain;

import java.util.Date;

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
@Table(name = "SIGUO_EXPORT_PRUEBA_GLP_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ExportarPruebaGLP.findAll", query = "SELECT t FROM ExportarPruebaGLP t"),
    @NamedQuery(name = "ExportarPruebaGLP.findByFiltro", query = "SELECT e FROM ExportarPruebaGLP e WHERE e.codigoOsinergmin like :codigoOsinergmin and "
																		 + "e.registroHidrocarburo LIKE :registroHidrocarburo and "
																		 + "e.direccionOperativa LIKE :direccionOperativa and "
																		 + "e.ruc LIKE :ruc and e.departamento LIKE :departamento and " 
																		 + "e.provincia LIKE :provincia and e.distrito LIKE :distrito and " 
																		 + "e.numeroSerie LIKE :numeroSerie and "
																		 + "e.razonSocial LIKE :razonSocial and e.tipoPrueba LIKE :tipoPrueba and "
																		 + "e.estado LIKE :estado and TO_DATE(e.fechaProgramada,'DD/MM/YY') < :fechaProgramada")
})
public class ExportarPruebaGLP{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    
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
    
    @Column(name = "ACTIVIDAD")
    private String actividad;
    
    @Column(name = "DIRECCION_OPERATIVA")
    private String direccionOperativa;
    
    @Column(name = "RAZON_SOCIAL")
    private String razonSocial;
    
    @Column(name = "RUC")
    private String ruc;
    
    @Column(name = "NOMBRE_COMERCIAL")
    private String nombreComercial;
    
    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;
    
    @Column(name = "NUMERO_IDENTIFICACION")
    private String numeroIdentificacion;
    
    @Column(name = "ID_EMPRESA_SUPERVISADA")
    private String idEmpresaSupervisada;
    
    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "NOMBRE")
    private String nombre;
    
    @Column(name = "OBSERVACION")
    private String observacion;
    
    @Column(name = "ID_REGISTRO_HIDROCARBURO")
    private String idRegistroHidrocarburo;
    
    @Column(name = "DISTRITO")
    private String distrito;
    
    @Column(name = "DEPARTAMENTO")
    private String departamento;
    
    @Column(name = "PROVINCIA")
    private String provincia;
    
    @Column(name = "TIPO_PRUEBA")
    private String tipoPrueba;
    
    @Column(name = "ESTADO")
    private String estado;
    
    @Column(name = "NRO_SOLICITUD_UNIDAD_SUPERVISA")
    private String nroSolicitudUnidadSupervisa;
    
    @Column(name = "NUMERO_SERIE")
    private String numeroSerie;
    
    @Column(name = "CAPACIDAD_TOTAL")
    private Long capacidadTotal;
    
    @Column(name = "FECHA_SOLICITUD")
    private Date fechaSolicitud;
    
    @Column(name = "FECHA_PROGRAMADA")
    private Date fechaProgramada;
    
    @Column(name = "FECHA_INICIO")
    private Date fechaInicio;
    
    @Column(name = "HORA_INICIO")
    private String HoraInicio;
    
    @Column(name = "FECHA_FIN")
    private Date fechaFin;
    
    @Column(name = "HORA_FIN")
    private String horaFin;
    
    @Column(name = "RESULTADO_PRUEBA")
    private String resultadoPrueba;
    
    @Column(name = "EMPRESA_ACREDITADA")
    private String empresaAcreditada;
    
    @Column(name = "CANT_REPROGRAMACIONES")
    private Long cantReprogramaciones;
    
	public ExportarPruebaGLP(){		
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

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	
	public String getDireccionOperativa() {
		return direccionOperativa;
	}

	public void setDireccionOperativa(String direccionOperativa) {
		this.direccionOperativa = direccionOperativa;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getNombreComercial() {
		return nombreComercial;
	}

	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}

	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}

	public String getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}

	public void setIdEmpresaSupervisada(String idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getIdRegistroHidrocarburo() {
		return idRegistroHidrocarburo;
	}

	public void setIdRegistroHidrocarburo(String idRegistroHidrocarburo) {
		this.idRegistroHidrocarburo = idRegistroHidrocarburo;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getTipoPrueba() {
		return tipoPrueba;
	}

	public void setTipoPrueba(String tipoPrueba) {
		this.tipoPrueba = tipoPrueba;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getNroSolicitudUnidadSupervisa() {
		return nroSolicitudUnidadSupervisa;
	}

	public void setNroSolicitudUnidadSupervisa(String nroSolicitudUnidadSupervisa) {
		this.nroSolicitudUnidadSupervisa = nroSolicitudUnidadSupervisa;
	}

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Long getCapacidadTotal() {
		return capacidadTotal;
	}

	public void setCapacidadTotal(Long capacidadTotal) {
		this.capacidadTotal = capacidadTotal;
	}

	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}

	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}

	public Date getFechaProgramada() {
		return fechaProgramada;
	}

	public void setFechaProgramada(Date fechaProgramada) {
		this.fechaProgramada = fechaProgramada;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getHoraInicio() {
		return HoraInicio;
	}

	public void setHoraInicio(String horaInicio) {
		HoraInicio = horaInicio;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}

	public String getResultadoPrueba() {
		return resultadoPrueba;
	}

	public void setResultadoPrueba(String resultadoPrueba) {
		this.resultadoPrueba = resultadoPrueba;
	}

	public String getEmpresaAcreditada() {
		return empresaAcreditada;
	}

	public void setEmpresaAcreditada(String empresaAcreditada) {
		this.empresaAcreditada = empresaAcreditada;
	}

	public Long getCantReprogramaciones() {
		return cantReprogramaciones;
	}

	public void setCantReprogramaciones(Long cantReprogramaciones) {
		this.cantReprogramaciones = cantReprogramaciones;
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
        if (!(object instanceof ExportarPruebaGLP)) {
            return false;
        }
        ExportarPruebaGLP other = (ExportarPruebaGLP) object;
        if ((this.idUnidadSupervisada == null && other.idUnidadSupervisada != null) || (this.idUnidadSupervisada != null && !this.idUnidadSupervisada.equals(other.idUnidadSupervisada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.ExportarPruebaGLP[ idUnidadSupervisada=" + idUnidadSupervisada + " ]";
    }

}
