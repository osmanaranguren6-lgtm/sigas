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
        <div class="mb-4">
            <h2><i class="bi bi-file-earmark-bar-graph-fill me-2"></i>${titulo}</h2>
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                    <li class="breadcrumb-item active">Reportes</li>
                </ol>
            </nav>
        </div>
        
        <div class="row">
            <!-- Reporte de Instructores -->
            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body text-center">
                        <i class="bi bi-person-badge display-1 text-primary mb-3"></i>
                        <h5 class="card-title">Instructores</h5>
                        <p class="card-text text-muted">Listado completo de instructores</p>
                    </div>
                    <div class="card-footer bg-white">
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/reportes?action=instructores-pdf" 
                               class="btn btn-danger btn-sm" target="_blank">
                                <i class="bi bi-file-pdf me-2"></i>PDF
                            </a>
                            <a href="${pageContext.request.contextPath}/reportes?action=instructores-excel" 
                               class="btn btn-success btn-sm">
                                <i class="bi bi-file-excel me-2"></i>Excel
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Reporte de Fichas -->
            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body text-center">
                        <i class="bi bi-people-fill display-1 text-success mb-3"></i>
                        <h5 class="card-title">Fichas</h5>
                        <p class="card-text text-muted">Listado completo de fichas</p>
                    </div>
                    <div class="card-footer bg-white">
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/reportes?action=fichas-pdf" 
                               class="btn btn-danger btn-sm" target="_blank">
                                <i class="bi bi-file-pdf me-2"></i>PDF
                            </a>
                            <a href="${pageContext.request.contextPath}/reportes?action=fichas-excel" 
                               class="btn btn-success btn-sm">
                                <i class="bi bi-file-excel me-2"></i>Excel
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Reporte de Aprendices -->
            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body text-center">
                        <i class="bi bi-mortarboard-fill display-1 text-warning mb-3"></i>
                        <h5 class="card-title">Aprendices</h5>
                        <p class="card-text text-muted">Listado de aprendices</p>
                        <select class="form-select form-select-sm mt-2" id="fichaAprendices">
                            <option value="">Todas las fichas</option>
                            <c:forEach var="ficha" items="${fichas}">
                                <option value="${ficha.idFicha}">${ficha.codigoFicha}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="card-footer bg-white">
                        <div class="d-grid gap-2">
                            <button onclick="generarReporteAprendices('pdf')" class="btn btn-danger btn-sm">
                                <i class="bi bi-file-pdf me-2"></i>PDF
                            </button>
                            <button onclick="generarReporteAprendices('excel')" class="btn btn-success btn-sm">
                                <i class="bi bi-file-excel me-2"></i>Excel
                            </button>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Reporte de Asistencias -->
            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body text-center">
                        <i class="bi bi-calendar-check-fill display-1 text-info mb-3"></i>
                        <h5 class="card-title">Asistencias</h5>
                        <p class="card-text text-muted">Registros de asistencia</p>
                        <select class="form-select form-select-sm mt-2 mb-2" id="fichaAsistencias">
                            <option value="">Todas las fichas</option>
                            <c:forEach var="ficha" items="${fichas}">
                                <option value="${ficha.idFicha}">${ficha.codigoFicha}</option>
                            </c:forEach>
                        </select>
                        <input type="date" class="form-control form-control-sm" id="fechaAsistencias">
                    </div>
                    <div class="card-footer bg-white">
                        <div class="d-grid gap-2">
                            <button onclick="generarReporteAsistencias('pdf')" class="btn btn-danger btn-sm">
                                <i class="bi bi-file-pdf me-2"></i>PDF
                            </button>
                            <button onclick="generarReporteAsistencias('excel')" class="btn btn-success btn-sm">
                                <i class="bi bi-file-excel me-2"></i>Excel
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="mt-4">
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
                <i class="bi bi-arrow-left me-2"></i>Volver al Dashboard
            </a>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function generarReporteAprendices(tipo) {
            const ficha = document.getElementById('fichaAprendices').value;
            let url = '${pageContext.request.contextPath}/reportes?action=aprendices-' + tipo;
            if (ficha) {
                url += '&ficha=' + ficha;
            }
            if (tipo === 'pdf') {
                window.open(url, '_blank');
            } else {
                window.location.href = url;
            }
        }
        
        function generarReporteAsistencias(tipo) {
            const ficha = document.getElementById('fichaAsistencias').value;
            const fecha = document.getElementById('fechaAsistencias').value;
            let url = '${pageContext.request.contextPath}/reportes?action=asistencias-' + tipo;
            
            const params = [];
            if (ficha) params.push('ficha=' + ficha);
            if (fecha) params.push('fecha=' + fecha);
            
            if (params.length > 0) {
                url += '&' + params.join('&');
            }
            
            if (tipo === 'pdf') {
                window.open(url, '_blank');
            } else {
                window.location.href = url;
            }
        }
    </script>
</body>
</html>
