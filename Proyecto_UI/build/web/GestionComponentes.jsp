<%@page import="P1_T4_Model.Component"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión Componentes</title>
    <link rel="stylesheet" type="text/css" href="css/GestionComponentes.css">
</head>
<body>

<div class="ContenedorHome">
    <form action="Home.jsp" method="get">
        <button type="submit">HOME</button>
    </form>
</div>

<div class="Buscador">

    <div class="fila-buscador">

        <form method="get" action="GestionComponentesServlet">
            <input type="text" name="BuscadorInput"
                   placeholder="Busca el componente por ID o Nombre">
            <button type="submit">BUSCAR</button>
            <button type="button"
                    onclick="location.href='GestionComponentesServlet'">
                RESET
            </button>
        </form>

        <form method="get" action="CrearComponente.jsp">
            <button type="submit" class="btn-add">AÑADIR</button>
        </form>

    </div>

    <hr>

    <% String mensaje = (String) request.getAttribute("mensaje"); %>
    <% if (mensaje != null) { %>
        <p style="color:red;"><%= mensaje %></p>
    <% } %>

    <%
        List<Component> componentes =
            (List<Component>) request.getAttribute("componentes");
    %>

    <% if (componentes != null && !componentes.isEmpty()) { %>

    <table border="1" cellspacing="0" cellpadding="5">
        <tr>
            <th>Foto</th>
            <th>ID</th>
            <th>Nombre</th>
            <th>Stock</th>
            <th>Precio Medio</th>
            <th>Acciones</th>
        </tr>

        <% for (Component c : componentes) { %>
        <tr>
            <td>
                <img src="MostrarFotoServlet?id=<%= c.getcodiComponent() %>"
                     width="80" height="80"
                     style="object-fit:cover;border-radius:5px;">
            </td>
            <td><%= c.getcodiComponent() %></td>
            <td><%= c.getNom() %></td>
            <td><%= c.getStock() %></td>
            <td><%= c.getpreuMig() %></td>
            <td>
                <form action="GestionComponentesDeleteServlet"
                      method="post" style="display:inline;">
                    <input type="hidden" name="id"
                           value="<%= c.getcodiComponent() %>">
                    <button type="submit"
                            onclick="return confirm('¿Seguro que deseas eliminar este componente?')">
                        ELIMINAR
                    </button>
                </form>

                <form action="EditarComponente.jsp"
                      method="get" style="display:inline;">
                    <input type="hidden" name="id"
                           value="<%= c.getcodiComponent() %>">
                    <button type="submit">MODIFICAR</button>
                </form>
            </td>
        </tr>
        <% } %>
    </table>

    <% } else { %>
        <p>No se encontraron componentes.</p>
    <% } %>

</div>
</body>
</html>
