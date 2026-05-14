package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
<<<<<<< HEAD
 * DTO para RF-03: STE Preexistentes a la fecha de vigencia 12/01/2022.
 * Registros que poseen tanques sin prueba de hermeticidad.
=======
 * DTO para RF-03 (REQ-03): STE Preexistentes — Pruebas de hermeticidad pendientes.
 * Campos basados en el query global validado con PGH_ALMACENAMIENTO,
 * PGH_COMPARTIMIENTO, PGH_SOLICITUD_PRUEBA_REPRUEBA y PGH_RESULTADO_PRUEBA_REPRUEBA.
>>>>>>> ac5e893 (siguo-93)
 */
public class ReporteRf03DTO {

    private String departamento;
    private String codigoOsinergmin;
<<<<<<< HEAD
    private String razonSocial;
    private String numeroRegistroHidrocarburo;
    private Date   fechaEmisionRh;
    private String tipoEquipo;      // "TANQUE GLP", "CILINDRO GNV", etc.
    private String idEquipo;        // ID_TANQUE_GLP o ID_CILINDRO_GNV/GNC
    private String numeroEquipo;
    private String numeroSerie;
=======
    private String nombreUnidad;
    private String idAlmacenamiento;
    private String idCompartimiento;
    private Date   fechaSolicitud;
    private String anioFabricacion;
    private String idSolicitudPruebaReprueba;
    private Date   proximaPruebaHermeticidad;
    private Date   ultimaEjecucionHermeticidad;
    private String mesFabricacion;           // número de mes (1-12) como String
    private String estadoCumplimiento;       // "NO CUMPLE" o ""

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

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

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
