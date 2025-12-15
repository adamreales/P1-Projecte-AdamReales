/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
import P1_T4_DAO.DAOComponent;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/GestionComponentesDeleteServlet")
public class GestionComponentesDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        DAOComponent dao = new DAOComponent();

        try {
            int id = Integer.parseInt(idParam);

            if (dao.Dependencias(id)) {
                request.getSession().setAttribute("mensaje", 
                    "❌ No se puede eliminar el componente: está relacionado con productos o compras.");
            } else {
                dao.delete(id);
                request.getSession().setAttribute("mensaje", 
                    "✅ Componente eliminado correctamente.");
            }

        } catch (NumberFormatException e) {
            request.getSession().setAttribute("mensaje", "⚠️ ID inválido.");
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("mensaje", "❌ Error al eliminar el componente: " + e.getMessage());
        }

        response.sendRedirect("GestionComponentesServlet");
    }
}