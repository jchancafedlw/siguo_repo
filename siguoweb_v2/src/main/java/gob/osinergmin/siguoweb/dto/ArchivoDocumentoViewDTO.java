package gob.osinergmin.siguoweb.dto;
import java.util.Date;

/**
 * Clase para archivos de documentos
 * @author eortiz
 *
 */
public class ArchivoDocumentoViewDTO {
	private Integer idArchivo;
	private Date fechaCreacion;
	private String nombre;
	private String rutaAlfresco;
	private String rutaDescarga;
	
	public ArchivoDocumentoViewDTO(){		
	}

	public Integer getIdArchivo() {
		return idArchivo;
	}

	public void setIdArchivo(Integer idArchivo) {
		this.idArchivo = idArchivo;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRutaAlfresco() {
		return rutaAlfresco;
	}

	public void setRutaAlfresco(String rutaAlfresco) {
		this.rutaAlfresco = rutaAlfresco;
	}

	public String getRutaDescarga() {
		return rutaDescarga;
	}

	public void setRutaDescarga(String rutaDescarga) {
		this.rutaDescarga = rutaDescarga;
	}			
}
