package gob.osinergmin.siguoweb.dto;

public class UnidadSupervisadaVDTO {

    private Long idUnidadSupervisada;
    private String ruc;
    private String nombreUnidad;
    private String codigoOsinergmin;
    private String direccion; 
    private String nroRegistroHidrocarburo;
    private Long idEmpresaSupervisada;
    private String numeroIdentificacion;   
    private String razonSocial;
    private Long idActividad;
    private String activarScopGlp;
    private String codigo; 
    
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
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
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getNroRegistroHidrocarburo() {
		return nroRegistroHidrocarburo;
	}
	public void setNroRegistroHidrocarburo(String nroRegistroHidrocarburo) {
		this.nroRegistroHidrocarburo = nroRegistroHidrocarburo;
	}
	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}
	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}
	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}
	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public String getCodigoOsinergmin() {
		return codigoOsinergmin;
	}
	public void setCodigoOsinergmin(String codigoOsinergmin) {
		this.codigoOsinergmin = codigoOsinergmin;
	}
	public Long getIdActividad() {
		return idActividad;
	}
	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}
	public String getActivarScopGlp() {
		return activarScopGlp;
	}
	public void setActivarScopGlp(String activarScopGlp) {
		this.activarScopGlp = activarScopGlp;
	}  
	
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}  
	
}
