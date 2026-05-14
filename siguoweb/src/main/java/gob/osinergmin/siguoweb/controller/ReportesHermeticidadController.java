package gob.osinergmin.siguoweb.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.inject.Inject;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.FiltroReporteHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ReporteRf03DTO;
import gob.osinergmin.siguoweb.dto.ReporteRf04DTO;
import gob.osinergmin.siguoweb.service.ReporteHermeticidadService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.util.ExportarExcelReportesHermeticidad;

@Controller
@RequestMapping("/reportesHermeticidad")
public class ReportesHermeticidadController {

    private static final Logger log = LoggerFactory.getLogger(ReportesHermeticidadController.class);

    private static final SimpleDateFormat SDF_INPUT = new SimpleDateFormat("yyyy-MM-dd");

    @Inject
    private UbigeoService ubigeoService;

    @Inject
    private ReporteHermeticidadService reporteHermeticidadService;

    // -----------------------------------------------------------------------
    // Mostrar página con los formularios
    // -----------------------------------------------------------------------
    @RequestMapping(value = "/mostrar", method = RequestMethod.GET)
    public String mostrarReportes(Model model) {
        log.info("ReportesHermeticidadController - mostrarReportes - Inicio");
        try {
            List<DepartamentoViewDTO> listarDepartamentos = null;
            
            // 1. Intento primario con el Endpoint WebService
            try {
                listarDepartamentos = ubigeoService.obtenerDepartamentos();
            } catch (Exception ex) {
                log.warn("ReportesHermeticidadController - WS obtenerDepartamentos() falló: " + ex.getMessage() + ". Intentando BD local...");
            }
            
            // 2. Fallback: Si el WS está caído (ej. desarrollo local), buscar frente a BD directa
            if (listarDepartamentos == null || listarDepartamentos.isEmpty()) {
                listarDepartamentos = new java.util.ArrayList<DepartamentoViewDTO>();
                List<gob.osinergmin.siguoweb.dto.GenericBeanDTO> beans = ubigeoService.listarDepartamentosBean(null);
                if (beans != null) {
                    for (gob.osinergmin.siguoweb.dto.GenericBeanDTO b : beans) {
                        DepartamentoViewDTO dep = new DepartamentoViewDTO();
                        String fullId = b.getValue(); // Usualmente viene como "150000" (Depto+Prov+Dist)
                        dep.setIdDepartamento(fullId != null && fullId.length() >= 2 ? fullId.substring(0, 2) : fullId);
                        dep.setNombre(b.getLabel());
                        listarDepartamentos.add(dep);
                    }
                }
            }
            
            model.addAttribute("listaDepartamentos", listarDepartamentos);
            model.addAttribute("testFlag", "(Total: " + listarDepartamentos.size() + " Deptos)");
            
        } catch (Exception ex) {
            log.error("ReportesHermeticidadController - mostrarReportes - Error", ex);
            model.addAttribute("testFlag", "Error final: " + ex.getMessage());
        }
        log.info("ReportesHermeticidadController - mostrarReportes - Fin");
        return "mantenimientos/pruebaHermeticidad/reportesHermeticidad";
    }

