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
