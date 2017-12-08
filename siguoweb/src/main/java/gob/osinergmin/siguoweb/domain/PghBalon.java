/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ccobenas
 */
@Entity
@Table(name = "PGH_BALON")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghBalon.findAll", query = "SELECT p FROM PghBalon p"),
    @NamedQuery(name = "PghBalon.findBalonesProducto", query = "SELECT new PghBalon(p.idBalon,p.numeroRack,p.cantidadBalones,p.capacidad,p.estado,p.idProducto.idProducto,p.idProducto.nombreLargo,p.nombreMarca) FROM PghBalon p where p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and p.estado=:estado "),
    @NamedQuery(name = "PghBalon.findByEstado", query = "SELECT p FROM PghBalon p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghBalon.findByFechaCreacion", query = "SELECT p FROM PghBalon p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghBalon.findByTerminalCreacion", query = "SELECT p FROM PghBalon p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghBalon.findByUsuarioCreacion", query = "SELECT p FROM PghBalon p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghBalon.findByFechaActualizacion", query = "SELECT p FROM PghBalon p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghBalon.findByTerminalActualizacion", query = "SELECT p FROM PghBalon p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghBalon.findByUsuarioActualizacion", query = "SELECT p FROM PghBalon p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghBalon.findByNumeroRack", query = "SELECT p FROM PghBalon p WHERE p.numeroRack = :numeroRack"),
    @NamedQuery(name = "PghBalon.findByCantidadBalones", query = "SELECT p FROM PghBalon p WHERE p.cantidadBalones = :cantidadBalones"),
    @NamedQuery(name = "PghBalon.findByCapacidad", query = "SELECT p FROM PghBalon p WHERE p.capacidad = :capacidad"),
    @NamedQuery(name = "PghBalon.findByIdBalon", query = "SELECT p FROM PghBalon p WHERE p.idBalon = :idBalon")})
public class PghBalon extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Column(name = "ESTADO")
    private String estado;    
    @Column(name = "NUMERO_RACK")
    private Long numeroRack;
    @Column(name = "CANTIDAD_BALONES")
    private Long cantidadBalones;
    @Column(name = "CAPACIDAD")
    private Long capacidad;
    // REQF-003 - BITMINDS - Inicio
    @Column(name = "NOMBRE_MARCA")
    private String nombreMarca;
    // REQF-003 - BITMINDS - Fin
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_BALON_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Id
    @Basic(optional = false)
    @Column(name = "ID_BALON")
    private Long idBalon;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiProducto idProducto;

    public PghBalon() {
    }

    public PghBalon(Long idBalon) {
        this.idBalon = idBalon;
    }
    
    public PghBalon(Long idBalon,Long numeroRack,Long cantidadBalones,Long capacidad,String estado,Long idProducto,String nombreLargo, String nombreMarca) {
        this.idBalon = idBalon;
        this.numeroRack=numeroRack;
        this.cantidadBalones=cantidadBalones;
        this.capacidad=capacidad;
        this.estado=estado;
        this.idProducto= new MdiProducto(idProducto,nombreLargo);
        // REQF-003 - BITMINDS - Inicio
        this.nombreMarca = nombreMarca;
        // REQF-003 - BITMINDS - Fin
    }

    public PghBalon(Long idBalon, Date fechaCreacion, String terminalCreacion, String usuarioCreacion) {
        this.idBalon = idBalon;
        this.fechaCreacion = fechaCreacion;
        this.terminalCreacion = terminalCreacion;
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getTerminalCreacion() {
        return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
        this.terminalCreacion = terminalCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getTerminalActualizacion() {
        return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
        this.terminalActualizacion = terminalActualizacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Long getNumeroRack() {
        return numeroRack;
    }

    public void setNumeroRack(Long numeroRack) {
        this.numeroRack = numeroRack;
    }

    public Long getCantidadBalones() {
        return cantidadBalones;
    }

    public void setCantidadBalones(Long cantidadBalones) {
        this.cantidadBalones = cantidadBalones;
    }

    public Long getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Long capacidad) {
        this.capacidad = capacidad;
    }

    public Long getIdBalon() {
        return idBalon;
    }

    public void setIdBalon(Long idBalon) {
        this.idBalon = idBalon;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }

    // REQF-003 - BITMINDS - Inicio
    public String getNombreMarca() {
		return nombreMarca;
	}

	public void setNombreMarca(String nombreMarca) {
		this.nombreMarca = nombreMarca;
	}
    // REQF-003 - BITMINDS - Fin
	
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idBalon != null ? idBalon.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghBalon)) {
            return false;
        }
        PghBalon other = (PghBalon) object;
        if ((this.idBalon == null && other.idBalon != null) || (this.idBalon != null && !this.idBalon.equals(other.idBalon))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghBalon[ idBalon=" + idBalon + " ]";
    }
    
}
