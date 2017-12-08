package gob.osinergmin.siguoweb.dto;

public class ActividadViewDTO {    
    private Long idActividad;
    private Long idActividadPadre;
    private String codigo;
    private Integer nivel;
    private String nombre;
    private String activo;    
    private String esMayor;
   
    //Dioses
    private String estado;
    
    // REQF-001 - BITMINDS - Inicio
    private String nombreActividadPadre;
    // REQF-001 - BITMINDS - Fin
    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Long getIdActividad() {
	return idActividad;
    }

    public void setIdActividad(Long idActividad) {
	this.idActividad = idActividad;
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

    public Long getIdActividadPadre() {
	return idActividadPadre;
    }

    public void setIdActividadPadre(Long idActividadPadre) {
	this.idActividadPadre = idActividadPadre;
    }
    
    // REQF-001 - BITMINDS - Inicio
	public String getNombreActividadPadre() {
		return nombreActividadPadre;
	}

	public void setNombreActividadPadre(String nombreActividadPadre) {
		this.nombreActividadPadre = nombreActividadPadre;
	}
	// REQF-001 - BITMINDS - Fin
}
