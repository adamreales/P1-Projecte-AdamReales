/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package P1_T4_Controller;

import P1_T4_DAO.DAOUsuario;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;



/**
 *
 * @author Adam
 */
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String user = request.getParameter("usuario");
        String pass = request.getParameter("password");
        String error = null;

        try {
            DAOUsuario dao = new DAOUsuario();
            boolean ok = dao.validarLogin(user, pass);

            if (ok) {
                HttpSession session = request.getSession();
                session.setAttribute("usuario", user);
                response.sendRedirect("Home.jsp");
                return;
            } else {
                error = "Usuario o contraseña incorrectos.";
            }
        } catch (Exception e) {
            error = "Error: " + e.getMessage();
        }

        // En caso de error, volver al login mostrando el mensaje
        request.setAttribute("error", error);
        RequestDispatcher rd = request.getRequestDispatcher("Login.jsp");
        rd.forward(request, response);
          
    }
  
}