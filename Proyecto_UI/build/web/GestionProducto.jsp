<%-- 
    Document   : GestionProducto
    Created on : 12 nov 2025, 9:35:50
    Author     : Adam
--%>

<%@page import="P1_T4_Model.Producte"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión Productos</title>

    <link rel="stylesheet/less" type="text/css" href="css/GestionProducto.css">
    <script src="https://cdn.jsdelivr.net/npm/less@4.2.0"></script>
</head>
<body>

<div class="contenedor">

    <h2>GESTIÓN DE PRODUCTOS</h2>

    <div class="acciones-superior">
        <form action="Home.jsp" method="get">
            <button class="boton-guardar" type="submit">HOME</button>
        </form>

        <form action="CrearProducto.jsp" method="get">
            <button class="boton-guardar" type="submit">AÑADIR PRODUCTO</button>
        </form>
    </div>

    <!-- BUSCADOR -->
    <div class="Buscador">
        <form method="get" action="GestionProductoServlet">

            <input type="text" name="BuscadorInput" placeholder="Busca el producto por ID o nombre">

          
            <button type="submit" class="boton-guardar">BUSCAR</button>

            <!-- RESET: recarga la JSP limpia -->
            <button type="button" class="boton-guardar"
                    onclick="location.href='GestionProducto.jsp'">
                RESET
            </button>

        </form>
    </div>
        <%
            String mensaje = (String) request.getAttribute("mensaje");
            if (mensaje != null) {
        %>
            <p style="color:red; font-weight:bold;"><%= mensaje %></p>
        <%
            }
        %>

    <%
        java.util.List<Producte> productos = 
            (java.util.List<Producte>) request.getAttribute("productes");

        if (productos == null) 
            productos = new java.util.ArrayList<>();
    %>

    <table>
        <tr>
            <th>Foto</th>
            <th>ID</th>
            <th>Nombre</th>
            <th>Stock</th>
            <th>Acciones</th>
        </tr>

        <% for (Producte p : productos) { %>
        <tr>
            <td>
                <img src="MostrarFotoProductoServlet?id=<%= p.getCodiProducte() %>"
                     width="80" height="80"
                     style="object-fit: cover; border-radius: 6px; border:1px solid #ccc;">
            </td>
            <td><%= p.getCodiProducte() %></td>
            <td><%= p.getNom() %></td>
            <td><%= p.getStock() %></td>
            <td>

                <!-- Editar -->
                <form action="EditarProducto.jsp" method="get" style="display:inline;">
                    <input type="hidden" name="id" value="<%= p.getCodiProducte() %>">
                    <button class="boton-guardar" type="submit">MODIFICAR</button>
                </form>

                <!-- Eliminar -->
                <form action="EliminarProductosServlet" method="get" style="display:inline;">
                    <input type="hidden" name="id" value="<%= p.getCodiProducte()%>">
                    <button class="boton-guardar" type="submit"
                            onclick="return confirm('¿Seguro que quieres eliminar este producto?')">
                        ELIMINAR
                    </button>
                </form>

                <!-- PDF BOM -->
                <form action="GenerarBOMServlet" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%= p.getCodiProducte()%>">
                    <button class="boton-guardar" type="submit">PDF BOM</button>
                </form>

            </td>
        </tr>
        <% } %>

    </table>

</div>

</body>
</html>