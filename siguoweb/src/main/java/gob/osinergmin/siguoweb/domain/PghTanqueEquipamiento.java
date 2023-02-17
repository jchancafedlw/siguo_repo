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
@Table(name = "PGH_TD_TANQUE_EQUIP")

@NamedQueries({
        @NamedQuery(name = "PghTanqueEquipamiento.findAll", query = "SELECT p FROM PghTanqueEquipamiento p"),
        @NamedQuery(name = "PghTanqueEquipamiento.findByTanqueGnl", query = "SELECT p FROM PghTanqueEquipamiento p WHERE idTanqueGnl = :idTanqueGnl and tipoEquipamiento = :tipoEquipamiento order by idEquipamiento"),
        @NamedQuery(name = "PghTanqueEquipamiento.findByTanqueGlpPlantaEnv", query = "SELECT p FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpPlantaEnvasadora = :idTanqueGlpPlantaEnvasadora and p.estadoRegistro = :estadoRegistro order by idEquipamiento, numeroEquipamiento asc"),
        @NamedQuery(name = "PghTanqueEquipamiento.findByTanqueGlpUnidadTran", query = "SELECT p FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpUnidadTransporte = :idTanqueGlpUnidadTransporte and p.estadoRegistro = :estadoRegistro order by idEquipamiento, numeroEquipamiento asc"),
        @NamedQuery(name = "PghTanqueEquipamiento.findByTanqueGlpConsumidorDir", query = "SELECT p FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpConsumidorDirecto = :idTanqueGlpConsumidorDirecto and p.estadoRegistro = :estadoRegistro order by idEquipamiento, numeroEquipamiento asc"), 
        @NamedQuery(name = "PghTanqueEquipamiento.findByTanqueGlpPlantaEnvAndEquipamiento", query = "SELECT p FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpPlantaEnvasadora = :idTanqueGlpPlantaEnvasadora and p.estadoRegistro = :estadoRegistro and p.idEquipamiento = :idEquipamiento and p.estadoRegistro = :estadoRegistro order by numeroEquipamiento"),   
        @NamedQuery(name = "PghTanqueEquipamiento.getNumeroByTanqueGlpPlantaEnv", query = "SELECT coalesce(max(p.numeroEquipamiento), 0) FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpPlantaEnvasadora = :idTanqueGlpPlantaEnvasadora and p.idEquipamiento = :idEquipamiento and p.estadoRegistro = :estadoRegistro order by idEquipamiento"),
        @NamedQuery(name = "PghTanqueEquipamiento.getNumeroByTanqueGlpUnidadTran", query = "SELECT coalesce(max(p.numeroEquipamiento), 0) FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpUnidadTransporte = :idTanqueGlpUnidadTransporte and p.idEquipamiento = :idEquipamiento and p.estadoRegistro = :estadoRegistro order by idEquipamiento"),    
        @NamedQuery(name = "PghTanqueEquipamiento.getNumeroByTanqueGlpConsumidorDir", query = "SELECT coalesce(max(p.numeroEquipamiento), 0) FROM PghTanqueEquipamiento p WHERE p.idTanqueGlpConsumidorDirecto = :idTanqueGlpConsumidorDirecto and p.idEquipamiento = :idEquipamiento and p.estadoRegistro = :estadoRegistro order by idEquipamiento"),     
        @NamedQuery(name = "PghTanqueEquipamiento.deleteByTanqueGnl", query = "delete from PghTanqueEquipamiento a where a.idTanqueGnl = :idTanqueGnl")
})

public class PghTanqueEquipamiento extends GenericoDomain implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TANQUE_EQUIP", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_SEQ_TANQUE_EQUIP", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idTanqueEquipamiento;
    
    @Column(name = "ID_TANQUE_GNL")
    private Long idTanqueGnl;
    
    @Column(name = "ID_TANQUE_GLP_PE")
    private Long idTanqueGlpPlantaEnvasadora;
      
    @Column(name = "ID_TANQUE_GLP_UT")
    private Long idTanqueGlpUnidadTransporte;
         
    @Column(name = "ID_TANQUE_GLP_CD")
    private Long idTanqueGlpConsumidorDirecto;
        
    @Column(name = "ID_EQUIPAMIENTO")
    private Long idEquipamiento;

    @Column(name = "NU_EQUIPAMIENTO")
    private Integer numeroEquipamiento;
    
    @Column(name = "TI_EQUIPAMIENTO")
    private String tipoEquipamiento;

    @Column(name = "COMBINACION_VALVULA")
    private String combinacionValvula;

    @Column(name = "ES_REGISTRO")
    private String estadoRegistro;
    
	public Long getIdTanqueEquipamiento() {
		return idTanqueEquipamiento;
	}

	public void setIdTanqueEquipamiento(Long idTanqueEquipamiento) {
		this.idTanqueEquipamiento = idTanqueEquipamiento;
	}

	public Long getIdTanqueGnl() {
		return idTanqueGnl;
	}

	public void setIdTanqueGnl(Long idTanqueGnl) {
		this.idTanqueGnl = idTanqueGnl;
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

    public Long getIdTanqueGlpPlantaEnvasadora() {
		return idTanqueGlpPlantaEnvasadora;
	}

	public void setIdTanqueGlpPlantaEnvasadora(Long idTanqueGlpPlantaEnvasadora) {
		this.idTanqueGlpPlantaEnvasadora = idTanqueGlpPlantaEnvasadora;
	}

	public Long getIdTanqueGlpUnidadTransporte() {
		return idTanqueGlpUnidadTransporte;
	}

	public void setIdTanqueGlpUnidadTransporte(Long idTanqueGlpUnidadTransporte) {
		this.idTanqueGlpUnidadTransporte = idTanqueGlpUnidadTransporte;
	}

	public Long getIdTanqueGlpConsumidorDirecto() {
		return idTanqueGlpConsumidorDirecto;
	}

	public void setIdTanqueGlpConsumidorDirecto(Long idTanqueGlpConsumidorDirecto) {
		this.idTanqueGlpConsumidorDirecto = idTanqueGlpConsumidorDirecto;
	}

	public Integer getNumeroEquipamiento() {
		return numeroEquipamiento;
	}

	public void setNumeroEquipamiento(Integer numeroEquipamiento) {
		this.numeroEquipamiento = numeroEquipamiento;
	}

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}

	public String getCombinacionValvula() {
		return combinacionValvula;
	}

	public void setCombinacionValvula(String combinacionValvula) {
		this.combinacionValvula = combinacionValvula;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idTanqueEquipamiento != null ? idTanqueEquipamiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PghTanqueEquipamiento)) {
            return false;
        }
        PghTanqueEquipamiento other = (PghTanqueEquipamiento) object;
        if ((this.idTanqueEquipamiento == null && other.idTanqueEquipamiento != null)
                || (this.idTanqueEquipamiento != null && !this.idTanqueEquipamiento
                .equals(other.idTanqueEquipamiento))) {
            return false;
        }
        return true;
    }

}
