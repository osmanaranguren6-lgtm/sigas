package sena.adso.sigas.dao;

import sena.adso.sigas.model.Ficha;
import java.util.List;

/**
 * Interfaz DAO para la entidad Ficha
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public interface IFichaDAO {
    boolean crear(Ficha ficha);
    Ficha obtenerPorId(int id);
    Ficha obtenerPorCodigo(String codigo);
    List<Ficha> obtenerTodas();
    List<Ficha> obtenerActivas();
    boolean actualizar(Ficha ficha);
    boolean eliminar(int id);
    boolean cambiarEstado(int id, String estado);
    List<Ficha> buscar(String criterio);
    List<Ficha> obtenerPorInstructor(int idInstructor);
}
