package sena.adso.sigas.dao;

import sena.adso.sigas.model.Usuario;
import java.util.List;

/**
 * Interfaz DAO para la entidad Usuario
 * Define las operaciones CRUD y consultas específicas
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public interface IUsuarioDAO {
    
    /**
     * Crea un nuevo usuario en la base de datos
     * 
     * @param usuario Objeto Usuario a crear
     * @return true si se creó exitosamente
     */
    boolean crear(Usuario usuario);
    
    /**
     * Obtiene un usuario por su ID
     * 
     * @param id ID del usuario
     * @return Objeto Usuario o null si no existe
     */
    Usuario obtenerPorId(int id);
    
    /**
     * Obtiene un usuario por su username
     * 
     * @param username Nombre de usuario
     * @return Objeto Usuario o null si no existe
     */
    Usuario obtenerPorUsername(String username);
    
    /**
     * Obtiene todos los usuarios
     * 
     * @return Lista de usuarios
     */
    List<Usuario> obtenerTodos();
    
    /**
     * Actualiza un usuario existente
     * 
     * @param usuario Objeto Usuario con los datos actualizados
     * @return true si se actualizó exitosamente
     */
    boolean actualizar(Usuario usuario);
    
    /**
     * Elimina un usuario por su ID
     * 
     * @param id ID del usuario a eliminar
     * @return true si se eliminó exitosamente
     */
    boolean eliminar(int id);
    
    /**
     * Valida las credenciales de un usuario
     * 
     * @param username Nombre de usuario
     * @param password Contraseña
     * @return Objeto Usuario si las credenciales son válidas, null en caso contrario
     */
    Usuario validarCredenciales(String username, String password);
    
    /**
     * Obtiene usuarios por rol
     * 
     * @param rol Rol del usuario (ADMINISTRADOR, INSTRUCTOR)
     * @return Lista de usuarios con el rol especificado
     */
    List<Usuario> obtenerPorRol(String rol);
    
    /**
     * Cambia el estado de un usuario
     * 
     * @param id ID del usuario
     * @param estado Nuevo estado (ACTIVO, INACTIVO)
     * @return true si se cambió exitosamente
     */
    boolean cambiarEstado(int id, String estado);
}
