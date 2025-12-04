package sena.adso.sigas.model;

import java.sql.Date;
import java.sql.Timestamp;

/**
 * Clase modelo para la entidad Aprendiz
 * Representa los aprendices o estudiantes del SENA
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class Aprendiz {
    
    private int idAprendiz;
    private int idFicha;
    private String documento;
    private String tipoDocumento; // CC, CE, TI, PASAPORTE
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;
    private Date fechaNacimiento;
    private String genero; // M, F, OTRO
    private String foto;
    private String nombreAcudiente;
    private String telefonoAcudiente;
    private String estado; // ACTIVO, INACTIVO, RETIRADO, GRADUADO
    private Date fechaMatricula;
    private String observaciones;
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Campos adicionales para vistas
    private String codigoFicha;
    private String nombrePrograma;
    
    // Constructores
    
    /**
     * Constructor vacío
     */
    public Aprendiz() {
    }
    
    /**
     * Constructor con parámetros principales
     * 
     * @param idFicha ID de la ficha
     * @param documento Número de documento
     * @param nombres Nombres del aprendiz
     * @param apellidos Apellidos del aprendiz
     * @param email Correo electrónico
     */
    public Aprendiz(int idFicha, String documento, String nombres, String apellidos, String email) {
        this.idFicha = idFicha;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.tipoDocumento = "CC";
        this.genero = "M";
        this.estado = "ACTIVO";
    }
    
    // Getters y Setters
    
    public int getIdAprendiz() {
        return idAprendiz;
    }
    
    public void setIdAprendiz(int idAprendiz) {
        this.idAprendiz = idAprendiz;
    }
    
    public int getIdFicha() {
        return idFicha;
    }
    
    public void setIdFicha(int idFicha) {
        this.idFicha = idFicha;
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
    
    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    public String getFoto() {
        return foto;
    }
    
    public void setFoto(String foto) {
        this.foto = foto;
    }
    
    public String getNombreAcudiente() {
        return nombreAcudiente;
    }
    
    public void setNombreAcudiente(String nombreAcudiente) {
        this.nombreAcudiente = nombreAcudiente;
    }
    
    public String getTelefonoAcudiente() {
        return telefonoAcudiente;
    }
    
    public void setTelefonoAcudiente(String telefonoAcudiente) {
        this.telefonoAcudiente = telefonoAcudiente;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Date getFechaMatricula() {
        return fechaMatricula;
    }
    
    public void setFechaMatricula(Date fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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
    
    public String getCodigoFicha() {
        return codigoFicha;
    }
    
    public void setCodigoFicha(String codigoFicha) {
        this.codigoFicha = codigoFicha;
    }
    
    public String getNombrePrograma() {
        return nombrePrograma;
    }
    
    public void setNombrePrograma(String nombrePrograma) {
        this.nombrePrograma = nombrePrograma;
    }
    
    // Métodos de utilidad
    
    /**
     * Obtiene el nombre completo del aprendiz
     * 
     * @return Nombre completo
     */
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    /**
     * Verifica si el aprendiz está activo
     * 
     * @return true si está activo
     */
    public boolean isActivo() {
        return "ACTIVO".equals(this.estado);
    }
    
    /**
     * Calcula la edad del aprendiz
     * 
     * @return Edad en años
     */
    public int calcularEdad() {
        if (fechaNacimiento == null) {
            return 0;
        }
        java.time.LocalDate hoy = java.time.LocalDate.now();
        java.time.LocalDate nacimiento = fechaNacimiento.toLocalDate();
        return java.time.Period.between(nacimiento, hoy).getYears();
    }
    
    @Override
    public String toString() {
        return "Aprendiz{" +
                "idAprendiz=" + idAprendiz +
                ", documento='" + documento + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
