/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOComponent;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Adam
 */
public class MostrarFotoServlet extends HttpServlet {

     @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        DAOComponent dao = new DAOComponent();

        byte[] foto = dao.getFoto(id);

        if (foto != null) {
            res.setContentType("image/jpeg");
            res.setContentLength(foto.length);
            res.getOutputStream().write(foto);
        } else {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}