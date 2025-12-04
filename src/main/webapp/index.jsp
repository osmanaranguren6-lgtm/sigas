<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Redirigir automáticamente al login
    response.sendRedirect(request.getContextPath() + "/login");
%>
