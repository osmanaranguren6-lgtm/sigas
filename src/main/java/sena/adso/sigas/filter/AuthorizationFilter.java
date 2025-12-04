package sena.adso.sigas.filter;

import sena.adso.sigas.model.Usuario;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filtro de autorización para controlar acceso por roles
 * Verifica que el usuario tenga los permisos necesarios para acceder a ciertos recursos
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebFilter(filterName = "AuthorizationFilter", urlPatterns = {"/admin/*"})
public class AuthorizationFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("AuthorizationFilter inicializado");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        HttpSession session = httpRequest.getSession(false);
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuario") : null;
        
        if (usuario == null) {
            // No hay sesión
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
            return;
        }
        
        // Verificar si es administrador
        if (!"ADMINISTRADOR".equals(usuario.getRol())) {
            // No tiene permisos
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, 
                "No tiene permisos para acceder a este recurso");
            return;
        }
        
        // Usuario autorizado, continuar
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("AuthorizationFilter destruido");
    }
}
