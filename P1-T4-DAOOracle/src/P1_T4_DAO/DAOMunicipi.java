package P1_T4_DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import P1_T4_Model.Municipi;
import BD.ConexionDataBase;

public class DAOMunicipi implements IDAOMunicipi {

    public DAOMunicipi() {}

    @Override
    public void delete(int codiMunicipal, int codiProvincia) {
        String sql = "DELETE FROM Municipi WHERE codi = ? AND codi_provincia = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codiMunicipal);
            ps.setInt(2, codiProvincia);
            ps.executeUpdate();
            System.out.println("Municipi eliminat correctament.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Municipi> getAll() {
        List<Municipi> llista = new ArrayList<>();
        String sql = "SELECT CODI_MUNICIPI, NOM, CODI_PROVINCIA FROM MUNICIPI";
        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Municipi m = new Municipi();
                m.setCodi(rs.getInt("CODI_MUNICIPI"));
                m.setNom(rs.getString("NOM"));
                llista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }


    @Override
  public Municipi getById(int codiMunicipi, int codiProvincia) {
      Municipi m = null;
      String sql = "SELECT CODI_MUNICIPI, NOM FROM MUNICIPI WHERE CODI_MUNICIPI = ? AND CODI_PROVINCIA = ?";
      try (Connection conn = ConexionDataBase.getConnection();
           PreparedStatement ps = conn.prepareStatement(sql)) {

          ps.setInt(1, codiMunicipi);
          ps.setInt(2, codiProvincia);
          ResultSet rs = ps.executeQuery();

          if (rs.next()) {
              m = new Municipi();
              m.setCodi(rs.getInt("CODI_MUNICIPI"));
              m.setNom(rs.getString("NOM"));
          }

      } catch (SQLException e) {
          e.printStackTrace();
      }
      return m;
  }


    @Override
    public List<Municipi> getByProvincia(int codiProvincia) {
        List<Municipi> llista = new ArrayList<>();
        String sql = "SELECT codi, nom FROM Municipi WHERE codi_provincia = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codiProvincia);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Municipi m = new Municipi();
                m.setCodi(rs.getInt("codi"));
                m.setNom(rs.getString("nom"));
                llista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    @Override
    public void insert(Municipi m) {
        String sql = "INSERT INTO Municipi (codi, nom, codi_provincia) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getCodi());
            ps.setString(2, m.getNom());
            // 🔹 Esto depende de cómo esté definida tu tabla
            ps.setInt(3, 1); // por ejemplo, provincia 1 (Barcelona)
            ps.executeUpdate();
            System.out.println("Municipi insertat correctament.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Municipi m) {
        String sql = "UPDATE Municipi SET nom = ? WHERE codi = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNom());
            ps.setInt(2, m.getCodi());
            ps.executeUpdate();
            System.out.println("Municipi actualitzat correctament.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
