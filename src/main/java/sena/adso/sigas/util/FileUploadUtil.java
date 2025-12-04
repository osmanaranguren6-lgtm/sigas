package sena.adso.sigas.util;

import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Utilidad para manejo de carga de archivos
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class FileUploadUtil {
    
    private static final String UPLOAD_DIR = "uploads";
    private static final String FOTOS_DIR = "fotos";
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
    private static final String[] ALLOWED_EXTENSIONS = {".jpg", ".jpeg", ".png", ".gif"};
    
    /**
     * Guarda una foto y retorna la ruta relativa
     */
    public static String guardarFoto(Part filePart, String uploadPath) throws IOException {
        if (filePart == null || filePart.getSize() == 0) {
            return null;
        }
        
        // Validar tamaño
        if (filePart.getSize() > MAX_FILE_SIZE) {
            throw new IOException("El archivo excede el tamaño máximo permitido (5MB)");
        }
        
        // Obtener nombre original y extensión
        String fileName = getFileName(filePart);
        String extension = getFileExtension(fileName);
        
        // Validar extensión
        if (!isValidExtension(extension)) {
            throw new IOException("Tipo de archivo no permitido. Solo se permiten: jpg, jpeg, png, gif");
        }
        
        // Crear directorio si no existe - usar ruta absoluta al webapp
        // uploadPath es el getRealPath("") que apunta a la raíz del webapp
        File uploadDirFile = new File(uploadPath, UPLOAD_DIR + File.separator + FOTOS_DIR);
        System.out.println("=== DEBUG FileUploadUtil ===");
        System.out.println("uploadPath: " + uploadPath);
        System.out.println("Directorio fotos: " + uploadDirFile.getAbsolutePath());
        System.out.println("Existe directorio: " + uploadDirFile.exists());
        
        if (!uploadDirFile.exists()) {
            boolean created = uploadDirFile.mkdirs();
            System.out.println("Directorio creado: " + created);
        }
        
        // Generar nombre único
        String uniqueFileName = UUID.randomUUID().toString() + extension;
        File targetFile = new File(uploadDirFile, uniqueFileName);
        System.out.println("Archivo destino: " + targetFile.getAbsolutePath());
        
        // Guardar archivo
        try (InputStream input = filePart.getInputStream()) {
            Files.copy(input, targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Archivo guardado exitosamente");
        }
        
        // Retornar ruta relativa
        return UPLOAD_DIR + "/" + FOTOS_DIR + "/" + uniqueFileName;
    }
    
    /**
     * Elimina una foto del servidor
     */
    public static boolean eliminarFoto(String fotoPath, String uploadPath) {
        if (fotoPath == null || fotoPath.isEmpty()) {
            return false;
        }
        
        try {
            Path path = Paths.get(uploadPath, fotoPath);
            return Files.deleteIfExists(path);
        } catch (IOException e) {
            Logger.error("FileUploadUtil", "Error al eliminar foto: " + fotoPath, e);
            return false;
        }
    }
    
    /**
     * Obtiene el nombre del archivo desde el Part
     */
    private static String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        String[] tokens = contentDisposition.split(";");
        
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        
        return "";
    }
    
    /**
     * Obtiene la extensión del archivo
     */
    private static String getFileExtension(String fileName) {
        int lastIndexOf = fileName.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return "";
        }
        return fileName.substring(lastIndexOf).toLowerCase();
    }
    
    /**
     * Valida si la extensión es permitida
     */
    private static boolean isValidExtension(String extension) {
        for (String allowed : ALLOWED_EXTENSIONS) {
            if (allowed.equalsIgnoreCase(extension)) {
                return true;
            }
        }
        return false;
    }
}
