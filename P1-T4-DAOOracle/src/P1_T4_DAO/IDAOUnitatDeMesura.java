package P1_T4_DAO;

import P1_T4_Model.UnitatDeMesura;
import java.util.List;


/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOUnitatDeMesura {

	/**
	 * 
	 * @param codiMesura
	 */
	public void delete(int codiMesura);

	public List<UnitatDeMesura> getAll();


	/**
	 * 
	 * @param u
	 */
	public void insert(UnitatDeMesura u);

	/**
	 * 
	 * @param u
	 */
	public void update(UnitatDeMesura u);

}