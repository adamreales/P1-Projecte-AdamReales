/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import P1_T4_DAO.DAOComponent;
import P1_T4_DAO.DAOCompres;
import P1_T4_DAO.DAOProveidor;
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
@MultipartConfig(maxFileSize = 1024*1024*10)  // 10MB
public class CrearComponenteServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String nom = req.getParameter("nom");
        String descripcion = req.getParameter("descripcion");
        int stock = Integer.parseInt(req.getParameter("stock"));
        int mesura = Integer.parseInt(req.getParameter("mesura"));
        Part foto = req.getPart("foto");
        InputStream fotoStream = (foto != null && foto.getSize() > 0)
                ? foto.getInputStream()
                : null;
        
        int fabricant = (int) (Math.random() * 9999) + 1;

        DAOComponent daoComp = new DAOComponent();
        DAOCompres daoC = new DAOCompres();
        DAOProveidor daoP = new DAOProveidor();

  
        int nuevoId = daoComp.create(nom, descripcion, stock, fabricant, mesura,fotoStream);
        System.out.println("CrearComponenteServlet - nuevoId = " + nuevoId);

        if (nuevoId <= 0) {
           
            req.getSession().setAttribute("mensajeError",
                "Error al crear el componente. Comprueba logs.");
            res.sendRedirect("CrearComponente.jsp");
            return;
        }


        Enumeration<String> params = req.getParameterNames();
        while (params.hasMoreElements()) {
            String param = params.nextElement();

            if (param.startsWith("add_")) {
                int idProveedor;
                try {
                    idProveedor = Integer.parseInt(param.substring(4));
                } catch (NumberFormatException ex) {
                    System.err.println("Parametro add_ no valido: " + param);
                    continue; // saltar este
                }

           
                if (daoP.getById(idProveedor) == null) {
                    System.err.println("Proveedor no existe: " + idProveedor + " — no se inserta COMPRES");
                    continue; // salta este proveedor
                }

                String campoPrecio = "precio_" + idProveedor;
                String precioStr = req.getParameter(campoPrecio);
                if (precioStr != null && !precioStr.isEmpty()) {
                    try {
                        double precio = Double.parseDouble(precioStr);
    
                        if (precio > 0) {
                            daoC.insert(nuevoId, idProveedor, precio);
                        } else {
                            System.err.println("Precio no valido para proveedor " + idProveedor + ": " + precio);
                        }
                    } catch (NumberFormatException nfe) {
                        System.err.println("Precio mal formado para proveedor " + idProveedor + ": " + precioStr);
                    }
                } else {
                    System.err.println("No se proporcionó precio para proveedor " + idProveedor + " — no se inserta");
                }
            }
        }

        // 3) Redirigir a gestión
        res.sendRedirect("GestionComponentesServlet");
    }
}