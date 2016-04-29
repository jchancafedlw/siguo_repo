package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

public class ActividadConfiguracionDTO implements Serializable {

    private static final long serialVersionUID = 8169977907484347772L;

    private Long idActividad;
    private boolean tieneDireccion;
    private String nameTipoDireccion;
    private boolean guardarDireccion;
    private String tipoActividad;
    
    public String getTipoActividad() {
        return tipoActividad;
    }

    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }

    public Long getIdActividad() {
	return idActividad;
    }

    public void setIdActividad(Long idActividad) {
	this.idActividad = idActividad;
    }

    public boolean getTieneDireccion() {
	return tieneDireccion;
    }

    public void setTieneDireccion(boolean tieneDireccion) {
	this.tieneDireccion = tieneDireccion;
    }

    public String getNameTipoDireccion() {
	return nameTipoDireccion;
    }

    public void setNameTipoDireccion(String nameTipoDireccion) {
	this.nameTipoDireccion = nameTipoDireccion;
    }

    public boolean getGuardarDireccion() {
	return guardarDireccion;
    }

    public void setGuardarDireccion(boolean guardarDireccion) {
	this.guardarDireccion = guardarDireccion;
    }

}
