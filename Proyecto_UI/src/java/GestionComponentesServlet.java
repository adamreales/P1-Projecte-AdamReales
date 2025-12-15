import P1_T4_DAO.DAOComponent;
import P1_T4_Model.Component;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

public class GestionComponentesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String busqueda = request.getParameter("BuscadorInput");
        DAOComponent dao = new DAOComponent();

        try {
           
            if (busqueda == null || busqueda.trim().isEmpty()) {
                request.setAttribute("componentes", dao.getAll());
            }
            else {
                busqueda = busqueda.trim();

                //  Buscar por ID
                if (busqueda.matches("\\d+")) {
                    int id = Integer.parseInt(busqueda);
                    Component c = dao.getById(id);

                    if (c != null) {
                        request.setAttribute("componentes", List.of(c));
                    } else {
                        request.setAttribute("mensaje",
                                "No se encontró componente con ID " + id);
                        request.setAttribute("componentes", dao.getAll());
                    }
                }
                //  Buscar por nombre
                else {
                    List<Component> lista = dao.getByNombre(busqueda);

                    if (lista.isEmpty()) {
                        request.setAttribute("mensaje",
                                "No se encontraron componentes con el nombre \"" + busqueda + "\"");
                        request.setAttribute("componentes", dao.getAll());
                    } else {
                        request.setAttribute("componentes", lista);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("mensaje",
                    "Error al recuperar componentes");
            request.setAttribute("componentes", dao.getAll());
        }

        request.getRequestDispatcher("GestionComponentes.jsp")
                .forward(request, response);
    }
}