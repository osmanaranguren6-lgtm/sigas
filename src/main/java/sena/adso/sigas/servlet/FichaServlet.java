package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IFichaDAO;
import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.dao.impl.FichaDAOImpl;
import sena.adso.sigas.dao.impl.InstructorDAOImpl;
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
import java.util.List;

/**
 * Servlet para gestionar fichas de formación
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "FichaServlet", urlPatterns = {"/fichas"})
public class FichaServlet extends HttpServlet {
    
    private IFichaDAO fichaDAO;
    private IInstructorDAO instructorDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        fichaDAO = new FichaDAOImpl();
        instructorDAO = new InstructorDAOImpl();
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
                listarFichas(request, response);
                break;
            case "nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            case "eliminar":
                eliminarFicha(request, response);
                break;
            case "ver":
                verFicha(request, response);
                break;
            default:
                listarFichas(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("crear".equals(action)) {
            crearFicha(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarFicha(request, response);
        } else {
            doGet(request, response);
        }
    }
    
    private void listarFichas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtener usuario de la sesión
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        String busqueda = request.getParameter("busqueda");
        List<Ficha> fichas;
        
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            fichas = fichaDAO.buscar(busqueda.trim());
            // Si es instructor, filtrar solo sus fichas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                if (instructor != null) {
                    final int idInstructor = instructor.getIdInstructor();
                    fichas = fichas.stream()
                        .filter(f -> f.getIdInstructorLider() == idInstructor)
                        .collect(java.util.stream.Collectors.toList());
                }
            }
            request.setAttribute("busqueda", busqueda);
        } else {
            // Si es instructor, solo mostrar sus fichas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
                if (instructor != null) {
                    fichas = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
                } else {
                    fichas = new java.util.ArrayList<>();
                }
            } else {
                // Si es admin o cualquier otro rol, mostrar todas
                fichas = fichaDAO.obtenerTodas();
            }
        }
        
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Gestión de Fichas");
        request.getRequestDispatcher("/WEB-INF/views/fichas/listar.jsp").forward(request, response);
    }
    
    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Instructor> instructores = instructorDAO.obtenerActivos();
        request.setAttribute("instructores", instructores);
        request.setAttribute("titulo", "Nueva Ficha");
        request.getRequestDispatcher("/WEB-INF/views/fichas/formulario.jsp").forward(request, response);
    }
    
    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Ficha ficha = fichaDAO.obtenerPorId(id);
        
        if (ficha != null) {
            List<Instructor> instructores = instructorDAO.obtenerActivos();
            request.setAttribute("ficha", ficha);
            request.setAttribute("instructores", instructores);
            request.setAttribute("titulo", "Editar Ficha");
            request.getRequestDispatcher("/WEB-INF/views/fichas/formulario.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/fichas?error=notfound");
        }
    }
    
    private void crearFicha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            Ficha ficha = new Ficha();
            ficha.setCodigoFicha(request.getParameter("codigoFicha"));
            ficha.setNombrePrograma(request.getParameter("nombrePrograma"));
            ficha.setNivelFormacion(request.getParameter("nivelFormacion"));
            ficha.setJornada(request.getParameter("jornada"));
            
            String idInstructor = request.getParameter("idInstructorLider");
            if (idInstructor != null && !idInstructor.isEmpty()) {
                ficha.setIdInstructorLider(Integer.parseInt(idInstructor));
            }
            
            ficha.setFechaInicio(Date.valueOf(request.getParameter("fechaInicio")));
            ficha.setFechaFin(Date.valueOf(request.getParameter("fechaFin")));
            ficha.setEstado("ACTIVA");
            ficha.setObservaciones(request.getParameter("observaciones"));
            
            if (fichaDAO.crear(ficha)) {
                response.sendRedirect(request.getContextPath() + "/fichas?success=created");
            } else {
                response.sendRedirect(request.getContextPath() + "/fichas?error=create");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/fichas?error=exception");
        }
    }
    
    private void actualizarFicha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Ficha ficha = fichaDAO.obtenerPorId(id);
            
            if (ficha != null) {
                ficha.setCodigoFicha(request.getParameter("codigoFicha"));
                ficha.setNombrePrograma(request.getParameter("nombrePrograma"));
                ficha.setNivelFormacion(request.getParameter("nivelFormacion"));
                ficha.setJornada(request.getParameter("jornada"));
                
                String idInstructor = request.getParameter("idInstructorLider");
                if (idInstructor != null && !idInstructor.isEmpty()) {
                    ficha.setIdInstructorLider(Integer.parseInt(idInstructor));
                } else {
                    ficha.setIdInstructorLider(null);
                }
                
                ficha.setFechaInicio(Date.valueOf(request.getParameter("fechaInicio")));
                ficha.setFechaFin(Date.valueOf(request.getParameter("fechaFin")));
                
                String estado = request.getParameter("estado");
                if (estado != null) {
                    ficha.setEstado(estado);
                }
                
                ficha.setObservaciones(request.getParameter("observaciones"));
                
                if (fichaDAO.actualizar(ficha)) {
                    response.sendRedirect(request.getContextPath() + "/fichas?success=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/fichas?error=update");
                }
            } else {
                response.sendRedirect(request.getContextPath() + "/fichas?error=notfound");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/fichas?error=exception");
        }
    }
    
    private void eliminarFicha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (fichaDAO.eliminar(id)) {
                response.sendRedirect(request.getContextPath() + "/fichas?success=deleted");
            } else {
                response.sendRedirect(request.getContextPath() + "/fichas?error=delete");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/fichas?error=exception");
        }
    }
    
    private void verFicha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Ficha ficha = fichaDAO.obtenerPorId(id);
        
        if (ficha != null) {
            request.setAttribute("ficha", ficha);
            request.setAttribute("titulo", "Detalle de la Ficha");
            request.getRequestDispatcher("/WEB-INF/views/fichas/ver.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/fichas?error=notfound");
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet para gestión de fichas de formación";
    }
}
