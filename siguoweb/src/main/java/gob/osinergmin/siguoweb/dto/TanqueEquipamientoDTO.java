package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.util.List;

public class TanqueEquipamientoDTO extends GenericDTO implements Serializable{

	private static final long serialVersionUID = 1L;
    private Long idTanqueEquipamiento;
    private Long idTanqueGnl;
    private Long idTanqueGlpPlantaEnvasadora;
    private Long idTanqueGlpUnidadTransporte;
    private Long idTanqueGlpConsumidorDirecto;
    private Long idEquipamiento;
    private String equipamiento;
    private String codigoEquipamiento;
    private String combinacionValvula;
    private Integer numeroEquipamiento;
    private String tipoEquipamiento;
    private String estadoRegistro;
    private List<TanqueAccesorioDTO> accesorios;
    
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
	public Long getIdEquipamiento() {
		return idEquipamiento;
	}
	public void setIdEquipamiento(Long idEquipamiento) {
		this.idEquipamiento = idEquipamiento;
	}
	public Integer getNumeroEquipamiento() {
		return numeroEquipamiento;
	}
	public void setNumeroEquipamiento(Integer numeroEquipamiento) {
		this.numeroEquipamiento = numeroEquipamiento;
	}
	public String getTipoEquipamiento() {
		return tipoEquipamiento;
	}
	public void setTipoEquipamiento(String tipoEquipamiento) {
		this.tipoEquipamiento = tipoEquipamiento;
	}
	public String getCodigoEquipamiento() {
		return codigoEquipamiento;
	}
	public void setCodigoEquipamiento(String codigoEquipamiento) {
		this.codigoEquipamiento = codigoEquipamiento;
	}
	public String getEstadoRegistro() {
		return estadoRegistro;
	}
	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}
	public String getEquipamiento() {
		return equipamiento;
	}
	public void setEquipamiento(String equipamiento) {
		this.equipamiento = equipamiento;
	}
	public String getCombinacionValvula() {
		return combinacionValvula;
	}
	public void setCombinacionValvula(String combinacionValvula) {
		this.combinacionValvula = combinacionValvula;
	}
	public List<TanqueAccesorioDTO> getAccesorios() {
		return accesorios;
	}
	public void setAccesorios(List<TanqueAccesorioDTO> accesorios) {
		this.accesorios = accesorios;
	}
	
}
