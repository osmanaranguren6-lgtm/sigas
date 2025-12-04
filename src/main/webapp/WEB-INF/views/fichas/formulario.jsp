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
            <h2><i class="bi bi-journal-bookmark-fill me-2"></i>${titulo}</h2>
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/fichas">Fichas</a></li>
                    <li class="breadcrumb-item active">${ficha != null ? 'Editar' : 'Nueva'}</li>
                </ol>
            </nav>
        </div>
        
        <div class="row justify-content-center">
            <div class="col-lg-8">
                <div class="card">
                    <div class="card-header bg-white">
                        <h5 class="mb-0">Datos de la Ficha</h5>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/fichas" method="post" id="formFicha">
                            <input type="hidden" name="action" value="${ficha != null ? 'actualizar' : 'crear'}">
                            <c:if test="${ficha != null}">
                                <input type="hidden" name="id" value="${ficha.idFicha}">
                            </c:if>
                            
                            <h6 class="mb-3 text-primary"><i class="bi bi-info-circle me-2"></i>Información Básica</h6>
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="codigoFicha" class="form-label">Código de Ficha *</label>
                                    <input type="text" class="form-control" id="codigoFicha" name="codigoFicha" 
                                           value="${ficha.codigoFicha}" required>
                                </div>
                                <div class="col-md-6">
                                    <label for="nivelFormacion" class="form-label">Nivel de Formación *</label>
                                    <select class="form-select" id="nivelFormacion" name="nivelFormacion" required>
                                        <option value="TECNICO" ${ficha.nivelFormacion == 'TECNICO' ? 'selected' : ''}>Técnico</option>
                                        <option value="TECNOLOGO" ${ficha.nivelFormacion == 'TECNOLOGO' ? 'selected' : ''}>Tecnólogo</option>
                                        <option value="ESPECIALIZACION" ${ficha.nivelFormacion == 'ESPECIALIZACION' ? 'selected' : ''}>Especialización</option>
                                    </select>
                                </div>
                            </div>
                            
                            <div class="mb-3">
                                <label for="nombrePrograma" class="form-label">Nombre del Programa *</label>
                                <input type="text" class="form-control" id="nombrePrograma" name="nombrePrograma" 
                                       value="${ficha.nombrePrograma}" required>
                            </div>
                            
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="jornada" class="form-label">Jornada *</label>
                                    <select class="form-select" id="jornada" name="jornada" required>
                                        <option value="DIURNA" ${ficha.jornada == 'DIURNA' ? 'selected' : ''}>Diurna</option>
                                        <option value="NOCTURNA" ${ficha.jornada == 'NOCTURNA' ? 'selected' : ''}>Nocturna</option>
                                        <option value="MIXTA" ${ficha.jornada == 'MIXTA' ? 'selected' : ''}>Mixta</option>
                                        <option value="VIRTUAL" ${ficha.jornada == 'VIRTUAL' ? 'selected' : ''}>Virtual</option>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label for="idInstructorLider" class="form-label">Instructor Líder</label>
                                    <select class="form-select" id="idInstructorLider" name="idInstructorLider">
                                        <option value="">Sin asignar</option>
                                        <c:forEach var="instructor" items="${instructores}">
                                            <option value="${instructor.idInstructor}" 
                                                    ${ficha.idInstructorLider == instructor.idInstructor ? 'selected' : ''}>
                                                ${instructor.nombres} ${instructor.apellidos}
                                            </option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </div>
                            
                            <h6 class="mb-3 text-primary"><i class="bi bi-calendar me-2"></i>Fechas</h6>
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="fechaInicio" class="form-label">Fecha de Inicio *</label>
                                    <input type="date" class="form-control" id="fechaInicio" name="fechaInicio" 
                                           value="${ficha.fechaInicio}" required>
                                </div>
                                <div class="col-md-6">
                                    <label for="fechaFin" class="form-label">Fecha de Fin *</label>
                                    <input type="date" class="form-control" id="fechaFin" name="fechaFin" 
                                           value="${ficha.fechaFin}" required>
                                </div>
                            </div>
                            
                            <c:if test="${ficha != null}">
                                <div class="mb-3">
                                    <label for="estado" class="form-label">Estado</label>
                                    <select class="form-select" id="estado" name="estado">
                                        <option value="ACTIVA" ${ficha.estado == 'ACTIVA' ? 'selected' : ''}>Activa</option>
                                        <option value="FINALIZADA" ${ficha.estado == 'FINALIZADA' ? 'selected' : ''}>Finalizada</option>
                                        <option value="SUSPENDIDA" ${ficha.estado == 'SUSPENDIDA' ? 'selected' : ''}>Suspendida</option>
                                    </select>
                                </div>
                            </c:if>
                            
                            <div class="mb-3">
                                <label for="observaciones" class="form-label">Observaciones</label>
                                <textarea class="form-control" id="observaciones" name="observaciones" rows="3">${ficha.observaciones}</textarea>
                            </div>
                            
                            <div class="d-flex justify-content-end gap-2 mt-4">
                                <a href="${pageContext.request.contextPath}/fichas" class="btn btn-secondary">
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
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        document.getElementById('formFicha').addEventListener('submit', function(e) {
            const fechaInicio = new Date(document.getElementById('fechaInicio').value);
            const fechaFin = new Date(document.getElementById('fechaFin').value);
            
            if (fechaFin <= fechaInicio) {
                alert('La fecha de fin debe ser posterior a la fecha de inicio');
                e.preventDefault();
                return false;
            }
            
            return true;
        });
    </script>
</body>
</html>
