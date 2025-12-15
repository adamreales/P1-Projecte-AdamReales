/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import P1_T4_DAO.*;
import P1_T4_Model.*;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import java.io.InputStream;


/**
 *
 * @author Adam
 */
@WebServlet("/EditarProductoServlet")
@MultipartConfig(maxFileSize = 1024 * 1024 * 10)
public class EditarProductoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String nom = req.getParameter("nom");
        String desc = req.getParameter("descripcion");
        int stock = Integer.parseInt(req.getParameter("stock"));

        // FOTO nueva (si existe)
        Part foto = req.getPart("foto");
        InputStream fotoStream = (foto != null && foto.getSize() > 0)
                ? foto.getInputStream()
                : null;

        DAOProducte daoP = new DAOProducte();
        DAOFormacioProducte daoF = new DAOFormacioProducte();

        // VALIDACIONES
        String nuevoProd = req.getParameter("nuevoItemProducto");
        String cantProd = req.getParameter("nuevoCantidadProducto");

        String nuevoComp = req.getParameter("nuevoItemComponente");
        String cantComp = req.getParameter("nuevoCantidadComponente");

        boolean error = false;

        if ((cantProd != null && !cantProd.isEmpty()) && (nuevoProd == null || nuevoProd.isEmpty())) {
            error = true;
            req.setAttribute("error", "Has introducido una cantidad pero no seleccionaste un PRODUCTO.");
        }

        if ((cantComp != null && !cantComp.isEmpty()) && (nuevoComp == null || nuevoComp.isEmpty())) {
            error = true;
            req.setAttribute("error", "Has introducido una cantidad pero no seleccionaste un COMPONENTE.");
        }

        if (error) {
            req.setAttribute("id", id);
            req.getRequestDispatcher("EditarProducto.jsp").forward(req, res);
            return;
        }

        
        Producte p = daoP.getById(id);
        p.setNom(nom);
        p.setDescripcio(desc);
        p.setStock(stock);
        daoP.update(p);

        
        if (fotoStream != null) {
            daoP.updateFoto(id, fotoStream);
        }

        
        List<FormacioProducte> bom = daoF.getByProducte(id);

        for (FormacioProducte f : bom) {
            int codiItem = f.getItem().getcodiItem();

            if (req.getParameter("del_" + codiItem) != null) {
                daoF.delete(id, codiItem);
            } else {
                double nuevaCant = Double.parseDouble(req.getParameter("cant_" + codiItem));
                f.setQuantitat(nuevaCant);
                daoF.update(f);
            }
        }

       
        if (nuevoProd != null && !nuevoProd.isEmpty() && cantProd != null && !cantProd.isEmpty()) {
            FormacioProducte fp = new FormacioProducte();
            fp.setCodiProducte(id);
            fp.setCodiItem(Integer.parseInt(nuevoProd));
            fp.setQuantitat(Double.parseDouble(cantProd));
            daoF.insert(fp);
        }

     
        if (nuevoComp != null && !nuevoComp.isEmpty() && cantComp != null && !cantComp.isEmpty()) {
            FormacioProducte fc = new FormacioProducte();
            fc.setCodiProducte(id);
            fc.setCodiItem(Integer.parseInt(nuevoComp));
            fc.setQuantitat(Double.parseDouble(cantComp));
            daoF.insert(fc);
        }

        res.sendRedirect("GestionProductoServlet");
    }
}