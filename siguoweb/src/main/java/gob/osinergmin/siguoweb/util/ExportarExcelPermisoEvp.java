package gob.osinergmin.siguoweb.util;

import gob.osinergmin.siguoweb.dto.ExportarExcelPermisoEvpDTO;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.DateFormat;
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

public class ExportarExcelPermisoEvp {
	
	private static final Logger LOG = LoggerFactory.getLogger(ExportarExcelPermisoEvp.class);
	
	private static final String PERMISO_EVP_SHEET = "PERMISO_EVP";
	
    private static final String HEADING_CODIGO_OSINERGMIN = "CÓDIGO OSINERGMIN";
    private static final String HEADING_RAZON_SOCIAL = "UNIDAD SUPERVISADA";
    private static final String HEADING_JUSTIFICACION_REGISTRO = "JUSTIFICACIÓN DE REGISTRO";
    private static final String HEADING_FECHA_INICIO = "FECHA DE INICIO";
    private static final String HEADING_JUSTIFICACION_ANULACION = "JUSTIFICACIÓN DE ANULACIÓN";
    private static final String HEADING_FECHA_FIN = "FECHA DE FIN";
    private static final String HEADING_ESTADO = "ESTADO";
    
    private static final String TITLE_ROW_PERMISO_EVP = "LISTADO DE PERMISOS BRINDADOS AL EVP";
    private static final String TITLE_ROW_FECHA_REPORTE = "Fecha de reporte:";
    private DateFormat dateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
    private Date date = new Date();
    private String dateFmt = dateFormat2.format(date);
    
    private static  final String[] permisoEvpHeaders = {
        HEADING_CODIGO_OSINERGMIN,
        HEADING_RAZON_SOCIAL,
        HEADING_JUSTIFICACION_REGISTRO,
        HEADING_FECHA_INICIO,
        HEADING_JUSTIFICACION_ANULACION,
        HEADING_FECHA_FIN,
        HEADING_ESTADO
    };
    
    private List<ExportarExcelPermisoEvpDTO> exportarExcelPermisoEvpLst;
    private XSSFWorkbook wb;
    private Map<String, XSSFCellStyle> styles;
    
    public ExportarExcelPermisoEvp(){
    	
    }
    public ExportarExcelPermisoEvp(List<ExportarExcelPermisoEvpDTO> exportarExcelPermisoEvp){
    	this.exportarExcelPermisoEvpLst = exportarExcelPermisoEvp;
        this.wb = new XSSFWorkbook();
        this.styles = createStyles(wb);
    }
    
    public ExportarExcelPermisoEvpDTO generateExcel() {
    	ExportarExcelPermisoEvpDTO exportarExcelDTO;
    	Boolean resultPermisoEvp = generatePermisoEvpSheet();
    	if (resultPermisoEvp) {
    		exportarExcelDTO = outputExcel();
    	}else{
    		return null;
    	}
    	return exportarExcelDTO;
    }
    
