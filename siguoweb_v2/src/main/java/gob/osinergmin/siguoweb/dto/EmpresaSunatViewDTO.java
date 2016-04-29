package gob.osinergmin.siguoweb.dto;

/**
 * Dto para resumen de empresa desde sunat
 * @author eortiz
 *
 */
public class EmpresaSunatViewDTO {
	private String nroRUC;
	private String tipoContribuyente;
	private String nombreCompletoRazonSocial;
	private String fechaInscripcion;
	private String fechaInicioActividades;
	private String condicionContribuyente;
	private String direccionDomicilioFiscal;
	
	public EmpresaSunatViewDTO(){		
	}

	public String getNroRUC() {
		return nroRUC;
	}

	public void setNroRUC(String nroRUC) {
		this.nroRUC = nroRUC;
	}

	public String getTipoContribuyente() {
		return tipoContribuyente;
	}

	public void setTipoContribuyente(String tipoContribuyente) {
		this.tipoContribuyente = tipoContribuyente;
	}

	public String getNombreCompletoRazonSocial() {
		return nombreCompletoRazonSocial;
	}

	public void setNombreCompletoRazonSocial(String nombreCompletoRazonSocial) {
		this.nombreCompletoRazonSocial = nombreCompletoRazonSocial;
	}

	public String getFechaInscripcion() {
		return fechaInscripcion;
	}

	public void setFechaInscripcion(String fechaInscripcion) {
		this.fechaInscripcion = fechaInscripcion;
	}

	public String getFechaInicioActividades() {
		return fechaInicioActividades;
	}

	public void setFechaInicioActividades(String fechaInicioActividades) {
		this.fechaInicioActividades = fechaInicioActividades;
	}

	public String getCondicionContribuyente() {
		return condicionContribuyente;
	}

	public void setCondicionContribuyente(String condicionContribuyente) {
		this.condicionContribuyente = condicionContribuyente;
	}

	public String getDireccionDomicilioFiscal() {
		return direccionDomicilioFiscal;
	}

	public void setDireccionDomicilioFiscal(String direccionDomicilioFiscal) {
		this.direccionDomicilioFiscal = direccionDomicilioFiscal;
	}		
}
