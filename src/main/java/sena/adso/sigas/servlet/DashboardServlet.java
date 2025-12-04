package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.dao.IFichaDAO;
import sena.adso.sigas.dao.IAprendizDAO;
import sena.adso.sigas.dao.IAsistenciaDAO;
import sena.adso.sigas.dao.impl.InstructorDAOImpl;
import sena.adso.sigas.dao.impl.FichaDAOImpl;
import sena.adso.sigas.dao.impl.AprendizDAOImpl;
import sena.adso.sigas.dao.impl.AsistenciaDAOImpl;
import sena.adso.sigas.model.Usuario;
import sena.adso.sigas.model.Instructor;
import sena.adso.sigas.model.Ficha;
import sena.adso.sigas.model.Aprendiz;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

/**
 * Servlet para el dashboard principal del sistema
 * Muestra estadísticas y accesos rápidos según el rol del usuario
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/dashboard", "/index"})
public class DashboardServlet extends HttpServlet {
    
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
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        String rol = usuario.getRol();
        
        System.out.println("=== DEBUG Dashboard ===");
        System.out.println("Usuario: " + usuario.getUsername());
        System.out.println("Rol: " + rol);
        
        // Redirigir según el rol (soporta ADMIN y ADMINISTRADOR)
        if ("ADMIN".equals(rol) || "ADMINISTRADOR".equals(rol)) {
            System.out.println("Redirigiendo a dashboard_admin.jsp");
            mostrarDashboardAdmin(request, response);
        } else if ("INSTRUCTOR".equals(rol)) {
            System.out.println("Redirigiendo a dashboard_instructor.jsp");
            mostrarDashboardInstructor(request, response, usuario);
        } else {
            // Por defecto, mostrar dashboard básico
            System.out.println("Rol no reconocido: " + rol + ", mostrando dashboard básico");
            request.setAttribute("titulo", "Dashboard - SIGAS");
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
        }
    }
    
    private void mostrarDashboardAdmin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Cargar estadísticas para ADMIN (todos los datos)
        int totalInstructores = instructorDAO.obtenerActivos().size();
        int totalFichas = fichaDAO.obtenerActivas().size();
        int totalAprendices = aprendizDAO.obtenerTodos().size();
        
        // Asistencias de hoy
        Date hoy = Date.valueOf(LocalDate.now());
        int asistenciasHoy = asistenciaDAO.obtenerTodas().stream()
            .filter(a -> a.getFecha().equals(hoy))
            .mapToInt(a -> 1)
            .sum();
        
        request.setAttribute("totalInstructores", totalInstructores);
        request.setAttribute("totalFichas", totalFichas);
        request.setAttribute("totalAprendices", totalAprendices);
        request.setAttribute("asistenciasHoy", asistenciasHoy);
        request.setAttribute("titulo", "Dashboard Administrador");
        
        request.getRequestDispatcher("/WEB-INF/views/dashboard_admin.jsp").forward(request, response);
    }
    
    private void mostrarDashboardInstructor(HttpServletRequest request, HttpServletResponse response, Usuario usuario)
            throws ServletException, IOException {
        
        // Obtener instructor
        Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
        
        if (instructor != null) {
            // Obtener fichas del instructor
            List<Ficha> fichas = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
            
            // Contar aprendices de sus fichas
            int totalAprendices = 0;
            for (Ficha ficha : fichas) {
                totalAprendices += aprendizDAO.obtenerPorFicha(ficha.getIdFicha()).size();
            }
            
            // Asistencias de hoy de sus fichas
            Date hoy = Date.valueOf(LocalDate.now());
            int asistenciasHoy = 0;
            for (Ficha ficha : fichas) {
                asistenciasHoy += asistenciaDAO.obtenerPorFichaYFecha(ficha.getIdFicha(), hoy).size();
            }
            
            request.setAttribute("totalFichas", fichas.size());
            request.setAttribute("totalAprendices", totalAprendices);
            request.setAttribute("asistenciasHoy", asistenciasHoy);
            request.setAttribute("fichas", fichas);
        } else {
            request.setAttribute("totalFichas", 0);
            request.setAttribute("totalAprendices", 0);
            request.setAttribute("asistenciasHoy", 0);
            request.setAttribute("fichas", new ArrayList<>());
        }
        
        request.setAttribute("titulo", "Dashboard Instructor");
        request.getRequestDispatcher("/WEB-INF/views/dashboard_instructor.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet del dashboard principal con dashboards separados por rol";
    }
}
