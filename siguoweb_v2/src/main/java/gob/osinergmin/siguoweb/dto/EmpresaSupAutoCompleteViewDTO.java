package gob.osinergmin.siguoweb.dto;

/**
 * Representa el elemento de autocomplete
 * @author Erick Ortiz
 *
 */
public class EmpresaSupAutoCompleteViewDTO {
	private Long idEmpresaSupervisada;	
	private Long idTipoDocumento;
	private String descTipoDocumento;
	private String numeroDocumento;
	private String nombreCompleto;
	private String label;
	private String value;
	
	public EmpresaSupAutoCompleteViewDTO(){	
	}

	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}

	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}

	public Long getIdTipoDocumento() {
		return idTipoDocumento;
	}

	public void setIdTipoDocumento(Long idTipoDocumento) {
		this.idTipoDocumento = idTipoDocumento;
	}

	public String getDescTipoDocumento() {
		return descTipoDocumento;
	}

	public void setDescTipoDocumento(String descTipoDocumento) {
		this.descTipoDocumento = descTipoDocumento;
	}

	public String getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
		
}
