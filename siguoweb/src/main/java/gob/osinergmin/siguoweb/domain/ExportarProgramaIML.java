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
@Table(name = "SIGUO_EXPORTAR_PROGRAM_IML_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ExportarProgramaIML.findByExpAll", query = "SELECT e FROM ExportarProgramaIML e"),
    @NamedQuery(name = "ExportarProgramaIML.findByFiltro", query = "SELECT e FROM ExportarProgramaIML e WHERE e.codigoOsinergmin like :codigoOsinergmin and "
																	 + "e.registroHidrocarburo LIKE :registroHidrocarburo and "
																	 + "e.direccionOperativa LIKE :direccionOperativa and "
																	 + "e.ruc LIKE :ruc and e.departamento LIKE :departamento and " 
																	 + "e.provincia LIKE :provincia and e.distrito LIKE :distrito and " 
																	 + "e.razonSocial LIKE :razonSocial and "
																	 + "e.producto LIKE :producto and "
																	 + "e.nroTanque LIKE :nroTanque and "
																	 + "e.estado LIKE :estado and TO_DATE(e.fechaProgramacion,'DD/MM/YY') < :fechaProgramacion")
})

public class ExportarProgramaIML {

	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PROGRAMACION")
    private Long idProgramacion;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "CODIGO_OSINERGMIN")
    private String codigoOsinergmin;
    
    @Column(name = "REGISTRO_HIDROCARBURO")
    private String registroHidrocarburo;
    
    @Column(name = "TIPO_REVISION")
    private String tipoRevision;
       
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
    
    @Column(name = "NUMERO_PROGRAMACION")
    private String nroProgramacion;
    
    @Column(name = "ESTADO")
    private String estado;
    
    @Column(name = "NUMERO_TANQUE")
    private String nroTanque;
    
    @Column(name = "PRODUCTO")
    private String producto;
    
    @Column(name = "CAPACIDAD")
    private Long capacidad;
    
    @Column(name = "FECHA_REGISTRO")
    private Date fechaRegistro;
    
    @Column(name = "FECHA_PROGRAMACION")
    private Date fechaProgramacion;
    
    @Column(name = "CANT_REPROGRAMACIONES")
    private Long cantReprogramaciones;
    
    @Column(name = "FECHA_INICIO")
	private Date fechaInicio;
	
	@Column(name = "HORA_INICIO")
	private String horaInicio;
	
	@Column(name = "FECHA_FIN")
	private Date fechaFin;
	
	@Column(name = "HORA_FIN")
	private String horaFin;
    
	@Column(name = "RESULTADO_REVISION")
	private String resultadoRevision;
	
	@Column(name = "TIPO_PERSONAL")
    private String tipoPersonal;
	
	@Column(name = "DESCRIPCION")
    private String descripcion;
	
	public ExportarProgramaIML() {
		
	}

	public Long getIdProgramacion() {
		return idProgramacion;
	}

	public void setIdProgramacion(Long idProgramacion) {
		this.idProgramacion = idProgramacion;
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
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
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

	public String getTipoRevision() {
		return tipoRevision;
	}

	public void setTipoRevision(String tipoRevision) {
		this.tipoRevision = tipoRevision;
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
	
	public String getNroProgramacion() {
		return nroProgramacion;
	}

	public void setNroProgramacion(String nroProgramacion) {
		this.nroProgramacion = nroProgramacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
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
	
	public String getNroTanque() {
		return nroTanque;
	}

	public void setNroTanque(String nroTanque) {
		this.nroTanque = nroTanque;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Long getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(Long capacidad) {
		this.capacidad = capacidad;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public Date getFechaProgramacion() {
		return fechaProgramacion;
	}

	public void setFechaProgramacion(Date fechaProgramacion) {
		this.fechaProgramacion = fechaProgramacion;
	}

	public Long getCantReprogramaciones() {
		return cantReprogramaciones;
	}

	public void setCantReprogramaciones(Long cantReprogramaciones) {
		this.cantReprogramaciones = cantReprogramaciones;
	}

	public String getResultadoRevision() {
		return resultadoRevision;
	}

	public void setResultadoRevision(String resultadoRevision) {
		this.resultadoRevision = resultadoRevision;
	}

	public String getTipoPersonal() {
		return tipoPersonal;
	}

	public void setTipoPersonal(String tipoPersonal) {
		this.tipoPersonal = tipoPersonal;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idProgramacion != null ? idProgramacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ExportarProgramaIML)) {
            return false;
        }
        ExportarProgramaIML other = (ExportarProgramaIML) object;
        if ((this.idProgramacion == null && other.idProgramacion != null) || (this.idProgramacion != null && !this.idProgramacion.equals(other.idProgramacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.ExportarProgramaIML[ idProgramacion=" + idProgramacion + " ]";
    }  


}
