/**
* Resumen                        
* Objeto              : PghDetalleValvulaActuacion.java
* Descripción         : Clase Domain de la entidad PghDetalleValvulaActuacion
* Fecha de Creación   : 22/07/2016
* PR de Creación      : RSIS26
* Autor               : Kevin Pérez Marcelo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   25/07/2016      Kevin Pérez Marcelo              
*
*/
package gob.osinergmin.siguoweb.domain;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "PGH_DETALLE_VALVULA_ACTUACION")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghDetalleValvulaActuacion.findAll", query = "SELECT p FROM PghDetalleValvulaActuacion p WHERE p.estado='1'"),
    @NamedQuery(name = "PghDetalleValvulaActuacion.findByIdDetalleValvulaActuacion", query = "SELECT p FROM PghDetalleValvulaActuacion p WHERE p.estado='1' AND p.idDetalleValvulaActuacion = :idDetalleValvulaActuacion"),
    @NamedQuery(name = "PghDetalleValvulaActuacion.findByIdValvulaActuacion", query = "SELECT p FROM PghDetalleValvulaActuacion p JOIN p.idValvulaActuacion v WHERE p.estado='1' AND v.idValvulaActuacion = :idValvulaActuacion")     
})
public class PghDetalleValvulaActuacion extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_DETALLE_VALVULA_ACTU_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Column(name = "ID_DETALLE_VALVULA_ACTUACION")
    private Long idDetalleValvulaActuacion;
    @Column(name = "ROCIADOR_PILOTO")
    private String rociadorPiloto;
    @Column(name = "CANTIDAD")
    private Long cantidad;
    @Column(name = "MARCA")
    private String marca;
    @Column(name = "ID_COLOR_BULBO")
    private Long idColorBulbo;
    @Column(name = "TEMPERATURA")
    private Double temperatura;
    @Column(name = "FACTOR_K")
    private Double factorK;
    @Column(name = "ID_UNIDAD_MEDIDA_TEMPERATURA")
    private Long idUnidadMedidaTemperatura;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_TANQUE", referencedColumnName = "ID_TANQUE")
    @ManyToOne
    private PghTanque idTanque;
    @JoinColumn(name = "ID_VALVULA_ACTUACION", referencedColumnName = "ID_VALVULA_ACTUACION")
    @ManyToOne
    private PghValvulaActuacion idValvulaActuacion;

    public PghDetalleValvulaActuacion() {
    }

    public PghDetalleValvulaActuacion(Long idDetalleValvulaActuacion) {
        this.idDetalleValvulaActuacion = idDetalleValvulaActuacion;
    }

    public PghDetalleValvulaActuacion(Long idDetalleValvulaActuacion, String usuarioCreacion, Date fechaCreacion, String terminalCreacion, String estado) {
        this.idDetalleValvulaActuacion = idDetalleValvulaActuacion;
        this.usuarioCreacion = usuarioCreacion;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.estado = estado;
    }

    public Long getIdDetalleValvulaActuacion() {
        return idDetalleValvulaActuacion;
    }

    public void setIdDetalleValvulaActuacion(Long idDetalleValvulaActuacion) {
        this.idDetalleValvulaActuacion = idDetalleValvulaActuacion;
    }

    public String getRociadorPiloto() {
        return rociadorPiloto;
    }

    public void setRociadorPiloto(String rociadorPiloto) {
        this.rociadorPiloto = rociadorPiloto;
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

    public Long getIdColorBulbo() {
        return idColorBulbo;
    }

    public void setIdColorBulbo(Long idColorBulbo) {
        this.idColorBulbo = idColorBulbo;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }

    public Double getFactorK() {
        return factorK;
    }

    public void setFactorK(Double factorK) {
        this.factorK = factorK;
    }

    public Long getIdUnidadMedidaTemperatura() {
        return idUnidadMedidaTemperatura;
    }

    public void setIdUnidadMedidaTemperatura(Long idUnidadMedidaTemperatura) {
        this.idUnidadMedidaTemperatura = idUnidadMedidaTemperatura;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public PghTanque getIdTanque() {
        return idTanque;
    }

    public void setIdTanque(PghTanque idTanque) {
        this.idTanque = idTanque;
    }    

    public PghValvulaActuacion getIdValvulaActuacion() {
        return idValvulaActuacion;
    }

	public void setIdValvulaActuacion(PghValvulaActuacion idValvulaActuacion) {
        this.idValvulaActuacion = idValvulaActuacion;
    }    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleValvulaActuacion != null ? idDetalleValvulaActuacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghDetalleValvulaActuacion)) {
            return false;
        }
        PghDetalleValvulaActuacion other = (PghDetalleValvulaActuacion) object;
        if ((this.idDetalleValvulaActuacion == null && other.idDetalleValvulaActuacion != null) || (this.idDetalleValvulaActuacion != null && !this.idDetalleValvulaActuacion.equals(other.idDetalleValvulaActuacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghDetalleValvulaActuacion[ idDetalleValvulaActuacion=" + idDetalleValvulaActuacion + " ]";
    }   
}
