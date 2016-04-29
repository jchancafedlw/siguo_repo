package gob.osinergmin.siguoweb.dto;

/**
 * Clase que representa el usuario de sesion
 * 
 * @author eortiz
 * 
 */
public class UsuarioViewDTO {

	private String codigo;
	private String terminal;

	public UsuarioViewDTO() {
		super();
	}

	public UsuarioViewDTO(String codigo, String terminal) {
		super();
		this.codigo = codigo;
		this.terminal = terminal;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getTerminal() {
		return terminal;
	}

	public void setTerminal(String terminal) {
		this.terminal = terminal;
	}

}

