package sena.adso.sigas.model;

import java.sql.Date;
import java.sql.Timestamp;

/**
 * Clase modelo para la entidad Instructor
 * Representa los instructores del SENA con su información personal y profesional
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class Instructor {
    
    private int idInstructor;
    private int idUsuario;
    private String documento;
    private String tipoDocumento; // CC, CE, TI, PASAPORTE
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;
    private String especialidad;
    private String foto;
    private Date fechaVinculacion;
    private String estado; // ACTIVO, INACTIVO, VACACIONES, LICENCIA
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Constructores
    
    /**
     * Constructor vacío
     */
    public Instructor() {
    }
    
    /**
     * Constructor con parámetros principales
     * 
     * @param idUsuario ID del usuario asociado
     * @param documento Número de documento
     * @param nombres Nombres del instructor
     * @param apellidos Apellidos del instructor
     * @param email Correo electrónico
     */
    public Instructor(int idUsuario, String documento, String nombres, String apellidos, String email) {
        this.idUsuario = idUsuario;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.tipoDocumento = "CC";
        this.estado = "ACTIVO";
    }
    
    // Getters y Setters
    
    public int getIdInstructor() {
        return idInstructor;
    }
    
    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
    }
    
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getDocumento() {
        return documento;
    }
    
    public void setDocumento(String documento) {
        this.documento = documento;
    }
    
    public String getTipoDocumento() {
        return tipoDocumento;
    }
    
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public String getFoto() {
        return foto;
    }
    
    public void setFoto(String foto) {
        this.foto = foto;
    }
    
    public Date getFechaVinculacion() {
        return fechaVinculacion;
    }
    
    public void setFechaVinculacion(Date fechaVinculacion) {
        this.fechaVinculacion = fechaVinculacion;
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
     * Obtiene el nombre completo del instructor
     * 
     * @return Nombre completo
     */
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    /**
     * Verifica si el instructor está activo
     * 
     * @return true si está activo
     */
    public boolean isActivo() {
        return "ACTIVO".equals(this.estado);
    }
    
    @Override
    public String toString() {
        return "Instructor{" +
                "idInstructor=" + idInstructor +
                ", documento='" + documento + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
