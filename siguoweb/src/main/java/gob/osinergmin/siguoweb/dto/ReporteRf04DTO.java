package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
<<<<<<< HEAD
 * DTO para RF-04: STE Posteriores al 12/01/2022 y próximos a vencer.
 * Tanques que ya pasaron pruebas de hermeticidad, ordenados por fecha próxima de vencimiento.
=======
 * DTO para RF-04 (REQ-04): STE Nuevos — Pruebas de hermeticidad posteriores al 12/01/2022.
 * Usa los mismos campos del query global validado (igual estructura que RF-03).
>>>>>>> ac5e893 (siguo-93)
 */
public class ReporteRf04DTO {

    private String departamento;
    private String codigoOsinergmin;
<<<<<<< HEAD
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
=======
    private String nombreUnidad;
    private String idAlmacenamiento;
    private String idCompartimiento;
    private Date   fechaSolicitud;
    private String anioFabricacion;
    private String idSolicitudPruebaReprueba;
    private Date   proximaPruebaHermeticidad;
    private Date   ultimaEjecucionHermeticidad;
    private String mesFabricacion;
    private String estadoCumplimiento;   // "NO CUMPLE", "SIN PRUEBAS" o ""

    private String numeroSerie;
    private String numeroTanque;
    private Date   fechaInstalacion;
    private String nombreFabricante;
    private String numeroCompartimiento;
    private String capacidadCompartimiento;
>>>>>>> ac5e893 (siguo-93)

    // --- getters / setters ---

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getCodigoOsinergmin() { return codigoOsinergmin; }
    public void setCodigoOsinergmin(String codigoOsinergmin) { this.codigoOsinergmin = codigoOsinergmin; }

<<<<<<< HEAD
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
=======
    public String getNombreUnidad() { return nombreUnidad; }
    public void setNombreUnidad(String nombreUnidad) { this.nombreUnidad = nombreUnidad; }

    public String getIdAlmacenamiento() { return idAlmacenamiento; }
    public void setIdAlmacenamiento(String idAlmacenamiento) { this.idAlmacenamiento = idAlmacenamiento; }

    public String getIdCompartimiento() { return idCompartimiento; }
    public void setIdCompartimiento(String idCompartimiento) { this.idCompartimiento = idCompartimiento; }

    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }

    public String getAnioFabricacion() { return anioFabricacion; }
    public void setAnioFabricacion(String anioFabricacion) { this.anioFabricacion = anioFabricacion; }

    public String getIdSolicitudPruebaReprueba() { return idSolicitudPruebaReprueba; }
    public void setIdSolicitudPruebaReprueba(String idSolicitudPruebaReprueba) { this.idSolicitudPruebaReprueba = idSolicitudPruebaReprueba; }

    public Date getProximaPruebaHermeticidad() { return proximaPruebaHermeticidad; }
    public void setProximaPruebaHermeticidad(Date proximaPruebaHermeticidad) { this.proximaPruebaHermeticidad = proximaPruebaHermeticidad; }

    public Date getUltimaEjecucionHermeticidad() { return ultimaEjecucionHermeticidad; }
    public void setUltimaEjecucionHermeticidad(Date ultimaEjecucionHermeticidad) { this.ultimaEjecucionHermeticidad = ultimaEjecucionHermeticidad; }

    public String getMesFabricacion() { return mesFabricacion; }
    public void setMesFabricacion(String mesFabricacion) { this.mesFabricacion = mesFabricacion; }

    public String getEstadoCumplimiento() { return estadoCumplimiento; }
    public void setEstadoCumplimiento(String estadoCumplimiento) { this.estadoCumplimiento = estadoCumplimiento; }
>>>>>>> ac5e893 (siguo-93)

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

<<<<<<< HEAD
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
=======
    public String getNumeroTanque() { return numeroTanque; }
    public void setNumeroTanque(String numeroTanque) { this.numeroTanque = numeroTanque; }

    public Date getFechaInstalacion() { return fechaInstalacion; }
    public void setFechaInstalacion(Date fechaInstalacion) { this.fechaInstalacion = fechaInstalacion; }

    public String getNombreFabricante() { return nombreFabricante; }
    public void setNombreFabricante(String nombreFabricante) { this.nombreFabricante = nombreFabricante; }

    public String getNumeroCompartimiento() { return numeroCompartimiento; }
    public void setNumeroCompartimiento(String numeroCompartimiento) { this.numeroCompartimiento = numeroCompartimiento; }

    public String getCapacidadCompartimiento() { return capacidadCompartimiento; }
    public void setCapacidadCompartimiento(String capacidadCompartimiento) { this.capacidadCompartimiento = capacidadCompartimiento; }
>>>>>>> ac5e893 (siguo-93)
}
