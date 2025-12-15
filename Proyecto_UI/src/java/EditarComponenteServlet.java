/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOComponent;
import P1_T4_DAO.DAOCompres;
import P1_T4_DAO.DAOProveidor;
import P1_T4_Model.Component;
import P1_T4_Model.Compres;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.InputStream;
import java.util.List;

/**
 *
 * @author Adam
 */
@MultipartConfig(maxFileSize = 1024 * 1024 * 10)
public class EditarComponenteServlet extends HttpServlet {

 
   protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String nombre = req.getParameter("nom");
        String descripcion = req.getParameter("descripcion");
        int stock = Integer.parseInt(req.getParameter("stock"));

        DAOComponent dao = new DAOComponent();
        DAOCompres daoC = new DAOCompres();
        DAOProveidor daoP = new DAOProveidor();

        // 1) Actualizar datos básicos
        Component comp = dao.getById(id);
        comp.setNom(nombre);
        comp.setDescripcio(descripcion);
        comp.setStock(stock);
        dao.update(comp);

        // 2) Leer foto si el usuario subió una nueva
        Part foto = req.getPart("foto");
        if (foto != null && foto.getSize() > 0) {
            InputStream fotoStream = foto.getInputStream();
            dao.updateFoto(id, fotoStream);
        }
        
        //Agafar imatge y mostrarla

        // 3) Gestionar proveedores existentes
        List<Compres> comprasActuales = daoC.getByComponent(id);

        for (Compres com : comprasActuales) {
            String eliminar = req.getParameter("delete_" + com.getcodiProveidor());

            if (eliminar != null) {
                daoC.delete(id, com.getcodiProveidor());
                continue;
            }

            String paramPrecio = "precio_" + com.getcodiProveidor();
            String nuevoPrecio = req.getParameter(paramPrecio);

            if (nuevoPrecio != null && !nuevoPrecio.isEmpty()) {
                double precio = Double.parseDouble(nuevoPrecio);
                com.setpreu(precio);
                daoC.update(com);
            }
        }

        // 4) Añadir nuevos proveedores
        List<model.Model.Proveidor> todos = daoP.getAll();
        for (model.Model.Proveidor pr : todos) {
            String check = req.getParameter("add_" + pr.getcodiProveidor());

            if (check != null) {
                String precio = req.getParameter("nuevoPrecio_" + pr.getcodiProveidor());

                if (precio != null && !precio.isEmpty()) {
                    double p = Double.parseDouble(precio);
                    daoC.insert(id, pr.getcodiProveidor(), p);
                }
            }
        }

        res.sendRedirect("GestionComponentes.jsp");
    }
}