package gob.osinergmin.siguoweb.dto;

/**
 * Clase de dominio.
 * @author Erick Ortiz
 * @version 1.0
 */
public class PuntoViewDTO {
	private Long idPunto;
	private String coordenadaX;
	private String coordenadaY;
	private String estado;
	private Long idCoordenada;
	private Integer indexDireccion;
		
	public PuntoViewDTO(){		
	}
	
	public Integer getIndexDireccion() {
		return indexDireccion;
	}

	public void setIndexDireccion(Integer indexDireccion) {
		this.indexDireccion = indexDireccion;
	}

	public Long getIdPunto() {
		return idPunto;
	}

	public void setIdPunto(Long idPunto) {
		this.idPunto = idPunto;
	}

	public String getCoordenadaX() {
		return coordenadaX;
	}

	public void setCoordenadaX(String coordenadaX) {
		this.coordenadaX = coordenadaX;
	}

	public String getCoordenadaY() {
		return coordenadaY;
	}

	public void setCoordenadaY(String coordenadaY) {
		this.coordenadaY = coordenadaY;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getIdCoordenada() {
		return idCoordenada;
	}

	public void setIdCoordenada(Long idCoordenada) {
		this.idCoordenada = idCoordenada;
	}
		
}

