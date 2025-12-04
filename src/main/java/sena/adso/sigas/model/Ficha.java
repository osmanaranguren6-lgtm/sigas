package sena.adso.sigas.model;

import java.sql.Date;
import java.sql.Timestamp;

/**
 * Clase modelo para la entidad Ficha
 * Representa los grupos de formación o fichas del SENA
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class Ficha {
    
    private int idFicha;
    private String codigoFicha;
    private String nombrePrograma;
    private String nivelFormacion; // TECNICO, TECNOLOGO, ESPECIALIZACION
    private String jornada; // DIURNA, NOCTURNA, MIXTA, VIRTUAL
    private Integer idInstructorLider;
    private Date fechaInicio;
    private Date fechaFin;
    private String estado; // ACTIVA, FINALIZADA, SUSPENDIDA
    private String observaciones;
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Campos adicionales para vistas
    private String nombreInstructorLider;
    private int totalAprendices;
    
    // Constructores
    
    /**
     * Constructor vacío
     */
    public Ficha() {
    }
    
    /**
     * Constructor con parámetros principales
     * 
     * @param codigoFicha Código de la ficha
     * @param nombrePrograma Nombre del programa de formación
     * @param nivelFormacion Nivel de formación
     * @param fechaInicio Fecha de inicio
     * @param fechaFin Fecha de finalización
     */
    public Ficha(String codigoFicha, String nombrePrograma, String nivelFormacion, Date fechaInicio, Date fechaFin) {
        this.codigoFicha = codigoFicha;
        this.nombrePrograma = nombrePrograma;
        this.nivelFormacion = nivelFormacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.jornada = "DIURNA";
        this.estado = "ACTIVA";
    }
    
    // Getters y Setters
    
    public int getIdFicha() {
        return idFicha;
    }
    
    public void setIdFicha(int idFicha) {
        this.idFicha = idFicha;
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
    
    public String getNivelFormacion() {
        return nivelFormacion;
    }
    
    public void setNivelFormacion(String nivelFormacion) {
        this.nivelFormacion = nivelFormacion;
    }
    
    public String getJornada() {
        return jornada;
    }
    
    public void setJornada(String jornada) {
        this.jornada = jornada;
    }
    
    public Integer getIdInstructorLider() {
        return idInstructorLider;
    }
    
    public void setIdInstructorLider(Integer idInstructorLider) {
        this.idInstructorLider = idInstructorLider;
    }
    
    public Date getFechaInicio() {
        return fechaInicio;
    }
    
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    
    public Date getFechaFin() {
        return fechaFin;
    }
    
    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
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
    
    public String getNombreInstructorLider() {
        return nombreInstructorLider;
    }
    
    public void setNombreInstructorLider(String nombreInstructorLider) {
        this.nombreInstructorLider = nombreInstructorLider;
    }
    
    public int getTotalAprendices() {
        return totalAprendices;
    }
    
    public void setTotalAprendices(int totalAprendices) {
        this.totalAprendices = totalAprendices;
    }
    
    // Métodos de utilidad
    
    /**
     * Verifica si la ficha está activa
     * 
     * @return true si está activa
     */
    public boolean isActiva() {
        return "ACTIVA".equals(this.estado);
    }
    
    /**
     * Obtiene una descripción completa de la ficha
     * 
     * @return Descripción de la ficha
     */
    public String getDescripcionCompleta() {
        return codigoFicha + " - " + nombrePrograma + " (" + nivelFormacion + ")";
    }
    
    @Override
    public String toString() {
        return "Ficha{" +
                "idFicha=" + idFicha +
                ", codigoFicha='" + codigoFicha + '\'' +
                ", nombrePrograma='" + nombrePrograma + '\'' +
                ", nivelFormacion='" + nivelFormacion + '\'' +
                ", jornada='" + jornada + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
