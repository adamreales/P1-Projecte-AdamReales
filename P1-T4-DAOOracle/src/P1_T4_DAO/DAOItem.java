package P1_T4_DAO;

import P1_T4_Model.Item;
import BD.ConexionDataBase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOItem implements IDAOITEM {

    

    @Override
    public void delete(int codiItem) {
        String sql = "DELETE FROM ITEM WHERE CODI_ITEM = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codiItem);
            ps.executeUpdate();
            System.out.println("Item eliminat correctament.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Item> getAll() {
        List<Item> llista = new ArrayList<>();
        String sql = "SELECT CODI_ITEM, NOM, DESCRIPCIO, STOCK, ES_PRODUCTE FROM ITEM";

        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Item i = new Item();
                i.setcodiItem(rs.getInt("CODI_ITEM"));
                i.setNom(rs.getString("NOM"));
                i.setDescripcio(rs.getString("DESCRIPCIO"));
                i.setStock(rs.getInt("STOCK"));
                i.setesProducte(rs.getInt("ES_PRODUCTE") == 1);
                llista.add(i);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    @Override
    public Item getById(int codiItem) {
        Item i = null;
        String sql = "SELECT CODI_ITEM, NOM, DESCRIPCIO, STOCK, ES_PRODUCTE FROM ITEM WHERE CODI_ITEM = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiItem);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                i = new Item();
                i.setcodiItem(rs.getInt("CODI_ITEM"));
                i.setNom(rs.getString("NOM"));
                i.setDescripcio(rs.getString("DESCRIPCIO"));
                i.setStock(rs.getInt("STOCK"));
                i.setesProducte(rs.getInt("ES_PRODUCTE") == 1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    @Override
    public void insert(Item i) {
        String sql = "INSERT INTO ITEM (CODI_ITEM, ES_PRODUCTE, NOM, DESCRIPCIO, STOCK, FOTO) VALUES (?, ?, ?, ?, ?, EMPTY_BLOB())";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, i.getcodiItem());
            ps.setInt(2, i.isesProducte() ? 1 : 0);
            ps.setString(3, i.getNom());
            ps.setString(4, i.getDescripcio());
            ps.setInt(5, i.getStock());
            ps.executeUpdate();
            System.out.println("Item inserit correctament.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Item i) {
        String sql = "UPDATE ITEM SET NOM = ?, DESCRIPCIO = ?, STOCK = ?, ES_PRODUCTE = ? WHERE CODI_ITEM = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, i.getNom());
            ps.setString(2, i.getDescripcio());
            ps.setInt(3, i.getStock());
            ps.setInt(4, i.isesProducte() ? 1 : 0);
            ps.setInt(5, i.getcodiItem());
            ps.executeUpdate();
            System.out.println("Item actualitzat correctament.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}