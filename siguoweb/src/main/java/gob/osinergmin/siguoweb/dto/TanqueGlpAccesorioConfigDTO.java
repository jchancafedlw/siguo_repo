package gob.osinergmin.siguoweb.dto;

public class TanqueGlpAccesorioConfigDTO {
	private String idConfig;
	private Long idAccesorio;
	private String accesorio;
	private boolean numeroSerieRequerido;
	private boolean mesAnioRequerido;
	private boolean adjuntoRequerido;
	private TanqueAccesorioDTO accesorioValue;
	
	public String getIdConfig() {
		return idConfig;
	}
	public void setIdConfig(String idConfig) {
		this.idConfig = idConfig;
	}
	public boolean isNumeroSerieRequerido() {
		return numeroSerieRequerido;
	}
	public void setNumeroSerieRequerido(boolean numeroSerieRequerido) {
		this.numeroSerieRequerido = numeroSerieRequerido;
	}
	public boolean isMesAnioRequerido() {
		return mesAnioRequerido;
	}
	public void setMesAnioRequerido(boolean mesAnioRequerido) {
		this.mesAnioRequerido = mesAnioRequerido;
	}
	public boolean isAdjuntoRequerido() {
		return adjuntoRequerido;
	}
	public void setAdjuntoRequerido(boolean adjuntoRequerido) {
		this.adjuntoRequerido = adjuntoRequerido;
	}
	public String getAccesorio() {
		return accesorio;
	}
	public void setAccesorio(String accesorio) {
		this.accesorio = accesorio;
	}
	public Long getIdAccesorio() {
		return idAccesorio;
	}
	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}
	public TanqueAccesorioDTO getAccesorioValue() {
		return accesorioValue;
	}
	public void setAccesorioValue(TanqueAccesorioDTO accesorioValue) {
		this.accesorioValue = accesorioValue;
	}
	
}
