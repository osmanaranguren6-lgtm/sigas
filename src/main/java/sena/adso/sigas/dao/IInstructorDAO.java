package sena.adso.sigas.dao;

import sena.adso.sigas.model.Instructor;
import java.util.List;

/**
 * Interfaz DAO para la entidad Instructor
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public interface IInstructorDAO {
    boolean crear(Instructor instructor);
    Instructor obtenerPorId(int id);
    Instructor obtenerPorDocumento(String documento);
    Instructor obtenerPorUsuario(int idUsuario);
    List<Instructor> obtenerTodos();
    List<Instructor> obtenerActivos();
    boolean actualizar(Instructor instructor);
    boolean eliminar(int id);
    boolean cambiarEstado(int id, String estado);
    List<Instructor> buscar(String criterio);
}
