package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.dao.IUsuarioDAO;
import sena.adso.sigas.dao.impl.InstructorDAOImpl;
import sena.adso.sigas.dao.impl.UsuarioDAOImpl;
import sena.adso.sigas.model.Instructor;
import sena.adso.sigas.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import sena.adso.sigas.util.FileUploadUtil;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

/**
 * Servlet para gestionar operaciones CRUD de Instructores
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "InstructorServlet", urlPatterns = {"/instructores"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
    maxFileSize = 1024 * 1024 * 5,      // 5 MB
    maxRequestSize = 1024 * 1024 * 10   // 10 MB
)
public class InstructorServlet extends HttpServlet {
    
    private IInstructorDAO instructorDAO;
    private IUsuarioDAO usuarioDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        instructorDAO = new InstructorDAOImpl();
        usuarioDAO = new UsuarioDAOImpl();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Verificar que solo ADMIN puede acceder
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        if (usuario == null || (!"ADMIN".equals(usuario.getRol()) && !"ADMINISTRADOR".equals(usuario.getRol()))) {
            response.sendRedirect(request.getContextPath() + "/dashboard?error=unauthorized");
            return;
        }
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "listar";
        }
        
        switch (action) {
            case "listar":
                listarInstructores(request, response);
                break;
            case "nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            case "eliminar":
                eliminarInstructor(request, response);
                break;
            case "ver":
                verInstructor(request, response);
                break;
            default:
                listarInstructores(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Verificar que solo ADMIN puede acceder
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        if (usuario == null || (!"ADMIN".equals(usuario.getRol()) && !"ADMINISTRADOR".equals(usuario.getRol()))) {
            response.sendRedirect(request.getContextPath() + "/dashboard?error=unauthorized");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("crear".equals(action)) {
            crearInstructor(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarInstructor(request, response);
        } else {
            doGet(request, response);
        }
    }
    
    private void listarInstructores(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String busqueda = request.getParameter("busqueda");
        List<Instructor> instructores;
        
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            instructores = instructorDAO.buscar(busqueda.trim());
            request.setAttribute("busqueda", busqueda);
        } else {
            instructores = instructorDAO.obtenerTodos();
        }
        
        request.setAttribute("instructores", instructores);
        request.setAttribute("titulo", "Gestión de Instructores");
        request.getRequestDispatcher("/WEB-INF/views/instructores/listar.jsp").forward(request, response);
    }
    
    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setAttribute("titulo", "Nuevo Instructor");
        request.getRequestDispatcher("/WEB-INF/views/instructores/formulario.jsp").forward(request, response);
    }
    
    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Instructor instructor = instructorDAO.obtenerPorId(id);
        
        if (instructor != null) {
            request.setAttribute("instructor", instructor);
            request.setAttribute("titulo", "Editar Instructor");
            request.getRequestDispatcher("/WEB-INF/views/instructores/formulario.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/instructores?error=notfound");
        }
    }
    
    private void crearInstructor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Crear usuario primero
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            
            Usuario usuario = new Usuario(username, password, "INSTRUCTOR");
            
            if (usuarioDAO.crear(usuario)) {
                // Crear instructor
                Instructor instructor = new Instructor();
                instructor.setIdUsuario(usuario.getIdUsuario());
                instructor.setDocumento(request.getParameter("documento"));
                instructor.setTipoDocumento(request.getParameter("tipoDocumento"));
                instructor.setNombres(request.getParameter("nombres"));
                instructor.setApellidos(request.getParameter("apellidos"));
                instructor.setEmail(request.getParameter("email"));
                instructor.setTelefono(request.getParameter("telefono"));
                instructor.setDireccion(request.getParameter("direccion"));
                instructor.setEspecialidad(request.getParameter("especialidad"));
                
                String fechaVinculacion = request.getParameter("fechaVinculacion");
                if (fechaVinculacion != null && !fechaVinculacion.isEmpty()) {
                    instructor.setFechaVinculacion(Date.valueOf(fechaVinculacion));
                }
                
                // Procesar foto
                Part fotoPart = request.getPart("foto");
                if (fotoPart != null && fotoPart.getSize() > 0) {
                    String uploadPath = getServletContext().getRealPath("");
                    String fotoPath = FileUploadUtil.guardarFoto(fotoPart, uploadPath);
                    instructor.setFoto(fotoPath);
                }
                
                instructor.setEstado("ACTIVO");
                
                if (instructorDAO.crear(instructor)) {
                    response.sendRedirect(request.getContextPath() + "/instructores?success=created");
                } else {
                    response.sendRedirect(request.getContextPath() + "/instructores?error=create");
                }
            } else {
                response.sendRedirect(request.getContextPath() + "/instructores?error=user");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/instructores?error=exception");
        }
    }
    
    private void actualizarInstructor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Instructor instructor = instructorDAO.obtenerPorId(id);
            
            if (instructor != null) {
                instructor.setDocumento(request.getParameter("documento"));
                instructor.setTipoDocumento(request.getParameter("tipoDocumento"));
                instructor.setNombres(request.getParameter("nombres"));
                instructor.setApellidos(request.getParameter("apellidos"));
                instructor.setEmail(request.getParameter("email"));
                instructor.setTelefono(request.getParameter("telefono"));
                instructor.setDireccion(request.getParameter("direccion"));
                instructor.setEspecialidad(request.getParameter("especialidad"));
                
                String fechaVinculacion = request.getParameter("fechaVinculacion");
                if (fechaVinculacion != null && !fechaVinculacion.isEmpty()) {
                    instructor.setFechaVinculacion(Date.valueOf(fechaVinculacion));
                }
                
                String estado = request.getParameter("estado");
                if (estado != null) {
                    instructor.setEstado(estado);
                }
                
                // Procesar foto
                Part fotoPart = request.getPart("foto");
                if (fotoPart != null && fotoPart.getSize() > 0) {
                    String uploadPath = getServletContext().getRealPath("");
                    // Eliminar foto anterior si existe
                    if (instructor.getFoto() != null) {
                        FileUploadUtil.eliminarFoto(instructor.getFoto(), uploadPath);
                    }
                    // Guardar nueva foto
                    String fotoPath = FileUploadUtil.guardarFoto(fotoPart, uploadPath);
                    instructor.setFoto(fotoPath);
                }
                
                if (instructorDAO.actualizar(instructor)) {
                    response.sendRedirect(request.getContextPath() + "/instructores?success=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/instructores?error=update");
                }
            } else {
                response.sendRedirect(request.getContextPath() + "/instructores?error=notfound");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/instructores?error=exception");
        }
    }
    
    private void eliminarInstructor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (instructorDAO.eliminar(id)) {
                response.sendRedirect(request.getContextPath() + "/instructores?success=deleted");
            } else {
                response.sendRedirect(request.getContextPath() + "/instructores?error=delete");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/instructores?error=exception");
        }
    }
    
    private void verInstructor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Instructor instructor = instructorDAO.obtenerPorId(id);
        
        if (instructor != null) {
            request.setAttribute("instructor", instructor);
            request.setAttribute("titulo", "Detalle del Instructor");
            request.getRequestDispatcher("/WEB-INF/views/instructores/ver.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/instructores?error=notfound");
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet para gestión de instructores";
    }
}
