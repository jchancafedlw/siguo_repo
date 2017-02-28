/**
* Resumen		
* Objeto			: PghAspersor.java
* Descripción		: Clase Domain PghAspersor
* Fecha de Creación	: 24/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 27
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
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
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "PGH_ASPERSOR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghAspersor.findAll", query = "SELECT p FROM PghAspersor p"),
    @NamedQuery(name = "PghAspersor.findByIdUnidadSupervisada", query = "SELECT p FROM PghAspersor p LEFT JOIN p.idTanque taq WHERE p.estado = '1' AND (taq.estado = '1' or taq.estado is null) and (p.estadoAspersor = '1' or p.estadoUbicacion = '1') and p.idUnidadSupervisada = :idUnidadSupervisada"),    
    @NamedQuery(name = "PghAspersor.findByIdAspersor", query = "SELECT p FROM PghAspersor p WHERE p.idAspersor = :idAspersor AND p.idUnidadSupervisada = :idUnidadSupervisada "),
 })
public class PghAspersor extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_VALVULA_ACTUACION_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Column(name = "ID_ASPERSOR")
    private Long idAspersor;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_TIPO_UBICACION_ASPERSOR")
    @ManyToOne(fetch = FetchType.LAZY)    
    private MdiMaestroColumna idTipoUbicacionAspersor;
    @Column(name = "ESTADO_UBICACION")
    private String estadoUbicacion;
    @Column(name = "ESTADO_ASPERSOR")
    private String estadoAspersor;
    @Column(name = "CANTIDAD")
    private Long cantidad;
    @Column(name = "MARCA")
    private String marca;
    @Column(name = "FACTOR_K")
    private BigDecimal factorK;
    @JoinColumn(name = "ID_TANQUE", referencedColumnName = "ID_TANQUE")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghTanque idTanque;
    @Column(name = "ID_UNIDAD_SUPERVISADA")   
    private Long idUnidadSupervisada;
    @Column(name= "MODELO")
    private String modelo;
    @Column(name= "ANGULO_DESCARGA")
    private Long anguloDescarga;

    public PghAspersor() {
    }

    public PghAspersor(Long idAspersor) {
        this.idAspersor = idAspersor;
    }

    public Long getIdAspersor() {
        return idAspersor;
    }

    public void setIdAspersor(Long idAspersor) {
        this.idAspersor = idAspersor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MdiMaestroColumna getIdTipoUbicacionAspersor() {
        return idTipoUbicacionAspersor;
    }

    public void setIdTipoUbicacionAspersor(MdiMaestroColumna idTipoUbicacionAspersor) {
        this.idTipoUbicacionAspersor = idTipoUbicacionAspersor;
    }

    public String getEstadoUbicacion() {
        return estadoUbicacion;
    }

    public void setEstadoUbicacion(String estadoUbicacion) {
        this.estadoUbicacion = estadoUbicacion;
    }

    public String getEstadoAspersor() {
        return estadoAspersor;
    }

    public void setEstadoAspersor(String estadoAspersor) {
        this.estadoAspersor = estadoAspersor;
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

    public BigDecimal getFactorK() {
        return factorK;
    }

    public void setFactorK(BigDecimal factorK) {
        this.factorK = factorK;
    }
    
    public PghTanque getIdTanque() {
        return idTanque;
    }

    public void setIdTanque(PghTanque idTanque) {
        this.idTanque = idTanque;
    } 
    
    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Long getAnguloDescarga() {
		return anguloDescarga;
	}

	public void setAnguloDescarga(Long anguloDescarga) {
		this.anguloDescarga = anguloDescarga;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAspersor != null ? idAspersor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghAspersor)) {
            return false;
        }
        PghAspersor other = (PghAspersor) object;
        if ((this.idAspersor == null && other.idAspersor != null) || (this.idAspersor != null && !this.idAspersor.equals(other.idAspersor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghAspersor [ idAspersor=" + idAspersor + " ]";
    }
}
