/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;


@WebServlet("/GenerarBOM")
public class GenerarBOMServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
          String userJRS = "jasperadmin";
        String passwordJRS = "jasperadmin";
        String id = request.getParameter("id");
       

         URL obj = new URL("http://10.2.136.134:8080/jasperserver/rest_v2/reports/BOMPDF/Informe.pdf?ID_PRODUCTE=" + id);
       // URL obj = new URL("http://10.2.136.134:8080/jasperserver/rest_v2/reports/Informe/BOM_Producte.pdf");
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("GET");
        String autenticacio = Base64.getEncoder().encodeToString((userJRS + ":" + passwordJRS).getBytes());
        con.setRequestProperty("Authorization", "Basic " + autenticacio);
        int responseCode = con.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            InputStream inputStream = con.getInputStream();
            showPDF(inputStream, request, response);
        }
      
      
    }
    public void showPDF(InputStream inputStream, HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {

    String pdfName = "report.pdf";
    ServletOutputStream stream = null;
    BufferedInputStream buf = null;

    try {
        stream = response.getOutputStream();
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + pdfName + "\"");

        buf = new BufferedInputStream(inputStream);
        int readBytes = 0;
        while ((readBytes = buf.read()) != -1) {
            stream.write(readBytes);
        }

    } catch (IOException ioe) {
        throw new ServletException(ioe.getMessage());

    } finally {
        if (stream != null) stream.close();
        if (buf != null) buf.close();
    }
}


}