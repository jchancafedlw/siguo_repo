package gob.osinergmin.siguoweb.dto;

/**
 * Clase de Maestro Columna
 * @author eortiz
 *
 */
public class MaestroColumnaViewDTO {

	private Long idMaestroColumna;
	private String codigo;
	private String descripcion;
	private String dominio;
	private String aplicacion;
	private String activo;

	public Long getIdMaestroColumna() {
		return idMaestroColumna;
	}

	public void setIdMaestroColumna(Long idMaestroColumna) {
		this.idMaestroColumna = idMaestroColumna;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDominio() {
		return dominio;
	}

	public void setDominio(String dominio) {
		this.dominio = dominio;
	}

	public String getAplicacion() {
		return aplicacion;
	}

	public void setAplicacion(String aplicacion) {
		this.aplicacion = aplicacion;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

}
