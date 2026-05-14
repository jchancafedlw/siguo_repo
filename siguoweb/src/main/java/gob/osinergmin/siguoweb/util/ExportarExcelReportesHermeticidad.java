package gob.osinergmin.siguoweb.util;

import gob.osinergmin.siguoweb.dto.ReporteRf03DTO;
import gob.osinergmin.siguoweb.dto.ReporteRf04DTO;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Genera los archivos Excel (.xlsx) para RF-03 y RF-04.
 */
public class ExportarExcelReportesHermeticidad {

    private static final Logger LOG = LoggerFactory.getLogger(ExportarExcelReportesHermeticidad.class);

    private static final SimpleDateFormat FMT_FECHA = new SimpleDateFormat("dd/MM/yyyy");

    // -------------------------------------------------------------------------
    // RF-03
    // -------------------------------------------------------------------------
<<<<<<< HEAD
    private static final String TITLE_RF03 = "STE PREEXISTENTES ANTERIORES AL 12/01/2022 - TANQUES SIN PRUEBA";
    private static final String[] HEADERS_RF03 = {
        "DEPARTAMENTO", "CÓD. OSINERGMIN", "RAZÓN SOCIAL",
        "N° REGISTRO HIDROCARBURO", "FECHA EMISIÓN RH",
        "TIPO EQUIPO", "ID EQUIPO", "N° EQUIPO", "N° SERIE"
=======
    private static final String TITLE_RF03 = "STE PREEXISTENTES - PRUEBAS DE HERMETICIDAD PENDIENTES";
    private static final String[] HEADERS_RF03 = {
        "DEPARTAMENTO", "C\u00d3D. OSINERGMIN", "NOMBRE UNIDAD",
        "ID ALMACENAMIENTO", "ID COMPARTIMIENTO",
        "N\u00daMERO SERIE", "N\u00daMERO TANQUE", "FECHA INSTALACI\u00d3N", "NOMBRE FABRICANTE",
        "N\u00daMERO COMPARTIMIENTO", "CAPACIDAD COMPARTIMIENTO",
        "A\u00d1O FABRICACI\u00d3N", "MES FABRICACI\u00d3N",
        "FECHA SOLICITUD",
        "\u00daTIMA EJECUCI\u00d3N HERMETICIDAD",
        "PR\u00d3XIMA PRUEBA HERMETICIDAD",
        "ESTADO CUMPLIMIENTO"
>>>>>>> ac5e893 (siguo-93)
    };

    public static byte[] generarExcelRf03(List<ReporteRf03DTO> data) {
        XSSFWorkbook wb = new XSSFWorkbook();
        try {
            Map<String, XSSFCellStyle> styles = createStyles(wb);
            XSSFSheet sheet = wb.createSheet("STE PREEXISTENTES");

<<<<<<< HEAD
            // Título (fila 0)
=======
            // T\u00edtulo (fila 0)
>>>>>>> ac5e893 (siguo-93)
            XSSFRow titleRow = sheet.createRow(0);
            titleRow.setHeightInPoints(30);
            XSSFCell titleCell = titleRow.createCell(0);
            titleCell.setCellValue(TITLE_RF03);
            titleCell.setCellStyle(styles.get("title"));
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, HEADERS_RF03.length - 1));

<<<<<<< HEAD
            // Subtítulo fecha reporte (fila 1)
=======
            // Subt\u00edtulo fecha reporte (fila 1)
>>>>>>> ac5e893 (siguo-93)
            XSSFRow subRow = sheet.createRow(1);
            XSSFCell subCell = subRow.createCell(0);
            subCell.setCellValue("Fecha de reporte: " + FMT_FECHA.format(new Date()));
            subCell.setCellStyle(styles.get("subTitle"));
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, HEADERS_RF03.length - 1));

            // Cabecera (fila 2)
            XSSFRow headerRow = sheet.createRow(2);
            headerRow.setHeightInPoints(20);
            for (int i = 0; i < HEADERS_RF03.length; i++) {
                XSSFCell cell = headerRow.createCell(i);
                cell.setCellValue(HEADERS_RF03[i]);
                cell.setCellStyle(styles.get("header"));
                sheet.setColumnWidth(i, i == 2 ? 20000 : 8000);
            }

            // Datos (desde fila 3)
            int rowNum = 3;
            for (ReporteRf03DTO dto : data) {
                XSSFRow row = sheet.createRow(rowNum++);
<<<<<<< HEAD
                setCell(row, 0, dto.getDepartamento(), styles.get("cell"));
                setCell(row, 1, dto.getCodigoOsinergmin(), styles.get("cell"));
                setCell(row, 2, dto.getRazonSocial(), styles.get("cell"));
                setCell(row, 3, dto.getNumeroRegistroHidrocarburo(), styles.get("cell"));
                setCell(row, 4, fmtFecha(dto.getFechaEmisionRh()), styles.get("cell"));
                setCell(row, 5, dto.getTipoEquipo(), styles.get("cell"));
                setCell(row, 6, dto.getIdEquipo(), styles.get("cell"));
                setCell(row, 7, dto.getNumeroEquipo(), styles.get("cell"));
                setCell(row, 8, dto.getNumeroSerie(), styles.get("cell"));
=======
                // Coloreado por estado de cumplimiento:
                //   NO CUMPLE   → rojo   (cellVencido)
                //   SIN PRUEBAS → naranja (cellProximo)
                //   vac\u00edo       → normal  (cell)
                XSSFCellStyle cellStyle = "NO CUMPLE".equals(dto.getEstadoCumplimiento())
                        ? styles.get("cellVencido")
                        : "SIN PRUEBAS".equals(dto.getEstadoCumplimiento())
                            ? styles.get("cellProximo")
                            : styles.get("cell");

                setCell(row, 0,  dto.getDepartamento(),              cellStyle);
                setCell(row, 1,  dto.getCodigoOsinergmin(),          cellStyle);
                setCell(row, 2,  dto.getNombreUnidad(),              cellStyle);
                setCell(row, 3,  dto.getIdAlmacenamiento(),          cellStyle);
                setCell(row, 4,  dto.getIdCompartimiento(),          cellStyle);
                setCell(row, 5,  dto.getNumeroSerie(),               cellStyle);
                setCell(row, 6,  dto.getNumeroTanque(),              cellStyle);
                setCell(row, 7,  fmtFecha(dto.getFechaInstalacion()),cellStyle);
                setCell(row, 8,  dto.getNombreFabricante(),          cellStyle);
                setCell(row, 9,  dto.getNumeroCompartimiento(),      cellStyle);
                setCell(row, 10, dto.getCapacidadCompartimiento(),   cellStyle);
                setCell(row, 11, dto.getAnioFabricacion(),           cellStyle);
                setCell(row, 12, dto.getMesFabricacion(),            cellStyle);
                setCell(row, 13, fmtFecha(dto.getFechaSolicitud()),  cellStyle);
                setCell(row, 14, fmtFecha(dto.getUltimaEjecucionHermeticidad()), cellStyle);
                setCell(row, 15, fmtFecha(dto.getProximaPruebaHermeticidad()),   cellStyle);
                setCell(row, 16, dto.getEstadoCumplimiento(),        cellStyle);
>>>>>>> ac5e893 (siguo-93)
            }

            return toBytes(wb);
        } catch (Exception e) {
            LOG.error("ExportarExcelReportesHermeticidad.generarExcelRf03 - Error: " + e.getMessage(), e);
            return new byte[0];
        } finally {
            // wb.close(); // No disponible en POI 3.9
        }
    }

    // -------------------------------------------------------------------------
    // RF-04
    // -------------------------------------------------------------------------
