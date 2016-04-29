package gob.osinergmin.siguoweb.dto;

/**
 * representa una fial de ciiu para autocomplete
 * @author eortiz
 *
 */
public class CIIUViewDTO {
	private Long id;
	private String codigo;
	private String label;
	private String value;
	
	public CIIUViewDTO(){		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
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
