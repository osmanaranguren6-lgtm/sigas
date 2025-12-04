package sena.adso.sigas.model;

import java.sql.Timestamp;

/**
 * Clase modelo para la entidad Usuario
 * Representa los usuarios del sistema con sus credenciales y roles
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class Usuario {
    
    private int idUsuario;
    private String username;
    private String password;
    private String rol; // ADMINISTRADOR, INSTRUCTOR
    private String estado; // ACTIVO, INACTIVO
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Constructores
    
    /**
     * Constructor vacío
     */
    public Usuario() {
    }
    
    /**
     * Constructor con parámetros principales
     * 
     * @param username Nombre de usuario
     * @param password Contraseña
     * @param rol Rol del usuario
     */
    public Usuario(String username, String password, String rol) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.estado = "ACTIVO";
    }
    
    /**
     * Constructor completo
     * 
     * @param idUsuario ID del usuario
     * @param username Nombre de usuario
     * @param password Contraseña
     * @param rol Rol del usuario
     * @param estado Estado del usuario
     */
    public Usuario(int idUsuario, String username, String password, String rol, String estado) {
        this.idUsuario = idUsuario;
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.estado = estado;
    }
    
    // Getters y Setters
    
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getRol() {
        return rol;
    }
    
    public void setRol(String rol) {
        this.rol = rol;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }
    
    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
    
    // Métodos de utilidad
    
    /**
     * Verifica si el usuario es administrador
     * 
     * @return true si es administrador
     */
    public boolean isAdministrador() {
        return "ADMINISTRADOR".equals(this.rol);
    }
    
    /**
     * Verifica si el usuario es instructor
     * 
     * @return true si es instructor
     */
    public boolean isInstructor() {
        return "INSTRUCTOR".equals(this.rol);
    }
    
    /**
     * Verifica si el usuario está activo
     * 
     * @return true si está activo
     */
    public boolean isActivo() {
        return "ACTIVO".equals(this.estado);
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", username='" + username + '\'' +
                ", rol='" + rol + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
