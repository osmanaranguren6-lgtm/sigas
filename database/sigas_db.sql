-- =====================================================
-- Script de Base de Datos para SIGAS
-- Sistema de Gestión Académica SENA
-- Base de datos: sigas_db
-- =====================================================

DROP DATABASE IF EXISTS sigas_db;
CREATE DATABASE sigas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sigas_db;

-- =====================================================
-- Tabla: usuarios
-- Descripción: Almacena credenciales y roles de usuarios
-- =====================================================
CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol ENUM('ADMINISTRADOR', 'INSTRUCTOR') NOT NULL,
    estado ENUM('ACTIVO', 'INACTIVO') DEFAULT 'ACTIVO',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_rol (rol),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Tabla: instructores
-- Descripción: Información detallada de instructores
-- =====================================================
CREATE TABLE instructores (
    id_instructor INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    tipo_documento ENUM('CC', 'CE', 'TI', 'PASAPORTE') DEFAULT 'CC',
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    direccion VARCHAR(200),
    especialidad VARCHAR(100),
    foto VARCHAR(255),
    fecha_vinculacion DATE,
    estado ENUM('ACTIVO', 'INACTIVO', 'VACACIONES', 'LICENCIA') DEFAULT 'ACTIVO',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
    INDEX idx_documento (documento),
    INDEX idx_email (email),
    INDEX idx_estado (estado),
    INDEX idx_nombres (nombres, apellidos)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Tabla: fichas
-- Descripción: Grupos de formación o fichas
-- =====================================================
CREATE TABLE fichas (
    id_ficha INT AUTO_INCREMENT PRIMARY KEY,
    codigo_ficha VARCHAR(20) NOT NULL UNIQUE,
    nombre_programa VARCHAR(200) NOT NULL,
    nivel_formacion ENUM('TECNICO', 'TECNOLOGO', 'ESPECIALIZACION') DEFAULT 'TECNOLOGO',
    jornada ENUM('DIURNA', 'NOCTURNA', 'MIXTA', 'VIRTUAL') DEFAULT 'DIURNA',
    id_instructor_lider INT,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    estado ENUM('ACTIVA', 'FINALIZADA', 'SUSPENDIDA') DEFAULT 'ACTIVA',
    observaciones TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_instructor_lider) REFERENCES instructores(id_instructor) ON DELETE SET NULL,
    INDEX idx_codigo_ficha (codigo_ficha),
    INDEX idx_estado (estado),
    INDEX idx_nivel (nivel_formacion),
    INDEX idx_fechas (fecha_inicio, fecha_fin)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Tabla: aprendices
-- Descripción: Información de aprendices/estudiantes
-- =====================================================
CREATE TABLE aprendices (
    id_aprendiz INT AUTO_INCREMENT PRIMARY KEY,
    id_ficha INT NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    tipo_documento ENUM('CC', 'CE', 'TI', 'PASAPORTE') DEFAULT 'CC',
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    direccion VARCHAR(200),
    fecha_nacimiento DATE,
    genero ENUM('M', 'F', 'OTRO') DEFAULT 'M',
    foto VARCHAR(255),
    nombre_acudiente VARCHAR(200),
    telefono_acudiente VARCHAR(20),
    estado ENUM('ACTIVO', 'INACTIVO', 'RETIRADO', 'GRADUADO') DEFAULT 'ACTIVO',
    fecha_matricula DATE NOT NULL,
    observaciones TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_ficha) REFERENCES fichas(id_ficha) ON DELETE CASCADE,
    INDEX idx_documento (documento),
    INDEX idx_email (email),
    INDEX idx_ficha (id_ficha),
    INDEX idx_estado (estado),
    INDEX idx_nombres (nombres, apellidos)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Tabla: asistencias
-- Descripción: Registro de asistencia de aprendices
-- =====================================================
CREATE TABLE asistencias (
    id_asistencia INT AUTO_INCREMENT PRIMARY KEY,
    id_aprendiz INT NOT NULL,
    id_ficha INT NOT NULL,
    fecha DATE NOT NULL,
    hora_entrada TIME,
    hora_salida TIME,
    estado ENUM('PRESENTE', 'AUSENTE', 'TARDE', 'EXCUSA') DEFAULT 'PRESENTE',
    observaciones TEXT,
    registrado_por INT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_aprendiz) REFERENCES aprendices(id_aprendiz) ON DELETE CASCADE,
    FOREIGN KEY (id_ficha) REFERENCES fichas(id_ficha) ON DELETE CASCADE,
    FOREIGN KEY (registrado_por) REFERENCES usuarios(id_usuario) ON DELETE SET NULL,
    UNIQUE KEY unique_asistencia (id_aprendiz, fecha),
    INDEX idx_fecha (fecha),
    INDEX idx_aprendiz (id_aprendiz),
    INDEX idx_ficha (id_ficha),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Tabla: instructores_fichas
-- Descripción: Relación muchos a muchos entre instructores y fichas
-- =====================================================
CREATE TABLE instructores_fichas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_instructor INT NOT NULL,
    id_ficha INT NOT NULL,
    fecha_asignacion DATE NOT NULL,
    fecha_finalizacion DATE,
    es_lider BOOLEAN DEFAULT FALSE,
    estado ENUM('ACTIVO', 'FINALIZADO') DEFAULT 'ACTIVO',
    FOREIGN KEY (id_instructor) REFERENCES instructores(id_instructor) ON DELETE CASCADE,
    FOREIGN KEY (id_ficha) REFERENCES fichas(id_ficha) ON DELETE CASCADE,
    UNIQUE KEY unique_instructor_ficha (id_instructor, id_ficha),
    INDEX idx_instructor (id_instructor),
    INDEX idx_ficha (id_ficha)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Datos de prueba
-- =====================================================

-- Insertar usuarios (password: admin123 y instructor123 - en producción usar hash)
INSERT INTO usuarios (username, password, rol, estado) VALUES
('admin', 'admin123', 'ADMINISTRADOR', 'ACTIVO'),
('instructor1', 'instructor123', 'INSTRUCTOR', 'ACTIVO'),
('instructor2', 'instructor123', 'INSTRUCTOR', 'ACTIVO');

-- Insertar instructores
INSERT INTO instructores (id_usuario, documento, tipo_documento, nombres, apellidos, email, telefono, especialidad, fecha_vinculacion, estado) VALUES
(2, '1234567890', 'CC', 'Carlos', 'Rodríguez', 'carlos.rodriguez@sena.edu.co', '3001234567', 'Desarrollo de Software', '2020-01-15', 'ACTIVO'),
(3, '9876543210', 'CC', 'María', 'González', 'maria.gonzalez@sena.edu.co', '3009876543', 'Bases de Datos', '2019-06-20', 'ACTIVO');

-- Insertar fichas
INSERT INTO fichas (codigo_ficha, nombre_programa, nivel_formacion, jornada, id_instructor_lider, fecha_inicio, fecha_fin, estado) VALUES
('2725901', 'Análisis y Desarrollo de Software', 'TECNOLOGO', 'DIURNA', 1, '2024-01-15', '2025-12-15', 'ACTIVA'),
('2725902', 'Programación de Software', 'TECNICO', 'NOCTURNA', 2, '2024-02-01', '2025-06-30', 'ACTIVA'),
('2725903', 'Desarrollo Web Full Stack', 'TECNOLOGO', 'MIXTA', 1, '2023-08-01', '2025-07-31', 'ACTIVA');

-- Insertar aprendices
INSERT INTO aprendices (id_ficha, documento, tipo_documento, nombres, apellidos, email, telefono, fecha_nacimiento, genero, estado, fecha_matricula) VALUES
(1, '1001234567', 'CC', 'Juan', 'Pérez', 'juan.perez@misena.edu.co', '3101234567', '2000-05-15', 'M', 'ACTIVO', '2024-01-15'),
(1, '1001234568', 'CC', 'Ana', 'Martínez', 'ana.martinez@misena.edu.co', '3101234568', '2001-03-20', 'F', 'ACTIVO', '2024-01-15'),
(1, '1001234569', 'CC', 'Pedro', 'López', 'pedro.lopez@misena.edu.co', '3101234569', '1999-11-10', 'M', 'ACTIVO', '2024-01-15'),
(2, '1001234570', 'CC', 'Laura', 'García', 'laura.garcia@misena.edu.co', '3101234570', '2002-07-25', 'F', 'ACTIVO', '2024-02-01'),
(2, '1001234571', 'CC', 'Diego', 'Ramírez', 'diego.ramirez@misena.edu.co', '3101234571', '2000-09-18', 'M', 'ACTIVO', '2024-02-01'),
(3, '1001234572', 'CC', 'Sofia', 'Torres', 'sofia.torres@misena.edu.co', '3101234572', '2001-12-05', 'F', 'ACTIVO', '2023-08-01');

-- Insertar relación instructores-fichas
INSERT INTO instructores_fichas (id_instructor, id_ficha, fecha_asignacion, es_lider, estado) VALUES
(1, 1, '2024-01-15', TRUE, 'ACTIVO'),
(1, 3, '2023-08-01', TRUE, 'ACTIVO'),
(2, 2, '2024-02-01', TRUE, 'ACTIVO'),
(2, 1, '2024-01-15', FALSE, 'ACTIVO');

-- Insertar algunas asistencias de ejemplo
INSERT INTO asistencias (id_aprendiz, id_ficha, fecha, hora_entrada, hora_salida, estado, registrado_por) VALUES
(1, 1, CURDATE(), '08:00:00', '12:00:00', 'PRESENTE', 2),
(2, 1, CURDATE(), '08:05:00', '12:00:00', 'TARDE', 2),
(3, 1, CURDATE(), NULL, NULL, 'AUSENTE', 2),
(4, 2, CURDATE(), '18:00:00', '22:00:00', 'PRESENTE', 3),
(5, 2, CURDATE(), '18:00:00', '22:00:00', 'PRESENTE', 3);

-- =====================================================
-- Vistas útiles para reportes
-- =====================================================

-- Vista: Resumen de fichas con conteo de aprendices
CREATE VIEW vista_fichas_resumen AS
SELECT 
    f.id_ficha,
    f.codigo_ficha,
    f.nombre_programa,
    f.nivel_formacion,
    f.jornada,
    f.estado,
    f.fecha_inicio,
    f.fecha_fin,
    CONCAT(i.nombres, ' ', i.apellidos) AS instructor_lider,
    COUNT(a.id_aprendiz) AS total_aprendices,
    SUM(CASE WHEN a.estado = 'ACTIVO' THEN 1 ELSE 0 END) AS aprendices_activos
FROM fichas f
LEFT JOIN instructores i ON f.id_instructor_lider = i.id_instructor
LEFT JOIN aprendices a ON f.id_ficha = a.id_ficha
GROUP BY f.id_ficha;

-- Vista: Aprendices con información de ficha
CREATE VIEW vista_aprendices_completo AS
SELECT 
    a.id_aprendiz,
    a.documento,
    a.tipo_documento,
    CONCAT(a.nombres, ' ', a.apellidos) AS nombre_completo,
    a.email,
    a.telefono,
    a.estado AS estado_aprendiz,
    f.codigo_ficha,
    f.nombre_programa,
    f.nivel_formacion,
    a.fecha_matricula
FROM aprendices a
INNER JOIN fichas f ON a.id_ficha = f.id_ficha;

-- Vista: Estadísticas de asistencia por aprendiz
CREATE VIEW vista_estadisticas_asistencia AS
SELECT 
    a.id_aprendiz,
    CONCAT(ap.nombres, ' ', ap.apellidos) AS nombre_aprendiz,
    ap.documento,
    f.codigo_ficha,
    COUNT(a.id_asistencia) AS total_registros,
    SUM(CASE WHEN a.estado = 'PRESENTE' THEN 1 ELSE 0 END) AS presentes,
    SUM(CASE WHEN a.estado = 'AUSENTE' THEN 1 ELSE 0 END) AS ausentes,
    SUM(CASE WHEN a.estado = 'TARDE' THEN 1 ELSE 0 END) AS tardes,
    SUM(CASE WHEN a.estado = 'EXCUSA' THEN 1 ELSE 0 END) AS excusas,
    ROUND((SUM(CASE WHEN a.estado = 'PRESENTE' THEN 1 ELSE 0 END) * 100.0 / COUNT(a.id_asistencia)), 2) AS porcentaje_asistencia
FROM asistencias a
INNER JOIN aprendices ap ON a.id_aprendiz = ap.id_aprendiz
INNER JOIN fichas f ON a.id_ficha = f.id_ficha
GROUP BY a.id_aprendiz, ap.nombres, ap.apellidos, ap.documento, f.codigo_ficha;

-- =====================================================
-- Procedimientos almacenados
-- =====================================================

DELIMITER //

-- Procedimiento: Registrar asistencia masiva para una ficha
CREATE PROCEDURE sp_registrar_asistencia_masiva(
    IN p_id_ficha INT,
    IN p_fecha DATE,
    IN p_estado VARCHAR(20),
    IN p_registrado_por INT
)
BEGIN
    INSERT INTO asistencias (id_aprendiz, id_ficha, fecha, estado, registrado_por)
    SELECT id_aprendiz, p_id_ficha, p_fecha, p_estado, p_registrado_por
    FROM aprendices
    WHERE id_ficha = p_id_ficha AND estado = 'ACTIVO'
    ON DUPLICATE KEY UPDATE estado = p_estado;
END //

-- Procedimiento: Obtener estadísticas generales del sistema
CREATE PROCEDURE sp_estadisticas_generales()
BEGIN
    SELECT 
        (SELECT COUNT(*) FROM instructores WHERE estado = 'ACTIVO') AS total_instructores,
        (SELECT COUNT(*) FROM fichas WHERE estado = 'ACTIVA') AS total_fichas_activas,
        (SELECT COUNT(*) FROM aprendices WHERE estado = 'ACTIVO') AS total_aprendices_activos,
        (SELECT COUNT(*) FROM asistencias WHERE fecha = CURDATE()) AS asistencias_hoy,
        (SELECT COUNT(*) FROM asistencias WHERE fecha = CURDATE() AND estado = 'PRESENTE') AS presentes_hoy,
        (SELECT COUNT(*) FROM asistencias WHERE fecha = CURDATE() AND estado = 'AUSENTE') AS ausentes_hoy;
END //

DELIMITER ;

-- =====================================================
-- Fin del script
-- =====================================================
