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
                <h2><i class="bi bi-calendar-check-fill me-2"></i>${titulo}</h2>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/asistencias">Asistencias</a></li>
                        <li class="breadcrumb-item active">Historial</li>
                    </ol>
                </nav>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/asistencias" class="btn btn-primary me-2">
                    <i class="bi bi-plus-circle me-2"></i>Registrar Asistencia
                </a>
                <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-danger">
                    <i class="bi bi-box-arrow-right me-2"></i>Cerrar Sesión
                </a>
            </div>
        </div>
        
        <c:if test="${param.success == 'registered'}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle-fill me-2"></i>Se registraron ${param.count} asistencias exitosamente
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <div class="card mb-4">
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/asistencias" method="get" class="row g-3">
                    <input type="hidden" name="action" value="historial">
                    <div class="col-md-5">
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
                        <input type="date" class="form-control" name="fecha" value="${fecha}">
                    </div>
                    <div class="col-md-3">
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="bi bi-search me-2"></i>Filtrar
                        </button>
                    </div>
                </form>
            </div>
        </div>
        
        <div class="card">
            <div class="card-header bg-white">
                <h5 class="mb-0">Registros de Asistencia (${asistencias.size()})</h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>Foto</th>
                                <th>Fecha</th>
                                <th>Aprendiz</th>
                                <th>Documento</th>
                                <th>Ficha</th>
                                <th>Estado</th>
                                <th>Hora Entrada</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${empty asistencias}">
                                    <tr>
                                        <td colspan="8" class="text-center py-4">
                                            <i class="bi bi-inbox" style="font-size: 48px; color: #ccc;"></i>
                                            <p class="mt-2 text-muted">No hay registros de asistencia</p>
                                        </td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="asistencia" items="${asistencias}">
                                        <tr>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${not empty asistencia.fotoAprendiz}">
                                                        <img src="${pageContext.request.contextPath}/${asistencia.fotoAprendiz}" 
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
                                            <td>${asistencia.fecha}</td>
                                            <td>${asistencia.nombreAprendiz}</td>
                                            <td>${asistencia.documentoAprendiz}</td>
                                            <td><small>${asistencia.codigoFicha}</small></td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${asistencia.estado == 'PRESENTE'}">
                                                        <span class="badge bg-success">PRESENTE</span>
                                                    </c:when>
                                                    <c:when test="${asistencia.estado == 'AUSENTE'}">
                                                        <span class="badge bg-danger">AUSENTE</span>
                                                    </c:when>
                                                    <c:when test="${asistencia.estado == 'TARDE'}">
                                                        <span class="badge bg-warning">TARDE</span>
                                                    </c:when>
                                                    <c:when test="${asistencia.estado == 'EXCUSA'}">
                                                        <span class="badge bg-info">EXCUSA</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-secondary">${asistencia.estado}</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>${asistencia.horaEntrada != null ? asistencia.horaEntrada : '-'}</td>
                                            <td>
                                                <button type="button" class="btn btn-danger btn-sm" 
                                                        onclick="confirmarEliminar(${asistencia.idAsistencia})" title="Eliminar">
                                                    <i class="bi bi-trash"></i>
                                                </button>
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
            if (confirm('¿Está seguro de eliminar este registro de asistencia?')) {
                window.location.href = '${pageContext.request.contextPath}/asistencias?action=eliminar&id=' + id;
            }
        }
    </script>
</body>
</html>
