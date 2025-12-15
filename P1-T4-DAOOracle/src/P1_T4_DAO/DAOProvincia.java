/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package P1_T4_DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import BD.ConexionDataBase;
import P1_T4_Model.Provincia;


/**
 *
 * @author Adam
 */
public class DAOProvincia  implements IDAOProvincia{

    public DAOProvincia() {
    }
   
    @Override
    public void delete(int codi) {
        String sql = "DELETE FROM Provincia WHERE codi = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codi);
            ps.executeUpdate();
            System.out.println("Provincia eliminada correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Provincia> getAll() {
        List<Provincia> llista = new ArrayList<>();
        String sql = "SELECT * FROM Provincia";

        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Provincia provincia = new Provincia();
                provincia.setcodi(rs.getInt("codi"));
                provincia.setNom(rs.getString("nom"));
                llista.add(provincia);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    @Override
    public void insert(Provincia provincia) {
        String sql = "INSERT INTO Provincia (codi, nom) VALUES (?, ?)";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, provincia.getcodi());
            ps.setString(2, provincia.getNom());
            ps.executeUpdate();
            System.out.println("Provincia insertada correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Provincia provincia) {
        String sql = "UPDATE Provincia SET nom = ? WHERE codi = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, provincia.getNom());
            ps.setInt(2, provincia.getcodi());
            ps.executeUpdate();
            System.out.println("Provincia actualizada correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Provincia getById(int codi) {
        Provincia provincia = null;
        String sql = "SELECT * FROM Provincia WHERE codi = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codi);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                provincia = new Provincia();
                provincia.setcodi(rs.getInt("codi"));
                provincia.setNom(rs.getString("nom"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return provincia;
    }
}