package gob.osinergmin.siguoweb.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author BitMinds Consultors SAC
 */

@Entity
@Table(name = "PGH_CILINDRO_CL")

@NamedQueries({
        @NamedQuery(
                name = "PghCilindroCl.findAll",
                query = "SELECT p FROM PghCilindroCl p"),
        @NamedQuery(
                name = "PghCilindroCl.findByIdUnidadSupervisada",
                query = "SELECT p FROM PghCilindroCl p " +
                        "WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado order by p.fechaCreacion")
})

public class PghCilindroCl extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_CILINDRO_CL", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_CILINDRO_CL_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCilindroCl;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @Column(name = "CAPACIDAD")
    private BigDecimal capacidad;
    @JoinColumn(name = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiProducto idProducto;
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_TIPO_ESTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoEstado;

    public PghCilindroCl() {
    }

    public PghCilindroCl(Long idCilindroCl) {
        this.idCilindroCl = idCilindroCl;
    }

    public Long getIdCilindroCl() {
        return idCilindroCl;
    }

    public void setIdCilindroCl(Long idCilindroCl) {
        this.idCilindroCl = idCilindroCl;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public BigDecimal getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(BigDecimal capacidad) {
        this.capacidad = capacidad;
    }

    public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MdiMaestroColumna getIdTipoEstado() {
        return idTipoEstado;
    }

    public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
        this.idTipoEstado = idTipoEstado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCilindroCl != null ? idCilindroCl.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are
        // not set
        if (!(object instanceof PghCilindroCl)) {
            return false;
        }
        PghCilindroCl other = (PghCilindroCl) object;
        if ((this.idCilindroCl == null && other.idCilindroCl != null)
                || (this.idCilindroCl != null && !this.idCilindroCl
                .equals(other.idCilindroCl))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCilindroCl[ idCilindroCl=" + idCilindroCl + " ]";
    }
}
