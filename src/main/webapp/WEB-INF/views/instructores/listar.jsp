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
        
        .table-actions {
            display: flex;
            gap: 5px;
        }
        
        .badge-estado {
            padding: 5px 10px;
            border-radius: 5px;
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
            <div class="d-flex justify-content-between align-items-center mb-4">
                <div>
                    <h2><i class="bi bi-person-badge-fill me-2"></i>${titulo}</h2>
                    <nav aria-label="breadcrumb">
                        <ol class="breadcrumb">
                            <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                            <li class="breadcrumb-item active">Instructores</li>
                        </ol>
                    </nav>
                </div>
                <div>
                    <a href="${pageContext.request.contextPath}/instructores?action=nuevo" class="btn btn-primary">
                        <i class="bi bi-plus-circle me-2"></i>Nuevo Instructor
                    </a>
                </div>
            </div>
            
            <!-- Alertas -->
            <c:if test="${param.success == 'created'}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i>Instructor creado exitosamente
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            
            <c:if test="${param.success == 'updated'}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i>Instructor actualizado exitosamente
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            
            <c:if test="${param.success == 'deleted'}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i>Instructor eliminado exitosamente
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            
            <c:if test="${param.error != null}">
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>Error al procesar la operación
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            
            <!-- Búsqueda -->
            <div class="card mb-4">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/instructores" method="get" class="row g-3">
                        <div class="col-md-10">
                            <input type="text" 
                                   class="form-control" 
                                   name="busqueda" 
                                   placeholder="Buscar por documento, nombre, apellido o email..."
                                   value="${busqueda}">
                        </div>
                        <div class="col-md-2">
                            <button type="submit" class="btn btn-primary w-100">
                                <i class="bi bi-search me-2"></i>Buscar
                            </button>
                        </div>
                    </form>
                </div>
            </div>
            
            <!-- Tabla de Instructores -->
            <div class="card">
                <div class="card-header bg-white">
                    <h5 class="mb-0">Lista de Instructores (${instructores.size()})</h5>
                </div>
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>Documento</th>
                                    <th>Nombres</th>
                                    <th>Apellidos</th>
                                    <th>Email</th>
                                    <th>Especialidad</th>
                                    <th>Estado</th>
                                    <th>Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${empty instructores}">
                                        <tr>
                                            <td colspan="7" class="text-center py-4">
                                                <i class="bi bi-inbox" style="font-size: 48px; color: #ccc;"></i>
                                                <p class="mt-2 text-muted">No hay instructores registrados</p>
                                            </td>
                                        </tr>
                                    </c:when>
                                    <c:otherwise>
                                        <c:forEach var="instructor" items="${instructores}">
                                            <tr>
                                                <td>${instructor.documento}</td>
                                                <td>${instructor.nombres}</td>
                                                <td>${instructor.apellidos}</td>
                                                <td>${instructor.email}</td>
                                                <td>${instructor.especialidad}</td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${instructor.estado == 'ACTIVO'}">
                                                            <span class="badge bg-success">ACTIVO</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="badge bg-secondary">${instructor.estado}</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td>
                                                    <div class="table-actions">
                                                        <a href="${pageContext.request.contextPath}/instructores?action=ver&id=${instructor.idInstructor}" 
                                                           class="btn btn-sm btn-info" title="Ver">
                                                            <i class="bi bi-eye"></i>
                                                        </a>
                                                        <a href="${pageContext.request.contextPath}/instructores?action=editar&id=${instructor.idInstructor}" 
                                                           class="btn btn-sm btn-warning" title="Editar">
                                                            <i class="bi bi-pencil"></i>
                                                        </a>
                                                        <button type="button" 
                                                                class="btn btn-sm btn-danger" 
                                                                onclick="confirmarEliminar(${instructor.idInstructor})" 
                                                                title="Eliminar">
                                                            <i class="bi bi-trash"></i>
                                                        </button>
                                                    </div>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function confirmarEliminar(id) {
            if (confirm('¿Está seguro de eliminar este instructor? Esta acción no se puede deshacer.')) {
                window.location.href = '${pageContext.request.contextPath}/instructores?action=eliminar&id=' + id;
            }
        }
    </script>
</body>
</html>
