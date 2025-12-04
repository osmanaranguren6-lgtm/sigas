package sena.adso.sigas.dao.impl;

import sena.adso.sigas.config.DatabaseConnection;
import sena.adso.sigas.dao.IAsistenciaDAO;
import sena.adso.sigas.model.Asistencia;
import sena.adso.sigas.util.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para la entidad Asistencia
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class AsistenciaDAOImpl implements IAsistenciaDAO {
    
    private final DatabaseConnection dbConnection;
    
    public AsistenciaDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public boolean crear(Asistencia asistencia) {
        String sql = "INSERT INTO asistencias (id_aprendiz, id_ficha, fecha, estado, hora_entrada, hora_salida, observaciones) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, asistencia.getIdAprendiz());
            pstmt.setInt(2, asistencia.getIdFicha());
            pstmt.setDate(3, asistencia.getFecha());
            pstmt.setString(4, asistencia.getEstado());
            pstmt.setTime(5, asistencia.getHoraEntrada());
            pstmt.setTime(6, asistencia.getHoraSalida());
            pstmt.setString(7, asistencia.getObservaciones());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        asistencia.setIdAsistencia(rs.getInt(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al crear asistencia", e);
        }
        
        return false;
    }
    
    @Override
    public Asistencia obtenerPorId(int id) {
        String sql = "SELECT a.*, ap.nombres, ap.apellidos, ap.documento, f.codigo_ficha " +
                     "FROM asistencias a " +
                     "INNER JOIN aprendices ap ON a.id_aprendiz = ap.id_aprendiz " +
                     "LEFT JOIN fichas f ON ap.id_ficha = f.id_ficha " +
                     "WHERE a.id_asistencia = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearAsistencia(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al obtener asistencia por ID", e);
        }
        
        return null;
    }
    
    @Override
    public List<Asistencia> obtenerTodas() {
        List<Asistencia> asistencias = new ArrayList<>();
        String sql = "SELECT a.*, ap.nombres, ap.apellidos, ap.documento, ap.foto, f.codigo_ficha " +
                     "FROM asistencias a " +
                     "INNER JOIN aprendices ap ON a.id_aprendiz = ap.id_aprendiz " +
                     "LEFT JOIN fichas f ON ap.id_ficha = f.id_ficha " +
                     "ORDER BY a.fecha DESC, ap.apellidos";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                asistencias.add(mapearAsistencia(rs));
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al obtener todas las asistencias", e);
        }
        
        return asistencias;
    }
    
    @Override
    public List<Asistencia> obtenerPorAprendiz(int idAprendiz) {
        List<Asistencia> asistencias = new ArrayList<>();
        String sql = "SELECT a.*, ap.nombres, ap.apellidos, ap.documento, ap.foto, f.codigo_ficha " +
                     "FROM asistencias a " +
                     "INNER JOIN aprendices ap ON a.id_aprendiz = ap.id_aprendiz " +
                     "LEFT JOIN fichas f ON ap.id_ficha = f.id_ficha " +
                     "WHERE a.id_aprendiz = ? " +
                     "ORDER BY a.fecha DESC";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAprendiz);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    asistencias.add(mapearAsistencia(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al obtener asistencias por aprendiz", e);
        }
        
        return asistencias;
    }
    
    @Override
    public List<Asistencia> obtenerPorFicha(int idFicha) {
        List<Asistencia> asistencias = new ArrayList<>();
        String sql = "SELECT a.*, ap.nombres, ap.apellidos, ap.documento, ap.foto, f.codigo_ficha " +
                     "FROM asistencias a " +
                     "INNER JOIN aprendices ap ON a.id_aprendiz = ap.id_aprendiz " +
                     "LEFT JOIN fichas f ON ap.id_ficha = f.id_ficha " +
                     "WHERE ap.id_ficha = ? " +
                     "ORDER BY a.fecha DESC, ap.apellidos";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idFicha);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    asistencias.add(mapearAsistencia(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al obtener asistencias por ficha", e);
        }
        
        return asistencias;
    }
    
    @Override
    public List<Asistencia> obtenerPorFichaYFecha(int idFicha, Date fecha) {
        List<Asistencia> asistencias = new ArrayList<>();
        String sql = "SELECT a.*, ap.nombres, ap.apellidos, ap.documento, ap.foto, f.codigo_ficha " +
                     "FROM asistencias a " +
                     "INNER JOIN aprendices ap ON a.id_aprendiz = ap.id_aprendiz " +
                     "LEFT JOIN fichas f ON ap.id_ficha = f.id_ficha " +
                     "WHERE ap.id_ficha = ? AND a.fecha = ? " +
                     "ORDER BY ap.apellidos, ap.nombres";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idFicha);
            pstmt.setDate(2, fecha);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    asistencias.add(mapearAsistencia(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al obtener asistencias por ficha y fecha", e);
        }
        
        return asistencias;
    }
    
    @Override
    public boolean actualizar(Asistencia asistencia) {
        String sql = "UPDATE asistencias SET estado = ?, hora_entrada = ?, hora_salida = ?, " +
                     "observaciones = ? WHERE id_asistencia = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, asistencia.getEstado());
            pstmt.setTime(2, asistencia.getHoraEntrada());
            pstmt.setTime(3, asistencia.getHoraSalida());
            pstmt.setString(4, asistencia.getObservaciones());
            pstmt.setInt(5, asistencia.getIdAsistencia());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al actualizar asistencia", e);
        }
        
        return false;
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM asistencias WHERE id_asistencia = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al eliminar asistencia", e);
        }
        
        return false;
    }
    
    @Override
    public boolean existeRegistro(int idAprendiz, Date fecha) {
        String sql = "SELECT COUNT(*) FROM asistencias WHERE id_aprendiz = ? AND fecha = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAprendiz);
            pstmt.setDate(2, fecha);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al verificar existencia de registro", e);
        }
        
        return false;
    }
    
    @Override
    public int contarPorAprendizYEstado(int idAprendiz, String estado) {
        String sql = "SELECT COUNT(*) FROM asistencias WHERE id_aprendiz = ? AND estado = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAprendiz);
            pstmt.setString(2, estado);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("AsistenciaDAOImpl", "Error al contar asistencias", e);
        }
        
        return 0;
    }
    
    private Asistencia mapearAsistencia(ResultSet rs) throws SQLException {
        Asistencia asistencia = new Asistencia();
        asistencia.setIdAsistencia(rs.getInt("id_asistencia"));
        asistencia.setIdAprendiz(rs.getInt("id_aprendiz"));
        asistencia.setFecha(rs.getDate("fecha"));
        asistencia.setEstado(rs.getString("estado"));
        asistencia.setHoraEntrada(rs.getTime("hora_entrada"));
        asistencia.setHoraSalida(rs.getTime("hora_salida"));
        asistencia.setObservaciones(rs.getString("observaciones"));
        
        try {
            asistencia.setNombreAprendiz(rs.getString("nombres") + " " + rs.getString("apellidos"));
            asistencia.setDocumentoAprendiz(rs.getString("documento"));
            asistencia.setCodigoFicha(rs.getString("codigo_ficha"));
            asistencia.setFotoAprendiz(rs.getString("foto"));
        } catch (SQLException e) {
            // Campos opcionales
        }
        
        return asistencia;
    }
}
