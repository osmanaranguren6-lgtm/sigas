package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IUsuarioDAO;
import sena.adso.sigas.dao.impl.UsuarioDAOImpl;
import sena.adso.sigas.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet para gestionar usuarios del sistema
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "UsuarioServlet", urlPatterns = {"/usuarios"})
public class UsuarioServlet extends HttpServlet {
    
    private IUsuarioDAO usuarioDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        usuarioDAO = new UsuarioDAOImpl();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "listar";
        }
        
        switch (action) {
            case "listar":
                listarUsuarios(request, response);
                break;
            default:
                listarUsuarios(request, response);
                break;
        }
    }
    
    private void listarUsuarios(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Usuario> usuarios = usuarioDAO.obtenerTodos();
        request.setAttribute("usuarios", usuarios);
        request.setAttribute("titulo", "Gestión de Usuarios");
        
        // Mostrar página mejorada con Bootstrap
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html lang='es'><head>");
        response.getWriter().println("<meta charset='UTF-8'>");
        response.getWriter().println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        response.getWriter().println("<title>Usuarios - SIGAS</title>");
        response.getWriter().println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>");
        response.getWriter().println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css'>");
        response.getWriter().println("</head><body class='bg-light'>");
        
        response.getWriter().println("<div class='container mt-5'>");
        response.getWriter().println("<div class='card shadow'>");
        response.getWriter().println("<div class='card-header bg-primary text-white'>");
        response.getWriter().println("<h3><i class='bi bi-people-fill me-2'></i>Gestión de Usuarios</h3>");
        response.getWriter().println("</div>");
        response.getWriter().println("<div class='card-body'>");
        
        response.getWriter().println("<div class='alert alert-info'>");
        response.getWriter().println("<i class='bi bi-info-circle me-2'></i>Total de usuarios: <strong>" + usuarios.size() + "</strong>");
        response.getWriter().println("</div>");
        
        response.getWriter().println("<div class='table-responsive'>");
        response.getWriter().println("<table class='table table-striped table-hover'>");
        response.getWriter().println("<thead class='table-dark'>");
        response.getWriter().println("<tr>");
        response.getWriter().println("<th>ID</th>");
        response.getWriter().println("<th>Usuario</th>");
        response.getWriter().println("<th>Rol</th>");
        response.getWriter().println("<th>Estado</th>");
        response.getWriter().println("<th>Fecha Creación</th>");
        response.getWriter().println("</tr>");
        response.getWriter().println("</thead>");
        response.getWriter().println("<tbody>");
        
        for (Usuario usuario : usuarios) {
            response.getWriter().println("<tr>");
            response.getWriter().println("<td>" + usuario.getIdUsuario() + "</td>");
            response.getWriter().println("<td><i class='bi bi-person-circle me-2'></i>" + usuario.getUsername() + "</td>");
            
            String rolBadge = usuario.getRol().equals("ADMINISTRADOR") ? 
                "<span class='badge bg-danger'>ADMINISTRADOR</span>" : 
                "<span class='badge bg-primary'>INSTRUCTOR</span>";
            response.getWriter().println("<td>" + rolBadge + "</td>");
            
            String estadoBadge = usuario.getEstado().equals("ACTIVO") ? 
                "<span class='badge bg-success'>ACTIVO</span>" : 
                "<span class='badge bg-secondary'>INACTIVO</span>";
            response.getWriter().println("<td>" + estadoBadge + "</td>");
            
            response.getWriter().println("<td>" + (usuario.getFechaCreacion() != null ? usuario.getFechaCreacion().toString() : "N/A") + "</td>");
            response.getWriter().println("</tr>");
        }
        
        response.getWriter().println("</tbody>");
        response.getWriter().println("</table>");
        response.getWriter().println("</div>");
        
        response.getWriter().println("<div class='mt-3'>");
        response.getWriter().println("<a href='" + request.getContextPath() + "/dashboard' class='btn btn-secondary'>");
        response.getWriter().println("<i class='bi bi-arrow-left me-2'></i>Volver al Dashboard");
        response.getWriter().println("</a>");
        response.getWriter().println("</div>");
        
        response.getWriter().println("</div>");
        response.getWriter().println("</div>");
        response.getWriter().println("</div>");
        
        response.getWriter().println("</body></html>");
    }
}
