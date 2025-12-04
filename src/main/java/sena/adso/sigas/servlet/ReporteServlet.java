package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.*;
import sena.adso.sigas.dao.impl.*;
import sena.adso.sigas.model.*;
import sena.adso.sigas.util.ReportePDF;
import sena.adso.sigas.util.ReporteExcel;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet para gestionar reportes en PDF y Excel
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "ReporteServlet", urlPatterns = {"/reportes"})
public class ReporteServlet extends HttpServlet {
    
    private IInstructorDAO instructorDAO;
    private IFichaDAO fichaDAO;
    private IAprendizDAO aprendizDAO;
    private IAsistenciaDAO asistenciaDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        instructorDAO = new InstructorDAOImpl();
        fichaDAO = new FichaDAOImpl();
        aprendizDAO = new AprendizDAOImpl();
        asistenciaDAO = new AsistenciaDAOImpl();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            mostrarMenuReportes(request, response);
        } else {
            switch (action) {
                case "instructores-pdf":
                    generarReporteInstructoresPDF(response);
                    break;
                case "instructores-excel":
                    generarReporteInstructoresExcel(response);
                    break;
                case "fichas-pdf":
                    generarReporteFichasPDF(response);
                    break;
                case "fichas-excel":
                    generarReporteFichasExcel(response);
                    break;
                case "aprendices-pdf":
                    generarReporteAprendicesPDF(request, response);
                    break;
                case "aprendices-excel":
                    generarReporteAprendicesExcel(request, response);
                    break;
                case "asistencias-pdf":
                    generarReporteAsistenciasPDF(request, response);
                    break;
                case "asistencias-excel":
                    generarReporteAsistenciasExcel(request, response);
                    break;
                default:
                    mostrarMenuReportes(request, response);
                    break;
            }
        }
    }
    
    private void mostrarMenuReportes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtener usuario de la sesión
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        List<Ficha> fichas;
        
        // Si es instructor, solo mostrar sus fichas
        if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
            // Obtener el instructor por id de usuario
            Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
            if (instructor != null) {
                fichas = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
            } else {
                fichas = new ArrayList<>();
            }
        } else {
            // Si es admin, mostrar todas
            fichas = fichaDAO.obtenerActivas();
        }
        
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Módulo de Reportes");
        request.getRequestDispatcher("/WEB-INF/views/reportes/menu.jsp").forward(request, response);
    }
    
    private void generarReporteInstructoresPDF(HttpServletResponse response) throws IOException {
        List<Instructor> instructores = instructorDAO.obtenerTodos();
        ReportePDF.generarReporteInstructores(response, instructores);
    }
    
    private void generarReporteInstructoresExcel(HttpServletResponse response) throws IOException {
        List<Instructor> instructores = instructorDAO.obtenerTodos();
        ReporteExcel.generarReporteInstructores(response, instructores);
    }
    
    private void generarReporteFichasPDF(HttpServletResponse response) throws IOException {
        List<Ficha> fichas = fichaDAO.obtenerTodas();
        ReportePDF.generarReporteFichas(response, fichas);
    }
    
    private void generarReporteFichasExcel(HttpServletResponse response) throws IOException {
        List<Ficha> fichas = fichaDAO.obtenerTodas();
        ReporteExcel.generarReporteFichas(response, fichas);
    }
    
    private void generarReporteAprendicesPDF(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        String fichaId = request.getParameter("ficha");
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        List<Aprendiz> aprendices;
        
        System.out.println("=== DEBUG Reporte Aprendices PDF ===");
        System.out.println("fichaId: " + fichaId);
        System.out.println("Usuario: " + (usuario != null ? usuario.getUsername() : "null"));
        System.out.println("Rol: " + (usuario != null ? usuario.getRol() : "null"));
        
        if (fichaId != null && !fichaId.isEmpty()) {
            aprendices = aprendizDAO.obtenerPorFicha(Integer.parseInt(fichaId));
            System.out.println("Aprendices por ficha " + fichaId + ": " + aprendices.size());
        } else {
            // Si es instructor, solo sus fichas; si es admin, todas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                System.out.println("Instructor ID: " + (instructor != null ? instructor.getIdInstructor() : "null"));
                aprendices = new ArrayList<>();
                if (instructor != null) {
                    List<Ficha> fichasInstructor = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
                    System.out.println("Fichas del instructor: " + fichasInstructor.size());
                    for (Ficha ficha : fichasInstructor) {
                        List<Aprendiz> aprendicesFicha = aprendizDAO.obtenerPorFicha(ficha.getIdFicha());
                        System.out.println("Aprendices de ficha " + ficha.getIdFicha() + ": " + aprendicesFicha.size());
                        aprendices.addAll(aprendicesFicha);
                    }
                }
                System.out.println("Total aprendices: " + aprendices.size());
            } else {
                aprendices = aprendizDAO.obtenerTodos();
                System.out.println("Todos los aprendices: " + aprendices.size());
            }
        }
        
        ReportePDF.generarReporteAprendices(response, aprendices);
    }
    
    private void generarReporteAprendicesExcel(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        String fichaId = request.getParameter("ficha");
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        List<Aprendiz> aprendices;
        
        if (fichaId != null && !fichaId.isEmpty()) {
            aprendices = aprendizDAO.obtenerPorFicha(Integer.parseInt(fichaId));
        } else {
            // Si es instructor, solo sus fichas; si es admin, todas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                aprendices = new ArrayList<>();
                if (instructor != null) {
                    List<Ficha> fichasInstructor = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
                    for (Ficha ficha : fichasInstructor) {
                        aprendices.addAll(aprendizDAO.obtenerPorFicha(ficha.getIdFicha()));
                    }
                }
            } else {
                aprendices = aprendizDAO.obtenerTodos();
            }
        }
        
        ReporteExcel.generarReporteAprendices(response, aprendices);
    }
    
    private void generarReporteAsistenciasPDF(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        String fichaId = request.getParameter("ficha");
        String fecha = request.getParameter("fecha");
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        List<Asistencia> asistencias;
        
        if (fichaId != null && !fichaId.isEmpty() && fecha != null && !fecha.isEmpty()) {
            asistencias = asistenciaDAO.obtenerPorFichaYFecha(
                Integer.parseInt(fichaId), 
                java.sql.Date.valueOf(fecha)
            );
        } else if (fichaId != null && !fichaId.isEmpty()) {
            asistencias = asistenciaDAO.obtenerPorFicha(Integer.parseInt(fichaId));
        } else {
            // Si es instructor, solo sus fichas; si es admin, todas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                asistencias = new ArrayList<>();
                if (instructor != null) {
                    List<Ficha> fichasInstructor = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
                    for (Ficha ficha : fichasInstructor) {
                        asistencias.addAll(asistenciaDAO.obtenerPorFicha(ficha.getIdFicha()));
                    }
                }
            } else {
                asistencias = asistenciaDAO.obtenerTodas();
            }
        }
        
        ReportePDF.generarReporteAsistencias(response, asistencias);
    }
    
    private void generarReporteAsistenciasExcel(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        String fichaId = request.getParameter("ficha");
        String fecha = request.getParameter("fecha");
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        List<Asistencia> asistencias;
        
        if (fichaId != null && !fichaId.isEmpty() && fecha != null && !fecha.isEmpty()) {
            asistencias = asistenciaDAO.obtenerPorFichaYFecha(
                Integer.parseInt(fichaId), 
                java.sql.Date.valueOf(fecha)
            );
        } else if (fichaId != null && !fichaId.isEmpty()) {
            asistencias = asistenciaDAO.obtenerPorFicha(Integer.parseInt(fichaId));
        } else {
            // Si es instructor, solo sus fichas; si es admin, todas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                asistencias = new ArrayList<>();
                if (instructor != null) {
                    List<Ficha> fichasInstructor = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
                    for (Ficha ficha : fichasInstructor) {
                        asistencias.addAll(asistenciaDAO.obtenerPorFicha(ficha.getIdFicha()));
                    }
                }
            } else {
                asistencias = asistenciaDAO.obtenerTodas();
            }
        }
        
        ReporteExcel.generarReporteAsistencias(response, asistencias);
    }
}