    private boolean generatePermisoEvpSheet() {
    	try {
            // Permiso Evp Sheet
            XSSFSheet permisoEvpSheet = wb.createSheet(PERMISO_EVP_SHEET);
            // Title row
            XSSFRow permisoEvpTitleRow = permisoEvpSheet.createRow(0);
            permisoEvpTitleRow.setHeightInPoints(45);
            XSSFCell permisoEvpTitleCell = permisoEvpTitleRow.createCell(0);
            permisoEvpTitleCell.setCellValue(TITLE_ROW_PERMISO_EVP);
            permisoEvpTitleCell.setCellStyle(styles.get("title"));
            permisoEvpSheet.addMergedRegion(CellRangeAddress.valueOf("$A$1:$G$1"));
            // Sub title row
            XSSFRow permisoEvpSubTitleRow = permisoEvpSheet.createRow(1);
            permisoEvpTitleRow.setHeightInPoints(25);
            XSSFCell permisoEvpSubTitleCell = permisoEvpSubTitleRow.createCell(0);
            permisoEvpSubTitleCell.setCellValue(TITLE_ROW_FECHA_REPORTE + " " + dateFmt);
            permisoEvpSubTitleCell.setCellStyle(styles.get("subTitle"));
            permisoEvpSheet.addMergedRegion(CellRangeAddress.valueOf("$A$2:$G$2"));
            // Header row
            XSSFRow permisoEvpHeaderRow = permisoEvpSheet.createRow(2);
            permisoEvpHeaderRow.setHeightInPoints(20);
            XSSFCell permisoEvpHeaderCell;
            for (int i = 0; i < permisoEvpHeaders.length; i++) {
                permisoEvpHeaderCell = permisoEvpHeaderRow.createCell(i);
                permisoEvpHeaderCell.setCellValue(permisoEvpHeaders[i]);
                permisoEvpHeaderCell.setCellStyle(styles.get("header"));
                permisoEvpSheet.autoSizeColumn(i);
                int getColumnWidth = permisoEvpSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                    permisoEvpSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                	case 1:
                		permisoEvpSheet.setColumnWidth(i, 20000);
                		break;
                    case 2:
                        permisoEvpSheet.setColumnWidth(i, 15000);
                        break;
                    case 4:
                        permisoEvpSheet.setColumnWidth(i, 15000);
                        break;
                }
            }
            // Values row
            int permisoEvpValuesRow = 3;
            for (int i = 0; i < exportarExcelPermisoEvpLst.size(); i++) {
                XSSFRow row = permisoEvpSheet.createRow(permisoEvpValuesRow);
                for (int i2 = 0; i2 < permisoEvpHeaders.length; i2++) {
                    row.createCell(i2);
                }
                permisoEvpValuesRow++;
            }
            // Fill values row
            int permisoEvpFillValuesRow = 3;
            for (int i = 0; i < exportarExcelPermisoEvpLst.size(); i++) {
                XSSFRow row = permisoEvpSheet.getRow(permisoEvpFillValuesRow);
                List<ExportarExcelPermisoEvpDTO> exportarExcelDtoLst = exportarExcelPermisoEvpLst;
                int counter = 0;
                // Codigo Osinergmin
                if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Razon social
                if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Justificacion de registro
                if (exportarExcelDtoLst.get(i).getJustificacionRegistro() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getJustificacionRegistro());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Fecha inicio
                if (exportarExcelDtoLst.get(i).getFechaInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(dateFormat2.format(exportarExcelDtoLst.get(i).getFechaInicio()));
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Justificacion de anulacion
                if (exportarExcelDtoLst.get(i).getJustificacionAnulacion() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getJustificacionAnulacion());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Fecha fin
                if (exportarExcelDtoLst.get(i).getFechaFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(dateFormat2.format(exportarExcelDtoLst.get(i).getFechaFin()));
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Estado
                if (exportarExcelDtoLst.get(i).getEstado() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEstado());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                permisoEvpFillValuesRow++;
            }
            return true;
        } catch(Exception ex) {
            LOG.error("Error - ExportarExcel - generatePermisoEvpSheet " + ex);
            return false;
        }
    }
    
    private static Map<String, XSSFCellStyle> createStyles(XSSFWorkbook wb) {
        Map<String, XSSFCellStyle> styles = new HashMap<String, XSSFCellStyle>();
        XSSFCellStyle style;

        XSSFFont titleFont = wb.createFont();
        titleFont.setFontHeightInPoints((short)16);
        titleFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFont(titleFont);
        styles.put("title", style);

        XSSFFont subTitleFont = wb.createFont();
        subTitleFont.setFontHeightInPoints((short)12);
        subTitleFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFont(subTitleFont);
        styles.put("subTitle", style);

        XSSFFont headerFont = wb.createFont();
        headerFont.setFontHeightInPoints((short)12);
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setFont(headerFont);
        style.setWrapText(true);
        styles.put("header", style);

        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setWrapText(false);
        style.setBorderRight(BorderStyle.THIN);
        style.setRightBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderLeft(BorderStyle.THIN);
        style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderTop(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderBottom(BorderStyle.THIN);
        style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        styles.put("cell", style);

        return  styles;
    }
    
    private ExportarExcelPermisoEvpDTO outputExcel() {
        ExportarExcelPermisoEvpDTO exportarExcelDTO = new ExportarExcelPermisoEvpDTO();
        try {
            ByteArrayOutputStream outByteStream = new ByteArrayOutputStream();
            wb.write(outByteStream);
            exportarExcelDTO.setOutArray(outByteStream.toByteArray());
        } catch (IOException e) {
            LOG.error("",e);
        }
        return exportarExcelDTO;
    }
    
}
