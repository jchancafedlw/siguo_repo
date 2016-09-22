package gob.osinergmin.siguoweb.dto;

public class FiltroUnidadSupervisada {
	
	private String codigoOsinerg;
	private String nroPlaca;
	private String registroHidrocarburos;
	private String razonSocial;
	private String direccionOperativa;
	private String idDepartamento;
	private String idProvincia;
	private String idDistrito;
	private String expediente;
	private String nroITF;
	private String nombreUnidad;
	private Long estadoHidrocarburo;
	private Long actividad;
	private String tipoDoc;
	private String nroDoc;
	private String cadIdUnidadSupervisada;	
	/* OSINE_SFS-480 - RSIS 04 - Inicio */
	private Integer startIndex; 
    private Integer resultsNumber; 
    private String codigosActividad;
    private String ruc; 
    /* OSINE_SFS-480 - RSIS 04 - Fin */
	
	public String getExpediente() {
		return expediente;
	}
	public void setExpediente(String expediente) {
		this.expediente = expediente;
	}
	public String getNroITF() {
		return nroITF;
	}
	public void setNroITF(String nroITF) {
		this.nroITF = nroITF;
	}
	public String getNombreUnidad() {
		return nombreUnidad;
	}
	public void setNombreUnidad(String nombreUnidad) {
		this.nombreUnidad = nombreUnidad;
	}
	public Long getEstadoHidrocarburo() {
		return estadoHidrocarburo;
	}
	public void setEstadoHidrocarburo(Long estadoHidrocarburo) {
		this.estadoHidrocarburo = estadoHidrocarburo;
	}
	public Long getActividad() {
		return actividad;
	}
	public void setActividad(Long actividad) {
		this.actividad = actividad;
	}
	public String getTipoDoc() {
		return tipoDoc;
	}
	public void setTipoDoc(String tipoDoc) {
		this.tipoDoc = tipoDoc;
	}
	public String getNroDoc() {
		return nroDoc;
	}
	public void setNroDoc(String nroDoc) {
		this.nroDoc = nroDoc;
	}
	
	public String getCodigoOsinerg() {
		return codigoOsinerg;
	}
	public void setCodigoOsinerg(String codigoOsinerg) {
		this.codigoOsinerg = codigoOsinerg;
	}
	public String getNroPlaca() {
		return nroPlaca;
	}
	public void setNroPlaca(String nroPlaca) {
		this.nroPlaca = nroPlaca;
	}
	public String getRegistroHidrocarburos() {
		return registroHidrocarburos;
	}
	public void setRegistroHidrocarburos(String registroHidrocarburos) {
		this.registroHidrocarburos = registroHidrocarburos;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public String getDireccionOperativa() {
		return direccionOperativa;
	}
	public void setDireccionOperativa(String direccionOperativa) {
		this.direccionOperativa = direccionOperativa;
	}
	public String getIdDepartamento() {
		return idDepartamento;
	}
	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}
	public String getIdProvincia() {
		return idProvincia;
	}
	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}
	public String getIdDistrito() {
		return idDistrito;
	}
	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}
	
	public String getCadIdUnidadSupervisada() {
		return cadIdUnidadSupervisada;
	}
	public void setCadIdUnidadSupervisada(String cadIdUnidadSupervisada) {
		this.cadIdUnidadSupervisada = cadIdUnidadSupervisada;
	}
	/* OSINE_SFS-480 - RSIS 04 - Inicio */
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
	public String getCodigosActividad() {
		return codigosActividad;
	}
	public void setCodigosActividad(String codigosActividad) {
		this.codigosActividad = codigosActividad;
	}
	/* OSINE_SFS-480 - RSIS 04 - Fin */
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
}
