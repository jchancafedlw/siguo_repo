package gob.osinergmin.siguoweb.dto;

/**
 * Clase dominio vista
 * @author eortiz
 *
 */
public class ModuloXActividadViewDTO {

	private Long idActividad;
	private Long idModulo;
	private String descripcion;
	private String descripcionModulo;
	private String rutaModulo;
	private Long ordenCreacion;
	private Long ordenEdicion;
	private Long ordenDetalle;		
	private String trazabilidad;
	private Long orden;	

	public ModuloXActividadViewDTO(){		
	}
	
	public Long getOrden() {
		return orden;
	}

	public void setOrden(Long orden) {
		this.orden = orden;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public Long getIdModulo() {
		return idModulo;
	}

	public void setIdModulo(Long idModulo) {
		this.idModulo = idModulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcionModulo() {
		return descripcionModulo;
	}

	public void setDescripcionModulo(String descripcionModulo) {
		this.descripcionModulo = descripcionModulo;
	}

	public String getRutaModulo() {
		return rutaModulo;
	}

	public void setRutaModulo(String rutaModulo) {
		this.rutaModulo = rutaModulo;
	}

	public Long getOrdenCreacion() {
		return ordenCreacion;
	}

	public void setOrdenCreacion(Long ordenCreacion) {
		this.ordenCreacion = ordenCreacion;
	}

	public Long getOrdenEdicion() {
		return ordenEdicion;
	}

	public void setOrdenEdicion(Long ordenEdicion) {
		this.ordenEdicion = ordenEdicion;
	}

	public Long getOrdenDetalle() {
		return ordenDetalle;
	}

	public void setOrdenDetalle(Long ordenDetalle) {
		this.ordenDetalle = ordenDetalle;
	}

	public String getTrazabilidad() {
		return trazabilidad;
	}

	public void setTrazabilidad(String trazabilidad) {
		this.trazabilidad = trazabilidad;
	}	

}
