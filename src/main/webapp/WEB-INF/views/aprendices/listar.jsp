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
    <div class="container-fluid mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h2><i class="bi bi-person-fill me-2"></i>${titulo}</h2>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                        <li class="breadcrumb-item active">Aprendices</li>
                    </ol>
                </nav>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/aprendices?action=nuevo" class="btn btn-primary">
                    <i class="bi bi-plus-circle me-2"></i>Nuevo Aprendiz
                </a>
            </div>
        </div>
        
        <c:if test="${param.success == 'created'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Aprendiz creado exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${param.success == 'updated'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Aprendiz actualizado exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${param.success == 'deleted'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Aprendiz eliminado exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <div class="card mb-4">
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/aprendices" method="get" class="row g-3">
                    <div class="col-md-4">
                        <input type="text" class="form-control" name="busqueda" 
                               placeholder="Buscar por documento, nombre o email..." value="${busqueda}">
                    </div>
                    <div class="col-md-4">
                        <select class="form-select" name="ficha">
                            <option value="">Todas las fichas</option>
                            <c:forEach var="ficha" items="${fichas}">
                                <option value="${ficha.idFicha}" ${fichaId == ficha.idFicha ? 'selected' : ''}>
                                    ${ficha.codigoFicha} - ${ficha.nombrePrograma}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-4">
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="bi bi-search me-2"></i>Buscar
                        </button>
                    </div>
                </form>
            </div>
        </div>
        
        <div class="card">
            <div class="card-header bg-white">
                <h5 class="mb-0">Lista de Aprendices (${aprendices.size()})</h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>Foto</th>
                                <th>Documento</th>
                                <th>Nombres</th>
                                <th>Apellidos</th>
                                <th>Email</th>
                                <th>Ficha</th>
                                <th>Estado</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${empty aprendices}">
                                    <tr>
                                        <td colspan="8" class="text-center py-4">
                                            <i class="bi bi-inbox" style="font-size: 48px; color: #ccc;"></i>
                                            <p class="mt-2 text-muted">No hay aprendices registrados</p>
                                        </td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="aprendiz" items="${aprendices}">
                                        <tr>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${not empty aprendiz.foto}">
                                                        <img src="${pageContext.request.contextPath}/${aprendiz.foto}" 
                                                             alt="Foto" class="rounded-circle" 
                                                             style="width: 40px; height: 40px; object-fit: cover;">
                                                    </c:when>
                                                    <c:otherwise>
                                                        <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center" 
                                                             style="width: 40px; height: 40px;">
                                                            <i class="bi bi-person-fill text-white"></i>
                                                        </div>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>${aprendiz.documento}</td>
                                            <td>${aprendiz.nombres}</td>
                                            <td>${aprendiz.apellidos}</td>
                                            <td>${aprendiz.email}</td>
                                            <td><small>${aprendiz.codigoFicha}</small></td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${aprendiz.estado == 'ACTIVO'}">
                                                        <span class="badge bg-success">ACTIVO</span>
                                                    </c:when>
                                                    <c:when test="${aprendiz.estado == 'GRADUADO'}">
                                                        <span class="badge bg-info">GRADUADO</span>
                                                    </c:when>
                                                    <c:when test="${aprendiz.estado == 'RETIRADO'}">
                                                        <span class="badge bg-danger">RETIRADO</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-secondary">${aprendiz.estado}</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>
                                                <div class="btn-group btn-group-sm">
                                                    <a href="${pageContext.request.contextPath}/aprendices?action=editar&id=${aprendiz.idAprendiz}" 
                                                       class="btn btn-warning" title="Editar">
                                                        <i class="bi bi-pencil"></i>
                                                    </a>
                                                    <button type="button" class="btn btn-danger" 
                                                            onclick="confirmarEliminar(${aprendiz.idAprendiz})" title="Eliminar">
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
        
        <div class="mt-3">
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
                <i class="bi bi-arrow-left me-2"></i>Volver al Dashboard
            </a>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function confirmarEliminar(id) {
            if (confirm('¿Está seguro de eliminar este aprendiz? Esta acción no se puede deshacer.')) {
                window.location.href = '${pageContext.request.contextPath}/aprendices?action=eliminar&id=' + id;
            }
        }
    </script>
</body>
</html>
