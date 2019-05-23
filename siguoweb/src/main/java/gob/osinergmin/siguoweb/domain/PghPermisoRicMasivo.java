package gob.osinergmin.siguoweb.domain;

import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "PGH_PERMISO_RIC_MASIVO")
@NamedQueries({
    @NamedQuery(name = "PghPermisoRicMasivo.findAll", query = "SELECT p FROM PghPermisoRicMasivo p"),
    @NamedQuery(name = "PghPermisoRicMasivo.findIdPermisoRicMasivo", query = "SELECT p FROM PghPermisoRicMasivo p WHERE p.idPermisoRicMasivo = :idPermisoRicMasivo"),
    @NamedQuery(name = "PghPermisoRicMasivo.findByUnidadSupervisadaEstado", query = "SELECT t FROM PghPermisoRicMasivo t " +
																					"WHERE (:idUnidadSupervisada IS NULL OR t.idUnidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																					"AND (:estado IS NULL OR t.estado = '' || :estado)"
																					)
})
public class PghPermisoRicMasivo extends Auditoria {

	private static final long serialVersionUID = 1L;
	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PERMISO_RIC_MASIVO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_PERMISO_RIC_MASIVO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
	private Long idPermisoRicMasivo;
	@JoinColumn(name = "ID_UNIDAD_SUPERVISADA" , referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
	private MdiUnidadSupervisada idUnidadSupervisada;
    @Column(name = "FECHA_INICIO")
    @Temporal(TemporalType.TIMESTAMP)
	private Date fechaInicio;
    @Column(name = "FECHA_FIN")
    @Temporal(TemporalType.TIMESTAMP)
	private Date fechaFin;
    @Column(name = "JUSTIFICACION_REGISTRO")
	private String justificacionRegistro;
    @Column(name = "JUSTIFICACION_ANULACION")
	private String justificacionAnulacion;
    @Column(name = "ESTADO")
	private String estado;
    
    public PghPermisoRicMasivo(){
    	
    }
    
    public PghPermisoRicMasivo(Long idUnidadSupervisada, String codigoOsinergmin, String nombreUnidad){
    	MdiUnidadSupervisada mdiUnidadSupervisada = new MdiUnidadSupervisada();
    	mdiUnidadSupervisada.setIdUnidadSupervisada(idUnidadSupervisada);
    	mdiUnidadSupervisada.setCodigoOsinergmin(codigoOsinergmin);
    	mdiUnidadSupervisada.setNombreUnidad(nombreUnidad);
    	this.idUnidadSupervisada = mdiUnidadSupervisada;
    }
    

	public Long getIdPermisoRicMasivo() {
		return idPermisoRicMasivo;
	}
	public void setIdPermisoRicMasivo(Long idPermisoRicMasivo) {
		this.idPermisoRicMasivo = idPermisoRicMasivo;
	}
	public MdiUnidadSupervisada getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getJustificacionRegistro() {
		return justificacionRegistro;
	}
	public void setJustificacionRegistro(String justificacionRegistro) {
		this.justificacionRegistro = justificacionRegistro;
	}
	public String getJustificacionAnulacion() {
		return justificacionAnulacion;
	}
	public void setJustificacionAnulacion(String justificacionAnulacion) {
		this.justificacionAnulacion = justificacionAnulacion;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}

}
