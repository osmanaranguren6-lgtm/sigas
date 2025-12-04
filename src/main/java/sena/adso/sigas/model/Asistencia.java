package sena.adso.sigas.model;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

/**
 * Clase modelo para la entidad Asistencia
 * Representa el registro de asistencia de los aprendices
 * 
 * @author SENA ADSO
 * @version 1.0
 */
public class Asistencia {
    
    private int idAsistencia;
    private int idAprendiz;
    private int idFicha;
    private Date fecha;
    private Time horaEntrada;
    private Time horaSalida;
    private String estado; // PRESENTE, AUSENTE, TARDE, EXCUSA
    private String observaciones;
    private Integer registradoPor;
    private Timestamp fechaRegistro;
    private Timestamp fechaActualizacion;
    
    // Campos adicionales para vistas
    private String nombreAprendiz;
    private String documentoAprendiz;
    private String codigoFicha;
    private String fotoAprendiz;
    
    // Constructores
    
    /**
     * Constructor vacío
     */
    public Asistencia() {
    }
    
    /**
     * Constructor con parámetros principales
     * 
     * @param idAprendiz ID del aprendiz
     * @param idFicha ID de la ficha
     * @param fecha Fecha de la asistencia
     * @param estado Estado de la asistencia
     */
    public Asistencia(int idAprendiz, int idFicha, Date fecha, String estado) {
        this.idAprendiz = idAprendiz;
        this.idFicha = idFicha;
        this.fecha = fecha;
        this.estado = estado;
    }
    
    // Getters y Setters
    
    public int getIdAsistencia() {
        return idAsistencia;
    }
    
    public void setIdAsistencia(int idAsistencia) {
        this.idAsistencia = idAsistencia;
    }
    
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
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    public Time getHoraEntrada() {
        return horaEntrada;
    }
    
    public void setHoraEntrada(Time horaEntrada) {
        this.horaEntrada = horaEntrada;
    }
    
    public Time getHoraSalida() {
        return horaSalida;
    }
    
    public void setHoraSalida(Time horaSalida) {
        this.horaSalida = horaSalida;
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
    
    public Integer getRegistradoPor() {
        return registradoPor;
    }
    
    public void setRegistradoPor(Integer registradoPor) {
        this.registradoPor = registradoPor;
    }
    
    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }
    
    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
    
    public String getNombreAprendiz() {
        return nombreAprendiz;
    }
    
    public void setNombreAprendiz(String nombreAprendiz) {
        this.nombreAprendiz = nombreAprendiz;
    }
    
    public String getDocumentoAprendiz() {
        return documentoAprendiz;
    }
    
    public void setDocumentoAprendiz(String documentoAprendiz) {
        this.documentoAprendiz = documentoAprendiz;
    }
    
    public String getCodigoFicha() {
        return codigoFicha;
    }
    
    public void setCodigoFicha(String codigoFicha) {
        this.codigoFicha = codigoFicha;
    }
    
    public String getFotoAprendiz() {
        return fotoAprendiz;
    }
    
    public void setFotoAprendiz(String fotoAprendiz) {
        this.fotoAprendiz = fotoAprendiz;
    }
    
    // Métodos de utilidad
    
    /**
     * Verifica si el aprendiz estuvo presente
     * 
     * @return true si estuvo presente
     */
    public boolean isPresente() {
        return "PRESENTE".equals(this.estado);
    }
    
    /**
     * Verifica si el aprendiz estuvo ausente
     * 
     * @return true si estuvo ausente
     */
    public boolean isAusente() {
        return "AUSENTE".equals(this.estado);
    }
    
    /**
     * Verifica si el aprendiz llegó tarde
     * 
     * @return true si llegó tarde
     */
    public boolean isTarde() {
        return "TARDE".equals(this.estado);
    }
    
    @Override
    public String toString() {
        return "Asistencia{" +
                "idAsistencia=" + idAsistencia +
                ", idAprendiz=" + idAprendiz +
                ", fecha=" + fecha +
                ", estado='" + estado + '\'' +
                ", horaEntrada=" + horaEntrada +
                ", horaSalida=" + horaSalida +
                '}';
    }
}
