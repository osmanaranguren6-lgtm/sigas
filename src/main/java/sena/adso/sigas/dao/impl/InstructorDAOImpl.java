package sena.adso.sigas.dao.impl;

import sena.adso.sigas.config.DatabaseConnection;
import sena.adso.sigas.dao.IInstructorDAO;
import sena.adso.sigas.model.Instructor;
import sena.adso.sigas.util.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para la entidad Instructor
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class InstructorDAOImpl implements IInstructorDAO {
    
    private final DatabaseConnection dbConnection;
    
    public InstructorDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public boolean crear(Instructor instructor) {
        String sql = "INSERT INTO instructores (id_usuario, documento, tipo_documento, nombres, apellidos, " +
                     "email, telefono, direccion, especialidad, foto, fecha_vinculacion, estado) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, instructor.getIdUsuario());
            pstmt.setString(2, instructor.getDocumento());
            pstmt.setString(3, instructor.getTipoDocumento());
            pstmt.setString(4, instructor.getNombres());
            pstmt.setString(5, instructor.getApellidos());
            pstmt.setString(6, instructor.getEmail());
            pstmt.setString(7, instructor.getTelefono());
            pstmt.setString(8, instructor.getDireccion());
            pstmt.setString(9, instructor.getEspecialidad());
            pstmt.setString(10, instructor.getFoto());
            pstmt.setDate(11, instructor.getFechaVinculacion());
            pstmt.setString(12, instructor.getEstado());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        instructor.setIdInstructor(rs.getInt(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al crear instructor", e);
        }
        
        return false;
    }
    
    @Override
    public Instructor obtenerPorId(int id) {
        String sql = "SELECT * FROM instructores WHERE id_instructor = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearInstructor(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al obtener instructor por ID", e);
        }
        
        return null;
    }
    
    @Override
    public Instructor obtenerPorDocumento(String documento) {
        String sql = "SELECT * FROM instructores WHERE documento = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, documento);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearInstructor(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al obtener instructor por documento", e);
        }
        
        return null;
    }
    
    @Override
    public Instructor obtenerPorUsuario(int idUsuario) {
        String sql = "SELECT * FROM instructores WHERE id_usuario = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUsuario);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearInstructor(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al obtener instructor por usuario", e);
        }
        
        return null;
    }
    
    @Override
    public List<Instructor> obtenerTodos() {
        List<Instructor> instructores = new ArrayList<>();
        String sql = "SELECT * FROM instructores ORDER BY apellidos, nombres";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                instructores.add(mapearInstructor(rs));
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al obtener todos los instructores", e);
        }
        
        return instructores;
    }
    
    @Override
    public List<Instructor> obtenerActivos() {
        List<Instructor> instructores = new ArrayList<>();
        String sql = "SELECT * FROM instructores WHERE estado = 'ACTIVO' ORDER BY apellidos, nombres";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                instructores.add(mapearInstructor(rs));
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al obtener instructores activos", e);
        }
        
        return instructores;
    }
    
    @Override
    public boolean actualizar(Instructor instructor) {
        String sql = "UPDATE instructores SET documento = ?, tipo_documento = ?, nombres = ?, apellidos = ?, " +
                     "email = ?, telefono = ?, direccion = ?, especialidad = ?, foto = ?, " +
                     "fecha_vinculacion = ?, estado = ? WHERE id_instructor = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, instructor.getDocumento());
            pstmt.setString(2, instructor.getTipoDocumento());
            pstmt.setString(3, instructor.getNombres());
            pstmt.setString(4, instructor.getApellidos());
            pstmt.setString(5, instructor.getEmail());
            pstmt.setString(6, instructor.getTelefono());
            pstmt.setString(7, instructor.getDireccion());
            pstmt.setString(8, instructor.getEspecialidad());
            pstmt.setString(9, instructor.getFoto());
            pstmt.setDate(10, instructor.getFechaVinculacion());
            pstmt.setString(11, instructor.getEstado());
            pstmt.setInt(12, instructor.getIdInstructor());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al actualizar instructor", e);
        }
        
        return false;
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM instructores WHERE id_instructor = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al eliminar instructor", e);
        }
        
        return false;
    }
    
    @Override
    public boolean cambiarEstado(int id, String estado) {
        String sql = "UPDATE instructores SET estado = ? WHERE id_instructor = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, estado);
            pstmt.setInt(2, id);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al cambiar estado de instructor", e);
        }
        
        return false;
    }
    
    @Override
    public List<Instructor> buscar(String criterio) {
        List<Instructor> instructores = new ArrayList<>();
        String sql = "SELECT * FROM instructores WHERE " +
                     "documento LIKE ? OR nombres LIKE ? OR apellidos LIKE ? OR email LIKE ? " +
                     "ORDER BY apellidos, nombres";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + criterio + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    instructores.add(mapearInstructor(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("InstructorDAOImpl", "Error al buscar instructores", e);
        }
        
        return instructores;
    }
    
    private Instructor mapearInstructor(ResultSet rs) throws SQLException {
        Instructor instructor = new Instructor();
        instructor.setIdInstructor(rs.getInt("id_instructor"));
        instructor.setIdUsuario(rs.getInt("id_usuario"));
        instructor.setDocumento(rs.getString("documento"));
        instructor.setTipoDocumento(rs.getString("tipo_documento"));
        instructor.setNombres(rs.getString("nombres"));
        instructor.setApellidos(rs.getString("apellidos"));
        instructor.setEmail(rs.getString("email"));
        instructor.setTelefono(rs.getString("telefono"));
        instructor.setDireccion(rs.getString("direccion"));
        instructor.setEspecialidad(rs.getString("especialidad"));
        instructor.setFoto(rs.getString("foto"));
        instructor.setFechaVinculacion(rs.getDate("fecha_vinculacion"));
        instructor.setEstado(rs.getString("estado"));
        instructor.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        instructor.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        return instructor;
    }
}
