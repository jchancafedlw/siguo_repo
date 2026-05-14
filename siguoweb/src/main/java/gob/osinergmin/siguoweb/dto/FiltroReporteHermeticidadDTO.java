package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
 * Filtro de búsqueda para los Reportes RF-03 y RF-04.
 */
public class FiltroReporteHermeticidadDTO {

    /** ID del departamento seleccionado en el combo (MDI_UBIGEO.ID_DEPARTAMENTO). Null = todos. */
    private String idDepartamento;

<<<<<<< HEAD
    /** Fecha inicio del rango de consulta (FECHA_EMISION del RH para RF-03,
     *  FECHA_INICIO de la prueba para RF-04). */
    private Date fechaInicio;

    /** Fecha fin del rango de consulta. */
    private Date fechaFin;

=======
    // --- Filtros compartidos RF-04 ---

    /** Fecha inicio del rango de consulta (FECHA_INICIO de la prueba para RF-04). */
    private Date fechaInicio;

    /** Fecha fin del rango de consulta (RF-04). */
    private Date fechaFin;

    // --- Filtros exclusivos RF-03 (REQ-03) ---

    /**
     * Rango "Última ejecución hermeticidad" — desde.
     * Filtra sobre rpr.FECHA_FIN >= fechaUltEjecInicio.
     */
    private Date fechaUltEjecInicio;

    /**
     * Rango "Última ejecución hermeticidad" — hasta.
     * Filtra sobre rpr.FECHA_FIN <= fechaUltEjecFin.
     */
    private Date fechaUltEjecFin;

    /**
     * Si es true, filtra solo registros donde rpr.FECHA_FIN IS NULL.
     * Cuando está activo, se ignora el rango fechaUltEjecInicio/fechaUltEjecFin.
     */
    private boolean soloSinEjecucion;

    /**
     * Rango "Próxima prueba hermeticidad" — desde.
     * Filtra sobre rpr.FECHA_PROXIMA_PRUEBA >= fechaProxInicio.
     */
    private Date fechaProxInicio;

    /**
     * Rango "Próxima prueba hermeticidad" — hasta.
     * Filtra sobre rpr.FECHA_PROXIMA_PRUEBA <= fechaProxFin.
     */
    private Date fechaProxFin;

    /**
     * Si es true, filtra solo registros donde rpr.FECHA_PROXIMA_PRUEBA IS NULL.
     * Cuando está activo, se ignora el rango fechaProxInicio/fechaProxFin.
     */
    private boolean soloSinProxima;

>>>>>>> ac5e893 (siguo-93)
    // --- getters / setters ---

    public String getIdDepartamento() { return idDepartamento; }
    public void setIdDepartamento(String idDepartamento) { this.idDepartamento = idDepartamento; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
<<<<<<< HEAD
=======

    public Date getFechaUltEjecInicio() { return fechaUltEjecInicio; }
    public void setFechaUltEjecInicio(Date fechaUltEjecInicio) { this.fechaUltEjecInicio = fechaUltEjecInicio; }

    public Date getFechaUltEjecFin() { return fechaUltEjecFin; }
    public void setFechaUltEjecFin(Date fechaUltEjecFin) { this.fechaUltEjecFin = fechaUltEjecFin; }

    public boolean isSoloSinEjecucion() { return soloSinEjecucion; }
    public void setSoloSinEjecucion(boolean soloSinEjecucion) { this.soloSinEjecucion = soloSinEjecucion; }

    public Date getFechaProxInicio() { return fechaProxInicio; }
    public void setFechaProxInicio(Date fechaProxInicio) { this.fechaProxInicio = fechaProxInicio; }

    public Date getFechaProxFin() { return fechaProxFin; }
    public void setFechaProxFin(Date fechaProxFin) { this.fechaProxFin = fechaProxFin; }

    public boolean isSoloSinProxima() { return soloSinProxima; }
    public void setSoloSinProxima(boolean soloSinProxima) { this.soloSinProxima = soloSinProxima; }
>>>>>>> ac5e893 (siguo-93)
}
