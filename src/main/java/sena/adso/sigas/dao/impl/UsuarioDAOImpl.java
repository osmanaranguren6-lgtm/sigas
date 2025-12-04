package sena.adso.sigas.dao.impl;

import sena.adso.sigas.config.DatabaseConnection;
import sena.adso.sigas.dao.IUsuarioDAO;
import sena.adso.sigas.model.Usuario;
import sena.adso.sigas.util.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para la entidad Usuario
 * Maneja todas las operaciones de base de datos relacionadas con usuarios
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class UsuarioDAOImpl implements IUsuarioDAO {
    
    private final DatabaseConnection dbConnection;
    
    /**
     * Constructor que inicializa la conexión a la base de datos
     */
    public UsuarioDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public boolean crear(Usuario usuario) {
        String sql = "INSERT INTO usuarios (username, password, rol, estado) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, usuario.getUsername());
            pstmt.setString(2, usuario.getPassword());
            pstmt.setString(3, usuario.getRol());
            pstmt.setString(4, usuario.getEstado());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        usuario.setIdUsuario(rs.getInt(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al crear usuario", e);
        }
        
        return false;
    }
    
    @Override
    public Usuario obtenerPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al obtener usuario por ID", e);
        }
        
        return null;
    }
    
    @Override
    public Usuario obtenerPorUsername(String username) {
        String sql = "SELECT * FROM usuarios WHERE username = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al obtener usuario por username", e);
        }
        
        return null;
    }
    
    @Override
    public List<Usuario> obtenerTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY fecha_creacion DESC";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                usuarios.add(mapearUsuario(rs));
            }
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al obtener todos los usuarios", e);
        }
        
        return usuarios;
    }
    
    @Override
    public boolean actualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET username = ?, password = ?, rol = ?, estado = ? WHERE id_usuario = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, usuario.getUsername());
            pstmt.setString(2, usuario.getPassword());
            pstmt.setString(3, usuario.getRol());
            pstmt.setString(4, usuario.getEstado());
            pstmt.setInt(5, usuario.getIdUsuario());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al actualizar usuario", e);
        }
        
        return false;
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al eliminar usuario", e);
        }
        
        return false;
    }
    
    @Override
    public Usuario validarCredenciales(String username, String password) {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ? AND estado = 'ACTIVO'";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al validar credenciales", e);
        }
        
        return null;
    }
    
    @Override
    public List<Usuario> obtenerPorRol(String rol) {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE rol = ? ORDER BY username";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, rol);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    usuarios.add(mapearUsuario(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al obtener usuarios por rol", e);
        }
        
        return usuarios;
    }
    
    @Override
    public boolean cambiarEstado(int id, String estado) {
        String sql = "UPDATE usuarios SET estado = ? WHERE id_usuario = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, estado);
            pstmt.setInt(2, id);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("UsuarioDAOImpl", "Error al cambiar estado de usuario", e);
        }
        
        return false;
    }
    
    /**
     * Mapea un ResultSet a un objeto Usuario
     * 
     * @param rs ResultSet con los datos del usuario
     * @return Objeto Usuario
     * @throws SQLException Si hay error al leer los datos
     */
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(rs.getInt("id_usuario"));
        usuario.setUsername(rs.getString("username"));
        usuario.setPassword(rs.getString("password"));
        usuario.setRol(rs.getString("rol"));
        usuario.setEstado(rs.getString("estado"));
        usuario.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        usuario.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        return usuario;
    }
}
