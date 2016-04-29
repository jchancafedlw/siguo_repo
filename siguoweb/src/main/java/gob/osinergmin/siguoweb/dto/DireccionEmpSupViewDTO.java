package gob.osinergmin.siguoweb.dto;

/**
 * Clase de dominio.
 * @author Erick Ortiz
 * @version 1.0
 */
public class DireccionEmpSupViewDTO extends DireccionViewDTO {
    
    private Long idEmpresaSupervisada;
    
    private Long numTrazabilidad;

    public Long getIdEmpresaSupervisada() {
    	return idEmpresaSupervisada;
    }

    public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
    	this.idEmpresaSupervisada = idEmpresaSupervisada;
    }

    public Long getNumTrazabilidad() {
        return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
        this.numTrazabilidad = numTrazabilidad;
    }
    
}
