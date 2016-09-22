/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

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

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "MDI_PUNTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiPunto.findAll", query = "SELECT m FROM MdiPunto m WHERE m.estado='1'"),
    @NamedQuery(name = "MdiPunto.findByIdPunto", query = "SELECT m FROM MdiPunto m WHERE m.estado='1' and m.idPunto = :idPunto"),
    @NamedQuery(name = "MdiPunto.findByIdCoordenada", query = "SELECT m FROM MdiPunto m WHERE m.estado='1' and m.idCoordenada.idCoordenada = :idCoordenada"),
    @NamedQuery(name = "MdiPunto.findByCoordenadaX", query = "SELECT m FROM MdiPunto m WHERE m.coordenadaX = :coordenadaX"),
    @NamedQuery(name = "MdiPunto.findByCoordenadaY", query = "SELECT m FROM MdiPunto m WHERE m.coordenadaY = :coordenadaY"),
    @NamedQuery(name = "MdiPunto.findByEstado", query = "SELECT m FROM MdiPunto m WHERE m.estado = :estado")})
public class MdiPunto extends Auditoria {
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy=GenerationType.AUTO, generator = "MDI_PUNTO_SEQ")
    @SequenceGenerator(name = "MDI_PUNTO_SEQ", sequenceName = "MDI_PUNTO_SEQ")
    @Column(name = "ID_PUNTO")
    private Long idPunto;
    @Column(name = "COORDENADA_X")
    private String coordenadaX;
    @Column(name = "COORDENADA_Y")
    private String coordenadaY;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    //Inicio - RSIS9 kperezm - 23/08/16
    @Column(name = "ZONAUTM")
    private String zonautm;
    @Column(name = "BANDAUTM")
    private String bandautm;
    @Column(name = "NORTEUTM")
    private String norteutm;
    @Column(name = "ESTEUTM")
    private String esteutm;
  	//Fin - RSIS9 kperezm - 23/08/16
    @JoinColumn(name = "ID_COORDENADA", referencedColumnName = "ID_COORDENADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiCoordenada idCoordenada;

    public MdiPunto() {
    }

    public MdiPunto(Long idPunto) {
        this.idPunto = idPunto;
    }

    public Long getIdPunto() {
        return idPunto;
    }

    public void setIdPunto(Long idPunto) {
        this.idPunto = idPunto;
    }

    public String getCoordenadaX() {
        return coordenadaX;
    }

    public void setCoordenadaX(String coordenadaX) {
        this.coordenadaX = coordenadaX;
    }

    public String getCoordenadaY() {
        return coordenadaY;
    }

    public void setCoordenadaY(String coordenadaY) {
        this.coordenadaY = coordenadaY;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MdiCoordenada getIdCoordenada() {
        return idCoordenada;
    }

    public void setIdCoordenada(MdiCoordenada idCoordenada) {
        this.idCoordenada = idCoordenada;
    }

	public String getZonautm() {
		return zonautm;
	}

	public void setZonautm(String zonautm) {
		this.zonautm = zonautm;
	}

	public String getBandautm() {
		return bandautm;
	}

	public void setBandautm(String bandautm) {
		this.bandautm = bandautm;
	}

	public String getNorteutm() {
		return norteutm;
	}

	public void setNorteutm(String norteutm) {
		this.norteutm = norteutm;
	}

	public String getEsteutm() {
		return esteutm;
	}

	public void setEsteutm(String esteutm) {
		this.esteutm = esteutm;
	}
}
