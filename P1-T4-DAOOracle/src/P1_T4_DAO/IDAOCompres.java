package P1_T4_DAO;

import P1_T4_Model.Compres;
import java.util.List;


/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOCompres {

	/**
	 * 
	 * @param codiComponent
	 * @param codiProveidor
	 */
	
        void delete(int codiComponent, int codiProveidor);

        List<Compres> getAll();

        List<Compres> getByComponent(int codiComponent);

        List<Compres> getByProveidor(int codiProveidor);

        void insert(int codiComponent, int codiProveidor, double preu);

        void update(Compres c);

        double getPrecioReal(int codiComponent);

        void updatePrecio(int codiComponent, int codiProveidor, double precio);

        List<Compres> getPreciosByComponent(int codiComponent);

}