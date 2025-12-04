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
                <h2><i class="bi bi-person-badge me-2"></i>${titulo}</h2>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/instructores">Instructores</a></li>
                        <li class="breadcrumb-item active">Detalle</li>
                    </ol>
                </nav>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/instructores?action=editar&id=${instructor.idInstructor}" 
                   class="btn btn-warning">
                    <i class="bi bi-pencil me-2"></i>Editar
                </a>
                <a href="${pageContext.request.contextPath}/instructores" class="btn btn-secondary">
                    <i class="bi bi-arrow-left me-2"></i>Volver
                </a>
            </div>
        </div>
        
        <div class="row">
            <div class="col-lg-8 mx-auto">
                <!-- Información Personal -->
                <div class="card mb-4">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0"><i class="bi bi-person-circle me-2"></i>Información Personal</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Nombres</label>
                                <p class="fw-bold">${instructor.nombres}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Apellidos</label>
                                <p class="fw-bold">${instructor.apellidos}</p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Tipo de Documento</label>
                                <p class="fw-bold">${instructor.tipoDocumento}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Número de Documento</label>
                                <p class="fw-bold">${instructor.documento}</p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-12">
                                <label class="text-muted small">Estado</label>
                                <p>
                                    <c:choose>
                                        <c:when test="${instructor.estado == 'ACTIVO'}">
                                            <span class="badge bg-success">ACTIVO</span>
                                        </c:when>
                                        <c:when test="${instructor.estado == 'INACTIVO'}">
                                            <span class="badge bg-warning">INACTIVO</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-secondary">${instructor.estado}</span>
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
                                    <i class="bi bi-envelope me-2"></i>${instructor.email}
                                </p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Teléfono</label>
                                <p class="fw-bold">
                                    <i class="bi bi-telephone me-2"></i>${instructor.telefono}
                                </p>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-12">
                                <label class="text-muted small">Dirección</label>
                                <p class="fw-bold">
                                    <i class="bi bi-geo-alt me-2"></i>${instructor.direccion}
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Información Profesional -->
                <div class="card mb-4">
                    <div class="card-header bg-success text-white">
                        <h5 class="mb-0"><i class="bi bi-briefcase me-2"></i>Información Profesional</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="text-muted small">Especialidad</label>
                                <p class="fw-bold">${instructor.especialidad}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">Fecha de Vinculación</label>
                                <p class="fw-bold">${instructor.fechaVinculacion}</p>
                            </div>
                        </div>
                        
                        <c:if test="${not empty instructor.foto}">
                            <div class="row mb-3">
                                <div class="col-md-12">
                                    <label class="text-muted small">Foto</label>
                                    <div>
                                        <img src="${pageContext.request.contextPath}/${instructor.foto}" alt="Foto del instructor" 
                                             class="img-thumbnail" style="max-width: 200px;">
                                    </div>
                                </div>
                            </div>
                        </c:if>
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
                                <label class="text-muted small">ID Instructor</label>
                                <p class="fw-bold">${instructor.idInstructor}</p>
                            </div>
                            <div class="col-md-6">
                                <label class="text-muted small">ID Usuario</label>
                                <p class="fw-bold">${instructor.idUsuario}</p>
                            </div>
                        </div>
                        
                        <c:if test="${not empty instructor.fechaCreacion}">
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="text-muted small">Fecha de Creación</label>
                                    <p class="fw-bold">${instructor.fechaCreacion}</p>
                                </div>
                                <c:if test="${not empty instructor.fechaActualizacion}">
                                    <div class="col-md-6">
                                        <label class="text-muted small">Última Actualización</label>
                                        <p class="fw-bold">${instructor.fechaActualizacion}</p>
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