    // -----------------------------------------------------------------------
    // RF-03: Descargar Excel de tanques SIN prueba, emisión RH < 12/01/2022
    //   GET /reportesHermeticidad/descargarRf03?idDepartamento=XX&fechaInicio=YYYY-MM-DD&fechaFin=YYYY-MM-DD
    // -----------------------------------------------------------------------
    @RequestMapping(value = "/descargarRf03", method = RequestMethod.GET)
    public void descargarRf03(
<<<<<<< HEAD
            @RequestParam(value = "idDepartamento", required = false) String idDepartamento,
            @RequestParam(value = "fechaInicio", required = false)    String fechaInicioStr,
            @RequestParam(value = "fechaFin",    required = false)    String fechaFinStr,
=======
            @RequestParam(value = "idDepartamento",    required = false) String idDepartamento,
            @RequestParam(value = "fechaUltEjecInicio",required = false) String fechaUltEjecInicioStr,
            @RequestParam(value = "fechaUltEjecFin",   required = false) String fechaUltEjecFinStr,
            @RequestParam(value = "soloSinEjecucion",  required = false) String soloSinEjecucion,
            @RequestParam(value = "fechaProxInicio",   required = false) String fechaProxInicioStr,
            @RequestParam(value = "fechaProxFin",      required = false) String fechaProxFinStr,
            @RequestParam(value = "soloSinProxima",    required = false) String soloSinProxima,
>>>>>>> ac5e893 (siguo-93)
            HttpServletResponse response) {

        log.info("ReportesHermeticidadController - descargarRf03 - Inicio");

<<<<<<< HEAD
        FiltroReporteHermeticidadDTO filtro = armarFiltro(idDepartamento, fechaInicioStr, fechaFinStr);
=======
        FiltroReporteHermeticidadDTO filtro = armarFiltroRf03(
                idDepartamento,
                fechaUltEjecInicioStr, fechaUltEjecFinStr, "true".equalsIgnoreCase(soloSinEjecucion),
                fechaProxInicioStr,    fechaProxFinStr,    "true".equalsIgnoreCase(soloSinProxima)
        );
>>>>>>> ac5e893 (siguo-93)
        List<ReporteRf03DTO> datos = reporteHermeticidadService.generarRf03(filtro);

        byte[] bytes = ExportarExcelReportesHermeticidad.generarExcelRf03(datos);

<<<<<<< HEAD
        String fileName = "STE_Preexistentes_" + new SimpleDateFormat("ddMMyyyyHHmm").format(new Date()) + ".xlsx";
=======
        String fileName = "STE_Preexistentes_R3_" + new SimpleDateFormat("ddMMyyyyHHmm").format(new Date()) + ".xlsx";
>>>>>>> ac5e893 (siguo-93)
        enviarExcel(response, bytes, fileName);

        log.info("ReportesHermeticidadController - descargarRf03 - Fin. Registros: " + datos.size());
    }

