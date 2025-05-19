package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

public class ModuloSeccionDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idModulo;
    private Long idSeccion;
    private String descripcionModulo;
    private String descripcionSeccion;
    private Integer estado;
    private Long idRow; 

    public ModuloSeccionDTO() {}

    public ModuloSeccionDTO(Long idRow, Long idModulo, Long idSeccion, String descripcionModulo, String descripcionSeccion, Integer estado) {
        this.idRow = idRow;
        this.idModulo = idModulo;
        this.idSeccion = idSeccion;
        this.descripcionModulo = descripcionModulo;
        this.descripcionSeccion = descripcionSeccion;
        this.estado = estado;
    }

    public Long getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(Long idModulo) {
        this.idModulo = idModulo;
    }

    public Long getIdSeccion() {
        return idSeccion;
    }

    public void setIdSeccion(Long idSeccion) {
        this.idSeccion = idSeccion;
    }

    public String getDescripcionModulo() {
        return descripcionModulo;
    }

    public void setDescripcionModulo(String descripcionModulo) {
        this.descripcionModulo = descripcionModulo;
    }

    public String getDescripcionSeccion() {
        return descripcionSeccion;
    }

    public void setDescripcionSeccion(String descripcionSeccion) {
        this.descripcionSeccion = descripcionSeccion;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public Long getIdRow() {
        return idRow;
    }

    public void setIdRow(Long idRow) {
        this.idRow = idRow;
    }
}
