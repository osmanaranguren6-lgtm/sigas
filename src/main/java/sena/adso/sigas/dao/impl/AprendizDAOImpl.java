package sena.adso.sigas.dao.impl;

import sena.adso.sigas.config.DatabaseConnection;
import sena.adso.sigas.dao.IAprendizDAO;
import sena.adso.sigas.model.Aprendiz;
import sena.adso.sigas.util.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para la entidad Aprendiz
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class AprendizDAOImpl implements IAprendizDAO {
    
    private final DatabaseConnection dbConnection;
    
    public AprendizDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public boolean crear(Aprendiz aprendiz) {
        String sql = "INSERT INTO aprendices (documento, tipo_documento, nombres, apellidos, email, telefono, " +
                     "direccion, fecha_nacimiento, genero, id_ficha, fecha_matricula, nombre_acudiente, " +
                     "telefono_acudiente, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, aprendiz.getDocumento());
            pstmt.setString(2, aprendiz.getTipoDocumento());
            pstmt.setString(3, aprendiz.getNombres());
            pstmt.setString(4, aprendiz.getApellidos());
            pstmt.setString(5, aprendiz.getEmail());
            pstmt.setString(6, aprendiz.getTelefono());
            pstmt.setString(7, aprendiz.getDireccion());
            pstmt.setDate(8, aprendiz.getFechaNacimiento());
            pstmt.setString(9, aprendiz.getGenero());
            pstmt.setInt(10, aprendiz.getIdFicha());
            pstmt.setDate(11, aprendiz.getFechaMatricula());
            pstmt.setString(12, aprendiz.getNombreAcudiente());
            pstmt.setString(13, aprendiz.getTelefonoAcudiente());
            pstmt.setString(14, aprendiz.getEstado());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        aprendiz.setIdAprendiz(rs.getInt(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al crear aprendiz", e);
        }
        
        return false;
    }
    
    @Override
    public Aprendiz obtenerPorId(int id) {
        String sql = "SELECT a.*, f.codigo_ficha, f.nombre_programa " +
                     "FROM aprendices a " +
                     "LEFT JOIN fichas f ON a.id_ficha = f.id_ficha " +
                     "WHERE a.id_aprendiz = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearAprendiz(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al obtener aprendiz por ID", e);
        }
        
        return null;
    }
    
    @Override
    public Aprendiz obtenerPorDocumento(String documento) {
        String sql = "SELECT a.*, f.codigo_ficha, f.nombre_programa " +
                     "FROM aprendices a " +
                     "LEFT JOIN fichas f ON a.id_ficha = f.id_ficha " +
                     "WHERE a.documento = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, documento);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearAprendiz(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al obtener aprendiz por documento", e);
        }
        
        return null;
    }
    
    @Override
    public List<Aprendiz> obtenerTodos() {
        List<Aprendiz> aprendices = new ArrayList<>();
        String sql = "SELECT a.*, f.codigo_ficha, f.nombre_programa " +
                     "FROM aprendices a " +
                     "LEFT JOIN fichas f ON a.id_ficha = f.id_ficha " +
                     "ORDER BY a.apellidos, a.nombres";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                aprendices.add(mapearAprendiz(rs));
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al obtener todos los aprendices", e);
        }
        
        return aprendices;
    }
    
    @Override
    public List<Aprendiz> obtenerActivos() {
        List<Aprendiz> aprendices = new ArrayList<>();
        String sql = "SELECT a.*, f.codigo_ficha, f.nombre_programa " +
                     "FROM aprendices a " +
                     "LEFT JOIN fichas f ON a.id_ficha = f.id_ficha " +
                     "WHERE a.estado = 'ACTIVO' " +
                     "ORDER BY a.apellidos, a.nombres";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                aprendices.add(mapearAprendiz(rs));
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al obtener aprendices activos", e);
        }
        
        return aprendices;
    }
    
    @Override
    public List<Aprendiz> obtenerPorFicha(int idFicha) {
        List<Aprendiz> aprendices = new ArrayList<>();
        String sql = "SELECT a.*, f.codigo_ficha, f.nombre_programa " +
                     "FROM aprendices a " +
                     "LEFT JOIN fichas f ON a.id_ficha = f.id_ficha " +
                     "WHERE a.id_ficha = ? " +
                     "ORDER BY a.apellidos, a.nombres";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idFicha);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    aprendices.add(mapearAprendiz(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al obtener aprendices por ficha", e);
        }
        
        return aprendices;
    }
    
    @Override
    public boolean actualizar(Aprendiz aprendiz) {
        String sql = "UPDATE aprendices SET documento = ?, tipo_documento = ?, nombres = ?, apellidos = ?, " +
                     "email = ?, telefono = ?, direccion = ?, fecha_nacimiento = ?, genero = ?, id_ficha = ?, " +
                     "fecha_matricula = ?, nombre_acudiente = ?, telefono_acudiente = ?, estado = ?, foto = ? " +
                     "WHERE id_aprendiz = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, aprendiz.getDocumento());
            pstmt.setString(2, aprendiz.getTipoDocumento());
            pstmt.setString(3, aprendiz.getNombres());
            pstmt.setString(4, aprendiz.getApellidos());
            pstmt.setString(5, aprendiz.getEmail());
            pstmt.setString(6, aprendiz.getTelefono());
            pstmt.setString(7, aprendiz.getDireccion());
            pstmt.setDate(8, aprendiz.getFechaNacimiento());
            pstmt.setString(9, aprendiz.getGenero());
            pstmt.setInt(10, aprendiz.getIdFicha());
            pstmt.setDate(11, aprendiz.getFechaMatricula());
            pstmt.setString(12, aprendiz.getNombreAcudiente());
            pstmt.setString(13, aprendiz.getTelefonoAcudiente());
            pstmt.setString(14, aprendiz.getEstado());
            pstmt.setString(15, aprendiz.getFoto());
            pstmt.setInt(16, aprendiz.getIdAprendiz());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al actualizar aprendiz", e);
        }
        
        return false;
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM aprendices WHERE id_aprendiz = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al eliminar aprendiz", e);
        }
        
        return false;
    }
    
    @Override
    public boolean cambiarEstado(int id, String estado) {
        String sql = "UPDATE aprendices SET estado = ? WHERE id_aprendiz = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, estado);
            pstmt.setInt(2, id);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al cambiar estado de aprendiz", e);
        }
        
        return false;
    }
    
    @Override
    public List<Aprendiz> buscar(String criterio) {
        List<Aprendiz> aprendices = new ArrayList<>();
        String sql = "SELECT a.*, f.codigo_ficha, f.nombre_programa " +
                     "FROM aprendices a " +
                     "LEFT JOIN fichas f ON a.id_ficha = f.id_ficha " +
                     "WHERE a.documento LIKE ? OR a.nombres LIKE ? OR a.apellidos LIKE ? OR a.email LIKE ? " +
                     "ORDER BY a.apellidos, a.nombres";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + criterio + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    aprendices.add(mapearAprendiz(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AprendizDAOImpl", "Error al buscar aprendices", e);
        }
        
        return aprendices;
    }
    
    private Aprendiz mapearAprendiz(ResultSet rs) throws SQLException {
        Aprendiz aprendiz = new Aprendiz();
        aprendiz.setIdAprendiz(rs.getInt("id_aprendiz"));
        aprendiz.setDocumento(rs.getString("documento"));
        aprendiz.setTipoDocumento(rs.getString("tipo_documento"));
        aprendiz.setNombres(rs.getString("nombres"));
        aprendiz.setApellidos(rs.getString("apellidos"));
        aprendiz.setEmail(rs.getString("email"));
        aprendiz.setTelefono(rs.getString("telefono"));
        aprendiz.setDireccion(rs.getString("direccion"));
        aprendiz.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
        aprendiz.setGenero(rs.getString("genero"));
        aprendiz.setIdFicha(rs.getInt("id_ficha"));
        aprendiz.setFechaMatricula(rs.getDate("fecha_matricula"));
        aprendiz.setNombreAcudiente(rs.getString("nombre_acudiente"));
        aprendiz.setTelefonoAcudiente(rs.getString("telefono_acudiente"));
        aprendiz.setEstado(rs.getString("estado"));
        aprendiz.setFoto(rs.getString("foto"));
        aprendiz.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        aprendiz.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        
        try {
            aprendiz.setCodigoFicha(rs.getString("codigo_ficha"));
            aprendiz.setNombrePrograma(rs.getString("nombre_programa"));
        } catch (SQLException e) {
            // Campos opcionales
        }
        
        return aprendiz;
    }
}
