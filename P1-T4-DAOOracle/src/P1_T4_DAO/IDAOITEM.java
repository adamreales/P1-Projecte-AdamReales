package P1_T4_DAO;

import P1_T4_Model.Item;
import java.util.List;


/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOITEM {

	/**
	 * 
	 * @param codiItem
	 */
	public void delete(int codiItem);

	public List<Item> getAll();

	/**
	 * 
	 * @param codiItem
     * @return 
	 */
	public Item getById(int codiItem);

	/**
	 * 
	 * @param i
	 */
	public void insert(Item i);

	/**
	 * 
	 * @param i
	 */
	public void update(Item i);

}