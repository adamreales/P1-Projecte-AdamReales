<%-- Login.jsp --%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet/less" type="text/css" href="css/Login.css">
    <script src="https://cdn.jsdelivr.net/npm/less@4.2.0"></script>    
</head>
<body>
    <img src="img/LOGO.jpeg" alt="Logo" class="logo"/>
    <div class="container">
        <h1>Iniciar sesión</h1>
        <form method="post" action="LoginServlet" class="login-form">
            Usuario: <input type="text" name="usuario" required><br>
            Contraseña: <input type="password" name="password" required><br>
            <input type="submit" value="Entrar" class="btn">
        </form>

        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) { 
        %>
            <p class="error"><%= error %></p>
        <% } %>
    </div>
</body>
</html>
