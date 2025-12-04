package sena.adso.sigas.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Clase para gestionar la conexión a la base de datos usando patrón Singleton
 * Implementa pool de conexiones básico y manejo de recursos
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class DatabaseConnection {
    
    private static DatabaseConnection instance;
    private String url;
    private String username;
    private String password;
    private String driver;
    
    /**
     * Constructor privado para implementar Singleton
     * Carga la configuración desde db.properties
     */
    private DatabaseConnection() {
        try {
            Properties props = new Properties();
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            
            if (input == null) {
                throw new IOException("No se pudo encontrar el archivo db.properties");
            }
            
            props.load(input);
            
            this.driver = props.getProperty("db.driver");
            this.url = props.getProperty("db.url");
            this.username = props.getProperty("db.username");
            this.password = props.getProperty("db.password");
            
            // Cargar el driver JDBC
            Class.forName(driver);
            
            input.close();
            
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar la configuración de base de datos", e);
        }
    }
    
    /**
     * Obtiene la instancia única de DatabaseConnection (Singleton)
     * 
     * @return Instancia de DatabaseConnection
     */
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    
    /**
     * Obtiene una conexión a la base de datos
     * 
     * @return Objeto Connection
     * @throws SQLException Si hay error al conectar
     */
    public Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            conn.setAutoCommit(true);
            return conn;
        } catch (SQLException e) {
            System.err.println("Error al obtener conexión: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Cierra una conexión de forma segura
     * 
     * @param conn Conexión a cerrar
     */
    public void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
    
    /**
     * Prueba la conexión a la base de datos
     * 
     * @return true si la conexión es exitosa, false en caso contrario
     */
    public boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Error al probar conexión: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtiene información de la conexión actual
     * 
     * @return String con información de la conexión
     */
    public String getConnectionInfo() {
        return "Driver: " + driver + "\nURL: " + url + "\nUsuario: " + username;
    }
}
