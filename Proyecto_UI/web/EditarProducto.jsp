<%-- 
    Document   : EditarProducto
    Created on : 26 nov 2025, 11:41:12
    Author     : Adam
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="P1_T4_Model.Producte"%>
<%@page import="P1_T4_DAO.DAOProducte"%>
<%@page import="P1_T4_DAO.DAOFormacioProducte"%>
<%@page import="P1_T4_Model.FormacioProducte"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
    <html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Producto</title>
        <link rel="stylesheet/less" type="text/css" href="css/EditarProducto.less">
        <script src="https://cdn.jsdelivr.net/npm/less@4.2.0"></script>
    </head>
    <body>

    <%
        int id = Integer.parseInt(request.getParameter("id"));

        DAOProducte daoP = new DAOProducte();
        DAOFormacioProducte daoF = new DAOFormacioProducte();

        Producte prod = daoP.getById(id);
        List<FormacioProducte> bom = daoF.getByProducte(id);
    %>
    
    <div class="ContenedorHome">
        <form action="Home.jsp" method="get">
            <button type="submit">HOME</button>
        </form>
    </div>

    <div class="contenedor">
        <h2>EDITAR PRODUCTO</h2>

        <form action="EditarProductoServlet" method="post"enctype="multipart/form-data">

            <input type="hidden" name="id" value="<%= prod.getCodiProducte() %>">

            <div class="grid-editar">

                <div class="col-izq">
                    <label>ID Producto</label>
                    <input type="text" disabled value="<%= prod.getCodiProducte() %>">

                    <label>Nombre</label>
                    <input type="text" name="nom" value="<%= prod.getNom() %>" required>

                    <label>Descripción</label>
                    <input type="text" name="descripcion" value="<%= prod.getDescripcio() %>" required>

                    <label>Stock</label>
                    <input type="number" name="stock" value="<%= prod.getStock() %>" required>

                    <label>Foto del producto:</label>
                    <input type="file" name="foto" accept="image/*">
                </div>

                <div class="col-der">
                    <h3>SUBPRODUCTOS / COMPONENTES</h3>

                    <table border="1">
                        <tr>
                            <th>Nombre</th>
                            <th>Cantidad</th>
                            <th>Eliminar</th>
                        </tr>

                        <% for (FormacioProducte f : bom) { %>
                            <tr>
                                <td><%= f.getItem().getNom() %></td>

                                <td>
                                    <input type="number"
                                           min="1" step="1"
                                           name="cant_<%= f.getItem().getcodiItem() %>"
                                           value="<%= f.getQuantitat() %>">
                                </td>

                                <td>
                                    <input type="checkbox" name="del_<%= f.getItem().getcodiItem() %>">
                                </td>
                            </tr>
                        <% } %>
                    </table>

                    <h3>AÑADIR NUEVO SUBPRODUCTO</h3>

                    <%
                        P1_T4_DAO.DAOItem daoItem = new P1_T4_DAO.DAOItem();
                        List<P1_T4_Model.Item> listaItems = daoItem.getAll();

                        List<P1_T4_Model.Item> productos = new java.util.ArrayList<>();
                        List<P1_T4_Model.Item> componentes = new java.util.ArrayList<>();

                        for (P1_T4_Model.Item it : listaItems) {
                            if (it.isesProducte())
                                productos.add(it);
                            else
                                componentes.add(it);
                        }
                    %>

                    <!-- PRODUCTOS -->
                    <label>Seleccionar Producto</label>
                    <select name="nuevoItemProducto">
                        <option value="">-- Seleccionar producto --</option>
                        <% for (P1_T4_Model.Item p : productos) { 
                            if (p.getcodiItem() == id) continue; %>
                            <option value="<%= p.getcodiItem() %>"><%= p.getNom() %></option>
                        <% } %>
                    </select>

                    <!-- Cantidad producto -->
                    <input type="number" 
                           name="nuevoCantidadProducto" 
                           min="1" 
                           step="1"
                           placeholder="Cantidad producto"> 

                    <br><br>

                    <!-- COMPONENTES -->
                    <label>Seleccionar Componente</label>
                    <select name="nuevoItemComponente">
                        <option value="">-- Seleccionar componente --</option>
                        <% for (P1_T4_Model.Item c : componentes) { %>
                            <option value="<%= c.getcodiItem() %>"><%= c.getNom() %></option>
                        <% } %>
                    </select>

                    <!-- Cantidad componente -->
                    <input type="number" 
                           name="nuevoCantidadComponente" 
                           min="1" 
                           step="1"
                           placeholder="Cantidad componente">
                     <% if (request.getAttribute("error") != null) { %>
                        <p style="color:red; font-weight:bold;">
                            <%= request.getAttribute("error") %>
                        </p>
                    <% } %>

                </div>   

            </div>

            <br>
            <button type="submit">GUARDAR CAMBIOS</button>
        </form>
    </div>

    </body>
    </html>