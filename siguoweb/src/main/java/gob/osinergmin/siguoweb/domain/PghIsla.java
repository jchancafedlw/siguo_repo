/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;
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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.persistence.OneToMany;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author cgonzalez
 */
@Entity
@Table(name = "PGH_ISLA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghIsla.findAll", query = "SELECT p FROM PghIsla p"),
    @NamedQuery(name = "PghIsla.findByIdIsla", query = "SELECT p FROM PghIsla p WHERE p.idIsla = :idIsla"),
    @NamedQuery(name = "PghIsla.findByNroSurtidores", query = "SELECT p FROM PghIsla p WHERE p.nroSurtidores = :nroSurtidores"),
    @NamedQuery(name = "PghIsla.findByNroDispensadores", query = "SELECT p FROM PghIsla p WHERE p.nroDispensadores = :nroDispensadores"),
    @NamedQuery(name = "PghIsla.findByObservaciones", query = "SELECT p FROM PghIsla p WHERE p.observaciones = :observaciones"),
    @NamedQuery(name = "PghIsla.findByEstado", query = "SELECT p FROM PghIsla p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghIsla.findByNroMangueras", query = "SELECT p FROM PghIsla p WHERE p.nroMangueras = :nroMangueras"),
    @NamedQuery(name = "PghIsla.findByAtiende", query = "SELECT p FROM PghIsla p WHERE p.atiende = :atiende"),
    @NamedQuery(name = "PghIsla.findByUsuarioCreacion", query = "SELECT p FROM PghIsla p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghIsla.findByFechaCreacion", query = "SELECT p FROM PghIsla p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghIsla.findByTerminalCreacion", query = "SELECT p FROM PghIsla p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghIsla.findByUsuarioActualizacion", query = "SELECT p FROM PghIsla p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghIsla.findByFechaActualizacion", query = "SELECT p FROM PghIsla p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghIsla.findByTerminalActualizacion", query = "SELECT p FROM PghIsla p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghIsla.findByNumero", query = "SELECT p FROM PghIsla p WHERE p.numero = :numero"),
    @NamedQuery(name = "PghIsla.findByCantidad", query = "SELECT p FROM PghIsla p WHERE p.cantidad = :cantidad"),
    @NamedQuery(name = "PghIsla.findByRadioGiroLado1", query = "SELECT p FROM PghIsla p WHERE p.radioGiroLado1 = :radioGiroLado1"),
    @NamedQuery(name = "PghIsla.findByIdUnidadMedidaRadLad1", query = "SELECT p FROM PghIsla p WHERE p.idUnidadMedidaRadLad1 = :idUnidadMedidaRadLad1"),
    @NamedQuery(name = "PghIsla.findByRadioGiroLado2", query = "SELECT p FROM PghIsla p WHERE p.radioGiroLado2 = :radioGiroLado2"),
    @NamedQuery(name = "PghIsla.findByIdUnidadSupervisada", query = "SELECT p FROM PghIsla p JOIN p.idUnidadSupervisada un WHERE p.estado = '1' and un.idUnidadSupervisada = :idUnidadSupervisada order by p.idIsla "),
    @NamedQuery(name = "PghIsla.findByIdUnidadMedidaRadLad2", query = "SELECT p FROM PghIsla p WHERE p.idUnidadMedidaRadLad2 = :idUnidadMedidaRadLad2")})
public class PghIsla extends Auditoria {
	private static final long serialVersionUID = 1L;
	
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ISLA")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_ISLA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idIsla;
    
    @Column(name = "NRO_SURTIDORES")
    private Long nroSurtidores;
    
    @Column(name = "NRO_DISPENSADORES")
    private Long nroDispensadores;
    
    @Column(name = "OBSERVACIONES")
    private String observaciones;
    
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    
    @Column(name = "NRO_MANGUERAS")
    private Long nroMangueras;
    
    @Column(name = "ATIENDE")
    private String atiende;
    
    @Column(name = "NUMERO")
    private Long numero;
    
