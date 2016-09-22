/**
* Resumen		
* Objeto			: PghValvulaActuacion.java
* Descripción		: Clase Domain PghValvulaActuacion
* Fecha de Creación	: 26/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: kperezm
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "PGH_VALVULA_ACTUACION")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghValvulaActuacion.findAll", query = "SELECT p FROM PghValvulaActuacion p WHERE p.estado ='1' "),
    @NamedQuery(name = "PghValvulaActuacion.findByIdUnidadSupervisada", query = "SELECT p FROM PghValvulaActuacion p INNER JOIN p.idUnidadSupervisada u WHERE p.estado ='1' AND u.estado = '1' AND u.idUnidadSupervisada = :idUnidadSupervisada "),
    @NamedQuery(name = "PghValvulaActuacion.findByIdValvulaActuacion", query = "SELECT p FROM PghValvulaActuacion p INNER JOIN p.pghSistemaAperturaList sa WHERE p.estado ='1' AND sa.estado = '1' AND p.idValvulaActuacion = :idValvulaActuacion "),
    @NamedQuery(name = "PghValvulaActuacion.findByIdValvulaActuacionAll", query = "SELECT p FROM PghValvulaActuacion p INNER JOIN p.pghSistemaAperturaList sa WHERE p.estado ='1' AND p.idValvulaActuacion = :idValvulaActuacion")
})
public class PghValvulaActuacion extends Auditoria {
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_VALVULA_ACTUACION_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Column(name = "ID_VALVULA_ACTUACION")
    private Long idValvulaActuacion;
    @Column(name = "MARCA")
    private String marca;
    @Column(name = "MODELO")
    private String modelo;
    @Column(name = "UBICACION")
    private String ubicacion;
    @JoinColumn(name = "ID_SISTEMA_ACTIVACION")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idSistemaActivacion;
    @Column(name = "UBICACION_PULSADORES")
    private String ubicacionPulsadores;
    @Column(name = "ESTADO")
    private String estado;   
    @OneToMany(mappedBy = "idValvulaActuacion")
    private List<PghDetalleValvulaActuacion> pghDetalleValvulaActuacionList;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(optional = false)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idValvulaActuacion")
    private List<PghValvulaSistemaApertura> pghSistemaAperturaList;

    public PghValvulaActuacion() {
    }

    public PghValvulaActuacion(Long idValvulaActuacion) {
        this.idValvulaActuacion = idValvulaActuacion;
    }

    public Long getIdValvulaActuacion() {
        return idValvulaActuacion;
    }

    public void setIdValvulaActuacion(Long idValvulaActuacion) {
        this.idValvulaActuacion = idValvulaActuacion;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public MdiMaestroColumna getIdSistemaActivacion() {
        return idSistemaActivacion;
    }

    public void setIdSistemaActivacion(MdiMaestroColumna idSistemaActivacion) {
        this.idSistemaActivacion = idSistemaActivacion;
    }

    public String getUbicacionPulsadores() {
        return ubicacionPulsadores;
    }

    public void setUbicacionPulsadores(String ubicacionPulsadores) {
        this.ubicacionPulsadores = ubicacionPulsadores;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @XmlTransient
    public List<PghDetalleValvulaActuacion> getPghDetalleValvulaActuacionList() {
        return pghDetalleValvulaActuacionList;
    }

    public void setPghDetalleValvulaActuacionList(List<PghDetalleValvulaActuacion> pghDetalleValvulaActuacionList) {
        this.pghDetalleValvulaActuacionList = pghDetalleValvulaActuacionList;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @XmlTransient
    public List<PghValvulaSistemaApertura> getPghValvulaSistemaAperturaList() {
        return pghSistemaAperturaList;
    }

    public void setPghValvulaSistemaAperturaList(List<PghValvulaSistemaApertura> pghSistemaAperturaList) {
        this.pghSistemaAperturaList = pghSistemaAperturaList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idValvulaActuacion != null ? idValvulaActuacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghValvulaActuacion)) {
            return false;
        }
        PghValvulaActuacion other = (PghValvulaActuacion) object;
        if ((this.idValvulaActuacion == null && other.idValvulaActuacion != null) || (this.idValvulaActuacion != null && !this.idValvulaActuacion.equals(other.idValvulaActuacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghValvulaActuacion[ idValvulaActuacion=" + idValvulaActuacion + " ]";
    }
}
