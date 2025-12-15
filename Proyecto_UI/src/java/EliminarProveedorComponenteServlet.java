/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
import P1_T4_DAO.DAOCompres;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
/**
 *
 * @author Adam
 */
public class EliminarProveedorComponenteServlet extends HttpServlet {

 protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int comp = Integer.parseInt(req.getParameter("comp"));
        int prov = Integer.parseInt(req.getParameter("prov"));

        DAOCompres dao = new DAOCompres();
        dao.delete(comp, prov);

        res.sendRedirect("EditarComponente.jsp?id=" + comp);
    }
}