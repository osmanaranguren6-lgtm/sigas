package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IAsistenciaDAO;
import sena.adso.sigas.dao.IAprendizDAO;
import sena.adso.sigas.dao.IFichaDAO;
import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.dao.impl.AsistenciaDAOImpl;
import sena.adso.sigas.dao.impl.AprendizDAOImpl;
import sena.adso.sigas.dao.impl.FichaDAOImpl;
import sena.adso.sigas.dao.impl.InstructorDAOImpl;
import sena.adso.sigas.model.Asistencia;
import sena.adso.sigas.model.Aprendiz;
import sena.adso.sigas.model.Ficha;
import sena.adso.sigas.model.Instructor;
import sena.adso.sigas.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet para gestionar asistencias
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "AsistenciaServlet", urlPatterns = {"/asistencias"})
public class AsistenciaServlet extends HttpServlet {
    
    private IAsistenciaDAO asistenciaDAO;
    private IAprendizDAO aprendizDAO;
    private IFichaDAO fichaDAO;
    private IInstructorDAO instructorDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        asistenciaDAO = new AsistenciaDAOImpl();
        aprendizDAO = new AprendizDAOImpl();
        fichaDAO = new FichaDAOImpl();
        instructorDAO = new InstructorDAOImpl();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "registrar";
        }
        
        switch (action) {
            case "registrar":
                mostrarFormularioRegistro(request, response);
                break;
            case "cargarAprendices":
                cargarAprendices(request, response);
                break;
            case "historial":
                mostrarHistorial(request, response);
                break;
            case "eliminar":
                eliminarAsistencia(request, response);
                break;
            default:
                mostrarFormularioRegistro(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("registrarMasivo".equals(action)) {
            registrarAsistenciaMasiva(request, response);
        } else {
            doGet(request, response);
        }
    }
    
    private void mostrarFormularioRegistro(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Ficha> fichas;
        String rol = (String) request.getSession().getAttribute("rol");
        
        if ("INSTRUCTOR".equals(rol)) {
            // Instructores solo ven sus fichas asignadas
            Integer idInstructor = (Integer) request.getSession().getAttribute("idInstructor");
            System.out.println("DEBUG AsistenciaServlet - Rol: INSTRUCTOR, idInstructor en sesión: " + idInstructor);
            if (idInstructor != null) {
                fichas = fichaDAO.obtenerPorInstructor(idInstructor);
                System.out.println("DEBUG - Fichas encontradas para instructor " + idInstructor + ": " + fichas.size());
            } else {
                System.out.println("ADVERTENCIA - idInstructor es NULL en sesión");
                fichas = new ArrayList<>();
            }
        } else {
            // Administradores ven todas las fichas
            fichas = fichaDAO.obtenerActivas();
            System.out.println("DEBUG - Rol ADMIN, fichas activas: " + fichas.size());
        }
        
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Registrar Asistencia");
        request.getRequestDispatcher("/WEB-INF/views/asistencias/registrar.jsp").forward(request, response);
    }
    
    private void cargarAprendices(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String fichaId = request.getParameter("ficha");
        String fecha = request.getParameter("fecha");
        
        if (fichaId != null && !fichaId.isEmpty()) {
            List<Aprendiz> aprendices = aprendizDAO.obtenerPorFicha(Integer.parseInt(fichaId));
            request.setAttribute("aprendices", aprendices);
            request.setAttribute("fichaSeleccionada", fichaId);
            request.setAttribute("fechaSeleccionada", fecha);
        }
        
        List<Ficha> fichas;
        String rol = (String) request.getSession().getAttribute("rol");
        
        if ("INSTRUCTOR".equals(rol)) {
            Integer idInstructor = (Integer) request.getSession().getAttribute("idInstructor");
            if (idInstructor != null) {
                fichas = fichaDAO.obtenerPorInstructor(idInstructor);
            } else {
                fichas = new ArrayList<>();
            }
        } else {
            fichas = fichaDAO.obtenerActivas();
        }
        
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Registrar Asistencia");
        request.getRequestDispatcher("/WEB-INF/views/asistencias/registrar.jsp").forward(request, response);
    }
    
    private void mostrarHistorial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtener usuario de la sesión
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        String fichaId = request.getParameter("ficha");
        String fechaStr = request.getParameter("fecha");
        List<Asistencia> asistencias;
        List<Ficha> fichas;
        
        // Determinar fichas según rol
        if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
            Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
            if (instructor != null) {
                fichas = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
            } else {
                fichas = new ArrayList<>();
            }
        } else {
            // Admin ve todas las fichas activas
            fichas = fichaDAO.obtenerActivas();
        }
        
        // Obtener asistencias según filtros
        if (fichaId != null && !fichaId.isEmpty() && fechaStr != null && !fechaStr.isEmpty()) {
            int idFicha = Integer.parseInt(fichaId);
            Date fecha = Date.valueOf(fechaStr);
            asistencias = asistenciaDAO.obtenerPorFichaYFecha(idFicha, fecha);
            request.setAttribute("fichaId", fichaId);
            request.setAttribute("fecha", fechaStr);
        } else if (fichaId != null && !fichaId.isEmpty()) {
            asistencias = asistenciaDAO.obtenerPorFicha(Integer.parseInt(fichaId));
            request.setAttribute("fichaId", fichaId);
        } else {
            // Si es instructor, obtener asistencias de sus fichas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                asistencias = new ArrayList<>();
                for (Ficha ficha : fichas) {
                    asistencias.addAll(asistenciaDAO.obtenerPorFicha(ficha.getIdFicha()));
                }
            } else {
                asistencias = asistenciaDAO.obtenerTodas();
            }
        }
        
        request.setAttribute("asistencias", asistencias);
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Historial de Asistencias");
        request.getRequestDispatcher("/WEB-INF/views/asistencias/historial.jsp").forward(request, response);
    }
    
    private void registrarAsistenciaMasiva(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int idFicha = Integer.parseInt(request.getParameter("idFicha"));
            Date fecha = Date.valueOf(request.getParameter("fecha"));
            
            System.out.println("=== REGISTRO MASIVO DE ASISTENCIA ===");
            System.out.println("Ficha: " + idFicha + ", Fecha: " + fecha);
            
            List<Aprendiz> aprendices = aprendizDAO.obtenerPorFicha(idFicha);
            System.out.println("Aprendices en la ficha: " + aprendices.size());
            
            int registrados = 0;
            
            for (Aprendiz aprendiz : aprendices) {
                String estadoParam = request.getParameter("estado_" + aprendiz.getIdAprendiz());
                System.out.println("Aprendiz " + aprendiz.getIdAprendiz() + " - Estado recibido: " + estadoParam);
                
                if (estadoParam != null && !estadoParam.isEmpty()) {
                    boolean existe = asistenciaDAO.existeRegistro(aprendiz.getIdAprendiz(), fecha);
                    System.out.println("  - Ya existe registro: " + existe);
                    
                    if (!existe) {
                        Asistencia asistencia = new Asistencia();
                        asistencia.setIdAprendiz(aprendiz.getIdAprendiz());
                        asistencia.setIdFicha(idFicha); // Usar el idFicha del parámetro
                        asistencia.setFecha(fecha);
                        asistencia.setEstado(estadoParam);
                        
                        String horaEntrada = request.getParameter("horaEntrada_" + aprendiz.getIdAprendiz());
                        if (horaEntrada != null && !horaEntrada.isEmpty()) {
                            asistencia.setHoraEntrada(Time.valueOf(horaEntrada + ":00"));
                        }
                        
                        String observaciones = request.getParameter("obs_" + aprendiz.getIdAprendiz());
                        asistencia.setObservaciones(observaciones);
                        
                        boolean creado = asistenciaDAO.crear(asistencia);
                        System.out.println("  - Resultado crear(): " + creado);
                        
                        if (creado) {
                            registrados++;
                        }
                    } else {
                        System.out.println("  - OMITIDO: Ya existe registro para este aprendiz en esta fecha");
                    }
                } else {
                    System.out.println("  - OMITIDO: Estado vacío o null");
                }
            }
            
            System.out.println("Total registrados: " + registrados);
            System.out.println("=== FIN REGISTRO MASIVO ===");
            
            response.sendRedirect(request.getContextPath() + "/asistencias?action=historial&ficha=" + 
                                idFicha + "&fecha=" + fecha + "&success=registered&count=" + registrados);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/asistencias?error=exception");
        }
    }
    
    private void eliminarAsistencia(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (asistenciaDAO.eliminar(id)) {
                response.sendRedirect(request.getContextPath() + "/asistencias?action=historial&success=deleted");
            } else {
                response.sendRedirect(request.getContextPath() + "/asistencias?action=historial&error=delete");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/asistencias?action=historial&error=exception");
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet para gestión de asistencias";
    }
}
