<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 - Página No Encontrada</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .error-container {
            background: white;
            border-radius: 15px;
            padding: 50px;
            text-align: center;
            box-shadow: 0 10px 40px rgba(0,0,0,0.2);
            max-width: 600px;
        }
        .error-icon {
            font-size: 120px;
            color: #667eea;
        }
        .error-code {
            font-size: 80px;
            font-weight: 700;
            color: #667eea;
            margin: 20px 0;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <i class="bi bi-exclamation-triangle error-icon"></i>
        <div class="error-code">404</div>
        <h2>Página No Encontrada</h2>
        <p class="text-muted mb-4">Lo sentimos, la página que buscas no existe o ha sido movida.</p>
        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary btn-lg">
            <i class="bi bi-house-door me-2"></i>Volver al Inicio
        </a>
    </div>
</body>
</html>
