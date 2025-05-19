package gob.osinergmin.siguoweb.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "PGH_PERSONAL_MODULO_SECCION", schema = "NPS_INTEGRADO")
@XmlRootElement
@NamedQueries({
	@NamedQuery(name = "PghPersonalModuloSeccion.findByIdPersonal", query = "SELECT p FROM PghPersonalModuloSeccion p WHERE p.idPersonal = :idPersonal AND p.idRol = :idRol"),
	@NamedQuery(name = "PghPersonalModuloSeccion.findAll", query = "SELECT p FROM PghPersonalModuloSeccion p"),
	@NamedQuery(name = "PghPersonalModuloSeccion.findModuloSeccion", query = "SELECT p FROM PghPersonalModuloSeccion p WHERE p.idPersonal = :idPersonal AND p.idRol = :idRol AND p.idModulo = :idModulo AND p.idSeccion = :idSeccion"),


})	

public class PghPersonalModuloSeccion implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PERSONAL_MODULO_SECCION")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_PERSONAL_MOD_SEC_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
	private Long idPersonalModuloSeccion;

    @Basic(optional = false)
    @Column(name = "ID_PERSONAL")
    private Long idPersonal;

    @Basic(optional = false)
    @Column(name = "ID_MODULO")
    private Long idModulo;

    @Basic(optional = false)
    @Column(name = "ID_SECCION")
    private Long idSeccion;

    @Basic(optional = false)
    @Column(name = "ID_ROL")
    private Long idRol;

    
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    
    @Column(name = "TIPO_PERMISO")
	private String tipoPermiso;
    
    @Basic(optional = false)
    @Column(name = "USUARIO_CREACION")
    private String usuarioCreacion;

    @Column(name = "FECHA_CREACION")
    private Date fechaCreacion;

    @Basic(optional = false)
    @Column(name = "TERMINAL_CREACION")
    private String terminalCreacion;

    @Column(name = "USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;

    @Column(name = "FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @Column(name = "TERMINAL_ACTUALIZACION")
    private String terminalActualizacion;
    
    // Getters y Setters

    public Long getIdPersonalModuloSeccion() {
        return idPersonalModuloSeccion;
    }

    public void setIdPersonalModuloSeccion(Long idPersonalModuloSeccion) {
        this.idPersonalModuloSeccion = idPersonalModuloSeccion;
    }

    public Long getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(Long idPersonal) {
        this.idPersonal = idPersonal;
    }

    public Long getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(Long idModulo) {
        this.idModulo = idModulo;
    }

    public Long getIdSeccion() {
        return idSeccion;
    }

    public void setIdSeccion(Long idSeccion) {
        this.idSeccion = idSeccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

	public String getTipoPermiso() {
		return tipoPermiso;
	}

	public void setTipoPermiso(String tipoPermiso) {
		this.tipoPermiso = tipoPermiso;
	}

	public Long getIdRol() {
		return idRol;
	}

	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}

	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getTerminalCreacion() {
		return terminalCreacion;
	}

	public void setTerminalCreacion(String terminalCreacion) {
		this.terminalCreacion = terminalCreacion;
	}

	public String getUsuarioActualizacion() {
		return usuarioActualizacion;
	}

	public void setUsuarioActualizacion(String usuarioActualizacion) {
		this.usuarioActualizacion = usuarioActualizacion;
	}

	public Date getFechaActualizacion() {
		return fechaActualizacion;
	}

	public void setFechaActualizacion(Date fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}

	public String getTerminalActualizacion() {
		return terminalActualizacion;
	}

	public void setTerminalActualizacion(String terminalActualizacion) {
		this.terminalActualizacion = terminalActualizacion;
	}
    
	
    
    
}
