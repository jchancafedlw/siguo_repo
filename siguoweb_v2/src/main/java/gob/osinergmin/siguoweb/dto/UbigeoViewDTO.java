package gob.osinergmin.siguoweb.dto;

/**
 * Clase de dominio.
 * @author Erick Ortiz
 * @version 1.0
 */
public class UbigeoViewDTO {
	private String nombre;
	private String estado;
	private String idDepartamento;
	private String idProvincia;
	private String idDistrito;
	
	public UbigeoViewDTO(){		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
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
		
}
