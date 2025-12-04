package sena.adso.sigas.dao.impl;

import sena.adso.sigas.config.DatabaseConnection;
import sena.adso.sigas.dao.IFichaDAO;
import sena.adso.sigas.model.Ficha;
import sena.adso.sigas.util.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para la entidad Ficha
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class FichaDAOImpl implements IFichaDAO {
    
    private final DatabaseConnection dbConnection;
    
    public FichaDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public boolean crear(Ficha ficha) {
        String sql = "INSERT INTO fichas (codigo_ficha, nombre_programa, nivel_formacion, jornada, " +
                     "id_instructor_lider, fecha_inicio, fecha_fin, estado, observaciones) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, ficha.getCodigoFicha());
            pstmt.setString(2, ficha.getNombrePrograma());
            pstmt.setString(3, ficha.getNivelFormacion());
            pstmt.setString(4, ficha.getJornada());
            
            if (ficha.getIdInstructorLider() != null) {
                pstmt.setInt(5, ficha.getIdInstructorLider());
            } else {
                pstmt.setNull(5, Types.INTEGER);
            }
            
            pstmt.setDate(6, ficha.getFechaInicio());
            pstmt.setDate(7, ficha.getFechaFin());
            pstmt.setString(8, ficha.getEstado());
            pstmt.setString(9, ficha.getObservaciones());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        ficha.setIdFicha(rs.getInt(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al crear ficha", e);
        }
        
        return false;
    }
    
    @Override
    public Ficha obtenerPorId(int id) {
        String sql = "SELECT f.*, CONCAT(i.nombres, ' ', i.apellidos) as nombre_instructor_lider " +
                     "FROM fichas f " +
                     "LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor " +
                     "WHERE f.id_ficha = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearFicha(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al obtener ficha por ID", e);
        }
        
        return null;
    }
    
    @Override
    public Ficha obtenerPorCodigo(String codigo) {
        String sql = "SELECT f.*, CONCAT(i.nombres, ' ', i.apellidos) as nombre_instructor_lider " +
                     "FROM fichas f " +
                     "LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor " +
                     "WHERE f.codigo_ficha = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, codigo);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearFicha(rs);
                }
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al obtener ficha por código", e);
        }
        
        return null;
    }
    
    @Override
    public List<Ficha> obtenerTodas() {
        List<Ficha> fichas = new ArrayList<>();
        String sql = "SELECT f.*, CONCAT(i.nombres, ' ', i.apellidos) as nombre_instructor_lider, " +
                     "(SELECT COUNT(*) FROM aprendices a WHERE a.id_ficha = f.id_ficha) as total_aprendices " +
                     "FROM fichas f " +
                     "LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor " +
                     "ORDER BY f.fecha_inicio DESC";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Ficha ficha = mapearFicha(rs);
                ficha.setTotalAprendices(rs.getInt("total_aprendices"));
                fichas.add(ficha);
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al obtener todas las fichas", e);
        }
        
        return fichas;
    }
    
    @Override
    public List<Ficha> obtenerActivas() {
        List<Ficha> fichas = new ArrayList<>();
        String sql = "SELECT f.*, CONCAT(i.nombres, ' ', i.apellidos) as nombre_instructor_lider, " +
                     "(SELECT COUNT(*) FROM aprendices a WHERE a.id_ficha = f.id_ficha) as total_aprendices " +
                     "FROM fichas f " +
                     "LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor " +
                     "WHERE f.estado = 'ACTIVA' " +
                     "ORDER BY f.fecha_inicio DESC";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Ficha ficha = mapearFicha(rs);
                ficha.setTotalAprendices(rs.getInt("total_aprendices"));
                fichas.add(ficha);
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al obtener fichas activas", e);
        }
        
        return fichas;
    }
    
    @Override
    public boolean actualizar(Ficha ficha) {
        String sql = "UPDATE fichas SET codigo_ficha = ?, nombre_programa = ?, nivel_formacion = ?, " +
                     "jornada = ?, id_instructor_lider = ?, fecha_inicio = ?, fecha_fin = ?, " +
                     "estado = ?, observaciones = ? WHERE id_ficha = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, ficha.getCodigoFicha());
            pstmt.setString(2, ficha.getNombrePrograma());
            pstmt.setString(3, ficha.getNivelFormacion());
            pstmt.setString(4, ficha.getJornada());
            
            if (ficha.getIdInstructorLider() != null) {
                pstmt.setInt(5, ficha.getIdInstructorLider());
            } else {
                pstmt.setNull(5, Types.INTEGER);
            }
            
            pstmt.setDate(6, ficha.getFechaInicio());
            pstmt.setDate(7, ficha.getFechaFin());
            pstmt.setString(8, ficha.getEstado());
            pstmt.setString(9, ficha.getObservaciones());
            pstmt.setInt(10, ficha.getIdFicha());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al actualizar ficha", e);
        }
        
        return false;
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM fichas WHERE id_ficha = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al eliminar ficha", e);
        }
        
        return false;
    }
    
    @Override
    public boolean cambiarEstado(int id, String estado) {
        String sql = "UPDATE fichas SET estado = ? WHERE id_ficha = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, estado);
            pstmt.setInt(2, id);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al cambiar estado de ficha", e);
        }
        
        return false;
    }
    
    @Override
    public List<Ficha> buscar(String criterio) {
        List<Ficha> fichas = new ArrayList<>();
        String sql = "SELECT f.*, CONCAT(i.nombres, ' ', i.apellidos) as nombre_instructor_lider " +
                     "FROM fichas f " +
                     "LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor " +
                     "WHERE f.codigo_ficha LIKE ? OR f.nombre_programa LIKE ? " +
                     "ORDER BY f.fecha_inicio DESC";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + criterio + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    fichas.add(mapearFicha(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al buscar fichas", e);
        }
        
        return fichas;
    }
    
    @Override
    public List<Ficha> obtenerPorInstructor(int idInstructor) {
        List<Ficha> fichas = new ArrayList<>();
        String sql = "SELECT f.*, CONCAT(i.nombres, ' ', i.apellidos) as nombre_instructor_lider " +
                     "FROM fichas f " +
                     "LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor " +
                     "WHERE f.id_instructor_lider = ? " +
                     "ORDER BY f.fecha_inicio DESC";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idInstructor);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    fichas.add(mapearFicha(rs));
                }
            }
            
        } catch (SQLException e) {
            Logger.error("FichaDAOImpl", "Error al obtener fichas por instructor", e);
        }
        
        return fichas;
    }
    
    private Ficha mapearFicha(ResultSet rs) throws SQLException {
        Ficha ficha = new Ficha();
        ficha.setIdFicha(rs.getInt("id_ficha"));
        ficha.setCodigoFicha(rs.getString("codigo_ficha"));
        ficha.setNombrePrograma(rs.getString("nombre_programa"));
        ficha.setNivelFormacion(rs.getString("nivel_formacion"));
        ficha.setJornada(rs.getString("jornada"));
        
        int idInstructor = rs.getInt("id_instructor_lider");
        if (!rs.wasNull()) {
            ficha.setIdInstructorLider(idInstructor);
        }
        
        ficha.setFechaInicio(rs.getDate("fecha_inicio"));
        ficha.setFechaFin(rs.getDate("fecha_fin"));
        ficha.setEstado(rs.getString("estado"));
        ficha.setObservaciones(rs.getString("observaciones"));
        ficha.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        ficha.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        
        try {
            ficha.setNombreInstructorLider(rs.getString("nombre_instructor_lider"));
        } catch (SQLException e) {
            // Campo opcional
        }
        
        return ficha;
    }
}
