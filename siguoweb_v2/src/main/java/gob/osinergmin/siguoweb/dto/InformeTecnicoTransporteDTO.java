package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class InformeTecnicoTransporteDTO {

    private Long idInformeTecnicoTransporte;
    private String numeroInformeTecnico;
    private Date fechaInformeTecnico;
    private Integer capacidad;
    
    public Date fechaCreacion;
    public String usuarioCreacion;

    private String nombreUnidadMedida;
    private String descripcionCapacidadUnidadMedida;
    
    private Long numTrazabilidad;    

    public Long getNumTrazabilidad() {
		return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
		this.numTrazabilidad = numTrazabilidad;
	}
    

    public String getDescripcionCapacidadUnidadMedida() {
	String descripcion = "";
	if(capacidad != null){
	    descripcion = capacidad+ " "+nombreUnidadMedida; 
	}
        return descripcion;
    }

    public void setDescripcionCapacidadUnidadMedida(String descripcionCapacidadUnidadMedida) {
        this.descripcionCapacidadUnidadMedida = descripcionCapacidadUnidadMedida;
    }

    public Long getIdInformeTecnicoTransporte() {
	return idInformeTecnicoTransporte;
    }

    public void setIdInformeTecnicoTransporte(Long idInformeTecnicoTransporte) {
	this.idInformeTecnicoTransporte = idInformeTecnicoTransporte;
    }

    public String getNumeroInformeTecnico() {
	return numeroInformeTecnico;
    }

    public void setNumeroInformeTecnico(String numeroInformeTecnico) {
	this.numeroInformeTecnico = numeroInformeTecnico;
    }

    public Date getFechaInformeTecnico() {
	return fechaInformeTecnico;
    }

    public void setFechaInformeTecnico(Date fechaInformeTecnico) {
	this.fechaInformeTecnico = fechaInformeTecnico;
    }

    public Integer getCapacidad() {
	return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
	this.capacidad = capacidad;
    }

    public String getNombreUnidadMedida() {
	return nombreUnidadMedida;
    }

    public void setNombreUnidadMedida(String nombreUnidadMedida) {
	this.nombreUnidadMedida = nombreUnidadMedida;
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
