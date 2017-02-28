/**
* Resumen                        
* Objeto                         : PghBombaIncendio.java
* Descripción                    : Clase que contiene el mapeo de la entidad mdi_unidad_supervisada
* Fecha de Creación              : 05/08/2016
* PR de Creación                 : OSINE_SFS-598-RSIS24
* Autor                          : Victor Rojas Barboza
*
*/

/* OSINE_SFS-598 - RSIS24 - Inicio */

package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "PGH_BOMBA_INCENDIO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghBombaIncendio.findAll", query = "SELECT p FROM PghBombaIncendio p"),
    @NamedQuery(name = "PghBombaIncendio.findByUnidadSupervisada", query = "SELECT p FROM PghBombaIncendio p WHERE p.estado = '1' and p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada order by p.idBombaIncendio ")})
public class PghBombaIncendio extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_BOMBA_INCENDIO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_BOMBA_INCENDIO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idBombaIncendio;
    @JoinColumn(name = "ID_TIPO_BOMBA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoBomba;
    @Column(name = "CAUDAL_NOMINAL")
    private Long caudalNominal;
    @JoinColumn(name = "ID_TIPO_MOTOR")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoMotor;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "PRESION_NOMINAL")
    private BigDecimal presionNominal;
    @Column(name = "POTENCIA_MOTOR")
    private BigDecimal potenciaMotor;
    @JoinColumn(name = "ID_UNIDAD_MEDIDA_POTENCIA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadMedida idUnidadMedidaPotencia;
    @Column(name = "VELOCIDAD_MOTOR")
    private BigDecimal velocidadMotor;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "ID_UNIDAD_MEDIDA_CAUDAL")
    private Long idUnidadMedidaCaudal;
    @Column(name = "ID_UNIDAD_MEDIDA_PRESION")
    private Long idUnidadMedidaPresion;
    @Column(name = "ID_UNIDAD_MEDIDA_VELOCIDAD")
    private Long idUnidadMedidaVelocidad;
    @Column(name = "MARCA_BOMBA")
    private String marcaBomba;
    @Column(name = "CERTIFICACION_BOMBA")
    private String certificacionBomba;
    @Column(name = "MARCA_MOTOR")
    private String marcaMotor;
    @Column(name = "CERTIFICACION_MOTOR")
    private String certificacionMotor;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;

    public PghBombaIncendio() {
    }

    public PghBombaIncendio(Long idBombaIncendio) {
        this.idBombaIncendio = idBombaIncendio;
    }

    public PghBombaIncendio(Long idBombaIncendio, String estado, Date fechaCreacion, String usuarioCreacion, String terminalCreacion) {
        this.idBombaIncendio = idBombaIncendio;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
    }

    public String getMarcaBomba() {
		return marcaBomba;
	}

	public void setMarcaBomba(String marcaBomba) {
		this.marcaBomba = marcaBomba;
	}

	public String getCertificacionBomba() {
		return certificacionBomba;
	}

	public void setCertificacionBomba(String certificacionBomba) {
		this.certificacionBomba = certificacionBomba;
	}

	public String getMarcaMotor() {
		return marcaMotor;
	}

	public void setMarcaMotor(String marcaMotor) {
		this.marcaMotor = marcaMotor;
	}

	public String getCertificacionMotor() {
		return certificacionMotor;
	}

	public void setCertificacionMotor(String certificacionMotor) {
		this.certificacionMotor = certificacionMotor;
	}

	public Long getIdBombaIncendio() {
        return idBombaIncendio;
    }

    public void setIdBombaIncendio(Long idBombaIncendio) {
        this.idBombaIncendio = idBombaIncendio;
    }
    
    public MdiMaestroColumna getIdTipoBomba() {
		return idTipoBomba;
	}

	public void setIdTipoBomba(MdiMaestroColumna idTipoBomba) {
		this.idTipoBomba = idTipoBomba;
	}

	public MdiMaestroColumna getIdTipoMotor() {
		return idTipoMotor;
	}

	public void setIdTipoMotor(MdiMaestroColumna idTipoMotor) {
		this.idTipoMotor = idTipoMotor;
	}

	public Long getCaudalNominal() {
        return caudalNominal;
    }

    public void setCaudalNominal(Long caudalNominal) {
        this.caudalNominal = caudalNominal;
    }

 
    public BigDecimal getPresionNominal() {
        return presionNominal;
    }

    public void setPresionNominal(BigDecimal presionNominal) {
        this.presionNominal = presionNominal;
    }

    public BigDecimal getPotenciaMotor() {
        return potenciaMotor;
    }

    public void setPotenciaMotor(BigDecimal potenciaMotor) {
        this.potenciaMotor = potenciaMotor;
    }

    public MdiUnidadMedida getIdUnidadMedidaPotencia() {
		return idUnidadMedidaPotencia;
	}

	public void setIdUnidadMedidaPotencia(MdiUnidadMedida idUnidadMedidaPotencia) {
		this.idUnidadMedidaPotencia = idUnidadMedidaPotencia;
	}

	public BigDecimal getVelocidadMotor() {
        return velocidadMotor;
    }

    public void setVelocidadMotor(BigDecimal velocidadMotor) {
        this.velocidadMotor = velocidadMotor;
    }

    public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public Long getIdUnidadMedidaCaudal() {
        return idUnidadMedidaCaudal;
    }

    public void setIdUnidadMedidaCaudal(Long idUnidadMedidaCaudal) {
        this.idUnidadMedidaCaudal = idUnidadMedidaCaudal;
    }

    public Long getIdUnidadMedidaPresion() {
        return idUnidadMedidaPresion;
    }

    public void setIdUnidadMedidaPresion(Long idUnidadMedidaPresion) {
        this.idUnidadMedidaPresion = idUnidadMedidaPresion;
    }

    public Long getIdUnidadMedidaVelocidad() {
        return idUnidadMedidaVelocidad;
    }

    public void setIdUnidadMedidaVelocidad(Long idUnidadMedidaVelocidad) {
        this.idUnidadMedidaVelocidad = idUnidadMedidaVelocidad;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBombaIncendio != null ? idBombaIncendio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghBombaIncendio)) {
            return false;
        }
        PghBombaIncendio other = (PghBombaIncendio) object;
        if ((this.idBombaIncendio == null && other.idBombaIncendio != null) || (this.idBombaIncendio != null && !this.idBombaIncendio.equals(other.idBombaIncendio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghBombaIncendio[ idBombaIncendio=" + idBombaIncendio + " ]";
    }
    
}

/* OSINE_SFS-598 - RSIS24 - Fin */