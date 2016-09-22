/**
* Resumen		
* Objeto			: PghPersonal.java
* Descripción		: Clase Domain PghPersonal
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain;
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
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import gob.osinergmin.siguoweb.util.Constantes;

@Entity
@Table(name = "PGH_PERSONAL")
@XmlRootElement
@NamedQueries({
	@NamedQuery(name = "PghPersonal.findAll", query = "SELECT p FROM PghPersonal p"),
    @NamedQuery(name = "PghPersonal.findByNombreUsuarioSiged", query = "SELECT p "
            + "FROM PghPersonal p "
            + "LEFT JOIN p.idLocador lo "
            + "LEFT JOIN lo.idTipoDocumentoIdentidad tdlo "
            + "LEFT JOIN p.idSupervisoraEmpresa se "
            + "where p.estado=1 and p.nombreUsuarioSiged=:nombreUsuarioSiged and p.aplicacion = '"+ Constantes.APPLICACION +"' "),
    @NamedQuery(name = "PghPersonal.findByDescRol", query = "SELECT p FROM PghPersonal p where p.estado=1 and p.idRol.nombreRol IN (:descRol) and p.aplicacion = '"+ Constantes.APPLICACION +"' "),
    @NamedQuery(name = "PghPersonal.findByIdLocador", query = "SELECT p FROM PghPersonal p where p.estado=1 and p.idLocador.idLocador=:idLocador and p.aplicacion = '"+ Constantes.APPLICACION +"' "),
    @NamedQuery(name = "PghPersonal.findByIdSupervisoraEmpresa", query = "SELECT p FROM PghPersonal p where p.estado=1 and p.idSupervisoraEmpresa.idSupervisoraEmpresa=:idSupervisoraEmpresa and p.aplicacion = '"+ Constantes.APPLICACION +"' "),
    @NamedQuery(name = "PghPersonal.findByIdPersonal", query = "SELECT p FROM PghPersonal p where p.estado=1 and p.idPersonal=:idPersonal and p.aplicacion = '"+ Constantes.APPLICACION +"'"),
    @NamedQuery(name = "PghPersonal.findByIdPersonalUnidOrgFlagDefault", 
    query = "SELECT new PghPersonal(p.idPersonal,p.idLocador.idLocador,p.idSupervisoraEmpresa.idSupervisoraEmpresa,p.idPersonalSiged,p.apellidoPaterno,"
            + "p.apellidoMaterno,p.nombre,p.nombreCompleto,p.nombreUsuarioSiged,puo.idPersonalUnidadOrganica,"
            + "puo.flagDefault,puo.idUnidadOrganica.idUnidadOrganica) "
            + "FROM PghPersonal p "
            + "LEFT JOIN p.pghPersonalUnidadOrganicaList puo "
            + "WHERE p.estado=1 and p.idPersonal=:idPersonal and p.aplicacion = '"+ Constantes.APPLICACION +"' and puo.flagDefault=:flagDefault and puo.estado=1 ")
})
public class PghPersonal extends Auditoria {
	private static final long serialVersionUID = 1L;
	@Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private String estado;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PERSONAL")
    private Long idPersonal;
    @Column(name = "ID_TIPO_DOCUMENTO_IDENTIDAD")
    private Long idTipoDocumentoIdentidad;
    @Column(name = "ID_PERSONAL_SIGED")
    private Long idPersonalSiged;
    @Basic(optional = false)
    @NotNull
    @Column(name = "NOMBRE_USUARIO_SIGED")
    private String nombreUsuarioSiged;
    @Column(name = "NUMERO_DOC_IDENTIDAD")
    private String numeroDocIdentidad;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "APELLIDO_PATERNO")
    private String apellidoPaterno;
    @Column(name = "APELLIDO_MATERNO")
    private String apellidoMaterno;
    @Column(name = "CORREO_ELECTRONICO")
    private String correoElectronico;
    @Column(name = "NOMBRE_COMPLETO")
    private String nombreCompleto;
	@JoinColumn(name = "ID_ROL", referencedColumnName = "ID_ROL")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghRol idRol;
    @JoinColumn(name = "ID_CARGO", referencedColumnName = "ID_CARGO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghCargo idCargo;
	@JoinColumn(name = "ID_SUPERVISORA_EMPRESA", referencedColumnName = "ID_SUPERVISORA_EMPRESA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiSupervisoraEmpresa idSupervisoraEmpresa;
    @JoinColumn(name = "ID_LOCADOR", referencedColumnName = "ID_LOCADOR")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiLocador idLocador; 
    @Column(name = "APLICACION")
    private String aplicacion;
    @OneToMany(mappedBy = "idPersonal", fetch = FetchType.LAZY)
    private List<PghPersonalUnidadOrganica> pghPersonalUnidadOrganicaList;
    
    @Transient
    PghPersonalUnidadOrganica personalUnidadOrganicaDefault;
    
    public PghPersonal() {
    }

    public PghPersonal(Long idPersonal) {
        this.idPersonal = idPersonal;
    }

    public PghPersonal(String estado, Long idPersonal, Long idTipoDocumentoIdentidad, Long idPersonalSiged,
			String nombreUsuarioSiged, String numeroDocIdentidad, String nombre, String apellidoPaterno,
			String apellidoMaterno, String correoElectronico, String nombreCompleto, PghRol idRol, PghCargo idCargo, String aplicacion) {
		this.estado = estado;
		this.idPersonal = idPersonal;
		this.idTipoDocumentoIdentidad = idTipoDocumentoIdentidad;
		this.idPersonalSiged = idPersonalSiged;
		this.nombreUsuarioSiged = nombreUsuarioSiged;
		this.numeroDocIdentidad = numeroDocIdentidad;
		this.nombre = nombre;
		this.apellidoPaterno = apellidoPaterno;
		this.apellidoMaterno = apellidoMaterno;
		this.correoElectronico = correoElectronico;
		this.nombreCompleto = nombreCompleto;
		this.idRol = idRol;
		this.idCargo = idCargo;
		this.aplicacion = aplicacion;
	}
    
    public PghPersonal(Long idPersonal,Long idLocador,Long idPersonalSiged,String apellidoPaterno,
            String apellidoMaterno,String nombre,String nombreCompleto,String nombreUsuarioSiged){
        this.idPersonal=idPersonal;
        this.idLocador=new MdiLocador(idLocador);
        this.idPersonalSiged=idPersonalSiged;
        this.apellidoPaterno=apellidoPaterno;
        this.apellidoMaterno=apellidoMaterno;
        this.nombre=nombre;
        this.nombreCompleto=nombreCompleto;
        this.nombreUsuarioSiged=nombreUsuarioSiged;      
    }
    
    public PghPersonal(Long idPersonal,Long idLocador,Long idSupervisoraEmpresa,Long idPersonalSiged,String apellidoPaterno,
            String apellidoMaterno,String nombre,String nombreCompleto,String nombreUsuarioSiged,
            Long idPersonalUnidadOrganica,String flagDefault,Long idUnidadOrganica){
        this.idPersonal=idPersonal;
        this.idLocador=new MdiLocador(idLocador);
        this.idSupervisoraEmpresa=new MdiSupervisoraEmpresa(idSupervisoraEmpresa);
        this.idPersonalSiged=idPersonalSiged;
        this.apellidoPaterno=apellidoPaterno;
        this.apellidoMaterno=apellidoMaterno;
        this.nombre=nombre;
        this.nombreCompleto=nombreCompleto;
        this.nombreUsuarioSiged=nombreUsuarioSiged;
        this.personalUnidadOrganicaDefault=new PghPersonalUnidadOrganica(idPersonalUnidadOrganica, flagDefault, idUnidadOrganica);        
    }

	public MdiSupervisoraEmpresa getIdSupervisoraEmpresa() {
		return idSupervisoraEmpresa;
	}

	public void setIdSupervisoraEmpresa(MdiSupervisoraEmpresa idSupervisoraEmpresa) {
		this.idSupervisoraEmpresa = idSupervisoraEmpresa;
	}

	public MdiLocador getIdLocador() {
		return idLocador;
	}

	public void setIdLocador(MdiLocador idLocador) {
		this.idLocador = idLocador;
	}

	public PghRol getIdRol() {
		return idRol;
	}

	public void setIdRol(PghRol idRol) {
		this.idRol = idRol;
	}

	public PghCargo getIdCargo() {
		return idCargo;
	}

	public void setIdCargo(PghCargo idCargo) {
		this.idCargo = idCargo;
	}

	public String getAplicacion() {
        return aplicacion;
    }

    public void setAplicacion(String aplicacion) {
        this.aplicacion = aplicacion;
    }

    public Long getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(Long idPersonal) {
        this.idPersonal = idPersonal;
    }

    public Long getIdTipoDocumentoIdentidad() {
        return idTipoDocumentoIdentidad;
    }

    public void setIdTipoDocumentoIdentidad(Long idTipoDocumentoIdentidad) {
        this.idTipoDocumentoIdentidad = idTipoDocumentoIdentidad;
    }

    public Long getIdPersonalSiged() {
        return idPersonalSiged;
    }

    public void setIdPersonalSiged(Long idPersonalSiged) {
        this.idPersonalSiged = idPersonalSiged;
    }

    public String getNombreUsuarioSiged() {
        return nombreUsuarioSiged;
    }

    public void setNombreUsuarioSiged(String nombreUsuarioSiged) {
        this.nombreUsuarioSiged = nombreUsuarioSiged;
    }

    public String getNumeroDocIdentidad() {
        return numeroDocIdentidad;
    }

    public void setNumeroDocIdentidad(String numeroDocIdentidad) {
        this.numeroDocIdentidad = numeroDocIdentidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public PghPersonalUnidadOrganica getPersonalUnidadOrganicaDefault() {
        return personalUnidadOrganicaDefault;
    }

    public void setPersonalUnidadOrganicaDefault(PghPersonalUnidadOrganica personalUnidadOrganicaDefault) {
        this.personalUnidadOrganicaDefault = personalUnidadOrganicaDefault;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPersonal != null ? idPersonal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghPersonal)) {
            return false;
        }
        PghPersonal other = (PghPersonal) object;
        if ((this.idPersonal == null && other.idPersonal != null) || (this.idPersonal != null && !this.idPersonal.equals(other.idPersonal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inps.domain.PghPersonal[ idPersonal=" + idPersonal + " ]";
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