<<<<<<< HEAD
    private static final String TITLE_RF04 = "STE POSTERIORES AL 12/01/2022 - PRÓXIMOS A VENCER";
    private static final String[] HEADERS_RF04 = {
        "DEPARTAMENTO", "CÓD. OSINERGMIN", "RAZÓN SOCIAL",
        "N° REGISTRO HIDROCARBURO", "TIPO EQUIPO", "ID EQUIPO",
        "N° EQUIPO", "N° SERIE",
        "FECHA ÚLTIMA PRUEBA", "FECHA PRÓXIMA PRUEBA",
        "RESULTADO PRUEBA", "ESTADO VENCIMIENTO", "FECHA PRUEBA"
=======
    private static final String TITLE_RF04 = "STE NUEVOS POSTERIORES AL 12/01/2022 - PRUEBAS DE HERMETICIDAD";
    private static final String[] HEADERS_RF04 = {
        "DEPARTAMENTO", "C\u00d3D. OSINERGMIN", "NOMBRE UNIDAD",
        "ID ALMACENAMIENTO", "ID COMPARTIMIENTO",
        "N\u00daMERO SERIE", "N\u00daMERO TANQUE", "FECHA INSTALACI\u00d3N", "NOMBRE FABRICANTE",
        "N\u00daMERO COMPARTIMIENTO", "CAPACIDAD COMPARTIMIENTO",
        "A\u00d1O FABRICACI\u00d3N", "MES FABRICACI\u00d3N",
        "FECHA SOLICITUD",
        "\u00daLTIMA EJECUCI\u00d3N HERMETICIDAD",
        "PR\u00d3XIMA PRUEBA HERMETICIDAD",
        "ESTADO CUMPLIMIENTO"
>>>>>>> ac5e893 (siguo-93)
    };

    public static byte[] generarExcelRf04(List<ReporteRf04DTO> data) {
        XSSFWorkbook wb = new XSSFWorkbook();
        try {
            Map<String, XSSFCellStyle> styles = createStyles(wb);
<<<<<<< HEAD
            XSSFSheet sheet = wb.createSheet("STE POSTERIORES");

            // Título (fila 0)
=======
            XSSFSheet sheet = wb.createSheet("STE NUEVOS");

            // T\u00edtulo (fila 0)
>>>>>>> ac5e893 (siguo-93)
            XSSFRow titleRow = sheet.createRow(0);
            titleRow.setHeightInPoints(30);
            XSSFCell titleCell = titleRow.createCell(0);
            titleCell.setCellValue(TITLE_RF04);
            titleCell.setCellStyle(styles.get("title"));
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, HEADERS_RF04.length - 1));

<<<<<<< HEAD
            // Subtítulo (fila 1)
=======
            // Subt\u00edtulo (fila 1)
>>>>>>> ac5e893 (siguo-93)
            XSSFRow subRow = sheet.createRow(1);
            XSSFCell subCell = subRow.createCell(0);
            subCell.setCellValue("Fecha de reporte: " + FMT_FECHA.format(new Date()));
            subCell.setCellStyle(styles.get("subTitle"));
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, HEADERS_RF04.length - 1));

            // Cabecera (fila 2)
            XSSFRow headerRow = sheet.createRow(2);
            headerRow.setHeightInPoints(20);
            for (int i = 0; i < HEADERS_RF04.length; i++) {
                XSSFCell cell = headerRow.createCell(i);
                cell.setCellValue(HEADERS_RF04[i]);
                cell.setCellStyle(styles.get("header"));
                sheet.setColumnWidth(i, i == 2 ? 20000 : 8000);
            }

