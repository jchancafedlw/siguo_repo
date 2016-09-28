/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;
import java.math.BigDecimal;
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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jorojasb
 */
@Entity
@Table(name = "PGH_ROCIADOR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghRociador.findAll", query = "SELECT p FROM PghRociador p WHERE p.estado='1'"),
    @NamedQuery(name = "PghRociador.findByIdRociador", query = "SELECT p FROM PghRociador p WHERE p.idRociador = :idRociador"),
    @NamedQuery(name = "PghRociador.findByEstado", query = "SELECT p FROM PghRociador p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghRociador.findByIdTipoUbicacionRociador", query = "SELECT p FROM PghRociador p WHERE p.idTipoUbicacionRociador = :idTipoUbicacionRociador"),
    @NamedQuery(name = "PghRociador.findByCantidad", query = "SELECT p FROM PghRociador p WHERE p.cantidad = :cantidad"),
    @NamedQuery(name = "PghRociador.findByMarca", query = "SELECT p FROM PghRociador p WHERE p.marca = :marca"),
    @NamedQuery(name = "PghRociador.findByIdColorBulbo", query = "SELECT p FROM PghRociador p WHERE p.idColorBulbo = :idColorBulbo"),
    @NamedQuery(name = "PghRociador.findByTemperatura", query = "SELECT p FROM PghRociador p WHERE p.temperatura = :temperatura"),
    @NamedQuery(name = "PghRociador.findByIdUnidadMedidaTemperatura", query = "SELECT p FROM PghRociador p WHERE p.idUnidadMedidaTemperatura = :idUnidadMedidaTemperatura"),
    @NamedQuery(name = "PghRociador.findByFactorK", query = "SELECT p FROM PghRociador p WHERE p.factorK = :factorK"),
    @NamedQuery(name = "PghRociador.findByEstadoUbicacion", query = "SELECT p FROM PghRociador p WHERE p.estadoUbicacion = :estadoUbicacion"),
    @NamedQuery(name = "PghRociador.findByIdUnidadSupervisada", query = "SELECT p FROM PghRociador p WHERE p.estado = '1' and p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada order by p.idRociador"),
    @NamedQuery(name = "PghRociador.findByUnidadSupervisada", query = "SELECT p FROM PghRociador p WHERE p.estado = '1' and p.estadoUbicacion=1 and p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada order by p.idTipoUbicacionRociador ASC")})

public class PghRociador extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ROCIADOR")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_ROCIADOR_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idRociador;
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_TIPO_UBICACION_ROCIADOR")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoUbicacionRociador;
    @Column(name = "CANTIDAD")
    private Long cantidad;
    @Size(max = 150)
    @Column(name = "MARCA")
    private String marca;
    @JoinColumn(name = "ID_COLOR_BULBO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idColorBulbo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "TEMPERATURA")
    private BigDecimal temperatura;
    @Column(name = "ID_UNIDAD_MEDIDA_TEMPERATURA")
    private Long idUnidadMedidaTemperatura;
    @Column(name = "FACTOR_K")
    private BigDecimal factorK;
    @Column(name = "ESTADO_UBICACION")
    private String estadoUbicacion;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;

    public PghRociador() {
    }

    public PghRociador(Long idRociador) {
        this.idRociador = idRociador;
    }

    public Long getIdRociador() {
        return idRociador;
    }

    public void setIdRociador(Long idRociador) {
        this.idRociador = idRociador;
    }

    public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MdiMaestroColumna getIdTipoUbicacionRociador() {
		return idTipoUbicacionRociador;
	}

	public void setIdTipoUbicacionRociador(MdiMaestroColumna idTipoUbicacionRociador) {
		this.idTipoUbicacionRociador = idTipoUbicacionRociador;
	}

	public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public MdiMaestroColumna getIdColorBulbo() {
		return idColorBulbo;
	}

	public void setIdColorBulbo(MdiMaestroColumna idColorBulbo) {
		this.idColorBulbo = idColorBulbo;
	}

	public BigDecimal getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(BigDecimal temperatura) {
        this.temperatura = temperatura;
    }

    public Long getIdUnidadMedidaTemperatura() {
        return idUnidadMedidaTemperatura;
    }

    public void setIdUnidadMedidaTemperatura(Long idUnidadMedidaTemperatura) {
        this.idUnidadMedidaTemperatura = idUnidadMedidaTemperatura;
    }

    public BigDecimal getFactorK() {
        return factorK;
    }

    public void setFactorK(BigDecimal factorK) {
        this.factorK = factorK;
    }

   public String getEstadoUbicacion() {
		return estadoUbicacion;
	}

	public void setEstadoUbicacion(String estadoUbicacion) {
		this.estadoUbicacion = estadoUbicacion;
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
        hash += (idRociador != null ? idRociador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghRociador)) {
            return false;
        }
        PghRociador other = (PghRociador) object;
        if ((this.idRociador == null && other.idRociador != null) || (this.idRociador != null && !this.idRociador.equals(other.idRociador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghRociador[ idRociador=" + idRociador + " ]";
    }
    
}
