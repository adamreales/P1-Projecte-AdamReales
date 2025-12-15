<%-- 
    Document   : Home
    Created on : 11 nov 2025, 19:44:00
    Author     : Adam
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Comprobación de sesión
    String usuario = (String) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>HOME</title>
    <link rel="stylesheet" type="text/css" href="css/Home.css">
</head>
<body>
    <div class="container">
        <h1>Bienvenido, <%= usuario %></h1>

        <div class="buttons">
            <form action="GestionProductoServlet" method="get">
                <button type="submit">Gestión Productos</button>
            </form>

            <form action="GestionComponentesServlet" method="get">
                <button type="submit">Gestión Componentes</button>
            </form>
        </div>
        
    </div>
        <img src="img/LOGO.jpeg" class="logo"/>
</body>
</html>
