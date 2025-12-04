package sena.adso.sigas.dao;

import sena.adso.sigas.model.Asistencia;
import java.sql.Date;
import java.util.List;

/**
 * Interfaz DAO para la entidad Asistencia
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public interface IAsistenciaDAO {
    boolean crear(Asistencia asistencia);
    Asistencia obtenerPorId(int id);
    List<Asistencia> obtenerTodas();
    List<Asistencia> obtenerPorAprendiz(int idAprendiz);
    List<Asistencia> obtenerPorFicha(int idFicha);
    List<Asistencia> obtenerPorFichaYFecha(int idFicha, Date fecha);
    boolean actualizar(Asistencia asistencia);
    boolean eliminar(int id);
    boolean existeRegistro(int idAprendiz, Date fecha);
    int contarPorAprendizYEstado(int idAprendiz, String estado);
}
