package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
 * DTO para RF-03: STE Preexistentes a la fecha de vigencia 12/01/2022.
 * Registros que poseen tanques sin prueba de hermeticidad.
 */
public class ReporteRf03DTO {

    private String departamento;
    private String codigoOsinergmin;
    private String razonSocial;
    private String numeroRegistroHidrocarburo;
    private Date   fechaEmisionRh;
    private String tipoEquipo;      // "TANQUE GLP", "CILINDRO GNV", etc.
    private String idEquipo;        // ID_TANQUE_GLP o ID_CILINDRO_GNV/GNC
    private String numeroEquipo;
    private String numeroSerie;

    // --- getters / setters ---

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getCodigoOsinergmin() { return codigoOsinergmin; }
    public void setCodigoOsinergmin(String codigoOsinergmin) { this.codigoOsinergmin = codigoOsinergmin; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getNumeroRegistroHidrocarburo() { return numeroRegistroHidrocarburo; }
    public void setNumeroRegistroHidrocarburo(String numeroRegistroHidrocarburo) { this.numeroRegistroHidrocarburo = numeroRegistroHidrocarburo; }

    public Date getFechaEmisionRh() { return fechaEmisionRh; }
    public void setFechaEmisionRh(Date fechaEmisionRh) { this.fechaEmisionRh = fechaEmisionRh; }

    public String getTipoEquipo() { return tipoEquipo; }
    public void setTipoEquipo(String tipoEquipo) { this.tipoEquipo = tipoEquipo; }

    public String getIdEquipo() { return idEquipo; }
    public void setIdEquipo(String idEquipo) { this.idEquipo = idEquipo; }

    public String getNumeroEquipo() { return numeroEquipo; }
    public void setNumeroEquipo(String numeroEquipo) { this.numeroEquipo = numeroEquipo; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
}
