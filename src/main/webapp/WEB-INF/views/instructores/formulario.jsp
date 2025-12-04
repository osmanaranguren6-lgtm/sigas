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
    
    <style>
        :root {
            --sidebar-width: 250px;
        }
        
        body {
            background-color: #f8f9fa;
        }
        
        .sidebar {
            position: fixed;
            top: 0;
            left: 0;
            height: 100vh;
            width: var(--sidebar-width);
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px 0;
            z-index: 1000;
            overflow-y: auto;
        }
        
        .sidebar-header {
            padding: 0 20px 20px;
            border-bottom: 1px solid rgba(255,255,255,0.2);
            margin-bottom: 20px;
        }
        
        .sidebar-menu {
            list-style: none;
            padding: 0;
            margin: 0;
        }
        
        .sidebar-menu li a {
            display: block;
            padding: 12px 20px;
            color: white;
            text-decoration: none;
            transition: all 0.3s;
        }
        
        .sidebar-menu li a:hover,
        .sidebar-menu li a.active {
            background: rgba(255,255,255,0.2);
            padding-left: 30px;
        }
        
        .sidebar-menu li a i {
            margin-right: 10px;
            width: 20px;
        }
        
        .main-content {
            margin-left: var(--sidebar-width);
            padding: 20px;
        }
        
        .card {
            border: none;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            border-radius: 10px;
        }
    </style>
