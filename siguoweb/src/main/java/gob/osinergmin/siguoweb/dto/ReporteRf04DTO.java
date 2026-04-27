package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
 * DTO para RF-04: STE Posteriores al 12/01/2022 y próximos a vencer.
 * Tanques que ya pasaron pruebas de hermeticidad, ordenados por fecha próxima de vencimiento.
 */
public class ReporteRf04DTO {

    private String departamento;
    private String codigoOsinergmin;
    private String razonSocial;
    private String numeroRegistroHidrocarburo;
    private String tipoEquipo;
    private String idEquipo;
    private String numeroEquipo;
    private String numeroSerie;
    private Date   fechaUltimaPrueba;
    private Date   fechaProximaPrueba;    // Fecha de vencimiento / próxima prueba
    private String resultadoPrueba;       // HERMETICO / NO HERMETICO
    private String estadoVencimiento;     // "VENCIDO", "PRÓXIMO A VENCER", "VIGENTE"
    private Date   fechaPrueba;

    // --- getters / setters ---

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getCodigoOsinergmin() { return codigoOsinergmin; }
    public void setCodigoOsinergmin(String codigoOsinergmin) { this.codigoOsinergmin = codigoOsinergmin; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getNumeroRegistroHidrocarburo() { return numeroRegistroHidrocarburo; }
    public void setNumeroRegistroHidrocarburo(String n) { this.numeroRegistroHidrocarburo = n; }

    public String getTipoEquipo() { return tipoEquipo; }
    public void setTipoEquipo(String tipoEquipo) { this.tipoEquipo = tipoEquipo; }

    public String getIdEquipo() { return idEquipo; }
    public void setIdEquipo(String idEquipo) { this.idEquipo = idEquipo; }

    public String getNumeroEquipo() { return numeroEquipo; }
    public void setNumeroEquipo(String numeroEquipo) { this.numeroEquipo = numeroEquipo; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public Date getFechaUltimaPrueba() { return fechaUltimaPrueba; }
    public void setFechaUltimaPrueba(Date fechaUltimaPrueba) { this.fechaUltimaPrueba = fechaUltimaPrueba; }

    public Date getFechaProximaPrueba() { return fechaProximaPrueba; }
    public void setFechaProximaPrueba(Date fechaProximaPrueba) { this.fechaProximaPrueba = fechaProximaPrueba; }

    public String getResultadoPrueba() { return resultadoPrueba; }
    public void setResultadoPrueba(String resultadoPrueba) { this.resultadoPrueba = resultadoPrueba; }

    public String getEstadoVencimiento() { return estadoVencimiento; }
    public void setEstadoVencimiento(String estadoVencimiento) { this.estadoVencimiento = estadoVencimiento; }

    public Date getFechaPrueba() { return fechaPrueba; }
    public void setFechaPrueba(Date fechaPrueba) { this.fechaPrueba = fechaPrueba; }
}
