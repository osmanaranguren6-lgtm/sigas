package sena.adso.sigas.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import sena.adso.sigas.model.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Utilidad para generar reportes en Excel
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class ReporteExcel {
    
    public static void generarReporteInstructores(HttpServletResponse response, List<Instructor> instructores) 
            throws IOException {
        
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=instructores.xlsx");
        
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Instructores");
        
        // Estilo para encabezados
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        // Encabezados
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Documento", "Nombres", "Apellidos", "Email", "Teléfono", "Especialidad", "Estado"};
        
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Datos
        int rowNum = 1;
        for (Instructor instructor : instructores) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(instructor.getDocumento());
            row.createCell(1).setCellValue(instructor.getNombres());
            row.createCell(2).setCellValue(instructor.getApellidos());
            row.createCell(3).setCellValue(instructor.getEmail());
            row.createCell(4).setCellValue(instructor.getTelefono());
            row.createCell(5).setCellValue(instructor.getEspecialidad());
            row.createCell(6).setCellValue(instructor.getEstado());
        }
        
        // Autoajustar columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        workbook.write(response.getOutputStream());
        workbook.close();
    }
    
    public static void generarReporteFichas(HttpServletResponse response, List<Ficha> fichas) 
            throws IOException {
        
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=fichas.xlsx");
        
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Fichas");
        
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Código", "Programa", "Nivel", "Jornada", "Instructor", "Fecha Inicio", "Fecha Fin", "Estado"};
        
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        int rowNum = 1;
        for (Ficha ficha : fichas) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(ficha.getCodigoFicha());
            row.createCell(1).setCellValue(ficha.getNombrePrograma());
            row.createCell(2).setCellValue(ficha.getNivelFormacion());
            row.createCell(3).setCellValue(ficha.getJornada());
            row.createCell(4).setCellValue("N/A"); // Instructor
            row.createCell(5).setCellValue(ficha.getFechaInicio() != null ? ficha.getFechaInicio().toString() : "");
            row.createCell(6).setCellValue(ficha.getFechaFin() != null ? ficha.getFechaFin().toString() : "");
            row.createCell(7).setCellValue(ficha.getEstado());
        }
        
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        workbook.write(response.getOutputStream());
        workbook.close();
    }
    
    public static void generarReporteAprendices(HttpServletResponse response, List<Aprendiz> aprendices) 
            throws IOException {
        
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=aprendices.xlsx");
        
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Aprendices");
        
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Documento", "Nombres", "Apellidos", "Email", "Teléfono", "Ficha", "Estado"};
        
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        int rowNum = 1;
        for (Aprendiz aprendiz : aprendices) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(aprendiz.getDocumento());
            row.createCell(1).setCellValue(aprendiz.getNombres());
            row.createCell(2).setCellValue(aprendiz.getApellidos());
            row.createCell(3).setCellValue(aprendiz.getEmail());
            row.createCell(4).setCellValue(aprendiz.getTelefono());
            row.createCell(5).setCellValue(aprendiz.getCodigoFicha() != null ? aprendiz.getCodigoFicha() : "N/A");
            row.createCell(6).setCellValue(aprendiz.getEstado());
        }
        
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        workbook.write(response.getOutputStream());
        workbook.close();
    }
    
    public static void generarReporteAsistencias(HttpServletResponse response, List<Asistencia> asistencias) 
            throws IOException {
        
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=asistencias.xlsx");
        
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Asistencias");
        
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Fecha", "Aprendiz", "Documento", "Ficha", "Estado", "Hora Entrada", "Observaciones"};
        
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        int rowNum = 1;
        for (Asistencia asistencia : asistencias) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(asistencia.getFecha() != null ? asistencia.getFecha().toString() : "");
            row.createCell(1).setCellValue(asistencia.getNombreAprendiz() != null ? asistencia.getNombreAprendiz() : "N/A");
            row.createCell(2).setCellValue(asistencia.getDocumentoAprendiz() != null ? asistencia.getDocumentoAprendiz() : "");
            row.createCell(3).setCellValue(asistencia.getCodigoFicha() != null ? asistencia.getCodigoFicha() : "");
            row.createCell(4).setCellValue(asistencia.getEstado());
            row.createCell(5).setCellValue(asistencia.getHoraEntrada() != null ? asistencia.getHoraEntrada().toString() : "-");
            row.createCell(6).setCellValue(asistencia.getObservaciones() != null ? asistencia.getObservaciones() : "");
        }
        
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        workbook.write(response.getOutputStream());
        workbook.close();
    }
    
    private static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_80_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        return style;
    }
}