</head>
<body>
    <!-- Sidebar -->
    <div class="sidebar">
        <div class="sidebar-header">
            <h4><i class="bi bi-mortarboard-fill me-2"></i>SIGAS</h4>
            <small>Sistema de Gestión Académica</small>
        </div>
        
        <ul class="sidebar-menu">
            <li><a href="${pageContext.request.contextPath}/dashboard"><i class="bi bi-speedometer2"></i>Dashboard</a></li>
            <c:if test="${sessionScope.rol == 'ADMINISTRADOR'}">
                <li><a href="${pageContext.request.contextPath}/usuarios"><i class="bi bi-people-fill"></i>Usuarios</a></li>
            </c:if>
            <li><a href="${pageContext.request.contextPath}/instructores" class="active"><i class="bi bi-person-badge-fill"></i>Instructores</a></li>
            <li><a href="${pageContext.request.contextPath}/fichas"><i class="bi bi-journal-bookmark-fill"></i>Fichas</a></li>
            <li><a href="${pageContext.request.contextPath}/aprendices"><i class="bi bi-person-fill"></i>Aprendices</a></li>
            <li><a href="${pageContext.request.contextPath}/asistencias"><i class="bi bi-calendar-check-fill"></i>Asistencias</a></li>
            <li><a href="${pageContext.request.contextPath}/reportes"><i class="bi bi-file-earmark-bar-graph-fill"></i>Reportes</a></li>
        </ul>
        
        <div style="position: absolute; bottom: 20px; width: 100%; padding: 0 20px;">
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-light w-100">
                <i class="bi bi-box-arrow-right me-2"></i>Cerrar Sesión
            </a>
        </div>
    </div>
    
    <!-- Main Content -->
    <div class="main-content">
        <div class="container-fluid">
            <!-- Header -->
            <div class="mb-4">
                <h2><i class="bi bi-person-badge-fill me-2"></i>${titulo}</h2>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/instructores">Instructores</a></li>
                        <li class="breadcrumb-item active">${instructor != null ? 'Editar' : 'Nuevo'}</li>
                    </ol>
                </nav>
            </div>
            
            <!-- Formulario -->
            <div class="row justify-content-center">
                <div class="col-lg-8">
                    <div class="card">
                        <div class="card-header bg-white">
                            <h5 class="mb-0">Datos del Instructor</h5>
                        </div>
                        <div class="card-body">
                            <form action="${pageContext.request.contextPath}/instructores" method="post" id="formInstructor" enctype="multipart/form-data">
                                <input type="hidden" name="action" value="${instructor != null ? 'actualizar' : 'crear'}">
                                <c:if test="${instructor != null}">
                                    <input type="hidden" name="id" value="${instructor.idInstructor}">
                                </c:if>
                                
                                <!-- Datos de Usuario (solo para nuevo) -->
                                <c:if test="${instructor == null}">
                                    <h6 class="mb-3 text-primary"><i class="bi bi-person-lock me-2"></i>Datos de Acceso</h6>
                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <label for="username" class="form-label">Usuario *</label>
                                            <input type="text" class="form-control" id="username" name="username" required>
                                        </div>
                                        <div class="col-md-6">
                                            <label for="password" class="form-label">Contraseña *</label>
                                            <input type="password" class="form-control" id="password" name="password" required>
                                        </div>
                                    </div>
                                    <hr class="my-4">
                                </c:if>
                                
                                <!-- Datos Personales -->
                                <h6 class="mb-3 text-primary"><i class="bi bi-person me-2"></i>Datos Personales</h6>
                                <div class="row mb-3">
                                    <div class="col-md-4">
                                        <label for="tipoDocumento" class="form-label">Tipo Documento *</label>
                                        <select class="form-select" id="tipoDocumento" name="tipoDocumento" required>
                                            <option value="CC" ${instructor.tipoDocumento == 'CC' ? 'selected' : ''}>Cédula de Ciudadanía</option>
                                            <option value="CE" ${instructor.tipoDocumento == 'CE' ? 'selected' : ''}>Cédula de Extranjería</option>
                                            <option value="TI" ${instructor.tipoDocumento == 'TI' ? 'selected' : ''}>Tarjeta de Identidad</option>
                                            <option value="PASAPORTE" ${instructor.tipoDocumento == 'PASAPORTE' ? 'selected' : ''}>Pasaporte</option>
                                        </select>
                                    </div>
                                    <div class="col-md-8">
                                        <label for="documento" class="form-label">Número de Documento *</label>
                                        <input type="text" class="form-control" id="documento" name="documento" 
                                               value="${instructor.documento}" required>
                                    </div>
                                </div>
                                
                                <div class="row mb-3">
                                    <div class="col-md-6">
                                        <label for="nombres" class="form-label">Nombres *</label>
                                        <input type="text" class="form-control" id="nombres" name="nombres" 
                                               value="${instructor.nombres}" required>
                                    </div>
                                    <div class="col-md-6">
                                        <label for="apellidos" class="form-label">Apellidos *</label>
                                        <input type="text" class="form-control" id="apellidos" name="apellidos" 
                                               value="${instructor.apellidos}" required>
                                    </div>
                                </div>
                                
                                <!-- Datos de Contacto -->
                                <h6 class="mb-3 text-primary"><i class="bi bi-envelope me-2"></i>Datos de Contacto</h6>
                                <div class="row mb-3">
                                    <div class="col-md-6">
                                        <label for="email" class="form-label">Email *</label>
                                        <input type="email" class="form-control" id="email" name="email" 
                                               value="${instructor.email}" required>
                                    </div>
                                    <div class="col-md-6">
                                        <label for="telefono" class="form-label">Teléfono</label>
                                        <input type="text" class="form-control" id="telefono" name="telefono" 
                                               value="${instructor.telefono}">
                                    </div>
                                </div>
                                
                                <div class="mb-3">
                                    <label for="direccion" class="form-label">Dirección</label>
                                    <input type="text" class="form-control" id="direccion" name="direccion" 
                                           value="${instructor.direccion}">
                                </div>
                                
                                <!-- Datos Profesionales -->
                                <h6 class="mb-3 text-primary"><i class="bi bi-briefcase me-2"></i>Datos Profesionales</h6>
                                <div class="row mb-3">
                                    <div class="col-md-6">
                                        <label for="especialidad" class="form-label">Especialidad</label>
                                        <input type="text" class="form-control" id="especialidad" name="especialidad" 
                                               value="${instructor.especialidad}">
                                    </div>
                                    <div class="col-md-6">
                                        <label for="fechaVinculacion" class="form-label">Fecha de Vinculación</label>
                                        <input type="date" class="form-control" id="fechaVinculacion" name="fechaVinculacion" 
                                               value="${instructor.fechaVinculacion}">
                                    </div>
                                </div>
                                
                                <div class="mb-3">
                                    <label for="foto" class="form-label">
                                        <i class="bi bi-camera me-2"></i>Foto del Instructor
                                    </label>
                                    <input type="file" class="form-control" id="foto" name="foto" accept="image/*">
                                    <small class="text-muted">Formatos permitidos: JPG, PNG, GIF. Tamaño máximo: 5MB</small>
                                    <c:if test="${instructor != null && instructor.foto != null}">
                                        <div class="mt-2">
                                            <img src="${pageContext.request.contextPath}/${instructor.foto}" 
                                                 alt="Foto actual" class="img-thumbnail" style="max-width: 150px;">
                                            <p class="small text-muted mt-1">Foto actual (se reemplazará si selecciona una nueva)</p>
                                        </div>
                                    </c:if>
                                </div>
                                
                                <c:if test="${instructor != null}">
                                    <div class="mb-3">
                                        <label for="estado" class="form-label">Estado</label>
                                        <select class="form-select" id="estado" name="estado">
                                            <option value="ACTIVO" ${instructor.estado == 'ACTIVO' ? 'selected' : ''}>Activo</option>
                                            <option value="INACTIVO" ${instructor.estado == 'INACTIVO' ? 'selected' : ''}>Inactivo</option>
                                            <option value="VACACIONES" ${instructor.estado == 'VACACIONES' ? 'selected' : ''}>Vacaciones</option>
                                            <option value="LICENCIA" ${instructor.estado == 'LICENCIA' ? 'selected' : ''}>Licencia</option>
                                        </select>
                                    </div>
                                </c:if>
                                
                                <!-- Botones -->
                                <div class="d-flex justify-content-end gap-2 mt-4">
                                    <a href="${pageContext.request.contextPath}/instructores" class="btn btn-secondary">
                                        <i class="bi bi-x-circle me-2"></i>Cancelar
                                    </a>
                                    <button type="submit" class="btn btn-primary">
                                        <i class="bi bi-save me-2"></i>Guardar
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Validación del formulario
        document.getElementById('formInstructor').addEventListener('submit', function(e) {
            const documento = document.getElementById('documento').value;
            const email = document.getElementById('email').value;
            
            // Validar documento
            if (!/^\d+$/.test(documento)) {
                alert('El documento debe contener solo números');
                e.preventDefault();
                return false;
            }
            
            // Validar email
            const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailRegex.test(email)) {
                alert('Por favor ingrese un email válido');
                e.preventDefault();
                return false;
            }
            
            return true;
        });
    </script>
</body>
</html>
