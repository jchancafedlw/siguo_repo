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
            @RequestParam(value = "idDepartamento", required = false) String idDepartamento,
            @RequestParam(value = "fechaInicio", required = false)    String fechaInicioStr,
            @RequestParam(value = "fechaFin",    required = false)    String fechaFinStr,
            HttpServletResponse response) {

        log.info("ReportesHermeticidadController - descargarRf03 - Inicio");

        FiltroReporteHermeticidadDTO filtro = armarFiltro(idDepartamento, fechaInicioStr, fechaFinStr);
        List<ReporteRf03DTO> datos = reporteHermeticidadService.generarRf03(filtro);

        byte[] bytes = ExportarExcelReportesHermeticidad.generarExcelRf03(datos);

        String fileName = "STE_Preexistentes_" + new SimpleDateFormat("ddMMyyyyHHmm").format(new Date()) + ".xlsx";
        enviarExcel(response, bytes, fileName);

        log.info("ReportesHermeticidadController - descargarRf03 - Fin. Registros: " + datos.size());
    }

    // -----------------------------------------------------------------------
    // RF-04: Descargar Excel de tanques CON prueba posterior al 12/01/2022,
    //        próximos a vencer.
    //   GET /reportesHermeticidad/descargarRf04?idDepartamento=XX&fechaInicio=YYYY-MM-DD&fechaFin=YYYY-MM-DD
    // -----------------------------------------------------------------------
    @RequestMapping(value = "/descargarRf04", method = RequestMethod.GET)
    public void descargarRf04(
            @RequestParam(value = "idDepartamento", required = false) String idDepartamento,
            @RequestParam(value = "fechaInicio", required = false)    String fechaInicioStr,
            @RequestParam(value = "fechaFin",    required = false)    String fechaFinStr,
            HttpServletResponse response) {

        log.info("ReportesHermeticidadController - descargarRf04 - Inicio");

        FiltroReporteHermeticidadDTO filtro = armarFiltro(idDepartamento, fechaInicioStr, fechaFinStr);
        List<ReporteRf04DTO> datos = reporteHermeticidadService.generarRf04(filtro);

        byte[] bytes = ExportarExcelReportesHermeticidad.generarExcelRf04(datos);

        String fileName = "STE_Posteriores_" + new SimpleDateFormat("ddMMyyyyHHmm").format(new Date()) + ".xlsx";
        enviarExcel(response, bytes, fileName);

        log.info("ReportesHermeticidadController - descargarRf04 - Fin. Registros: " + datos.size());
    }

    // -----------------------------------------------------------------------
    // Helpers privados
    // -----------------------------------------------------------------------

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