<<<<<<< HEAD
            // Datos (desde fila 3) - con coloreado según estado vencimiento
            int rowNum = 3;
            for (ReporteRf04DTO dto : data) {
                XSSFRow row = sheet.createRow(rowNum++);
                XSSFCellStyle cellStyle = "VENCIDO".equals(dto.getEstadoVencimiento())
                        ? styles.get("cellVencido")
                        : "PROXIMO A VENCER".equals(dto.getEstadoVencimiento())
                            ? styles.get("cellProximo")
                            : styles.get("cell");

                setCell(row, 0,  dto.getDepartamento(), cellStyle);
                setCell(row, 1,  dto.getCodigoOsinergmin(), cellStyle);
                setCell(row, 2,  dto.getRazonSocial(), cellStyle);
                setCell(row, 3,  dto.getNumeroRegistroHidrocarburo(), cellStyle);
                setCell(row, 4,  dto.getTipoEquipo(), cellStyle);
                setCell(row, 5,  dto.getIdEquipo(), cellStyle);
                setCell(row, 6,  dto.getNumeroEquipo(), cellStyle);
                setCell(row, 7,  dto.getNumeroSerie(), cellStyle);
                setCell(row, 8,  fmtFecha(dto.getFechaUltimaPrueba()), cellStyle);
                setCell(row, 9,  fmtFecha(dto.getFechaProximaPrueba()), cellStyle);
                setCell(row, 10, dto.getResultadoPrueba(), cellStyle);
                setCell(row, 11, dto.getEstadoVencimiento(), cellStyle);
                setCell(row, 12, fmtFecha(dto.getFechaPrueba()), cellStyle);
=======
            // Datos (desde fila 3)
            int rowNum = 3;
            for (ReporteRf04DTO dto : data) {
                XSSFRow row = sheet.createRow(rowNum++);
                // Coloreado por estado de cumplimiento:
                //   NO CUMPLE   → rojo   (cellVencido)
                //   SIN PRUEBAS → naranja (cellProximo)
                //   vac\u00edo       → normal  (cell)
                XSSFCellStyle cellStyle = "NO CUMPLE".equals(dto.getEstadoCumplimiento())
                        ? styles.get("cellVencido")
                        : "SIN PRUEBAS".equals(dto.getEstadoCumplimiento())
                            ? styles.get("cellProximo")
                            : styles.get("cell");

                setCell(row, 0,  dto.getDepartamento(),              cellStyle);
                setCell(row, 1,  dto.getCodigoOsinergmin(),          cellStyle);
                setCell(row, 2,  dto.getNombreUnidad(),              cellStyle);
                setCell(row, 3,  dto.getIdAlmacenamiento(),          cellStyle);
                setCell(row, 4,  dto.getIdCompartimiento(),          cellStyle);
                setCell(row, 5,  dto.getNumeroSerie(),               cellStyle);
                setCell(row, 6,  dto.getNumeroTanque(),              cellStyle);
                setCell(row, 7,  fmtFecha(dto.getFechaInstalacion()),cellStyle);
                setCell(row, 8,  dto.getNombreFabricante(),          cellStyle);
                setCell(row, 9,  dto.getNumeroCompartimiento(),      cellStyle);
                setCell(row, 10, dto.getCapacidadCompartimiento(),   cellStyle);
                setCell(row, 11, dto.getAnioFabricacion(),           cellStyle);
                setCell(row, 12, dto.getMesFabricacion(),            cellStyle);
                setCell(row, 13, fmtFecha(dto.getFechaSolicitud()),  cellStyle);
                setCell(row, 14, fmtFecha(dto.getUltimaEjecucionHermeticidad()), cellStyle);
                setCell(row, 15, fmtFecha(dto.getProximaPruebaHermeticidad()),   cellStyle);
                setCell(row, 16, dto.getEstadoCumplimiento(),        cellStyle);
>>>>>>> ac5e893 (siguo-93)
            }

            return toBytes(wb);
        } catch (Exception e) {
            LOG.error("ExportarExcelReportesHermeticidad.generarExcelRf04 - Error: " + e.getMessage(), e);
            return new byte[0];
        } finally {
            // wb.close(); // No disponible en POI 3.9
        }
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private static void setCell(XSSFRow row, int col, String value, XSSFCellStyle style) {
        XSSFCell cell = row.createCell(col);
        cell.setCellValue(value != null ? value : "");
        cell.setCellStyle(style);
    }

    private static String fmtFecha(Date d) {
        return d != null ? FMT_FECHA.format(d) : "";
    }

    private static byte[] toBytes(XSSFWorkbook wb) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        wb.write(out);
        return out.toByteArray();
    }

    private static Map<String, XSSFCellStyle> createStyles(XSSFWorkbook wb) {
        Map<String, XSSFCellStyle> styles = new HashMap<String, XSSFCellStyle>();
        XSSFCellStyle style;

        // title
        XSSFFont titleFont = wb.createFont();
        titleFont.setFontHeightInPoints((short) 14);
        titleFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFont(titleFont);
        styles.put("title", style);

        // subTitle
        XSSFFont subFont = wb.createFont();
        subFont.setFontHeightInPoints((short) 11);
        subFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setFont(subFont);
        styles.put("subTitle", style);

        // header
        XSSFFont headerFont = wb.createFont();
        headerFont.setFontHeightInPoints((short) 11);
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        headerFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setFont(headerFont);
        style.setWrapText(true);
        addBorders(style);
        styles.put("header", style);

        // cell normal
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        addBorders(style);
        styles.put("cell", style);

        // cell vencido (rojo claro)
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setFillForegroundColor(IndexedColors.ROSE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        addBorders(style);
        styles.put("cellVencido", style);

<<<<<<< HEAD
        // cell próximo a vencer (naranja claro)
=======
        // cell pr\u00f3ximo a vencer (naranja claro)
>>>>>>> ac5e893 (siguo-93)
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        addBorders(style);
        styles.put("cellProximo", style);

        return styles;
    }

    private static void addBorders(XSSFCellStyle style) {
        style.setBorderRight(BorderStyle.THIN);
        style.setRightBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderLeft(BorderStyle.THIN);
        style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderTop(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderBottom(BorderStyle.THIN);
        style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
    }
}
