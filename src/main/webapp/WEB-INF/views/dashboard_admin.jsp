<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Administrador - SIGAS</title>
    
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    
    <style>
        :root {
            --primary-color: #667eea;
            --secondary-color: #764ba2;
            --sidebar-width: 250px;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f8f9fa;
        }
        
        /* Sidebar */
        .sidebar {
            position: fixed;
            top: 0;
            left: 0;
            height: 100vh;
            width: var(--sidebar-width);
            background: linear-gradient(135deg, var(--primary-color) 0%, var(--secondary-color) 100%);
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
        
        .sidebar-header h4 {
            margin: 0;
            font-weight: 600;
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
        
        /* Main content */
        .main-content {
            margin-left: var(--sidebar-width);
            padding: 20px;
        }
        
        /* Top navbar */
        .top-navbar {
            background: white;
            padding: 15px 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            margin-bottom: 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        
        /* Cards */
        .stat-card {
            background: white;
            border-radius: 10px;
            padding: 25px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            transition: transform 0.3s;
        }
        
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 20px rgba(0,0,0,0.15);
        }
        
        .stat-card .icon {
            width: 60px;
            height: 60px;
            border-radius: 10px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 28px;
            margin-bottom: 15px;
        }
        
        .stat-card.primary .icon {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        
        .stat-card.success .icon {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            color: white;
        }
        
        .stat-card.warning .icon {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
            color: white;
        }
        
        .stat-card.info .icon {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            color: white;
        }
        
        .stat-card h3 {
            font-size: 32px;
            font-weight: 700;
            margin: 10px 0;
        }
        
        .stat-card p {
            color: #6c757d;
            margin: 0;
        }
    </style>
</head>
<body>
    <!-- Sidebar -->
    <div class="sidebar">
        <div class="sidebar-header">
            <h4><i class="bi bi-mortarboard-fill me-2"></i>SIGAS</h4>
            <small>Panel de Administrador</small>
        </div>
        
        <ul class="sidebar-menu">
            <li>
                <a href="${pageContext.request.contextPath}/dashboard" class="active">
                    <i class="bi bi-speedometer2"></i>Dashboard
                </a>
            </li>
            
            <li>
                <a href="${pageContext.request.contextPath}/instructores">
                    <i class="bi bi-person-badge-fill"></i>Instructores
                </a>
            </li>
            
            <li>
                <a href="${pageContext.request.contextPath}/fichas">
                    <i class="bi bi-journal-bookmark-fill"></i>Fichas
                </a>
            </li>
            
            <li>
                <a href="${pageContext.request.contextPath}/aprendices">
                    <i class="bi bi-person-fill"></i>Aprendices
                </a>
            </li>
            
            <li>
                <a href="${pageContext.request.contextPath}/asistencias">
                    <i class="bi bi-calendar-check-fill"></i>Asistencias
                </a>
            </li>
            
            <li>
                <a href="${pageContext.request.contextPath}/reportes">
                    <i class="bi bi-file-earmark-bar-graph-fill"></i>Reportes
                </a>
            </li>
        </ul>
        
        <div style="position: absolute; bottom: 20px; width: 100%; padding: 0 20px;">
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-light w-100">
                <i class="bi bi-box-arrow-right me-2"></i>Cerrar Sesión
            </a>
        </div>
    </div>
    
    <!-- Main Content -->
    <div class="main-content">
        <!-- Top Navbar -->
        <div class="top-navbar">
            <div>
                <h4 class="mb-0">Dashboard Administrador</h4>
                <small class="text-muted">Vista completa del sistema</small>
            </div>
            <div>
                <span class="badge bg-danger me-2">ADMIN</span>
                <strong>${sessionScope.usuario.username}</strong>
            </div>
        </div>
        
        <!-- Statistics Cards -->
        <div class="row g-4 mb-4">
            <div class="col-md-3">
                <div class="stat-card primary">
                    <div class="icon">
                        <i class="bi bi-person-badge-fill"></i>
                    </div>
                    <h3>${totalInstructores}</h3>
                    <p>Instructores Activos</p>
                </div>
            </div>
            
            <div class="col-md-3">
                <div class="stat-card success">
                    <div class="icon">
                        <i class="bi bi-journal-bookmark-fill"></i>
                    </div>
                    <h3>${totalFichas}</h3>
                    <p>Fichas Activas</p>
                </div>
            </div>
            
            <div class="col-md-3">
                <div class="stat-card warning">
                    <div class="icon">
                        <i class="bi bi-person-fill"></i>
                    </div>
                    <h3>${totalAprendices}</h3>
                    <p>Aprendices Activos</p>
                </div>
            </div>
            
            <div class="col-md-3">
                <div class="stat-card info">
                    <div class="icon">
                        <i class="bi bi-calendar-check-fill"></i>
                    </div>
                    <h3>${asistenciasHoy}</h3>
                    <p>Asistencias Hoy</p>
                </div>
            </div>
        </div>
        
        <!-- Recent Activity -->
        <div class="row g-4">
            <div class="col-md-8">
                <div class="card">
                    <div class="card-header bg-white">
                        <h5 class="mb-0"><i class="bi bi-clock-history me-2"></i>Actividad Reciente</h5>
                    </div>
                    <div class="card-body">
                        <div class="alert alert-success">
                            <i class="bi bi-check-circle me-2"></i>
                            <strong>Sistema completo:</strong> Tienes acceso a todas las funcionalidades del sistema.
                        </div>
                        <ul class="list-group list-group-flush">
                            <li class="list-group-item">
                                <i class="bi bi-person-badge text-primary me-2"></i>
                                <strong>${totalInstructores}</strong> instructores registrados en el sistema
                            </li>
                            <li class="list-group-item">
                                <i class="bi bi-journal-bookmark text-success me-2"></i>
                                <strong>${totalFichas}</strong> fichas activas
                            </li>
                            <li class="list-group-item">
                                <i class="bi bi-person text-warning me-2"></i>
                                <strong>${totalAprendices}</strong> aprendices matriculados
                            </li>
                        </ul>
                    </div>
                </div>
            </div>
            
            <div class="col-md-4">
                <div class="card">
                    <div class="card-header bg-white">
                        <h5 class="mb-0"><i class="bi bi-link-45deg me-2"></i>Accesos Rápidos</h5>
                    </div>
                    <div class="card-body">
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/instructores" class="btn btn-outline-primary">
                                <i class="bi bi-person-badge-fill me-2"></i>Gestionar Instructores
                            </a>
                            <a href="${pageContext.request.contextPath}/fichas" class="btn btn-outline-success">
                                <i class="bi bi-journal-bookmark-fill me-2"></i>Gestionar Fichas
                            </a>
                            <a href="${pageContext.request.contextPath}/aprendices" class="btn btn-outline-warning">
                                <i class="bi bi-person-fill me-2"></i>Gestionar Aprendices
                            </a>
                            <a href="${pageContext.request.contextPath}/reportes" class="btn btn-outline-info">
                                <i class="bi bi-file-earmark-bar-graph-fill me-2"></i>Ver Reportes
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Bootstrap 5 JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
