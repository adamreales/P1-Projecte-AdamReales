package P1_T4_DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import P1_T4_Model.UnitatDeMesura;
import BD.ConexionDataBase;

/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public class DAOUnitatDeMesura implements IDAOUnitatDeMesura {

	public DAOUnitatDeMesura(){

	}

	/**
	 * 
	 * @param codiMesura
	 */
	public void delete(int codiMesura){

	}

        
        @Override
        public List<UnitatDeMesura> getAll() {
        List<UnitatDeMesura> llista = new ArrayList<>();
        String sql = "SELECT * FROM Unitat_De_Mesura";
        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                UnitatDeMesura u = new UnitatDeMesura();
                u.setcodiMesura(rs.getInt("codi_mesura"));
                u.setnom(rs.getString("nom"));
                llista.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }
	/**
	 * 
	 * @param u
	 */
	public void insert(UnitatDeMesura u){
           
	}

	/**
	 * 
	 * @param u
	 */
	public void update(UnitatDeMesura u){

	}
}//end DAOUnitatDeMesura