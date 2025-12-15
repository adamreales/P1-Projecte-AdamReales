package P1_T4_DAO;

import P1_T4_Model.FormacioProducte;
import java.util.List;



/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOFormacioProducte {

	/**
	 * 
	 * @param codiProducte
	 * @param codiItem
	 */
	public void delete(int codiProducte, int codiItem);

	/**
	 * 
	 * @param codiProducte
	 */
	public List<FormacioProducte> getByProducte(int codiProducte);

	/**
	 * 
	 * @param f
	 */
	public void insert(FormacioProducte f);

	

}