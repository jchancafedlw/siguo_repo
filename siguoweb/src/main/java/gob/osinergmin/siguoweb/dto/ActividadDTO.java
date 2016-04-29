package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.util.Date;

public class ActividadDTO implements Serializable {

    private static final long serialVersionUID = 8169977907484347772L;
    private String codigo;
    private Long idActividad;    
    private Integer nivel;
    private String nombre;
    private String activo;
    private String esMayor;
    
    //Dioses
    private String estado;
    private Long idActividadPadre;   
    
    public Long getIdActividad() {
	return idActividad;
    }

    public void setIdActividad(Long idActividad) {
	this.idActividad = idActividad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCodigo() {
	return codigo;
    }

    public void setCodigo(String codigo) {
	this.codigo = codigo;
    }

    public Integer getNivel() {
	return nivel;
    }

    public void setNivel(Integer nivel) {
	this.nivel = nivel;
    }

    public String getNombre() {
	return nombre;
    }

    public void setNombre(String nombre) {
	this.nombre = nombre;
    }

    public String getActivo() {
	return activo;
    }

    public void setActivo(String activo) {
	this.activo = activo;
    }

    public String getEsMayor() {
	return esMayor;
    }
       
    public void setEsMayor(String esMayor) {
	this.esMayor = esMayor;
    }
    
    public String getDescripcionEsMayor() {
	String mayor = "NO";
	if(esMayor.equals("1"))
	    mayor = "SI";
	else if(esMayor.equals("2"))
	    mayor = " NA";
	return mayor;
    }

    public Long getIdActividadPadre() {
	return idActividadPadre;
    }

    public void setIdActividadPadre(Long idActividadPadre) {
	this.idActividadPadre = idActividadPadre;
    }
}
