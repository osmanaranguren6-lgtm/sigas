package sena.adso.sigas.servlet;

import com.google.gson.Gson;
import sena.adso.sigas.dao.IAprendizDAO;
import sena.adso.sigas.dao.impl.AprendizDAOImpl;
import sena.adso.sigas.model.Aprendiz;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ApiAprendicesServlet", urlPatterns = {"/api/aprendices"})
public class ApiAprendicesServlet extends HttpServlet {
    
    private IAprendizDAO aprendizDAO;
    private Gson gson;
    
    @Override
    public void init() throws ServletException {
        super.init();
        aprendizDAO = new AprendizDAOImpl();
        gson = new Gson();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json;charset=UTF-8");
        
        String fichaId = request.getParameter("ficha");
        
        if (fichaId != null && !fichaId.isEmpty()) {
            List<Aprendiz> aprendices = aprendizDAO.obtenerPorFicha(Integer.parseInt(fichaId));
            response.getWriter().write(gson.toJson(aprendices));
        } else {
            response.getWriter().write("[]");
        }
    }
}
