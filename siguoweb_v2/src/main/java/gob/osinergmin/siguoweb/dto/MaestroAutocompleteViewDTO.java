package gob.osinergmin.siguoweb.dto;

/**
 * Autocomplete para maestro columna
 * @author eortiz
 *
 */
public class MaestroAutocompleteViewDTO {
	private Long idMaestroColumna;
	private String label;
	private String value;
	
	public MaestroAutocompleteViewDTO(){		
	}

	public Long getIdMaestroColumna() {
		return idMaestroColumna;
	}

	public void setIdMaestroColumna(Long idMaestroColumna) {
		this.idMaestroColumna = idMaestroColumna;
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
