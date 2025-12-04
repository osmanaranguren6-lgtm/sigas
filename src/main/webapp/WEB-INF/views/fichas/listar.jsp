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
                <h2><i class="bi bi-journal-bookmark-fill me-2"></i>${titulo}</h2>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                        <li class="breadcrumb-item active">Fichas</li>
                    </ol>
                </nav>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/fichas?action=nuevo" class="btn btn-primary">
                    <i class="bi bi-plus-circle me-2"></i>Nueva Ficha
                </a>
            </div>
        </div>
        
        <c:if test="${param.success == 'created'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Ficha creada exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${param.success == 'updated'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Ficha actualizada exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${param.success == 'deleted'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Ficha eliminada exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <div class="card mb-4">
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/fichas" method="get" class="row g-3">
                    <div class="col-md-10">
                        <input type="text" class="form-control" name="busqueda" 
                               placeholder="Buscar por código o nombre del programa..." value="${busqueda}">
                    </div>
                    <div class="col-md-2">
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="bi bi-search me-2"></i>Buscar
                        </button>
                    </div>
                </form>
            </div>
        </div>
        
        <div class="card">
            <div class="card-header bg-white">
                <h5 class="mb-0">Lista de Fichas (${fichas.size()})</h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>Código</th>
                                <th>Programa</th>
                                <th>Nivel</th>
                                <th>Jornada</th>
                                <th>Instructor Líder</th>
                                <th>Aprendices</th>
                                <th>Estado</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${empty fichas}">
                                    <tr>
                                        <td colspan="8" class="text-center py-4">
                                            <i class="bi bi-inbox" style="font-size: 48px; color: #ccc;"></i>
                                            <p class="mt-2 text-muted">No hay fichas registradas</p>
                                        </td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="ficha" items="${fichas}">
                                        <tr>
                                            <td><strong>${ficha.codigoFicha}</strong></td>
                                            <td>${ficha.nombrePrograma}</td>
                                            <td>${ficha.nivelFormacion}</td>
                                            <td>${ficha.jornada}</td>
                                            <td>${ficha.nombreInstructorLider != null ? ficha.nombreInstructorLider : 'Sin asignar'}</td>
                                            <td><span class="badge bg-info">${ficha.totalAprendices != null ? ficha.totalAprendices : 0}</span></td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${ficha.estado == 'ACTIVA'}">
                                                        <span class="badge bg-success">ACTIVA</span>
                                                    </c:when>
                                                    <c:when test="${ficha.estado == 'FINALIZADA'}">
                                                        <span class="badge bg-secondary">FINALIZADA</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-warning">${ficha.estado}</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>
                                                <div class="btn-group btn-group-sm">
                                                    <a href="${pageContext.request.contextPath}/fichas?action=editar&id=${ficha.idFicha}" 
                                                       class="btn btn-warning" title="Editar">
                                                        <i class="bi bi-pencil"></i>
                                                    </a>
                                                    <button type="button" class="btn btn-danger" 
                                                            onclick="confirmarEliminar(${ficha.idFicha})" title="Eliminar">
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
            if (confirm('¿Está seguro de eliminar esta ficha? Esta acción no se puede deshacer.')) {
                window.location.href = '${pageContext.request.contextPath}/fichas?action=eliminar&id=' + id;
            }
        }
    </script>
</body>
</html>
