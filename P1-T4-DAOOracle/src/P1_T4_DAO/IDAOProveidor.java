package P1_T4_DAO;

import java.util.List;
import model.Model.Proveidor;

/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface  IDAOProveidor {

	/**
	 * 
	 * @param codiProveidor
	 */
	public void delete(int codiProveidor);

	public List<Proveidor> getAll();

	/**
	 * 
	 * @param codiProveidor
	 */
	public Proveidor getById(int codiProveidor);

	/**
	 * 
	 * @param codiMunicipi
	 * @param codiProvincia
	 */
	public List<Proveidor> getByMunicipi(int codiMunicipi, int codiProvincia);

	/**
	 * 
	 * @param p
	 */
	public void insert(Proveidor p);

	/**
	 * 
	 * @param p
	 */
	public void update(Proveidor p);

}