<%-- 
    Document   : EditarProducto
    Author     : Adam
--%>
<%@page import="P1_T4_Model.Producte"%>
<%@page import="P1_T4_DAO.DAOProducte"%>
<%@page import="P1_T4_DAO.DAOFormacioProducte"%>
<%@page import="P1_T4_Model.FormacioProducte"%>
<%@page import="java.util.List"%>
<%@page import="P1_T4_Model.Producte"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Producto</title>
</head>
<body>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    DAOProducte daoP = new DAOProducte();
    DAOFormacioProducte daoF = new DAOFormacioProducte();

    Producte prod = daoP.getById(id);
    List<FormacioProducte> bom = daoF.getByProducte(id);
%>

<div class="contenedor">

<h2>EDITAR PRODUCTO</h2>

<form action="EditarProductoServlet" method="post">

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

        </div>

        <div class="col-der">

            <h3>SUBPRODUCTOS / COMPONENTES</h3>

            <table>
                <tr>
                    <th>Nombre</th>
                    <th>Cantidad</th>
                    <th>Eliminar</th>
                </tr>

                <% for (FormacioProducte f : bom) { %>
                    <tr>
                        <td><%= f.getItem().getNom() %></td>
                        <td>
                            <input type="number" step="0.01"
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

            <select name="nuevoItem">
                <option value="">Seleccione componente?</option>

                <%
                    P1_T4_DAO.DAOComponent daoComp = new P1_T4_DAO.DAOComponent();
                    List<P1_T4_Model.Component> comps = daoComp.getAll();
                    for (P1_T4_Model.Component c : comps) {
                %>

                    <option value="<%= c.getcodiComponent() %>"><%= c.getNom() %></option>

                <% } %>

            </select>

            <input type="number" name="nuevoCantidad" step="0.01" placeholder="Cantidad">

        </div>

    </div>

    <button type="submit">GUARDAR CAMBIOS</button>

</form>

</div>

</body>
</html>