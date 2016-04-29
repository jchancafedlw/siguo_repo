package gob.osinergmin.siguoweb.dto;
import java.util.Date;

/**
 * Clase de dominio web
 * @author eortiz
 *
 */
public class PlacaViewDTO {
	private Long idPlaca;
	private String nombre;
	private String numeroPlaca;
	private Long idUnidadSupervisada;
	private String estado;
	private Date fechaRegistro;
	private String principal;	
	private MaestroColumnaViewDTO tipoPlaca = new MaestroColumnaViewDTO();
		
	private Integer index;		
	
	private Long numTrazabilidad;
	private Date fechaCreacion;
	private String usuarioCreacion;

	public PlacaViewDTO(){		
	}
	
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}
	
	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}
	
	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public Long getIdPlaca() {
		return idPlaca;
	}

	public void setIdPlaca(Long idPlaca) {
		this.idPlaca = idPlaca;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNumeroPlaca() {
		return numeroPlaca;
	}

	public void setNumeroPlaca(String numeroPlaca) {
		this.numeroPlaca = numeroPlaca;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MaestroColumnaViewDTO getTipoPlaca() {
		return tipoPlaca;
	}

	public void setTipoPlaca(MaestroColumnaViewDTO tipoPlaca) {
		this.tipoPlaca = tipoPlaca;
	}
		
//	public String getFechaRegistroAsString() {
////		return fechaRegistroAsString;
//		String retorno = "";
//		if(fechaRegistro!=null){	
//			retorno = new SimpleDateFormat("dd/MM/yyyy").format(fechaRegistro);
//		}
//		return retorno;
//	}

	public void setFechaRegistroAsString(String fechaRegistroAsString) {
//		this.fechaRegistroAsString = fechaRegistroAsString;
	}

	public Long getNumTrazabilidad() {
	    return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
	    this.numTrazabilidad = numTrazabilidad;
	}

	public Date getFechaCreacion() {
	    return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
	    this.fechaCreacion = fechaCreacion;
	}

	public String getUsuarioCreacion() {
	    return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
	    this.usuarioCreacion = usuarioCreacion;
	}
	
}
