package sena.adso.sigas.filter;

import sena.adso.sigas.model.Usuario;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filtro de autenticación para proteger rutas del sistema
 * Verifica que el usuario esté autenticado antes de acceder a recursos protegidos
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebFilter(filterName = "AuthenticationFilter", urlPatterns = {"/*"})
public class AuthenticationFilter implements Filter {
    
    private static final String[] PUBLIC_URLS = {
        "/login",
        "/logout",
        "/css/",
        "/js/",
        "/img/",
        "/assets/"
    };
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("AuthenticationFilter inicializado");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        String path = requestURI.substring(contextPath.length());
        
        // Verificar si es una URL pública
        if (isPublicURL(path)) {
            chain.doFilter(request, response);
            return;
        }
        
        // Verificar sesión
        HttpSession session = httpRequest.getSession(false);
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuario") : null;
        
        if (usuario == null) {
            // No hay sesión, redirigir al login
            httpResponse.sendRedirect(contextPath + "/login");
            return;
        }
        
        // Usuario autenticado, continuar
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("AuthenticationFilter destruido");
    }
    
    /**
     * Verifica si una URL es pública (no requiere autenticación)
     * 
     * @param path Ruta a verificar
     * @return true si es pública
     */
    private boolean isPublicURL(String path) {
        if (path.equals("/") || path.isEmpty()) {
            return true;
        }
        
        for (String publicUrl : PUBLIC_URLS) {
            if (path.startsWith(publicUrl)) {
                return true;
            }
        }
        
        return false;
    }
}
