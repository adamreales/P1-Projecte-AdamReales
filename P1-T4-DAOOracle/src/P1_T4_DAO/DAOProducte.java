package P1_T4_DAO;

import BD.ConexionDataBase;
import P1_T4_Model.Producte;

import java.io.InputStream;
import java.io.OutputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Adam
 * DAO de PRODUCTOS con soporte para FOTO (BLOB)
 */
public class DAOProducte implements IDAOProducte {

    public DAOProducte() {}

 
    @Override
    public List<Producte> getAll() {
        List<Producte> llista = new ArrayList<>();

        String sql = """
                SELECT I.CODI_ITEM, I.NOM, I.DESCRIPCIO, I.STOCK
                FROM ITEM I 
                JOIN PRODUCTE P ON I.CODI_ITEM = P.CODI_PRODUCTE
                """;

        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Producte p = new Producte();
                p.setCodiProducte(rs.getInt("CODI_ITEM"));
                p.setNom(rs.getString("NOM"));
                p.setDescripcio(rs.getString("DESCRIPCIO"));
                p.setStock(rs.getInt("STOCK"));
                llista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }


    @Override
    public Producte getById(int id) {
        Producte p = null;

        String sql = """
                SELECT I.CODI_ITEM, I.NOM, I.DESCRIPCIO, I.STOCK
                FROM ITEM I 
                JOIN PRODUCTE P ON I.CODI_ITEM = P.CODI_PRODUCTE
                WHERE I.CODI_ITEM = ?
                """;

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Producte();
                p.setCodiProducte(rs.getInt("CODI_ITEM"));
                p.setNom(rs.getString("NOM"));
                p.setDescripcio(rs.getString("DESCRIPCIO"));
                p.setStock(rs.getInt("STOCK"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }


    public int create(String nom, String desc, int stock, int codiMesura, InputStream fotoStream) {

        String sqlItem = """
                INSERT INTO ITEM (CODI_ITEM, ES_PRODUCTE, NOM, DESCRIPCIO, STOCK, FOTO)
                VALUES (SEQ_COMPONENT.NEXTVAL, 1, ?, ?, ?, EMPTY_BLOB())
                """;

        String sqlProducte = """
                INSERT INTO PRODUCTE (CODI_PRODUCTE)
                VALUES (SEQ_COMPONENT.CURRVAL)
                """;

        try (Connection conn = ConexionDataBase.getConnection()) {
            conn.setAutoCommit(false);

            // INSERT ITEM
            try (PreparedStatement ps1 = conn.prepareStatement(sqlItem)) {
                ps1.setString(1, nom);
                ps1.setString(2, desc);
                ps1.setInt(3, stock);
                ps1.executeUpdate();
            }

            // INSERT PRODUCTE
            try (PreparedStatement ps2 = conn.prepareStatement(sqlProducte)) {
                ps2.executeUpdate();
            }

            // OBTENER ID
            int newId = -1;
            try (PreparedStatement ps = conn.prepareStatement("SELECT SEQ_COMPONENT.CURRVAL FROM dual");
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) newId = rs.getInt(1);
            }

            // GUARDAR FOTO
            if (fotoStream != null) {
                String sqlBlob = "SELECT FOTO FROM ITEM WHERE CODI_ITEM = ? FOR UPDATE";

                try (PreparedStatement ps = conn.prepareStatement(sqlBlob)) {
                    ps.setInt(1, newId);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        Blob blob = rs.getBlob("FOTO");

                        try (OutputStream out = blob.setBinaryStream(1)) {
                            byte[] buffer = new byte[4096];
                            int len;

                            while ((len = fotoStream.read(buffer)) != -1) {
                                out.write(buffer, 0, len);
                            }
                        }
                    }
                }
            }

            conn.commit();
            return newId;

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }


    @Override
    public void update(Producte p) {
        String sql = "UPDATE ITEM SET NOM=?, DESCRIPCIO=?, STOCK=? WHERE CODI_ITEM=?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getDescripcio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getCodiProducte());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void delete(int id) {
        String sqlP = "DELETE FROM PRODUCTE WHERE CODI_PRODUCTE = ?";
        String sqlI = "DELETE FROM ITEM WHERE CODI_ITEM = ?";

        try (Connection conn = ConexionDataBase.getConnection()) {

            try (PreparedStatement ps = conn.prepareStatement(sqlP)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlI)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public List<Producte> getByNombre(String nombre) {
        List<Producte> llista = new ArrayList<>();

        String sql = """
                SELECT I.CODI_ITEM, I.NOM, I.DESCRIPCIO, I.STOCK
                FROM ITEM I 
                JOIN PRODUCTE P ON I.CODI_ITEM = P.CODI_PRODUCTE
                WHERE LOWER(I.NOM) LIKE LOWER(?)
                """;

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Producte p = new Producte();
                p.setCodiProducte(rs.getInt("CODI_ITEM"));
                p.setNom(rs.getString("NOM"));
                p.setDescripcio(rs.getString("DESCRIPCIO"));
                p.setStock(rs.getInt("STOCK"));
                llista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return llista;
    }


    public void updateFoto(int id, InputStream fotoStream) {

        String sql = "SELECT FOTO FROM ITEM WHERE CODI_ITEM = ? FOR UPDATE";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Blob blob = rs.getBlob("FOTO");

                try (OutputStream out = blob.setBinaryStream(1)) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;

                    while ((bytesRead = fotoStream.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                }
            }

            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public byte[] getFoto(int id) {

        String sql = "SELECT FOTO FROM ITEM WHERE CODI_ITEM = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Blob b = rs.getBlob("FOTO");
                return b.getBytes(1, (int) b.length());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}