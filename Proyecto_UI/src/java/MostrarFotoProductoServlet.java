/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOProducte;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Adam
 */
@WebServlet("/MostrarFotoProductoServlet")
public class MostrarFotoProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            DAOProducte dao = new DAOProducte();

            byte[] foto = dao.getFoto(id);

            if (foto != null && foto.length > 0) {
                res.setContentType("image/jpeg");
                res.setContentLength(foto.length);
                res.getOutputStream().write(foto);
            } else {
                // Si no hay foto devolvemos 404
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}