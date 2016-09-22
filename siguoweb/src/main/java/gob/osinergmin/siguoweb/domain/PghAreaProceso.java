/**
* Resumen
* Objeto			: PghAreaProceso.java
* Descripción		: Objeto del modelo de dominio Pgh_Area_Proceso.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.util.List;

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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "PGH_AREA_PROCESO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghAreaProceso.findAll", query = "SELECT p FROM PghAreaProceso p"),
    @NamedQuery(name = "PghAreaProceso.findByUnidadSupervisada", query = "SELECT p FROM PghAreaProceso p WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado='1'"),
    @NamedQuery(name = "PghAreaProceso.findByIdAreaProceso", query = "SELECT p FROM PghAreaProceso p WHERE p.idAreaProceso = :idAreaProceso"),
    @NamedQuery(name = "PghAreaProceso.findByCantidadZonasGlp", query = "SELECT p FROM PghAreaProceso p WHERE p.cantidadZonasGlp = :cantidadZonasGlp"),
    @NamedQuery(name = "PghAreaProceso.findByAreaPlataforma", query = "SELECT p FROM PghAreaProceso p WHERE p.areaPlataforma = :areaPlataforma"),
    @NamedQuery(name = "PghAreaProceso.findByCantCilindrosPlataforma", query = "SELECT p FROM PghAreaProceso p WHERE p.cantCilindrosPlataforma = :cantCilindrosPlataforma"),
    @NamedQuery(name = "PghAreaProceso.findByCantCilindrosNoPlataforma", query = "SELECT p FROM PghAreaProceso p WHERE p.cantCilindrosNoPlataforma = :cantCilindrosNoPlataforma"),
    @NamedQuery(name = "PghAreaProceso.findByAreaNoPlataforma", query = "SELECT p FROM PghAreaProceso p WHERE p.areaNoPlataforma = :areaNoPlataforma"),
    @NamedQuery(name = "PghAreaProceso.findByIdUnidadMedidaAreaPlat", query = "SELECT p FROM PghAreaProceso p WHERE p.idUnidadMedidaAreaPlat = :idUnidadMedidaAreaPlat"),
    @NamedQuery(name = "PghAreaProceso.findByIdUnidadMedidaAreaNoPlat", query = "SELECT p FROM PghAreaProceso p WHERE p.idUnidadMedidaAreaNoPlat = :idUnidadMedidaAreaNoPlat"),
    @NamedQuery(name = "PghAreaProceso.findByEstado", query = "SELECT p FROM PghAreaProceso p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghAreaProceso.findByFechaCreacion", query = "SELECT p FROM PghAreaProceso p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghAreaProceso.findByTerminalCreacion", query = "SELECT p FROM PghAreaProceso p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghAreaProceso.findByUsuarioCreacion", query = "SELECT p FROM PghAreaProceso p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghAreaProceso.findByFechaActualizacion", query = "SELECT p FROM PghAreaProceso p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghAreaProceso.findByTerminalActualizacion", query = "SELECT p FROM PghAreaProceso p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghAreaProceso.findByUsuarioActualizacion", query = "SELECT p FROM PghAreaProceso p WHERE p.usuarioActualizacion = :usuarioActualizacion")})
public class PghAreaProceso extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_AREA_PROCESO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_AREA_PROCESO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idAreaProceso;
    @Column(name = "CANTIDAD_ZONAS_GLP")
    private Long cantidadZonasGlp;
    @Column(name = "AREA_PLATAFORMA")
    private BigDecimal areaPlataforma;
    @Column(name = "CANT_CILINDROS_PLATAFORMA")
    private Long cantCilindrosPlataforma;
    @Column(name = "CANT_CILINDROS_NO_PLATAFORMA")
    private Long cantCilindrosNoPlataforma;
    @Column(name = "AREA_NO_PLATAFORMA")
    private BigDecimal areaNoPlataforma;
    @Column(name = "ID_UNIDAD_MEDIDA_AREA_PLAT")
    private Long idUnidadMedidaAreaPlat;
    @Column(name = "ID_UNIDAD_MEDIDA_AREA_NO_PLAT")
    private Long idUnidadMedidaAreaNoPlat;
    @Column(name = "ESTADO")
    private String estado;
    @OneToMany(mappedBy = "idAreaProceso", fetch = FetchType.LAZY)
    private List<PghElemAreaProc> pghElemAreaProcList;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @OneToMany(mappedBy = "idAreaProceso", fetch = FetchType.LAZY)
    private List<PghSistEnvaAreaProc> pghSistEnvaAreaProcList;
    @OneToMany(mappedBy = "idAreaProceso", fetch = FetchType.LAZY)
    private List<PghCilindroAreaProc> pghCilindroAreaProcList;

    public PghAreaProceso() {
    }

    public PghAreaProceso(Long idAreaProceso) {
        this.idAreaProceso = idAreaProceso;
    }

    public Long getIdAreaProceso() {
        return idAreaProceso;
    }

    public void setIdAreaProceso(Long idAreaProceso) {
        this.idAreaProceso = idAreaProceso;
    }

    public Long getCantidadZonasGlp() {
        return cantidadZonasGlp;
    }

    public void setCantidadZonasGlp(Long cantidadZonasGlp) {
        this.cantidadZonasGlp = cantidadZonasGlp;
    }

    public BigDecimal getAreaPlataforma() {
        return areaPlataforma;
    }

    public void setAreaPlataforma(BigDecimal areaPlataforma) {
        this.areaPlataforma = areaPlataforma;
    }

    public Long getCantCilindrosPlataforma() {
        return cantCilindrosPlataforma;
    }

    public void setCantCilindrosPlataforma(Long cantCilindrosPlataforma) {
        this.cantCilindrosPlataforma = cantCilindrosPlataforma;
    }

    public Long getCantCilindrosNoPlataforma() {
        return cantCilindrosNoPlataforma;
    }

    public void setCantCilindrosNoPlataforma(Long cantCilindrosNoPlataforma) {
        this.cantCilindrosNoPlataforma = cantCilindrosNoPlataforma;
    }

    public BigDecimal getAreaNoPlataforma() {
        return areaNoPlataforma;
    }

    public void setAreaNoPlataforma(BigDecimal areaNoPlataforma) {
        this.areaNoPlataforma = areaNoPlataforma;
    }

    public Long getIdUnidadMedidaAreaPlat() {
        return idUnidadMedidaAreaPlat;
    }

    public void setIdUnidadMedidaAreaPlat(Long idUnidadMedidaAreaPlat) {
        this.idUnidadMedidaAreaPlat = idUnidadMedidaAreaPlat;
    }

    public Long getIdUnidadMedidaAreaNoPlat() {
        return idUnidadMedidaAreaNoPlat;
    }

    public void setIdUnidadMedidaAreaNoPlat(Long idUnidadMedidaAreaNoPlat) {
        this.idUnidadMedidaAreaNoPlat = idUnidadMedidaAreaNoPlat;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @XmlTransient
    public List<PghElemAreaProc> getPghElemAreaProcList() {
        return pghElemAreaProcList;
    }

    public void setPghElemAreaProcList(List<PghElemAreaProc> pghElemAreaProcList) {
        this.pghElemAreaProcList = pghElemAreaProcList;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @XmlTransient
    public List<PghSistEnvaAreaProc> getPghSistEnvaAreaProcList() {
        return pghSistEnvaAreaProcList;
    }

    public void setPghSistEnvaAreaProcList(List<PghSistEnvaAreaProc> pghSistEnvaAreaProcList) {
        this.pghSistEnvaAreaProcList = pghSistEnvaAreaProcList;
    }

    @XmlTransient
    public List<PghCilindroAreaProc> getPghCilindroAreaProcList() {
        return pghCilindroAreaProcList;
    }

    public void setPghCilindroAreaProcList(List<PghCilindroAreaProc> pghCilindroAreaProcList) {
        this.pghCilindroAreaProcList = pghCilindroAreaProcList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAreaProceso != null ? idAreaProceso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghAreaProceso)) {
            return false;
        }
        PghAreaProceso other = (PghAreaProceso) object;
        if ((this.idAreaProceso == null && other.idAreaProceso != null) || (this.idAreaProceso != null && !this.idAreaProceso.equals(other.idAreaProceso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghAreaProceso[ idAreaProceso=" + idAreaProceso + " ]";
    }
    
}
