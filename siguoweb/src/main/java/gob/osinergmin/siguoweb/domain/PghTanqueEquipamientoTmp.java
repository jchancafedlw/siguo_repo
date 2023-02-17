package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "PGH_TT_TANQUE_EQUIP")

@NamedQueries({
	@NamedQuery(name = "PghTanqueEquipamientoTmp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghTanqueEquipamientoTmp p "),
	@NamedQuery(name = "PghTanqueEquipamientoTmp.findUltimoByIdTanqueEquipamiento", query = "select p from PghTanqueEquipamientoTmp p where p.idTanqueEquipamiento = :idTanqueEquipamiento and p.flagUltimaVersion = :flagUltimaVersion"),
})

public class PghTanqueEquipamientoTmp extends GenericoDomain implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ITEM", nullable = false)
    private Long idItem;
    
    @Column(name = "ID_TANQUE_EQUIP")
    private Long idTanqueEquipamiento;
    
    @Column(name = "ID_TANQUE_GNL_TEMP")
    private Long idTanqueGnlTemp;
    
    @Column(name = "ID_TANQUE_GLP_PE_TEMP")
    private Long idTanqueGlpPlantaEnvasadoraTemp;
    
    @Column(name = "ID_TANQUE_GLP_UT_TEMP")
    private Long idTanqueGlpUnidadTransporteTemp;
    
    @Column(name = "ID_TANQUE_GLP_CD_TEMP")
    private Long idTanqueGlpConsumidorDirectoTemp;
        
    @Column(name = "ID_EQUIPAMIENTO")
    private Long idEquipamiento;
    
    @Column(name = "TI_EQUIPAMIENTO")
    private String tipoEquipamiento;

    @Column(name = "NU_EQUIPAMIENTO")
    private Integer numeroEquipamiento;

    @Column(name = "COMBINACION_VALVULA")
    private String combinacionValvula;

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

	public Long getIdTanqueEquipamiento() {
		return idTanqueEquipamiento;
	}

	public void setIdTanqueEquipamiento(Long idTanqueEquipamiento) {
		this.idTanqueEquipamiento = idTanqueEquipamiento;
	}

	public Long getIdTanqueGnlTemp() {
		return idTanqueGnlTemp;
	}

	public void setIdTanqueGnlTemp(Long idTanqueGnlTemp) {
		this.idTanqueGnlTemp = idTanqueGnlTemp;
	}

	public Long getIdTanqueGlpPlantaEnvasadoraTemp() {
		return idTanqueGlpPlantaEnvasadoraTemp;
	}

	public void setIdTanqueGlpPlantaEnvasadoraTemp(
			Long idTanqueGlpPlantaEnvasadoraTemp) {
		this.idTanqueGlpPlantaEnvasadoraTemp = idTanqueGlpPlantaEnvasadoraTemp;
	}

	public Long getIdTanqueGlpUnidadTransporteTemp() {
		return idTanqueGlpUnidadTransporteTemp;
	}

	public void setIdTanqueGlpUnidadTransporteTemp(
			Long idTanqueGlpUnidadTransporteTemp) {
		this.idTanqueGlpUnidadTransporteTemp = idTanqueGlpUnidadTransporteTemp;
	}

	public Long getIdTanqueGlpConsumidorDirectoTemp() {
		return idTanqueGlpConsumidorDirectoTemp;
	}

	public void setIdTanqueGlpConsumidorDirectoTemp(
			Long idTanqueGlpConsumidorDirectoTemp) {
		this.idTanqueGlpConsumidorDirectoTemp = idTanqueGlpConsumidorDirectoTemp;
	}

	public Long getIdEquipamiento() {
		return idEquipamiento;
	}

	public void setIdEquipamiento(Long idEquipamiento) {
		this.idEquipamiento = idEquipamiento;
	}

	public String getTipoEquipamiento() {
		return tipoEquipamiento;
	}

	public void setTipoEquipamiento(String tipoEquipamiento) {
		this.tipoEquipamiento = tipoEquipamiento;
	}

	public Integer getNumeroEquipamiento() {
		return numeroEquipamiento;
	}

	public void setNumeroEquipamiento(Integer numeroEquipamiento) {
		this.numeroEquipamiento = numeroEquipamiento;
	}

	public String getCombinacionValvula() {
		return combinacionValvula;
	}

	public void setCombinacionValvula(String combinacionValvula) {
		this.combinacionValvula = combinacionValvula;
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
        hash += (idItem != null ? idItem.hashCode() : 0);
        return hash;
    }

	@Override
    public boolean equals(Object object) {
        if (!(object instanceof PghTanqueEquipamientoTmp)) {
            return false;
        }
        PghTanqueEquipamientoTmp other = (PghTanqueEquipamientoTmp) object;
        if ((this.idItem == null && other.idItem != null)
                || (this.idItem != null && !this.idItem
                .equals(other.idItem))) {
            return false;
        }
        return true;
    }

}
