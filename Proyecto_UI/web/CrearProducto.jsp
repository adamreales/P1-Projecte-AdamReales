<%-- 
    Document   : CrearProducto
    Created on : 29 nov 2025, 19:29:34
    Author     : Adam
--%>

<%@page import="P1_T4_DAO.DAOItem"%>
<%@page import="P1_T4_Model.Item"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Crear Producto</title>
    <link rel="stylesheet/less" type="text/css" href="css/CrearProducto.css">
    <script src="https://cdn.jsdelivr.net/npm/less@4.2.0"></script>
</head>

<body>
    <div class="ContenedorHome">
        <form action="Home.jsp" method="get">
            <button type="submit">HOME</button>
        </form>
    </div>
    <div class="contenedor">

        <h2>CREAR PRODUCTO</h2>

        <form action="CrearProductoServlet" method="post" enctype="multipart/form-data">

            <div class="grid-editar">

                <!-- COLUMNA IZQUIERDA -->
                <div class="col-izq">

                    <label>Nombre:</label>
                    <input type="text" name="nom" required>

                    <label>Descripción:</label>
                    <input type="text" name="descripcion" required>

                    <label>Stock:</label>
                    <input type="number" name="stock" required>

                    <label>Foto del producto:</label>
                    <input type="file" name="foto" accept="image/*">

                    <label>Unidad de medida:</label>
                    <select name="mesura" required>
                        <option value="">Seleccionar...</option>
                        <option value="1">Litros</option>
                        <option value="2">Kg</option>
                        <option value="3">Metros</option>
                    </select>

                </div>

                <!-- COLUMNA DERECHA -->
                <div class="col-der">

                    <h3>Añadir subproductos / componentes</h3>

                    <!-- BUSCADOR -->
                    <input type="text" id="buscador" placeholder="Buscar item..." 
                           style="width: 95%; padding: 8px; margin-bottom: 10px; border-radius: 6px; border:1px solid #ccc;">

                    <%
                        DAOItem daoItem = new DAOItem();
                        List<Item> items = daoItem.getAll();
                    %>

                   <div class="tabla-scroll">
                        <table>
                            <thead>
                                <tr>
                                    <th>Item</th>
                                    <th>Cantidad</th>
                                    <th>Añadir</th>
                                </tr>
                            </thead>
                            <tbody>
                            <% for (Item it : items) { %>
                                <tr>
                                    <td><%= it.getNom() %></td>
                                    <td>
                                        <input type="number" step="1" min="1"
                                               name="cant_<%= it.getcodiItem() %>" placeholder="0">
                                    </td>
                                    <td>
                                        <input type="checkbox" name="add_<%= it.getcodiItem() %>">
                                    </td>
                                </tr>
                            <% } %>
                            </tbody>
                        </table>
                    </div>
                </div>

            </div>

            <button type="submit" class="boton-guardar">Crear Producto</button>

        </form>

    </div>

    <!-- 🔍 SCRIPT DEL BUSCADOR -->
    <script>
    document.getElementById("buscador").addEventListener("keyup", function() {
        let filtro = this.value.toLowerCase();
        let filas = document.querySelectorAll("table tbody tr");

        filas.forEach(fila => {
            let texto = fila.textContent.toLowerCase();
            fila.style.display = texto.includes(filtro) ? "" : "none";
        });
    });
    </script>

    </body>
    </html>
