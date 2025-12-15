package P1_T4_DAO;

import P1_T4_Model.Component;
import java.util.List;


/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public interface IDAOComponent 
{
        /*private Connection connection;
        
         public DAOComponent(Connection connection) {
            this.connection = connection;
          } */
	/**
	 * 
	 * @param codiComponent
	 */
	public void delete(int codiComponent);

	public List<Component> getAll();

	/**
	 * 
	 * @param codiFabricant
	 */
	public List<Component> getByFabricant(int codiFabricant);

	/**
	 * 
	 * @param codiComponent
	 */
	public Component getById(int codiComponent);

	/**
	 * 
	 * @param codiComponent
	 */
	public double getPreuMig(int codiComponent);

	/**
	 * 
	 * @param c
	 */
	public void insert(Component c);

	/**
	 * 
	 * @param c
	 */
	public void update(Component c);
       /* {
            //try
            //{
                //PreparedStatement smt = connection.prepareStatement(
              //  "INSERT INTO COMPONENTS()VALUES(?,?)"
              //  );
            //}
        }*/
       // public int getLastId() ;

}