/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOProducte;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
/**
 *
 * @author Adam
 */
@WebServlet("/EliminarProductoServlet")
public class EliminarProductosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");

        if (idStr == null || !idStr.matches("\\d+")) {
            response.sendRedirect("GestionProductos.jsp?msg=ID inválido");
            return;
        }

        int id = Integer.parseInt(idStr);
        DAOProducte dao = new DAOProducte();
        dao.delete(id);
        response.sendRedirect("GestionProducto.jsp?msg=Producto eliminado correctamente");
    }
}