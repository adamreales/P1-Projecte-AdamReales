/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOProducte;
import P1_T4_Model.Producte;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

/**
 *
 * @author Adam
 */
@WebServlet("/GestionProductoServlet")
public class GestionProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String busqueda = req.getParameter("BuscadorInput");
        DAOProducte dao = new DAOProducte();

        try {
            //  ENTRADA INICIAL MOSTRAR TODOS
            if (busqueda == null || busqueda.trim().isEmpty()) {
                req.setAttribute("productes", dao.getAll());
            }
            else {
                busqueda = busqueda.trim();

                //  Buscar por ID
                if (busqueda.matches("\\d+")) {
                    int id = Integer.parseInt(busqueda);
                    Producte p = dao.getById(id);

                    if (p != null) {
                        req.setAttribute("productes", List.of(p));
                    } else {
                        req.setAttribute("mensaje",
                                "No se encontró producto con ID " + id);
                        req.setAttribute("productes", dao.getAll());
                    }
                }
                //  Buscar por nombre
                else {
                    List<Producte> lista = dao.getByNombre(busqueda);

                    if (lista.isEmpty()) {
                        req.setAttribute("mensaje",
                                "No se encontraron productos con el nombre \"" + busqueda + "\"");
                        req.setAttribute("productes", dao.getAll());
                    } else {
                        req.setAttribute("productes", lista);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("mensaje",
                    "❌ Error al recuperar productos");
            req.setAttribute("productes", dao.getAll());
        }

        req.getRequestDispatcher("GestionProducto.jsp")
           .forward(req, res);
    }
}