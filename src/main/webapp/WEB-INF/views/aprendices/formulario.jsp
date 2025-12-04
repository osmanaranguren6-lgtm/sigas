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
            <h2><i class="bi bi-person-fill me-2"></i>${titulo}</h2>
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/dashboard">Inicio</a></li>
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/aprendices">Aprendices</a></li>
                    <li class="breadcrumb-item active">${aprendiz != null ? 'Editar' : 'Nuevo'}</li>
                </ol>
            </nav>
        </div>
        
        <div class="row justify-content-center">
            <div class="col-lg-10">
                <div class="card">
                    <div class="card-header bg-white">
                        <h5 class="mb-0">Datos del Aprendiz</h5>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/aprendices" method="post" id="formAprendiz" enctype="multipart/form-data">
                            <input type="hidden" name="action" value="${aprendiz != null ? 'actualizar' : 'crear'}">
                            <c:if test="${aprendiz != null}">
                                <input type="hidden" name="id" value="${aprendiz.idAprendiz}">
                            </c:if>
                            
                            <h6 class="mb-3 text-primary"><i class="bi bi-person-vcard me-2"></i>Información Personal</h6>
                            <div class="row mb-3">
                                <div class="col-md-4">
                                    <label for="tipoDocumento" class="form-label">Tipo Documento *</label>
                                    <select class="form-select" id="tipoDocumento" name="tipoDocumento" required>
                                        <option value="CC" ${aprendiz.tipoDocumento == 'CC' ? 'selected' : ''}>Cédula</option>
                                        <option value="TI" ${aprendiz.tipoDocumento == 'TI' ? 'selected' : ''}>Tarjeta Identidad</option>
                                        <option value="CE" ${aprendiz.tipoDocumento == 'CE' ? 'selected' : ''}>Cédula Extranjería</option>
                                    </select>
                                </div>
                                <div class="col-md-4">
                                    <label for="documento" class="form-label">Documento *</label>
                                    <input type="text" class="form-control" id="documento" name="documento" 
                                           value="${aprendiz.documento}" required>
                                </div>
                                <div class="col-md-4">
                                    <label for="genero" class="form-label">Género *</label>
                                    <select class="form-select" id="genero" name="genero" required>
                                        <option value="M" ${aprendiz.genero == 'M' ? 'selected' : ''}>Masculino</option>
                                        <option value="F" ${aprendiz.genero == 'F' ? 'selected' : ''}>Femenino</option>
                                        <option value="OTRO" ${aprendiz.genero == 'OTRO' ? 'selected' : ''}>Otro</option>
                                    </select>
                                </div>
                            </div>
                            
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="nombres" class="form-label">Nombres *</label>
                                    <input type="text" class="form-control" id="nombres" name="nombres" 
                                           value="${aprendiz.nombres}" required>
                                </div>
                                <div class="col-md-6">
                                    <label for="apellidos" class="form-label">Apellidos *</label>
                                    <input type="text" class="form-control" id="apellidos" name="apellidos" 
                                           value="${aprendiz.apellidos}" required>
                                </div>
                            </div>
                            
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="fechaNacimiento" class="form-label">Fecha Nacimiento *</label>
                                    <input type="date" class="form-control" id="fechaNacimiento" name="fechaNacimiento" 
                                           value="${aprendiz.fechaNacimiento}" required>
                                </div>
                                <div class="col-md-6">
                                    <label for="email" class="form-label">Email *</label>
                                    <input type="email" class="form-control" id="email" name="email" 
                                           value="${aprendiz.email}" required>
                                </div>
                            </div>
                            
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="telefono" class="form-label">Teléfono</label>
                                    <input type="text" class="form-control" id="telefono" name="telefono" 
                                           value="${aprendiz.telefono}">
                                </div>
                                <div class="col-md-6">
                                    <label for="direccion" class="form-label">Dirección</label>
                                    <input type="text" class="form-control" id="direccion" name="direccion" 
                                           value="${aprendiz.direccion}">
                                </div>
                            </div>
                            
                            <h6 class="mb-3 text-primary"><i class="bi bi-journal-bookmark me-2"></i>Información Académica</h6>
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="idFicha" class="form-label">Ficha *</label>
                                    <select class="form-select" id="idFicha" name="idFicha" required>
                                        <option value="">Seleccione una ficha</option>
                                        <c:forEach var="ficha" items="${fichas}">
                                            <option value="${ficha.idFicha}" ${aprendiz.idFicha == ficha.idFicha ? 'selected' : ''}>
                                                ${ficha.codigoFicha} - ${ficha.nombrePrograma}
                                            </option>
                                        </c:forEach>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label for="fechaMatricula" class="form-label">Fecha Matrícula *</label>
                                    <input type="date" class="form-control" id="fechaMatricula" name="fechaMatricula" 
                                           value="${aprendiz.fechaMatricula}" required>
                                </div>
                            </div>
                            
                            <div class="mb-3">
                                <label for="foto" class="form-label">
                                    <i class="bi bi-camera me-2"></i>Foto del Aprendiz
                                </label>
                                <input type="file" class="form-control" id="foto" name="foto" accept="image/*">
                                <small class="text-muted">Formatos permitidos: JPG, PNG, GIF. Tamaño máximo: 5MB</small>
                                <c:if test="${aprendiz != null && aprendiz.foto != null}">
                                    <div class="mt-2">
                                        <img src="${pageContext.request.contextPath}/${aprendiz.foto}" 
                                             alt="Foto actual" class="img-thumbnail" style="max-width: 150px;">
                                        <p class="small text-muted mt-1">Foto actual (se reemplazará si selecciona una nueva)</p>
                                    </div>
                                </c:if>
                            </div>
                            
                            <c:if test="${aprendiz != null}">
                                <div class="mb-3">
                                    <label for="estado" class="form-label">Estado</label>
                                    <select class="form-select" id="estado" name="estado">
                                        <option value="ACTIVO" ${aprendiz.estado == 'ACTIVO' ? 'selected' : ''}>Activo</option>
                                        <option value="INACTIVO" ${aprendiz.estado == 'INACTIVO' ? 'selected' : ''}>Inactivo</option>
                                        <option value="RETIRADO" ${aprendiz.estado == 'RETIRADO' ? 'selected' : ''}>Retirado</option>
                                        <option value="GRADUADO" ${aprendiz.estado == 'GRADUADO' ? 'selected' : ''}>Graduado</option>
                                    </select>
                                </div>
                            </c:if>
                            
                            <h6 class="mb-3 text-primary"><i class="bi bi-people me-2"></i>Información del Acudiente</h6>
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label for="nombreAcudiente" class="form-label">Nombre Acudiente</label>
                                    <input type="text" class="form-control" id="nombreAcudiente" name="nombreAcudiente" 
                                           value="${aprendiz.nombreAcudiente}">
                                </div>
                                <div class="col-md-6">
                                    <label for="telefonoAcudiente" class="form-label">Teléfono Acudiente</label>
                                    <input type="text" class="form-control" id="telefonoAcudiente" name="telefonoAcudiente" 
                                           value="${aprendiz.telefonoAcudiente}">
                                </div>
                            </div>
                            
                            <div class="d-flex justify-content-end gap-2 mt-4">
                                <a href="${pageContext.request.contextPath}/aprendices" class="btn btn-secondary">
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
        document.getElementById('formAprendiz').addEventListener('submit', function(e) {
            const documento = document.getElementById('documento').value;
            const email = document.getElementById('email').value;
            
            if (!/^\d+$/.test(documento)) {
                alert('El documento debe contener solo números');
                e.preventDefault();
                return false;
            }
            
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
