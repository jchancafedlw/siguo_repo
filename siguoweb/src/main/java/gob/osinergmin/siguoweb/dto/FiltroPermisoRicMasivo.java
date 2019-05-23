package gob.osinergmin.siguoweb.dto;

public class FiltroPermisoRicMasivo {

	private String razonSocial;
	private Long idUnidadSupervisada;
	private String estado;
	private Integer startIndex; 
    private Integer resultsNumber;
    
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public Integer getStartIndex() {
		return startIndex;
	}
	public void setStartIndex(Integer startIndex) {
		this.startIndex = startIndex;
	}
	public Integer getResultsNumber() {
		return resultsNumber;
	}
	public void setResultsNumber(Integer resultsNumber) {
		this.resultsNumber = resultsNumber;
	}	
	
}
