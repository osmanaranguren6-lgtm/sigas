package sena.adso.sigas.servlet;

import sena.adso.sigas.dao.IAprendizDAO;
import sena.adso.sigas.dao.IFichaDAO;
import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.dao.impl.AprendizDAOImpl;
import sena.adso.sigas.dao.impl.FichaDAOImpl;
import sena.adso.sigas.dao.impl.InstructorDAOImpl;
import sena.adso.sigas.model.Aprendiz;
import sena.adso.sigas.model.Ficha;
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
 * Servlet para gestionar aprendices
 * 
 * @author SENA ADSO
 * @version 1.0
 */
@WebServlet(name = "AprendizServlet", urlPatterns = {"/aprendices"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
    maxFileSize = 1024 * 1024 * 5,      // 5 MB
    maxRequestSize = 1024 * 1024 * 10   // 10 MB
)
public class AprendizServlet extends HttpServlet {
    
    private IAprendizDAO aprendizDAO;
    private IFichaDAO fichaDAO;
    private IInstructorDAO instructorDAO;
    
    @Override
    public void init() throws ServletException {
        super.init();
        aprendizDAO = new AprendizDAOImpl();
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
                listarAprendices(request, response);
                break;
            case "nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            case "eliminar":
                eliminarAprendiz(request, response);
                break;
            case "ver":
                verAprendiz(request, response);
                break;
            default:
                listarAprendices(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("crear".equals(action)) {
            crearAprendiz(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarAprendiz(request, response);
        } else {
            doGet(request, response);
        }
    }
    
    private void listarAprendices(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtener usuario de la sesión
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        String busqueda = request.getParameter("busqueda");
        String fichaId = request.getParameter("ficha");
        List<Aprendiz> aprendices;
        List<Ficha> fichas;
        
        // Determinar fichas según rol
        if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
            Instructor instructor = instructorDAO.obtenerPorUsuario(usuario.getIdUsuario());
            if (instructor != null) {
                fichas = fichaDAO.obtenerPorInstructor(instructor.getIdInstructor());
            } else {
                fichas = new java.util.ArrayList<>();
            }
        } else {
            // Admin ve todas las fichas activas
            fichas = fichaDAO.obtenerActivas();
        }
        
        // Obtener aprendices según filtros
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            aprendices = aprendizDAO.buscar(busqueda.trim());
            // Si es instructor, filtrar solo aprendices de sus fichas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                final java.util.Set<Integer> fichasIds = fichas.stream()
                    .map(Ficha::getIdFicha)
                    .collect(java.util.stream.Collectors.toSet());
                aprendices = aprendices.stream()
                    .filter(a -> fichasIds.contains(a.getIdFicha()))
                    .collect(java.util.stream.Collectors.toList());
            }
            request.setAttribute("busqueda", busqueda);
        } else if (fichaId != null && !fichaId.isEmpty()) {
            aprendices = aprendizDAO.obtenerPorFicha(Integer.parseInt(fichaId));
            request.setAttribute("fichaId", fichaId);
        } else {
            // Si es instructor, obtener aprendices de sus fichas
            if (usuario != null && "INSTRUCTOR".equals(usuario.getRol())) {
                aprendices = new java.util.ArrayList<>();
                for (Ficha ficha : fichas) {
                    aprendices.addAll(aprendizDAO.obtenerPorFicha(ficha.getIdFicha()));
                }
            } else {
                aprendices = aprendizDAO.obtenerTodos();
            }
        }
        
        request.setAttribute("aprendices", aprendices);
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Gestión de Aprendices");
        request.getRequestDispatcher("/WEB-INF/views/aprendices/listar.jsp").forward(request, response);
    }
    
    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Ficha> fichas = fichaDAO.obtenerActivas();
        request.setAttribute("fichas", fichas);
        request.setAttribute("titulo", "Nuevo Aprendiz");
        request.getRequestDispatcher("/WEB-INF/views/aprendices/formulario.jsp").forward(request, response);
    }
    
    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Aprendiz aprendiz = aprendizDAO.obtenerPorId(id);
        
        if (aprendiz != null) {
            List<Ficha> fichas = fichaDAO.obtenerActivas();
            request.setAttribute("aprendiz", aprendiz);
            request.setAttribute("fichas", fichas);
            request.setAttribute("titulo", "Editar Aprendiz");
            request.getRequestDispatcher("/WEB-INF/views/aprendices/formulario.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/aprendices?error=notfound");
        }
    }
    
    private void crearAprendiz(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            Aprendiz aprendiz = new Aprendiz();
            aprendiz.setDocumento(request.getParameter("documento"));
            aprendiz.setTipoDocumento(request.getParameter("tipoDocumento"));
            aprendiz.setNombres(request.getParameter("nombres"));
            aprendiz.setApellidos(request.getParameter("apellidos"));
            aprendiz.setEmail(request.getParameter("email"));
            aprendiz.setTelefono(request.getParameter("telefono"));
            aprendiz.setDireccion(request.getParameter("direccion"));
            aprendiz.setFechaNacimiento(Date.valueOf(request.getParameter("fechaNacimiento")));
            aprendiz.setGenero(request.getParameter("genero"));
            aprendiz.setIdFicha(Integer.parseInt(request.getParameter("idFicha")));
            aprendiz.setFechaMatricula(Date.valueOf(request.getParameter("fechaMatricula")));
            aprendiz.setNombreAcudiente(request.getParameter("nombreAcudiente"));
            aprendiz.setTelefonoAcudiente(request.getParameter("telefonoAcudiente"));
            aprendiz.setEstado("ACTIVO");
            
            // Procesar foto
            Part fotoPart = request.getPart("foto");
            if (fotoPart != null && fotoPart.getSize() > 0) {
                String uploadPath = getServletContext().getRealPath("");
                String fotoPath = FileUploadUtil.guardarFoto(fotoPart, uploadPath);
                aprendiz.setFoto(fotoPath);
            }
            
            if (aprendizDAO.crear(aprendiz)) {
                response.sendRedirect(request.getContextPath() + "/aprendices?success=created");
            } else {
                response.sendRedirect(request.getContextPath() + "/aprendices?error=create");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/aprendices?error=exception");
        }
    }
    
    private void actualizarAprendiz(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Aprendiz aprendiz = aprendizDAO.obtenerPorId(id);
            
            if (aprendiz != null) {
                aprendiz.setDocumento(request.getParameter("documento"));
                aprendiz.setTipoDocumento(request.getParameter("tipoDocumento"));
                aprendiz.setNombres(request.getParameter("nombres"));
                aprendiz.setApellidos(request.getParameter("apellidos"));
                aprendiz.setEmail(request.getParameter("email"));
                aprendiz.setTelefono(request.getParameter("telefono"));
                aprendiz.setDireccion(request.getParameter("direccion"));
                aprendiz.setFechaNacimiento(Date.valueOf(request.getParameter("fechaNacimiento")));
                aprendiz.setGenero(request.getParameter("genero"));
                aprendiz.setIdFicha(Integer.parseInt(request.getParameter("idFicha")));
                aprendiz.setFechaMatricula(Date.valueOf(request.getParameter("fechaMatricula")));
                aprendiz.setNombreAcudiente(request.getParameter("nombreAcudiente"));
                aprendiz.setTelefonoAcudiente(request.getParameter("telefonoAcudiente"));
                
                String estado = request.getParameter("estado");
                if (estado != null) {
                    aprendiz.setEstado(estado);
                }
                
                // Procesar foto
                Part fotoPart = request.getPart("foto");
                if (fotoPart != null && fotoPart.getSize() > 0) {
                    String uploadPath = getServletContext().getRealPath("");
                    // Eliminar foto anterior si existe
                    if (aprendiz.getFoto() != null) {
                        FileUploadUtil.eliminarFoto(aprendiz.getFoto(), uploadPath);
                    }
                    // Guardar nueva foto
                    String fotoPath = FileUploadUtil.guardarFoto(fotoPart, uploadPath);
                    aprendiz.setFoto(fotoPath);
                }
                
                if (aprendizDAO.actualizar(aprendiz)) {
                    response.sendRedirect(request.getContextPath() + "/aprendices?success=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/aprendices?error=update");
                }
            } else {
                response.sendRedirect(request.getContextPath() + "/aprendices?error=notfound");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/aprendices?error=exception");
        }
    }
    
    private void eliminarAprendiz(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (aprendizDAO.eliminar(id)) {
                response.sendRedirect(request.getContextPath() + "/aprendices?success=deleted");
            } else {
                response.sendRedirect(request.getContextPath() + "/aprendices?error=delete");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/aprendices?error=exception");
        }
    }
    
    private void verAprendiz(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Aprendiz aprendiz = aprendizDAO.obtenerPorId(id);
        
        if (aprendiz != null) {
            request.setAttribute("aprendiz", aprendiz);
            request.setAttribute("titulo", "Detalle del Aprendiz");
            request.getRequestDispatcher("/WEB-INF/views/aprendices/ver.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/aprendices?error=notfound");
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet para gestión de aprendices";
    }
}
