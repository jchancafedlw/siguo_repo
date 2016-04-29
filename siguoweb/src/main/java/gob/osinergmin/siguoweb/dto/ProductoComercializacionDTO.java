package gob.osinergmin.siguoweb.dto;

import java.math.BigInteger;
import java.util.Date;

public class ProductoComercializacionDTO {

    private Integer index;
    private Long idUnidadSupervisada;
    private BigInteger capacidadTotal;
    private Date fechaCreacion;
    private String usuarioCreacion;

    private String nombreProductos;
    private String descripcionCapacidadTotalUnidadMedida;
    
    private Long numTrazabilidad;    

    public Long getNumTrazabilidad() {
		return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
		this.numTrazabilidad = numTrazabilidad;
	}
    
    public String getDescripcionCapacidadTotalUnidadMedida() {
	String descripcion = "";
	if(capacidadTotal != null){
	    descripcion = capacidadTotal + " KG"; 
	}
        return descripcion;
    }

    public void setDescripcionCapacidadTotalUnidadMedida(String descripcionCapacidadTotalUnidadMedida) {
        this.descripcionCapacidadTotalUnidadMedida = descripcionCapacidadTotalUnidadMedida;
    }

    public Integer getIndex() {
	return index;
    }

    public void setIndex(Integer index) {
	this.index = index;
    }

    public BigInteger getCapacidadTotal() {
	return capacidadTotal;
    }

    public void setCapacidadTotal(BigInteger capacidadTotal) {
	this.capacidadTotal = capacidadTotal;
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

    public String getNombreProductos() {
	return nombreProductos;
    }

    public void setNombreProductos(String nombreProductos) {
	this.nombreProductos = nombreProductos;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

}
