package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IUsuarioDAO;
import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.dao.impl.UsuarioDAOImpl;
import sena.adso.sigas.dao.impl.InstructorDAOImpl;
import sena.adso.sigas.model.Usuario;
import sena.adso.sigas.model.Instructor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet para gestionar el inicio de sesión de usuarios
 * Valida credenciales y crea sesión de usuario
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    
    private IUsuarioDAO usuarioDAO;
    private IInstructorDAO instructorDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        usuarioDAO = new UsuarioDAOImpl();
        instructorDAO = new InstructorDAOImpl();
    }
    
    /**
     * Muestra el formulario de login
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Si ya hay sesión activa, redirigir al dashboard
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("usuario") != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
    
    /**
     * Procesa el inicio de sesión
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validar campos
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Por favor ingrese usuario y contraseña");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }
        
        // Validar credenciales
        Usuario usuario = usuarioDAO.validarCredenciales(username.trim(), password);
        
        if (usuario != null) {
            // Crear sesión
            HttpSession session = request.getSession(true);
            session.setAttribute("usuario", usuario);
            session.setAttribute("idUsuario", usuario.getIdUsuario());
            session.setAttribute("username", usuario.getUsername());
            session.setAttribute("rol", usuario.getRol());
            session.setMaxInactiveInterval(3600); // 1 hora
            
            // Si es instructor, obtener y guardar su idInstructor
            if ("INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                if (instructor != null) {
                    session.setAttribute("idInstructor", instructor.getIdInstructor());
                    System.out.println("Instructor encontrado - ID: " + instructor.getIdInstructor() + 
                                     " - Nombre: " + instructor.getNombres() + " " + instructor.getApellidos());
                } else {
                    System.out.println("ADVERTENCIA: Usuario " + usuario.getUsername() + 
                                     " tiene rol INSTRUCTOR pero no existe en tabla instructores");
                }
            }
            
            // Registrar en log
            System.out.println("Usuario autenticado: " + usuario.getUsername() + " - Rol: " + usuario.getRol());
            
            // Redirigir al dashboard
            response.sendRedirect(request.getContextPath() + "/dashboard");
            
        } else {
            // Credenciales inválidas
            request.setAttribute("error", "Usuario o contraseña incorrectos");
            request.setAttribute("username", username);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet de autenticación de usuarios";
    }
}
