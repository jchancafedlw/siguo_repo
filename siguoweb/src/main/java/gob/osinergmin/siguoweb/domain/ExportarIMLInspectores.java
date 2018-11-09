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
@Table(name = "SIGUO_EXPORT_PROG_INSPECT_VW")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ExportarIMLInspectores.findByExpAll", query = "SELECT e FROM ExportarIMLInspectores e"),
    @NamedQuery(name = "ExportarIMLInspectores.findByFiltro", query = "SELECT e FROM ExportarIMLInspectores e WHERE e.codigoOsinergmin like :codigoOsinergmin and "
    																+ "e.registroHidrocarburo LIKE :registroHidrocarburo and "
    																+ "e.direccionOperativa LIKE :direccionOperativa and "
    																+ "e.ruc LIKE :ruc and e.departamento LIKE :departamento and "
    																+ "e.provincia LIKE :provincia and e.distrito LIKE :distrito and "
    																+ "e.razonSocial LIKE :razonSocial and "
    																+ "e.estado LIKE :estado and TO_DATE(e.fechaFin,'DD/MM/YY') < :fechaFin")
    
})

public class ExportarIMLInspectores {

	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_REF")
    private Long idRef;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;
    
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
    
    @Column(name = "FECHA_INICIO")
	private Date fechaInicio;
	
	@Column(name = "HORA_INICIO")
	private String horaInicio;
	
	@Column(name = "FECHA_FIN")
	private Date fechaFin;
	
	@Column(name = "HORA_FIN")
	private String horaFin;
	
	@Column(name = "TIPO_PERSONAL")
    private String tipoPersonal;
	
	@Column(name = "NUMERO_DOC_IDENTIDAD")
    private String nroDocIdentidad;
	
    @Column(name = "NOMBRE_INSPECTOR")
    private String inspector;
    
    @Column(name = "DESCRIPCION")
    private String descripcion;
	
	public ExportarIMLInspectores() {
		
	}

	public Long getIdRef() {
		return idRef;
	}

	public void setIdRef(Long idRef) {
		this.idRef = idRef;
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
	
	public String getTipoPersonal() {
		return tipoPersonal;
	}

	public void setTipoPersonal(String tipoPersonal) {
		this.tipoPersonal = tipoPersonal;
	}

	public String getNroDocIdentidad() {
		return nroDocIdentidad;
	}

	public void setNroDocIdentidad(String nroDocIdentidad) {
		this.nroDocIdentidad = nroDocIdentidad;
	}

	public String getInspector() {
		return inspector;
	}

	public void setInspector(String inspector) {
		this.inspector = inspector;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idRef != null ? idRef.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ExportarIMLInspectores)) {
            return false;
        }
        ExportarIMLInspectores other = (ExportarIMLInspectores) object;
        if ((this.idRef == null && other.idRef != null) || (this.idRef != null && !this.idRef.equals(other.idRef))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.ExportarProgramaIML[ idRef =" + idRef + " ]";
    }  

}
