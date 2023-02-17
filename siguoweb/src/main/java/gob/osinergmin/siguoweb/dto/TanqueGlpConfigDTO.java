package gob.osinergmin.siguoweb.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;

public class TanqueGlpConfigDTO {
	private String idConfig;
	private Long idTipoEquipamiento;
	private String tipoEquipamiento;
	private String codigoTipoEquipamiento;
	private boolean flagMultiple;
	private int maximoAccesoriosPermitidos;
	private boolean flagCombinaciones;
	private TanqueEquipamientoDTO equipamientoValue;
	private Map<String, Object> combinaciones;
	private List<TanqueGlpAccesorioConfigDTO> accesoriosConfig = new ArrayList<TanqueGlpAccesorioConfigDTO>();
	
	public String getIdConfig() {
		return idConfig;
	}
	public void setIdConfig(String idConfig) {
		this.idConfig = idConfig;
	}
	public boolean isFlagMultiple() {
		return flagMultiple;
	}
	public void setFlagMultiple(boolean flagMultiple) {
		this.flagMultiple = flagMultiple;
	}
	public boolean isFlagCombinaciones() {
		return flagCombinaciones;
	}
	public void setFlagCombinaciones(boolean flagCombinaciones) {
		this.flagCombinaciones = flagCombinaciones;
	}
	public Map<String, Object> getCombinaciones() {
		return combinaciones;
	}
	public void setCombinaciones(Map<String, Object> combinaciones) {
		this.combinaciones = combinaciones;
	}
	public List<TanqueGlpAccesorioConfigDTO> getAccesoriosConfig() {
		return accesoriosConfig;
	}
	public void setAccesoriosConfig(List<TanqueGlpAccesorioConfigDTO> accesoriosConfig) {
		this.accesoriosConfig = accesoriosConfig;
	}
	public void addAccesorioConfig(TanqueGlpAccesorioConfigDTO config){
		this.accesoriosConfig.add(config);
	}
	public Long getIdTipoEquipamiento() {
		return idTipoEquipamiento;
	}
	public void setIdTipoEquipamiento(Long idTipoEquipamiento) {
		this.idTipoEquipamiento = idTipoEquipamiento;
	}
	public String getTipoEquipamiento() {
		return tipoEquipamiento;
	}
	public void setTipoEquipamiento(String tipoEquipamiento) {
		this.tipoEquipamiento = tipoEquipamiento;
	}
	public String getCodigoTipoEquipamiento() {
		return codigoTipoEquipamiento;
	}
	public void setCodigoTipoEquipamiento(String codigoTipoEquipamiento) {
		this.codigoTipoEquipamiento = codigoTipoEquipamiento;
	}
	public int getMaximoAccesoriosPermitidos() {
		return maximoAccesoriosPermitidos;
	}
	public TanqueEquipamientoDTO getEquipamientoValue() {
		return equipamientoValue;
	}
	public void setEquipamientoValue(TanqueEquipamientoDTO equipamientoValue) {
		this.equipamientoValue = equipamientoValue;
	}
	public void setMaximoAccesoriosPermitidos(int maximoAccesoriosPermitidos) {
		this.maximoAccesoriosPermitidos = maximoAccesoriosPermitidos;
	}
	
	public boolean isNumeroSerieRequerido() {
		boolean result = false;
		
		for( TanqueGlpAccesorioConfigDTO a: this.accesoriosConfig ){
			if( a.isNumeroSerieRequerido() ){
				result = true;
			}
		}
		return result;
	}
	
	public boolean isMesAnioRequerido() {
		boolean result = false;
		
		for( TanqueGlpAccesorioConfigDTO a: this.accesoriosConfig ){
			if( a.isMesAnioRequerido() ){
				result = true;
			}
		}
		return result;
	}
	
	public boolean isAdjuntoRequerido() {
		boolean result = false;
		
		for( TanqueGlpAccesorioConfigDTO a: this.accesoriosConfig ){
			if( a.isAdjuntoRequerido() ){
				result = true;
			}
		}
		return result;
	}
	
	public TanqueGlpConfigDTO copy(){
		TanqueGlpConfigDTO result = new TanqueGlpConfigDTO();
		result.setIdConfig(idConfig);
		result.setIdTipoEquipamiento(idTipoEquipamiento);
		result.setTipoEquipamiento(tipoEquipamiento);
		result.setCodigoTipoEquipamiento(codigoTipoEquipamiento);
		result.setFlagMultiple(flagMultiple);
		result.setMaximoAccesoriosPermitidos(maximoAccesoriosPermitidos);
		result.setFlagCombinaciones(flagCombinaciones);
		result.setCombinaciones(combinaciones);
		
		for( TanqueGlpAccesorioConfigDTO s: accesoriosConfig ){
			TanqueGlpAccesorioConfigDTO ns = new TanqueGlpAccesorioConfigDTO();
			BeanUtils.copyProperties(s, ns);
			result.addAccesorioConfig(ns);
		}
		return result;
	}
}
