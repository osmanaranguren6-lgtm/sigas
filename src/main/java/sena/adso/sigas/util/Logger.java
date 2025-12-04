package sena.adso.sigas.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase de utilidad para logging simple del sistema
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class Logger {
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Registra un mensaje de error
     * 
     * @param clase Clase donde ocurrió el error
     * @param mensaje Mensaje del error
     * @param e Excepción
     */
    public static void error(String clase, String mensaje, Exception e) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.err.println("[ERROR] " + timestamp + " - " + clase + " - " + mensaje);
        if (e != null) {
            System.err.println("Excepción: " + e.getClass().getName() + " - " + e.getMessage());
        }
    }
    
    /**
     * Registra un mensaje de información
     * 
     * @param clase Clase que genera el log
     * @param mensaje Mensaje informativo
     */
    public static void info(String clase, String mensaje) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[INFO] " + timestamp + " - " + clase + " - " + mensaje);
    }
    
    /**
     * Registra un mensaje de advertencia
     * 
     * @param clase Clase que genera el log
     * @param mensaje Mensaje de advertencia
     */
    public static void warning(String clase, String mensaje) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[WARNING] " + timestamp + " - " + clase + " - " + mensaje);
    }
}
