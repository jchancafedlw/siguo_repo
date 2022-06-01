package gob.osinergmin.siguoweb.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import java.math.BigInteger;

/**
 * @author BitMinds Consultors SAC
 */

@Entity
@Table(name = "PGH_CILINDRO_GNV_MODULO")

@NamedQueries({
        @NamedQuery(
                name = "PghCilindroGnvModulo.findAll",
                query = "SELECT p FROM PghCilindroGnvModulo p"),
        @NamedQuery(
                name = "PghCilindroGnvModulo.findByIdUnidadSupervisada",
                query = "SELECT p FROM PghCilindroGnvModulo p " +
                        "WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado order by p.fechaCreacion"),
        @NamedQuery(
                name = "PghCilindroGnvModulo.getNuevoNumero",
                query = "SELECT nvl(max(p.numero), 0) + 1 FROM PghCilindroGnvModulo p " +
                        "WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado")
})

public class PghCilindroGnvModulo extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_MODULO", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_CILINDRO_GNV_MODULO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idModulo;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiActividad idActividad;
    @Column(name = "NUMERO")
    private BigInteger numero;
    @JoinColumn(name = "ID_TIPO_CILINDRO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoCilindro;
    @Column(name = "ESTADO")
    private String estado;

    public PghCilindroGnvModulo() {
    }

    public PghCilindroGnvModulo(Long idModulo) {
        this.idModulo = idModulo;
    }

    public Long getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(Long idModulo) {
        this.idModulo = idModulo;
    }

    public MdiActividad getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(MdiActividad idActividad) {
        this.idActividad = idActividad;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public MdiMaestroColumna getIdTipoCilindro() {
        return idTipoCilindro;
    }

    public void setIdTipoCilindro(MdiMaestroColumna idTipoCilindro) {
        this.idTipoCilindro = idTipoCilindro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idModulo != null ? idModulo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are
        // not set
        if (!(object instanceof PghCilindroGnvModulo)) {
            return false;
        }
        PghCilindroGnvModulo other = (PghCilindroGnvModulo) object;
        if ((this.idModulo == null && other.idModulo != null)
                || (this.idModulo != null && !this.idModulo
                .equals(other.idModulo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCilindroGnvModulo[ idModulo=" + idModulo + " ]";
    }
}
