package P1_T4_DAO;

import BD.ConexionDataBase;
import P1_T4_Model.Compres;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Adam
 * @version 1.0
 * DAO para tabla COMPRES
 */
public class DAOCompres implements IDAOCompres {

    public DAOCompres() {}

    /**
     * Elimina un registro (compra) por componente y proveedor
     */
    @Override
    public void delete(int codiComponent, int codiProveidor) {
        String sql = "DELETE FROM COMPRES WHERE CODI_COMPONENT = ? AND CODI_PROVEIDOR = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, codiComponent);
            ps.setInt(2, codiProveidor);
            ps.executeUpdate();

            System.out.println("Compra eliminada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lista completa de compras
     */
    @Override
    public List<Compres> getAll() {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES";

        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Compres c = new Compres();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return llista;
    }

    /**
     * Devuelve compras por componente
     */
    @Override
    public List<Compres> getByComponent(int codiComponent) {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES WHERE CODI_COMPONENT = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiComponent);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Compres c = new Compres();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return llista;
    }

    /**
     * Devuelve compras por proveedor
     */
    @Override
    public List<Compres> getByProveidor(int codiProveidor) {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES WHERE CODI_PROVEIDOR = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiProveidor);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Compres c = new Compres();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return llista;
    }

    /**
     * Inserta una compra completa 
     */

    public void insert(int codiComponent, int codiProveidor, double preu) {
        String sql = "INSERT INTO COMPRES (CODI_COMPONENT, CODI_PROVEIDOR, PREU) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiComponent);
            ps.setInt(2, codiProveidor);
            ps.setDouble(3, preu);
            ps.executeUpdate();

            System.out.println("Compra insertada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Actualiza el precio de una compra
     */
    @Override
    public void update(Compres c) {
        String sql = "UPDATE COMPRES SET PREU = ? WHERE CODI_COMPONENT = ? AND CODI_PROVEIDOR = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, c.getpreu());
            ps.setInt(2, c.getcodiComponent());
            ps.setInt(3, c.getcodiProveidor());
            ps.executeUpdate();

            System.out.println("Compra actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    /**
     * Actualizacion rápida del precio
     */
    @Override
    public void updatePrecio(int codiComponent, int codiProveidor, double precio) {
        String sql = "UPDATE COMPRES SET PREU = ? WHERE CODI_COMPONENT = ? AND CODI_PROVEIDOR = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, precio);
            ps.setInt(2, codiComponent);
            ps.setInt(3, codiProveidor);
            ps.executeUpdate();

            System.out.println("Precio actualizado.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Devuelve el primer precio encontrado de un componente
     * 
     */
    @Override
    public double getPrecioReal(int codiComponent) {
        String sql = "SELECT PREU FROM COMPRES WHERE CODI_COMPONENT = ? ORDER BY CODI_PROVEIDOR ASC LIMIT 1";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiComponent);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("PREU");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Devuelve todos los precios de un componente con sus proveedores
     */
    @Override
    public List<Compres> getPreciosByComponent(int codiComponent) {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES WHERE CODI_COMPONENT = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiComponent);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Compres c = new Compres();
                c.setcodiComponent(rs.getInt("CODI_COMPONENT"));
                c.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return llista;
    }

}
