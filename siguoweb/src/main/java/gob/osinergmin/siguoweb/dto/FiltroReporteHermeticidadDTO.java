package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
 * Filtro de búsqueda para los Reportes RF-03 y RF-04.
 */
public class FiltroReporteHermeticidadDTO {

    /** ID del departamento seleccionado en el combo (MDI_UBIGEO.ID_DEPARTAMENTO). Null = todos. */
    private String idDepartamento;

    /** Fecha inicio del rango de consulta (FECHA_EMISION del RH para RF-03,
     *  FECHA_INICIO de la prueba para RF-04). */
    private Date fechaInicio;

    /** Fecha fin del rango de consulta. */
    private Date fechaFin;

    // --- getters / setters ---

    public String getIdDepartamento() { return idDepartamento; }
    public void setIdDepartamento(String idDepartamento) { this.idDepartamento = idDepartamento; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
}
