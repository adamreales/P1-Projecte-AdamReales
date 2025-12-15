package P1_T4_DAO;

import P1_T4_Model.Municipi;
import java.util.List;

/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOMunicipi {

	/**
	 * 
	 * @param codiMunicipal
	 * @param codiProvincia
	 */
	public void delete(int codiMunicipal, int codiProvincia);

	public List<Municipi> getAll();

	/**
	 * 
	 * @param codiMunicipi
	 * @param codiProvincia
	 */
	public Municipi getById(int codiMunicipi, int codiProvincia);

	/**
	 * 
	 * @param codiProvincia
	 */
	public List<Municipi> getByProvincia(int codiProvincia);

	/**
	 * 
	 * @param m
	 */
	public void insert(Municipi m);

	/**
	 * 
	 * @param m
	 */
	public void update(Municipi m);

}