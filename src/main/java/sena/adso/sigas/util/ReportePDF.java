package sena.adso.sigas.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import sena.adso.sigas.model.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Utilidad para generar reportes en PDF
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class ReportePDF {
    
    private static final Font TITULO = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
    private static final Font SUBTITULO = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
    private static final Font NORMAL = new Font(Font.FontFamily.HELVETICA, 10);
    private static final Font HEADER = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
    
    public static void generarReporteInstructores(HttpServletResponse response, List<Instructor> instructores) 
            throws IOException {
        
        try {
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=instructores.pdf");
            
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, response.getOutputStream());
            
            document.open();
            
            // Título
            Paragraph titulo = new Paragraph("REPORTE DE INSTRUCTORES", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);
            
            // Tabla
            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.5f, 2f, 2f, 2.5f, 2f, 1.5f});
            
            // Headers
            addTableHeader(table, "Documento");
            addTableHeader(table, "Nombres");
            addTableHeader(table, "Apellidos");
            addTableHeader(table, "Email");
            addTableHeader(table, "Especialidad");
            addTableHeader(table, "Estado");
            
            // Data
            for (Instructor instructor : instructores) {
                addTableCell(table, instructor.getDocumento());
                addTableCell(table, instructor.getNombres());
                addTableCell(table, instructor.getApellidos());
                addTableCell(table, instructor.getEmail());
                addTableCell(table, instructor.getEspecialidad());
                addTableCell(table, instructor.getEstado());
            }
            
            document.add(table);
            
            // Footer
            Paragraph footer = new Paragraph("Total de instructores: " + instructores.size(), NORMAL);
            footer.setSpacingBefore(10);
            document.add(footer);
            
            document.close();
            
        } catch (DocumentException e) {
            throw new IOException("Error al generar PDF", e);
        }
    }
    
    public static void generarReporteFichas(HttpServletResponse response, List<Ficha> fichas) 
            throws IOException {
        
        try {
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=fichas.pdf");
            
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, response.getOutputStream());
            
            document.open();
            
            Paragraph titulo = new Paragraph("REPORTE DE FICHAS", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);
            
            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.5f, 3f, 1.5f, 1.5f, 2f, 1.5f});
            
            addTableHeader(table, "Código");
            addTableHeader(table, "Programa");
            addTableHeader(table, "Nivel");
            addTableHeader(table, "Jornada");
            addTableHeader(table, "Instructor");
            addTableHeader(table, "Estado");
            
            for (Ficha ficha : fichas) {
                addTableCell(table, ficha.getCodigoFicha());
                addTableCell(table, ficha.getNombrePrograma());
                addTableCell(table, ficha.getNivelFormacion());
                addTableCell(table, ficha.getJornada());
                addTableCell(table, "N/A"); // Instructor
                addTableCell(table, ficha.getEstado());
            }
            
            document.add(table);
            
            Paragraph footer = new Paragraph("Total de fichas: " + fichas.size(), NORMAL);
            footer.setSpacingBefore(10);
            document.add(footer);
            
            document.close();
            
        } catch (DocumentException e) {
            throw new IOException("Error al generar PDF", e);
        }
    }
    
    public static void generarReporteAprendices(HttpServletResponse response, List<Aprendiz> aprendices) 
            throws IOException {
        
        try {
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=aprendices.pdf");
            
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, response.getOutputStream());
            
            document.open();
            
            Paragraph titulo = new Paragraph("REPORTE DE APRENDICES", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);
            
            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.5f, 2f, 2f, 2.5f, 1.5f, 1.5f});
            
            addTableHeader(table, "Documento");
            addTableHeader(table, "Nombres");
            addTableHeader(table, "Apellidos");
            addTableHeader(table, "Email");
            addTableHeader(table, "Ficha");
            addTableHeader(table, "Estado");
            
            for (Aprendiz aprendiz : aprendices) {
                addTableCell(table, aprendiz.getDocumento());
                addTableCell(table, aprendiz.getNombres());
                addTableCell(table, aprendiz.getApellidos());
                addTableCell(table, aprendiz.getEmail());
                addTableCell(table, aprendiz.getCodigoFicha() != null ? aprendiz.getCodigoFicha() : "N/A");
                addTableCell(table, aprendiz.getEstado());
            }
            
            document.add(table);
            
            Paragraph footer = new Paragraph("Total de aprendices: " + aprendices.size(), NORMAL);
            footer.setSpacingBefore(10);
            document.add(footer);
            
            document.close();
            
        } catch (DocumentException e) {
            throw new IOException("Error al generar PDF", e);
        }
    }
    
    public static void generarReporteAsistencias(HttpServletResponse response, List<Asistencia> asistencias) 
            throws IOException {
        
        try {
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=asistencias.pdf");
            
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, response.getOutputStream());
            
            document.open();
            
            Paragraph titulo = new Paragraph("REPORTE DE ASISTENCIAS", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);
            
            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.5f, 2.5f, 1.5f, 1.5f, 1.5f, 2f});
            
            addTableHeader(table, "Fecha");
            addTableHeader(table, "Aprendiz");
            addTableHeader(table, "Documento");
            addTableHeader(table, "Ficha");
            addTableHeader(table, "Estado");
            addTableHeader(table, "Hora Entrada");
            
            for (Asistencia asistencia : asistencias) {
                addTableCell(table, asistencia.getFecha() != null ? asistencia.getFecha().toString() : "");
                addTableCell(table, asistencia.getNombreAprendiz() != null ? asistencia.getNombreAprendiz() : "N/A");
                addTableCell(table, asistencia.getDocumentoAprendiz() != null ? asistencia.getDocumentoAprendiz() : "");
                addTableCell(table, asistencia.getCodigoFicha() != null ? asistencia.getCodigoFicha() : "");
                addTableCell(table, asistencia.getEstado());
                addTableCell(table, asistencia.getHoraEntrada() != null ? asistencia.getHoraEntrada().toString() : "-");
            }
            
            document.add(table);
            
            Paragraph footer = new Paragraph("Total de registros: " + asistencias.size(), NORMAL);
            footer.setSpacingBefore(10);
            document.add(footer);
            
            document.close();
            
        } catch (DocumentException e) {
            throw new IOException("Error al generar PDF", e);
        }
    }
    
    private static void addTableHeader(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, HEADER));
        cell.setBackgroundColor(new BaseColor(52, 58, 64));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(8);
        table.addCell(cell);
    }
    
    private static void addTableCell(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text != null ? text : "", NORMAL));
        cell.setPadding(5);
        table.addCell(cell);
    }
}
