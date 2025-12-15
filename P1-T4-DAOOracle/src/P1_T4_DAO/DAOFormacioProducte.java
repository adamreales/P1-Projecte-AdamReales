package P1_T4_DAO;

import BD.ConexionDataBase;
import P1_T4_Model.FormacioProducte;
import P1_T4_Model.Item;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public class DAOFormacioProducte implements IDAOFormacioProducte {

	

    /**
     * Obtener todos los items de un producto (BOM)
     * @return 
     */
   public List<FormacioProducte> getByProducte(int codiProducte) {
        List<FormacioProducte> lista = new ArrayList<>();
        String sql =  
            "SELECT FP.CODI_ITEM, FP.QUANTITAT, I.NOM, I.DESCRIPCIO, I.STOCK, I.ES_PRODUCTE " +
            "FROM FORMACIO_PRODUCTE FP " +
            "JOIN ITEM I ON FP.CODI_ITEM = I.CODI_ITEM " +
            "WHERE FP.CODI_PRODUCTE = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiProducte);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                FormacioProducte f = new FormacioProducte();
                f.setCodiProducte(codiProducte);
                f.setCodiItem(rs.getInt("CODI_ITEM"));
                f.setQuantitat(rs.getDouble("QUANTITAT"));

                Item i = new Item();
                i.setcodiItem(rs.getInt("CODI_ITEM"));
                i.setNom(rs.getString("NOM"));
                i.setDescripcio(rs.getString("DESCRIPCIO"));
                i.setStock(rs.getInt("STOCK"));
                i.setesProducte(rs.getInt("ES_PRODUCTE") == 1);

                f.setItem(i);

                lista.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

   
    public void insert(FormacioProducte f) {
        String sql = "INSERT INTO FORMACIO_PRODUCTE (CODI_PRODUCTE, CODI_ITEM, QUANTITAT) " +
                     "VALUES (?, ?, ?)";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, f.getCodiProducte());
            ps.setInt(2, f.getCodiItem());
            ps.setDouble(3, f.getQuantitat());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Eliminar un componente de la composición del producto
     */
    @Override
    public void delete(int codiProducte, int codiItem) {
        String sql = "DELETE FROM FORMACIO_PRODUCTE WHERE CODI_PRODUCTE = ? AND CODI_ITEM = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiProducte);
            ps.setInt(2, codiItem);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void update(FormacioProducte f) {
        String sql = "UPDATE FORMACIO_PRODUCTE SET QUANTITAT = ? WHERE CODI_PRODUCTE = ? AND CODI_ITEM = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, f.getQuantitat());
            ps.setInt(2, f.getCodiProducte());
            ps.setInt(3, f.getCodiItem());
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
    

}