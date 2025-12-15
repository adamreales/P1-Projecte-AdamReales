/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOProducte;
import P1_T4_DAO.DAOFormacioProducte;
import P1_T4_Model.FormacioProducte;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.InputStream;
import java.util.Enumeration;

/**
 *
 * @author Adam
 */
@MultipartConfig(maxFileSize = 1024 * 1024 * 10)
public class CrearProductoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

         String nom = req.getParameter("nom");
    String desc = req.getParameter("descripcion");
    int stock = Integer.parseInt(req.getParameter("stock"));
    int mesura = Integer.parseInt(req.getParameter("mesura"));
    Part foto = req.getPart("foto");
    InputStream fotoStream = (foto != null && foto.getSize() > 0)
            ? foto.getInputStream()
            : null;

    DAOProducte daoP = new DAOProducte();
    DAOFormacioProducte daoF = new DAOFormacioProducte();


    int idNuevo = daoP.create(nom, desc, stock,mesura,fotoStream);
    System.out.println("Nuevo producto creado con ID = " + idNuevo);

    
    Enumeration<String> params = req.getParameterNames();
    while (params.hasMoreElements()) {
        String param = params.nextElement();

        if (param.startsWith("add_")) {
            int idItem = Integer.parseInt(param.substring(4));
            String campoCant = "cant_" + idItem;
            String cantidadStr = req.getParameter(campoCant);

            if (cantidadStr != null && !cantidadStr.isEmpty()) {
                double cantidad = Double.parseDouble(cantidadStr);

                
                FormacioProducte f = new FormacioProducte();
                f.setCodiProducte(idNuevo);
                f.setCodiItem(idItem);
                f.setQuantitat(cantidad);

                
                daoF.insert(f);
            }
        }
    }

    res.sendRedirect("GestionProductoServlet");
}
}