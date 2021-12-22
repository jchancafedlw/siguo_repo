package gob.osinergmin.siguoweb.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.math.BigInteger;

/**
 * @author BitMinds Consultors SAC
 */

@Entity
@Table(name = "PGH_CILINDRO_GNC_MODULO")

@NamedQueries({
        @NamedQuery(
                name = "PghCilindroGncModulo.findAll",
                query = "SELECT p FROM PghCilindroGncModulo p"),
        @NamedQuery(
                name = "PghCilindroGncModulo.findByIdUnidadSupervisada",
                query = "SELECT p FROM PghCilindroGncModulo p " +
                        "WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado order by p.fechaCreacion")
})

public class PghCilindroGncModulo extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_MODULO", nullable = false)
    @SequenceGenerator(name = "PGH_CILINDRO_GNC_MODULO_SEQ", sequenceName = "PGH_CILINDRO_GNC_MODULO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_CILINDRO_GNC_MODULO_SEQ")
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

    public PghCilindroGncModulo() {
    }

    public PghCilindroGncModulo(Long idModulo) {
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
        if (!(object instanceof PghCilindroGncModulo)) {
            return false;
        }
        PghCilindroGncModulo other = (PghCilindroGncModulo) object;
        if ((this.idModulo == null && other.idModulo != null)
                || (this.idModulo != null && !this.idModulo
                .equals(other.idModulo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCilindroGncModulo[ idModulo=" + idModulo + " ]";
    }
}