    @Column(name = "CANTIDAD")
    private Long cantidad;
    
    @JoinColumn(name = "RADIO_GIRO_LADO_1")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna radioGiroLado1;  
    
    @JoinColumn(name = "ID_UNIDAD_MEDIDA_RAD_LAD_1", referencedColumnName = "ID_UNIDAD_MEDIDA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUnidadMedida idUnidadMedidaRadLad1;
    
    @JoinColumn(name = "RADIO_GIRO_LADO_2") 
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna radioGiroLado2;   
    
    @JoinColumn(name = "ID_UNIDAD_MEDIDA_RAD_LAD_2", referencedColumnName = "ID_UNIDAD_MEDIDA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUnidadMedida idUnidadMedidaRadLad2;
    
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    
    @OneToMany(mappedBy = "idIsla", fetch = FetchType.LAZY)
    private List<PghDetalleIsla> pghDetalleIslaList;

    public PghIsla() {
    }

    public PghIsla(Long idIsla) {
        this.idIsla = idIsla;
    }

    public PghIsla(Long idIsla, String estado) {
        this.idIsla = idIsla;
        this.estado = estado;
    }

    public Long getIdIsla() {
        return idIsla;
    }

    public void setIdIsla(Long idIsla) {
        this.idIsla = idIsla;
    }

    public Long getNroSurtidores() {
        return nroSurtidores;
    }

    public void setNroSurtidores(Long nroSurtidores) {
        this.nroSurtidores = nroSurtidores;
    }

    public Long getNroDispensadores() {
        return nroDispensadores;
    }

    public void setNroDispensadores(Long nroDispensadores) {
        this.nroDispensadores = nroDispensadores;
    }
    
    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getNroMangueras() {
        return nroMangueras;
    }

    public void setNroMangueras(Long nroMangueras) {
        this.nroMangueras = nroMangueras;
    }

    public String getAtiende() {
        return atiende;
    }

    public void setAtiende(String atiende) {
        this.atiende = atiende;
    }
    
    public Long getNumero() {
        return numero;
    }

    public void setNumero(Long numero) {
        this.numero = numero;
    }
    
    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    public MdiMaestroColumna getRadioGiroLado1() {
        return radioGiroLado1;
    }

    public void setRadioGiroLado1(MdiMaestroColumna radioGiroLado1) {
        this.radioGiroLado1 = radioGiroLado1;
    }

    public MdiUnidadMedida getIdUnidadMedidaRadLad1() {
        return idUnidadMedidaRadLad1;
    }

    public void setIdUnidadMedidaRadLad1(MdiUnidadMedida idUnidadMedidaRadLad1) {
        this.idUnidadMedidaRadLad1 = idUnidadMedidaRadLad1;
    }

    public MdiMaestroColumna getRadioGiroLado2() {
        return radioGiroLado2;
    }

    public void setRadioGiroLado2(MdiMaestroColumna radioGiroLado2) {
        this.radioGiroLado2 = radioGiroLado2;
    }

    public MdiUnidadMedida getIdUnidadMedidaRadLad2() {
        return idUnidadMedidaRadLad2;
    }

    public void setIdUnidadMedidaRadLad2(MdiUnidadMedida idUnidadMedidaRadLad2) {
        this.idUnidadMedidaRadLad2 = idUnidadMedidaRadLad2;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    @XmlTransient
    public List<PghDetalleIsla> getPghDetalleIslaList() {
        return pghDetalleIslaList;
    }

    public void setPghDetalleIslaList(List<PghDetalleIsla> pghDetalleIslaList) {
        this.pghDetalleIslaList = pghDetalleIslaList;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idIsla != null ? idIsla.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghIsla)) {
            return false;
        }
        PghIsla other = (PghIsla) object;
        if ((this.idIsla == null && other.idIsla != null) || (this.idIsla != null && !this.idIsla.equals(other.idIsla))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghIsla[ idIsla=" + idIsla + " ]";
    }
 
}
