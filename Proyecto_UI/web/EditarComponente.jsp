<%-- 
    Document   : EditarComponente
    Created on : 18 nov 2025, 20:37:15
    Author     : Adam
--%>
<%@page import="P1_T4_Model.Compres"%>
<%@page import="P1_T4_DAO.DAOCompres"%>
<%@page import="model.Model.Proveidor"%>
<%@page import="java.util.List"%>
<%@page import="P1_T4_Model.Component"%>
<%@page import="P1_T4_DAO.DAOComponent"%>
<%@page import="P1_T4_DAO.DAOProveidor"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Componente</title>

    <link rel="stylesheet/less" type="text/css" href="css/EditarComponente.css">
    <script src="https://cdn.jsdelivr.net/npm/less@4.2.0"></script>
</head>

<body>

    <%
        int id = Integer.parseInt(request.getParameter("id"));
        DAOComponent dao = new DAOComponent();
        DAOCompres daoC = new DAOCompres();
        DAOProveidor daoP = new DAOProveidor();

        Component c = dao.getById(id);
        List<Compres> compras = daoC.getByComponent(id);
    %>
    <div class="ContenedorHome">
        <form action="Home.jsp" method="get">
            <button type="submit">HOME</button>
        </form>
    </div>

    <div class="contenedor">

        <h2>EDITAR COMPONENTE</h2>

        <form action="EditarComponenteServlet" method="post" enctype="multipart/form-data">

            <input type="hidden" name="id" value="<%=id%>">

            <div class="grid-editar">

                <div class="col-izq">

                    <label>Nombre:</label>
                    <input type="text" name="nom" value="<%=c.getNom()%>" required>

                    <label>Descripción:</label>
                    <input type="text" name="descripcion" value="<%=c.getDescripcio()%>" required>

                    <label>Foto</label>
                    <input type="file" name="foto" accept="image/*">

                    <label>Stock:</label>
                    <input type="number" name="stock" value="<%=c.getStock()%>" required>

                    <label>Precio medio:</label>
                    <input type="number" value="<%=c.getpreuMig()%>" disabled>

                </div>

                <div class="col-der">

                    <h3>Precios por proveedor</h3>

                    <table>
                        <tr>
                            <th>Proveedor</th>
                            <th>Precio (€)</th>
                            <th></th>
                        </tr>

                        <%
                            for (Compres com : compras) {
                                Proveidor p = daoP.getById(com.getcodiProveidor());
                        %>

                        <tr>
                            <td><%=p.getraoSocial()%></td>

                            <td>
                                <input type="number" step="0.01"
                                       name="precio_<%=p.getcodiProveidor()%>"
                                       value="<%=com.getpreu()%>" required>
                            </td>

                            <td>
                                <a href="EliminarProveedorComponenteServlet?comp=<%=id%>&prov=<%=p.getcodiProveidor()%>"
                                   onclick="return confirm('¿Eliminar este proveedor del componente?')">
                                    Eliminar
                                </a>
                            </td>
                        </tr>

                        <% } %>

                    </table>


                    <h3>Añadir un nuevo proveedor a este componente</h3>

                    <%
                        List<Proveidor> proveedoresTotales = daoP.getAll();
                        java.util.Set<Integer> yaAsignados = new java.util.HashSet<>();
                        for (Compres co : compras) yaAsignados.add(co.getcodiProveidor());
                    %>

                    <table>
                        <tr>
                            <th>Proveedor</th>
                            <th>Precio (€)</th>
                            <th>Añadir</th>
                        </tr>

                        <%
                            for (Proveidor pr : proveedoresTotales) {
                                if (!yaAsignados.contains(pr.getcodiProveidor())) {
                        %>
                        <tr>
                            <td><%=pr.getraoSocial()%></td>

                            <td>
                                <input type="number" step="0.01"
                                       name="nuevoPrecio_<%=pr.getcodiProveidor()%>"
                                       placeholder="Precio">
                            </td>

                            <td>
                                <input type="checkbox" name="add_<%=pr.getcodiProveidor()%>">
                            </td>
                        </tr>
                        <%
                                }
                            }
                        %>

                    </table>

                </div>

            </div>

            <button type="submit" class="boton-guardar">Guardar Cambios</button>

        </form>

    </div>

    </body>
</html>