    // -----------------------------------------------------------------------
<<<<<<< HEAD
    // RF-04: Descargar Excel de tanques CON prueba posterior al 12/01/2022,
    //        próximos a vencer.
    //   GET /reportesHermeticidad/descargarRf04?idDepartamento=XX&fechaInicio=YYYY-MM-DD&fechaFin=YYYY-MM-DD
    // -----------------------------------------------------------------------
    @RequestMapping(value = "/descargarRf04", method = RequestMethod.GET)
    public void descargarRf04(
            @RequestParam(value = "idDepartamento", required = false) String idDepartamento,
            @RequestParam(value = "fechaInicio", required = false)    String fechaInicioStr,
            @RequestParam(value = "fechaFin",    required = false)    String fechaFinStr,
=======
    // RF-04: STE Nuevos — Posteriores al 12/01/2022 con pruebas pendientes.
    //   Mismo query y filtros que RF-03.
    // -----------------------------------------------------------------------
    @RequestMapping(value = "/descargarRf04", method = RequestMethod.GET)
    public void descargarRf04(
            @RequestParam(value = "idDepartamento",    required = false) String idDepartamento,
            @RequestParam(value = "fechaUltEjecInicio",required = false) String fechaUltEjecInicioStr,
            @RequestParam(value = "fechaUltEjecFin",   required = false) String fechaUltEjecFinStr,
            @RequestParam(value = "soloSinEjecucion",  required = false) String soloSinEjecucion,
            @RequestParam(value = "fechaProxInicio",   required = false) String fechaProxInicioStr,
            @RequestParam(value = "fechaProxFin",      required = false) String fechaProxFinStr,
            @RequestParam(value = "soloSinProxima",    required = false) String soloSinProxima,
>>>>>>> ac5e893 (siguo-93)
            HttpServletResponse response) {

        log.info("ReportesHermeticidadController - descargarRf04 - Inicio");

<<<<<<< HEAD
        FiltroReporteHermeticidadDTO filtro = armarFiltro(idDepartamento, fechaInicioStr, fechaFinStr);
=======
        FiltroReporteHermeticidadDTO filtro = armarFiltroRf03(
                idDepartamento,
                fechaUltEjecInicioStr, fechaUltEjecFinStr, "true".equalsIgnoreCase(soloSinEjecucion),
                fechaProxInicioStr,    fechaProxFinStr,    "true".equalsIgnoreCase(soloSinProxima)
        );
>>>>>>> ac5e893 (siguo-93)
        List<ReporteRf04DTO> datos = reporteHermeticidadService.generarRf04(filtro);

        byte[] bytes = ExportarExcelReportesHermeticidad.generarExcelRf04(datos);

<<<<<<< HEAD
        String fileName = "STE_Posteriores_" + new SimpleDateFormat("ddMMyyyyHHmm").format(new Date()) + ".xlsx";
=======
        String fileName = "STE_Nuevos_R4_" + new SimpleDateFormat("ddMMyyyyHHmm").format(new Date()) + ".xlsx";
>>>>>>> ac5e893 (siguo-93)
        enviarExcel(response, bytes, fileName);

        log.info("ReportesHermeticidadController - descargarRf04 - Fin. Registros: " + datos.size());
    }

    // -----------------------------------------------------------------------
    // Helpers privados
    // -----------------------------------------------------------------------

<<<<<<< HEAD
=======
    /** Arma filtro para RF-04 (usa fechaInicio/fechaFin genéricos). */
>>>>>>> ac5e893 (siguo-93)
    private FiltroReporteHermeticidadDTO armarFiltro(String idDepartamento, String fechaInicioStr, String fechaFinStr) {
        FiltroReporteHermeticidadDTO filtro = new FiltroReporteHermeticidadDTO();
        if (idDepartamento != null && !idDepartamento.isEmpty()) {
            filtro.setIdDepartamento(idDepartamento);
        }
        try {
            if (fechaInicioStr != null && !fechaInicioStr.isEmpty()) {
                filtro.setFechaInicio(SDF_INPUT.parse(fechaInicioStr));
            }
            if (fechaFinStr != null && !fechaFinStr.isEmpty()) {
                filtro.setFechaFin(SDF_INPUT.parse(fechaFinStr));
            }
        } catch (Exception e) {
            log.error("Error parseando fechas: " + e.getMessage());
        }
        return filtro;
    }

<<<<<<< HEAD
=======
    /** Arma filtro para RF-03 / REQ-03 con los 5 filtros específicos. */
    private FiltroReporteHermeticidadDTO armarFiltroRf03(
            String idDepartamento,
            String fechaUltEjecInicioStr, String fechaUltEjecFinStr, boolean soloSinEjecucion,
            String fechaProxInicioStr,    String fechaProxFinStr,    boolean soloSinProxima) {

        FiltroReporteHermeticidadDTO filtro = new FiltroReporteHermeticidadDTO();
        if (idDepartamento != null && !idDepartamento.isEmpty()) {
            filtro.setIdDepartamento(idDepartamento);
        }
        filtro.setSoloSinEjecucion(soloSinEjecucion);
        filtro.setSoloSinProxima(soloSinProxima);
        try {
            if (!soloSinEjecucion) {
                if (fechaUltEjecInicioStr != null && !fechaUltEjecInicioStr.isEmpty()) {
                    filtro.setFechaUltEjecInicio(SDF_INPUT.parse(fechaUltEjecInicioStr));
                }
                if (fechaUltEjecFinStr != null && !fechaUltEjecFinStr.isEmpty()) {
                    filtro.setFechaUltEjecFin(SDF_INPUT.parse(fechaUltEjecFinStr));
                }
            }
            if (!soloSinProxima) {
                if (fechaProxInicioStr != null && !fechaProxInicioStr.isEmpty()) {
                    filtro.setFechaProxInicio(SDF_INPUT.parse(fechaProxInicioStr));
                }
                if (fechaProxFinStr != null && !fechaProxFinStr.isEmpty()) {
                    filtro.setFechaProxFin(SDF_INPUT.parse(fechaProxFinStr));
                }
            }
        } catch (Exception e) {
            log.error("Error parseando fechas RF-03: " + e.getMessage());
        }
        return filtro;
    }

>>>>>>> ac5e893 (siguo-93)
    private void enviarExcel(HttpServletResponse response, byte[] bytes, String fileName) {
        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" + fileName);
            response.setContentLength(bytes.length);
            response.getOutputStream().write(bytes);
            response.getOutputStream().flush();
        } catch (Exception e) {
            log.error("Error enviando Excel: " + e.getMessage(), e);
        }
    }
}

