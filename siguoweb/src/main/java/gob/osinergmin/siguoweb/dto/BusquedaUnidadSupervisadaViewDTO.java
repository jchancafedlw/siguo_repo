package gob.osinergmin.siguoweb.dto;
public class BusquedaUnidadSupervisadaViewDTO {
    
    private String codigoOsinergmin;   
    private String razonSocial;
    private String direccion;
    private String nroRegistroHidrocarburo; 
    private String nroPlaca;
    private String actividad;       
    private Long idUnidadSupervisada;
    private String nombreUnidad;
    /* OSINE_SFS-598 - RSIS 04 - Inicio */
    private Long idActividad; 
    private String ruc;
    private DireccionUnidadSupervisadaViewDTO direccionUnidadsupervisada;  
        
    
    public DireccionUnidadSupervisadaViewDTO getDireccionUnidadsupervisada() {
		return direccionUnidadsupervisada;
	}
	public void setDireccionUnidadsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadsupervisada) {
		this.direccionUnidadsupervisada = direccionUnidadsupervisada;
	}
	public Long getIdActividad() {
		return idActividad;
	}
	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	/* OSINE_SFS-598 - RSIS 04 - Fin */
	
	public String getCodigoOsinergmin() {
        return codigoOsinergmin;
    }
    public void setCodigoOsinergmin(String codigoOsinergmin) {
        this.codigoOsinergmin = codigoOsinergmin;
    }
    public String getRazonSocial() {
        return razonSocial;
    }
    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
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
    public String getNroPlaca() {
        return nroPlaca;
    }
    public void setNroPlaca(String nroPlaca) {
        this.nroPlaca = nroPlaca;
    }
    public String getActividad() {
        return actividad;
    }
    public void setActividad(String actividad) {
        this.actividad = actividad;
    }
    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }
    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }
    public String getNombreUnidad() {
        return nombreUnidad;
    }
    public void setNombreUnidad(String nombreUnidad) {
        this.nombreUnidad = nombreUnidad;
    }
}
