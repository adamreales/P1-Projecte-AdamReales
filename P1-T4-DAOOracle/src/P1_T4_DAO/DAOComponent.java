package P1_T4_DAO;

import BD.ConexionDataBase;
import P1_T4_Model.Component;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Adam
 * @version 1.0
 * DAO para Component
 */
public class DAOComponent {

    public DAOComponent() {}

    // Eliminar componente (de COMPONENT e ITEM)
    public void delete(int codiComponent) {
        String sqlComponent = "DELETE FROM COMPONENT WHERE CODI_COMPONENT = ?";
        String sqlItem = "DELETE FROM ITEM WHERE CODI_ITEM = ?";

        try (Connection conn = ConexionDataBase.getConnection()) {

            // Primero eliminar de COMPONENT
            try (PreparedStatement ps = conn.prepareStatement(sqlComponent)) {
                ps.setInt(1, codiComponent);
                ps.executeUpdate();
            }

            // Luego eliminar de ITEM
            try (PreparedStatement ps = conn.prepareStatement(sqlItem)) {
                ps.setInt(1, codiComponent);
                ps.executeUpdate();
            }

            System.out.println("✅ Component eliminat correctament (COMPONENT + ITEM).");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Comprobar dependencias
    public boolean Dependencias(int codiComponent) {
        String sqlFormacio = "SELECT COUNT(*) FROM FORMACIO_PRODUCTE WHERE CODI_ITEM = ?";
        String sqlCompres = "SELECT COUNT(*) FROM COMPRES WHERE CODI_COMPONENT = ?";
        try (Connection conn = ConexionDataBase.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(sqlFormacio)) {
                ps.setInt(1, codiComponent);
                ResultSet rs = ps.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) return true;
            }
            try (PreparedStatement ps = conn.prepareStatement(sqlCompres)) {
                ps.setInt(1, codiComponent);
                ResultSet rs = ps.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Obtener todos
    public List<Component> getAll() {
        List<Component> llista = new ArrayList<>();
        String sql = "SELECT C.CODI_COMPONENT, C.CODI_FABRICANT, C.PREU_MIG, I.NOM, I.DESCRIPCIO, I.STOCK, I.ES_PRODUCTE " +
                     "FROM COMPONENT C JOIN ITEM I ON C.CODI_COMPONENT = I.CODI_ITEM";
        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Component c = new Component();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiFabricant(rs.getInt("CODI_FABRICANT"));
                c.setpreuMig(rs.getDouble("PREU_MIG"));
                c.setNom(rs.getString("NOM"));
                c.setDescripcio(rs.getString("DESCRIPCIO"));
                c.setStock(rs.getInt("STOCK"));
                c.setesProducte(rs.getInt("ES_PRODUCTE") == 1);
                llista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    // Buscar por nombre
    public List<Component> getByNombre(String nombre) {
        List<Component> llista = new ArrayList<>();
        String sql = "SELECT C.CODI_COMPONENT, C.CODI_FABRICANT, C.PREU_MIG, I.NOM, I.DESCRIPCIO, I.STOCK, I.ES_PRODUCTE " +
                     "FROM COMPONENT C JOIN ITEM I ON C.CODI_COMPONENT = I.CODI_ITEM " +
                     "WHERE LOWER(I.NOM) LIKE LOWER(?)";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Component c = new Component();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiFabricant(rs.getInt("CODI_FABRICANT"));
                c.setpreuMig(rs.getDouble("PREU_MIG"));
                c.setNom(rs.getString("NOM"));
                c.setDescripcio(rs.getString("DESCRIPCIO"));
                c.setStock(rs.getInt("STOCK"));
                c.setesProducte(rs.getInt("ES_PRODUCTE") == 1);
                llista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    //  Buscar por ID
    public Component getById(int codiComponent) {
        Component c = null;
        String sql = "SELECT C.CODI_COMPONENT, C.CODI_FABRICANT, C.PREU_MIG, I.NOM, I.DESCRIPCIO, I.STOCK, I.ES_PRODUCTE " +
                     "FROM COMPONENT C JOIN ITEM I ON C.CODI_COMPONENT = I.CODI_ITEM WHERE C.CODI_COMPONENT = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codiComponent);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Component();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiFabricant(rs.getInt("CODI_FABRICANT"));
                c.setpreuMig(rs.getDouble("PREU_MIG"));
                c.setNom(rs.getString("NOM"));
                c.setDescripcio(rs.getString("DESCRIPCIO"));
                c.setStock(rs.getInt("STOCK"));
                c.setesProducte(rs.getInt("ES_PRODUCTE") == 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }

    //  Actualizar componente
    public void update(Component c) {
        String sql1 = "UPDATE ITEM SET NOM=?, DESCRIPCIO=?, STOCK=? WHERE CODI_ITEM=?";
        String sql2 = "UPDATE COMPONENT SET CODI_FABRICANT=? WHERE CODI_COMPONENT=?";

        try (Connection conn = ConexionDataBase.getConnection()) {

            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setString(1, c.getNom());
            ps1.setString(2, c.getDescripcio());
            ps1.setInt(3, c.getStock());
            ps1.setInt(4, c.getcodiComponent());
            ps1.executeUpdate();

            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, c.getcodiFabricant());
            ps2.setInt(2, c.getcodiComponent());
            ps2.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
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

    
   
    public int create(String nombre, String descripcion, int stock, int codiFabricant, int codiMesura, InputStream fotoStream) {
        String sqlItem = "INSERT INTO ITEM (CODI_ITEM, ES_PRODUCTE, NOM, DESCRIPCIO, STOCK, FOTO) " +
                         "VALUES (SEQ_COMPONENT.NEXTVAL, 0, ?, ?, ?, EMPTY_BLOB())";

        String sqlComponent = "INSERT INTO COMPONENT (CODI_COMPONENT, CODI_FABRICANT, PREU_MIG, CODI_MESURA) " +
                              "VALUES (SEQ_COMPONENT.CURRVAL, ?, 0, ?)";

        try (Connection conn = ConexionDataBase.getConnection()) {
            conn.setAutoCommit(false);

            // 1 – insertar ITEM
            try (PreparedStatement ps1 = conn.prepareStatement(sqlItem)) {
                ps1.setString(1, nombre);
                ps1.setString(2, descripcion);
                ps1.setInt(3, stock);
                ps1.executeUpdate();
            }

            // 2 – insertar COMPONENT
            try (PreparedStatement ps2 = conn.prepareStatement(sqlComponent)) {
                ps2.setInt(1, codiFabricant);
                ps2.setInt(2, codiMesura);
                ps2.executeUpdate();
            }

            // 3 – obtener ID
            int newId = -1;
            try (PreparedStatement ps3 = conn.prepareStatement("SELECT SEQ_COMPONENT.CURRVAL FROM dual");
                 ResultSet rs = ps3.executeQuery()) {
                if (rs.next()) newId = rs.getInt(1);
            }

            // 4 – BLOB si hay foto
            if (fotoStream != null) {
                String sqlUpdateBlob = "SELECT FOTO FROM ITEM WHERE CODI_ITEM = ? FOR UPDATE";
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdateBlob)) {
                    ps.setInt(1, newId);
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
                }
            }

            conn.commit();
            return newId;

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    public byte[] getFoto(int id) {
        String sql = "SELECT FOTO FROM ITEM WHERE CODI_ITEM = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Blob blob = rs.getBlob("FOTO");
                if (blob != null) {
                    return blob.getBytes(1, (int) blob.length());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}