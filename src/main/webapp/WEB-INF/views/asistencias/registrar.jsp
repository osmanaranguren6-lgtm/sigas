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
            <h2><i class="bi bi-calendar-check-fill me-2"></i>${titulo}</h2>
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                    <li class="breadcrumb-item active">Asistencias</li>
                </ol>
            </nav>
        </div>
        
        <div class="row">
            <div class="col-lg-8 mx-auto">
                <div class="card">
                    <div class="card-header bg-white">
                        <h5 class="mb-0">Seleccionar Ficha y Fecha</h5>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/asistencias" method="get" class="row g-3">
                            <input type="hidden" name="action" value="cargarAprendices">
                            <div class="col-md-6">
                                <label for="fichaSelect" class="form-label">Ficha *</label>
                                <select class="form-select" name="ficha" id="fichaSelect" required>
                                    <option value="">Seleccione una ficha</option>
                                    <c:forEach var="ficha" items="${fichas}">
                                        <option value="${ficha.idFicha}" ${param.ficha == ficha.idFicha ? 'selected' : ''}>
                                            ${ficha.codigoFicha} - ${ficha.nombrePrograma}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label for="fechaSelect" class="form-label">Fecha *</label>
                                <input type="date" class="form-control" name="fecha" id="fechaSelect" 
                                       value="${param.fecha}" required>
                            </div>
                            <div class="col-md-2 d-flex align-items-end">
                                <button type="submit" class="btn btn-primary w-100">Cargar</button>
                            </div>
                        </form>
                        
                        <c:if test="${not empty aprendices}">
                            <hr>
                            <h6 class="mb-3">Lista de Aprendices (${aprendices.size()})</h6>
                            <form action="${pageContext.request.contextPath}/asistencias" method="post">
                                <input type="hidden" name="action" value="registrarMasivo">
                                <input type="hidden" name="idFicha" value="${fichaSeleccionada}">
                                <input type="hidden" name="fecha" value="${fechaSeleccionada}">
                                
                                <div class="table-responsive">
                                    <table class="table table-sm table-hover">
                                        <thead class="table-light">
                                            <tr>
                                                <th>Aprendiz</th>
                                                <th>Documento</th>
                                                <th>Estado</th>
                                                <th>Hora Entrada</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="aprendiz" items="${aprendices}">
                                                <tr>
                                                    <td>${aprendiz.nombres} ${aprendiz.apellidos}</td>
                                                    <td>${aprendiz.documento}</td>
                                                    <td>
                                                        <select name="estado_${aprendiz.idAprendiz}" class="form-select form-select-sm" required>
                                                            <option value="PRESENTE">Presente</option>
                                                            <option value="AUSENTE">Ausente</option>
                                                            <option value="TARDE">Tarde</option>
                                                            <option value="EXCUSA">Excusa</option>
                                                        </select>
                                                    </td>
                                                    <td>
                                                        <input type="time" name="horaEntrada_${aprendiz.idAprendiz}" class="form-control form-control-sm">
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                                
                                <div class="d-flex justify-content-end gap-2 mt-3">
                                    <a href="${pageContext.request.contextPath}/asistencias?action=historial" class="btn btn-secondary">
                                        Ver Historial
                                    </a>
                                    <button type="submit" class="btn btn-success">
                                        <i class="bi bi-check-circle me-2"></i>Registrar Asistencias
                                    </button>
                                </div>
                            </form>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Establecer fecha actual por defecto
        const fechaInput = document.getElementById('fechaSelect');
        if (fechaInput && !fechaInput.value) {
            const today = new Date().toISOString().split('T')[0];
            fechaInput.value = today;
        }
    </script>
</body>
</html>
