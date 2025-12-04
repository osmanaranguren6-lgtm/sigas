package sena.adso.sigas.dao;

import sena.adso.sigas.model.Aprendiz;
import java.util.List;

/**
 * Interfaz DAO para la entidad Aprendiz
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public interface IAprendizDAO {
    boolean crear(Aprendiz aprendiz);
    Aprendiz obtenerPorId(int id);
    Aprendiz obtenerPorDocumento(String documento);
    List<Aprendiz> obtenerTodos();
    List<Aprendiz> obtenerActivos();
    List<Aprendiz> obtenerPorFicha(int idFicha);
    boolean actualizar(Aprendiz aprendiz);
    boolean eliminar(int id);
    boolean cambiarEstado(int id, String estado);
    List<Aprendiz> buscar(String criterio);
}
