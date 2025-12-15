package P1_T4_DAO;

import P1_T4_Model.Producte;
import java.util.List;


/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOProducte {

 public List<Producte> getAll();

    // Obtener producto por ID
    public Producte getById(int id);

    // Crear producto (sin foto en la interfaz)
    public int create(String nom, String desc, int stock, int codiMesura, java.io.InputStream fotoStream);

    // Actualizar los datos del producto (excepto foto)
    public void update(Producte p);

    // Eliminar producto
    public void delete(int id);

    // Buscar productos por nombre
    public List<Producte> getByNombre(String nombre);
}