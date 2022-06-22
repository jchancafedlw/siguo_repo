package gob.osinergmin.siguoweb.dto;

public class FiltroInspMantLimpDTO {
	
    private Long idUnidadSupervisada;   
    private String codigoOsinergmin;
    private String nroRegistroHidrocarburo;
    private String actividad;
    private String actividadPadre;
    private String direccion;
    private String ruc;
    private String nombreUnidad;
    private String estado;
    private String distrito;
    private String provincia;
    private String departamento;
    private String tipoPrueba;
    
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	public String getCodigoOsinergmin() {
		return codigoOsinergmin;
	}
	public void setCodigoOsinergmin(String codigoOsinergmin) {
		this.codigoOsinergmin = codigoOsinergmin;
	}
	
	public String getNroRegistroHidrocarburo() {
		return nroRegistroHidrocarburo;
	}
	public void setNroRegistroHidrocarburo(String nroRegistroHidrocarburo) {
		this.nroRegistroHidrocarburo = nroRegistroHidrocarburo;
	}
	public String getActividad() {
		return actividad;
	}
	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	
	public String getActividadPadre() {
		return actividadPadre;
	}
	public void setActividadPadre(String actividadPadre) {
		this.actividadPadre = actividadPadre;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccionOperativa) {
		this.direccion = direccionOperativa;
	}
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	
	public String getNombreUnidad() {
		return nombreUnidad;
	}
	public void setNombreUnidad(String nombreUnidad) {
		this.nombreUnidad = nombreUnidad;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getDistrito() {
		return distrito;
	}
	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}
	public String getProvincia() {
		return provincia;
	}
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}
	public String getDepartamento() {
		return departamento;
	}
	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}
	public String getTipoPrueba() {
		return tipoPrueba;
	}
	public void setTipoPrueba(String tipoPrueba) {
		this.tipoPrueba = tipoPrueba;
	}
       
	public String getString() {
		return "[idUnidadSupervisada="
				+ idUnidadSupervisada + ", codigoOsinergmin="
				+ codigoOsinergmin + ", nroRegistroHidrocarburo="
				+ nroRegistroHidrocarburo + ", actividad=" + actividad
				+ ", actividadPadre=" + actividadPadre + ", direccion="
				+ direccion + ", ruc=" + ruc + ", nombreUnidad=" + nombreUnidad
				+ ", estado=" + estado + ", distrito=" + distrito
				+ ", provincia=" + provincia + ", departamento=" + departamento
				+ ", tipoPrueba=" + tipoPrueba + "]";
	}
     
	
}
