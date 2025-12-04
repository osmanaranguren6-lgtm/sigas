<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${titulo} - SIGAS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
</head>
<body class="bg-light">
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h2><i class="bi bi-mortarboard-fill me-2"></i>${titulo}</h2>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/aprendices">Aprendices</a></li>
                        <li class="breadcrumb-item active">Detalle</li>
                    </ol>
                </nav>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/aprendices?action=editar&id=${aprendiz.idAprendiz}" 
                   class="btn btn-warning">
                    <i class="bi bi-pencil me-2"></i>Editar
                </a>
                <a href="${pageContext.request.contextPath}/aprendices" class="btn btn-secondary">
                    <i class="bi bi-arrow-left me-2"></i>Volver
                </a>
            </div>
        </div>
        
        <div class="row">
            <div class="col-lg-8 mx-auto">
                <!-- Foto del Aprendiz -->
                <c:if test="${not empty aprendiz.foto}">
                    <div class="card mb-4">
                        <div class="card-body text-center">
                            <img src="${pageContext.request.contextPath}/${aprendiz.foto}" 
                                 alt="Foto de ${aprendiz.nombres}" 
                                 class="img-thumbnail rounded-circle" 
                                 style="max-width: 200px; max-height: 200px; object-fit: cover;">
                        </div>
                    </div>
                </c:if>
                
                <!-- Información Personal -->
                <div class="card mb-4">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0"><i class="bi bi-person-circle me-2"></i>Información Personal</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Nombres</label>
                                <p class="fw-bold">${aprendiz.nombres}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Apellidos</label>
                                <p class="fw-bold">${aprendiz.apellidos}</p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Tipo de Documento</label>
                                <p class="fw-bold">${aprendiz.tipoDocumento}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Número de Documento</label>
                                <p class="fw-bold">${aprendiz.documento}</p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Fecha de Nacimiento</label>
                                <p class="fw-bold">${aprendiz.fechaNacimiento}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Género</label>
                                <p class="fw-bold">${aprendiz.genero}</p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-12">
                                <label class="text-muted small">Estado</label>
                                <p>
                                    <c:choose>
                                        <c:when test="${aprendiz.estado == 'ACTIVO'}">
                                            <span class="badge bg-success">ACTIVO</span>
                                        </c:when>
                                        <c:when test="${aprendiz.estado == 'INACTIVO'}">
                                            <span class="badge bg-warning">INACTIVO</span>
                                        </c:when>
                                        <c:when test="${aprendiz.estado == 'RETIRADO'}">
                                            <span class="badge bg-danger">RETIRADO</span>
                                        </c:when>
                                        <c:when test="${aprendiz.estado == 'GRADUADO'}">
                                            <span class="badge bg-info">GRADUADO</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-secondary">${aprendiz.estado}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Información de Contacto -->
                <div class="card mb-4">
                    <div class="card-header bg-info text-white">
                        <h5 class="mb-0"><i class="bi bi-envelope me-2"></i>Información de Contacto</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Email</label>
                                <p class="fw-bold">
                                    <i class="bi bi-envelope me-2"></i>${aprendiz.email}
                                </p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Teléfono</label>
                                <p class="fw-bold">
                                    <i class="bi bi-telephone me-2"></i>${aprendiz.telefono}
                                </p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-12">
                                <label class="text-muted small">Dirección</label>
                                <p class="fw-bold">
                                    <i class="bi bi-geo-alt me-2"></i>${aprendiz.direccion}
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Información Académica -->
                <div class="card mb-4">
                    <div class="card-header bg-success text-white">
                        <h5 class="mb-0"><i class="bi bi-journal-bookmark me-2"></i>Información Académica</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Ficha</label>
                                <p class="fw-bold">${aprendiz.codigoFicha}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Fecha de Matrícula</label>
                                <p class="fw-bold">${aprendiz.fechaMatricula}</p>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Información del Acudiente -->
                <div class="card mb-4">
                    <div class="card-header bg-warning text-dark">
                        <h5 class="mb-0"><i class="bi bi-people me-2"></i>Información del Acudiente</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Nombre del Acudiente</label>
                                <p class="fw-bold">${aprendiz.nombreAcudiente}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Teléfono del Acudiente</label>
                                <p class="fw-bold">
                                    <i class="bi bi-telephone me-2"></i>${aprendiz.telefonoAcudiente}
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Información del Sistema -->
                <div class="card mb-4">
                    <div class="card-header bg-secondary text-white">
                        <h5 class="mb-0"><i class="bi bi-info-circle me-2"></i>Información del Sistema</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">ID Aprendiz</label>
                                <p class="fw-bold">${aprendiz.idAprendiz}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">ID Ficha</label>
                                <p class="fw-bold">${aprendiz.idFicha}</p>
                            </div>
                        </div>
                        
                        <c:if test="${not empty aprendiz.fechaCreacion}">
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="text-muted small">Fecha de Creación</label>
                                    <p class="fw-bold">${aprendiz.fechaCreacion}</p>
                                </div>
                                <c:if test="${not empty aprendiz.fechaActualizacion}">
                                    <div class="col-md-6">
                                        <label class="text-muted small">Última Actualización</label>
                                        <p class="fw-bold">${aprendiz.fechaActualizacion}</p>
                                    </div>
                                </c:if>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
