<%-- 
    Document   : CrearComponente
    Created on : 18 nov 2025, 23:06:22
    Author     : Adam
--%>
<%@page import="P1_T4_DAO.DAOProveidor"%>
<%@page import="model.Model.Proveidor"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
    <html>
    <head>
        <meta charset="UTF-8">
        <title>Crear Componente</title>
        <link rel="stylesheet/less" type="text/css" href="css/CrearComponente.css">
        <script src="https://cdn.jsdelivr.net/npm/less@4.2.0"></script>
    </head>

    <body>
    <div class="ContenedorHome">
        <form action="Home.jsp" method="get">
            <button type="submit">HOME</button>
        </form>
    </div>
    <div class="contenedor">
        <h2>CREAR COMPONENTE</h2>

        <form action="CrearComponenteServlet" method="post" enctype="multipart/form-data">

        <div class="grid-editar">

            <div class="col-izq">
                <label>Nombre:</label>
                <input type="text" name="nom" required>

                <label>Descripción:</label>
                <input type="text" name="descripcion" required>

                <label>Stock:</label>
                <input type="number" name="stock" required>

                <label>Foto del componente:</label>
                <input type="file" name="foto" accept="image/*">

                <label>Unidad de medida:</label>
                <select name="mesura" required>
                    <option value="">Seleccionar...</option>
                    <option value="1">Litros</option>
                    <option value="2">Kg</option>
                    <option value="3">Metros</option>
                </select>
            </div>

            <div class="col-der">

                <h3>Añadir proveedores</h3>

                <%
                    DAOProveidor daoP = new DAOProveidor();
                    List<Proveidor> proveedores = daoP.getAll();
                %>

                <table>
                    <tr>
                        <th>Proveedor</th>
                        <th>Precio (€)</th>
                        <th>Añadir</th>
                    </tr>

                    <%
                        for (Proveidor p : proveedores) {
                    %>
                    <tr>
                        <td><%=p.getraoSocial()%></td>
                        <td>
                            <input type="number" step="0.01"
                                   name="precio_<%=p.getcodiProveidor()%>"
                                   placeholder="Precio">
                        </td>
                        <td>
                            <input type="checkbox" name="add_<%=p.getcodiProveidor()%>">
                        </td>
                    </tr>
                    <% } %>

                </table>

            </div>

        </div>

        <button type="submit" class="boton-guardar">Crear Componente</button>

        </form>
    </div>

    </body>
</html>