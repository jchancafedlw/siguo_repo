package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "PGH_TT_TANQUE_ACCES")
@NamedQueries({
	@NamedQuery(name = "PghTanqueAccesorioTmp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghTanqueAccesorioTmp p "),
	@NamedQuery(name = "PghTanqueAccesorioTmp.findUltimoByIdTanqueAccesorio", query = "select p from PghTanqueAccesorioTmp p where p.idTanqueAccesorio = :idTanqueAccesorio and p.flagUltimaVersion = :flagUltimaVersion"),
})

public class PghTanqueAccesorioTmp extends GenericoDomain implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ITEM", nullable = false)
    private Long idItem;
    
    @Column(name = "ID_TANQUE_ACCES")
    private Long idTanqueAccesorio;
    
    @Column(name = "ID_TANQUE_EQUIP_TEMP")
    private Long idTanqueEquipamientoTemp;

    @Column(name = "ID_ACCESORIO")
    private Long idAccesorio;

    @Column(name = "MARCA")
    private String marca;
    
    @Column(name = "MODELO")
    private String modelo;
    
    @Column(name = "NU_SERIE")
    private String numeroSerie;
    
    @Column(name = "ID_MES_FABRICACION")
    private Long idMesFabricacion;
    
    @Column(name = "ANIO_FABRICACION")
    private Integer anioFabricacion;
    
    @Column(name = "ID_DOCUMENTO_ADJUNTO")
    private Long idDocumentoAdjunto;

    @Column(name = "ID_EVENTO")
    private Long idEvento;
    
    @Column(name = "FL_FINALIZADO")
    private String flagFinalizado;
    
    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;
    
    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;

    @Column(name = "ES_REGISTRO")
    private String estadoRegistro;
    
	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdTanqueAccesorio() {
		return idTanqueAccesorio;
	}

	public void setIdTanqueAccesorio(Long idTanqueAccesorio) {
		this.idTanqueAccesorio = idTanqueAccesorio;
	}

	public Long getIdTanqueEquipamientoTemp() {
		return idTanqueEquipamientoTemp;
	}

	public void setIdTanqueEquipamientoTemp(Long idTanqueEquipamientoTemp) {
		this.idTanqueEquipamientoTemp = idTanqueEquipamientoTemp;
	}

	public Long getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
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

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Long getIdMesFabricacion() {
		return idMesFabricacion;
	}

	public void setIdMesFabricacion(Long idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}

	public Integer getAnioFabricacion() {
		return anioFabricacion;
	}

	public void setAnioFabricacion(Integer anioFabricacion) {
		this.anioFabricacion = anioFabricacion;
	}

	public Long getIdDocumentoAdjunto() {
		return idDocumentoAdjunto;
	}

	public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
		this.idDocumentoAdjunto = idDocumentoAdjunto;
	}

	public Long getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}

	public String getFlagFinalizado() {
		return flagFinalizado;
	}

	public void setFlagFinalizado(String flagFinalizado) {
		this.flagFinalizado = flagFinalizado;
	}

	public String getFlagUltimaVersion() {
		return flagUltimaVersion;
	}

	public void setFlagUltimaVersion(String flagUltimaVersion) {
		this.flagUltimaVersion = flagUltimaVersion;
	}

	public String getFlagSincronizado() {
		return flagSincronizado;
	}

	public void setFlagSincronizado(String flagSincronizado) {
		this.flagSincronizado = flagSincronizado;
	}

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idTanqueAccesorio != null ? idTanqueAccesorio.hashCode() : 0);
        return hash;
    }

	@Override
    public boolean equals(Object object) {
        if (!(object instanceof PghTanqueAccesorioTmp)) {
            return false;
        }
        PghTanqueAccesorioTmp other = (PghTanqueAccesorioTmp) object;
        if ((this.idTanqueAccesorio == null && other.idTanqueAccesorio != null)
                || (this.idTanqueAccesorio != null && !this.idTanqueAccesorio
                .equals(other.idTanqueAccesorio))) {
            return false;
        }
        return true;
    }

}
