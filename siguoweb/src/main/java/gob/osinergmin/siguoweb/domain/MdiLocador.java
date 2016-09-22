/**
* Resumen		
* Objeto			: MdiLocador.java
* Descripción		: Clase Domain MdiLocador
* PR de Creación	: OSINE_SFS-598 - RSIS 04
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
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
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

@Entity
@Table(name = "MDI_LOCADOR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiLocador.findAll", query = "SELECT m FROM MdiLocador m")
})
public class MdiLocador extends Auditoria {
	private static final long serialVersionUID = 1L;
	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_LOCADOR")
    private Long idLocador;    
    @JoinColumn(name = "ID_TIPO_DOCUMENTO_IDENTIDAD")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoDocumentoIdentidad;
    @Column(name = "NUMERO_DOCUMENTO")
    private String numeroDocumento;
    @Column(name = "RUC")
    private String ruc;
    @Column(name = "PRIMER_NOMBRE")
    private String primerNombre;
    @Column(name = "SEGUNDO_NOMBRE")
    private String segundoNombre;
    @Column(name = "APELLIDO_PATERNO")
    private String apellidoPaterno;
    @Column(name = "APELLIDO_MATERNO")
    private String apellidoMaterno;
    @Column(name = "SEXO")
    private Long sexo;
    @Column(name = "FECHA_NACIMIENTO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaNacimiento;
    @Column(name = "TIPO_SANGRE")
    private Long tipoSangre;
    @Column(name = "ESTADO_CIVIL")
    private Long estadoCivil;
    @Column(name = "HIJOS")
    private String hijos;
    @Column(name = "NUMERO_HIJOS")
    private Short numeroHijos;
    @Column(name = "ID_NACIONALIDAD")
    private Long idNacionalidad;
    @Column(name = "TELEFONO_CONTACTO")
    private String telefonoContacto;
    @Column(name = "ID_COLEGIO_PROFESIONAL")
    private Long idColegioProfesional;
    @Column(name = "NUMERO_COLEGIATURA")
    private String numeroColegiatura;
    @Column(name = "TELEFONO_PERSONAL")
    private String telefonoPersonal;
    @Column(name = "FECHA_FIN_VIGENCIA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFinVigencia;
    @Column(name = "ALERGIA_LOCADOR")
    private String alergiaLocador;
    @Column(name = "FECHA_INICIO_VIGENCIA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicioVigencia;
    @Column(name = "RESTRICCION_MEDICA")
    private String restriccionMedica;
    @Column(name = "CORREO_ELECTRONICO_PERSONAL")
    private String correoElectronicoPersonal;
    @Column(name = "CORREO_ELECTRONICO_LABORAL")
    private String correoElectronicoLaboral;
    @Column(name = "ID_PROFESION")
    private Long idProfesion;
    @Column(name = "OBSERVACIONES")
    private String observaciones;
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "ORIGEN_INFORMACION")
    private String origenInformacion;
    @Column(name = "NOMBRE_COMPLETO")
    private String nombreCompleto;
    @Column(name = "CODIGO")
    private String codigo;
    @Column(name = "COROCO_IDCORRENTISTA")
    private Integer corocoIdcorrentista;
    @OneToMany(mappedBy = "idLocador", fetch = FetchType.LAZY)
    private List<PghPersonal> pghPersonalList;
        
    @Transient
    private String nombreCompletoArmado;

    public String getNombreCompletoArmado() {
        return nombreCompletoArmado;
    }

    public void setNombreCompletoArmado(String nombreCompletoArmado) {
        this.nombreCompletoArmado = nombreCompletoArmado;
    }

    public MdiLocador() {
    }

    public MdiLocador(Long idLocador) {
        this.idLocador = idLocador;
    }
    
    public MdiLocador(Long idLocador,String nombreCompletoArmado) {
        this.idLocador = idLocador;
        this.nombreCompletoArmado=nombreCompletoArmado;
    }

    public MdiLocador(Long idLocador, String apellidoPaterno, String apellidoMaterno, String primerNombre, String segundoNombre,
    		String numeroDocumento, String ruc, String telefonoContacto, String telefonoPersonal, String estado, String nombreCompleto,
    		String nombreCompletoArmado, Long idtipoDocumentoIdentidad, String descTipoDocumentoIdentidad, Date fechaNacimiento, Long sexo, 
    		String correoElectronicoPersonal, Long idProfesion) {
		this.idLocador = idLocador;
    	this.apellidoPaterno = apellidoPaterno;
		this.apellidoMaterno = apellidoMaterno;
		this.primerNombre = primerNombre;
		this.segundoNombre = segundoNombre;
		this.numeroDocumento = numeroDocumento;
		this.ruc = ruc;
		this.telefonoContacto = telefonoContacto;
		this.idTipoDocumentoIdentidad=new MdiMaestroColumna(idtipoDocumentoIdentidad,descTipoDocumentoIdentidad);
		this.telefonoPersonal = telefonoPersonal;
		this.estado = estado;
		this.nombreCompleto = nombreCompleto;
		this.nombreCompletoArmado = nombreCompletoArmado;
		this.fechaNacimiento = fechaNacimiento;		
		this.sexo = sexo;
		this.correoElectronicoPersonal = correoElectronicoPersonal;
		this.idProfesion = idProfesion;
	}

	public Long getIdLocador() {
        return idLocador;
    }

    public void setIdLocador(Long idLocador) {
        this.idLocador = idLocador;
    }

    public MdiMaestroColumna getIdTipoDocumentoIdentidad() {
        return idTipoDocumentoIdentidad;
    }

    public void setIdTipoDocumentoIdentidad(MdiMaestroColumna idTipoDocumentoIdentidad) {
        this.idTipoDocumentoIdentidad = idTipoDocumentoIdentidad;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public Long getSexo() {
        return sexo;
    }

    public void setSexo(Long sexo) {
        this.sexo = sexo;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Long getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(Long tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public Long getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(Long estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getHijos() {
        return hijos;
    }

    public void setHijos(String hijos) {
        this.hijos = hijos;
    }

    public Short getNumeroHijos() {
        return numeroHijos;
    }

    public void setNumeroHijos(Short numeroHijos) {
        this.numeroHijos = numeroHijos;
    }

    public Long getIdNacionalidad() {
        return idNacionalidad;
    }

    public void setIdNacionalidad(Long idNacionalidad) {
        this.idNacionalidad = idNacionalidad;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public Long getIdColegioProfesional() {
        return idColegioProfesional;
    }

    public void setIdColegioProfesional(Long idColegioProfesional) {
        this.idColegioProfesional = idColegioProfesional;
    }

    public String getNumeroColegiatura() {
        return numeroColegiatura;
    }

    public void setNumeroColegiatura(String numeroColegiatura) {
        this.numeroColegiatura = numeroColegiatura;
    }

    public String getTelefonoPersonal() {
        return telefonoPersonal;
    }

    public void setTelefonoPersonal(String telefonoPersonal) {
        this.telefonoPersonal = telefonoPersonal;
    }

    public Date getFechaFinVigencia() {
        return fechaFinVigencia;
    }

    public void setFechaFinVigencia(Date fechaFinVigencia) {
        this.fechaFinVigencia = fechaFinVigencia;
    }

    public String getAlergiaLocador() {
        return alergiaLocador;
    }

    public void setAlergiaLocador(String alergiaLocador) {
        this.alergiaLocador = alergiaLocador;
    }

    public Date getFechaInicioVigencia() {
        return fechaInicioVigencia;
    }

    public void setFechaInicioVigencia(Date fechaInicioVigencia) {
        this.fechaInicioVigencia = fechaInicioVigencia;
    }

    public String getRestriccionMedica() {
        return restriccionMedica;
    }

    public void setRestriccionMedica(String restriccionMedica) {
        this.restriccionMedica = restriccionMedica;
    }

    public String getCorreoElectronicoPersonal() {
        return correoElectronicoPersonal;
    }

    public void setCorreoElectronicoPersonal(String correoElectronicoPersonal) {
        this.correoElectronicoPersonal = correoElectronicoPersonal;
    }

    public String getCorreoElectronicoLaboral() {
        return correoElectronicoLaboral;
    }

    public void setCorreoElectronicoLaboral(String correoElectronicoLaboral) {
        this.correoElectronicoLaboral = correoElectronicoLaboral;
    }

    public Long getIdProfesion() {
        return idProfesion;
    }

    public void setIdProfesion(Long idProfesion) {
        this.idProfesion = idProfesion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getOrigenInformacion() {
        return origenInformacion;
    }

    public void setOrigenInformacion(String origenInformacion) {
        this.origenInformacion = origenInformacion;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Integer getCorocoIdcorrentista() {
        return corocoIdcorrentista;
    }

    public void setCorocoIdcorrentista(Integer corocoIdcorrentista) {
        this.corocoIdcorrentista = corocoIdcorrentista;
    }

    @XmlTransient
    @JsonIgnore
    public List<PghPersonal> getPghPersonalList() {
        return pghPersonalList;
    }

    public void setPghPersonalList(List<PghPersonal> pghPersonalList) {
        this.pghPersonalList = pghPersonalList;
    }
   
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLocador != null ? idLocador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiLocador)) {
            return false;
        }
        MdiLocador other = (MdiLocador) object;
        if ((this.idLocador == null && other.idLocador != null) || (this.idLocador != null && !this.idLocador.equals(other.idLocador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.MdiLocador[ idLocador=" + idLocador + " ]";
    }
}
