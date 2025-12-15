package P1_T4_DAO;
import BD.ConexionDataBase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Model.Proveidor;

/**
 * @author Adam
 * @version 1.0
 * @created 27-oct.-2025 16:24:46
 */
public class DAOProveidor implements IDAOProveidor {

    public DAOProveidor() {
    }

    /**
     * 
     * @param codiProveidor
     */
    public void delete(int codiProveidor) {
        String sql = "DELETE FROM PROVEIDOR WHERE CODI_PROVEIDOR = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codiProveidor);
            ps.executeUpdate();
            System.out.println("Proveidor eliminat correctament.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Proveidor> getAll() {
        List<Proveidor> llista = new ArrayList<>();
        String sql = "SELECT CODI_PROVEIDOR, CIF, RAO_SOCIAL, LINIA_ADRECA_FACTURACIO, PERSONA_CONTACTE, TELF_CONTACTE FROM PROVEIDOR";

        try (Connection conn = ConexionDataBase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Proveidor p = new Proveidor();
                p.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                p.setcif(rs.getString("CIF"));
                p.setraoSocial(rs.getString("RAO_SOCIAL"));
                p.setAdreçaFacturacio(rs.getString("LINIA_ADRECA_FACTURACIO"));
                p.setpersonaContacte(rs.getString("PERSONA_CONTACTE"));
                p.settelfContacte(rs.getString("TELF_CONTACTE"));
                llista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    /**
     * 
     * @param codiProveidor
     */
    public Proveidor getById(int codiProveidor) {
        Proveidor p = null;
        String sql = "SELECT CODI_PROVEIDOR, CIF, RAO_SOCIAL, LINIA_ADRECA_FACTURACIO, PERSONA_CONTACTE, TELF_CONTACTE FROM PROVEIDOR WHERE CODI_PROVEIDOR = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiProveidor);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Proveidor();
                p.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                p.setcif(rs.getString("CIF"));
                p.setraoSocial(rs.getString("RAO_SOCIAL"));
                p.setAdreçaFacturacio(rs.getString("LINIA_ADRECA_FACTURACIO"));
                p.setpersonaContacte(rs.getString("PERSONA_CONTACTE"));
                p.settelfContacte(rs.getString("TELF_CONTACTE"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    /**
     * 
     * @param codiMunicipi
     * @param codiProvincia
     */
    public List<Proveidor> getByMunicipi(int codiMunicipi, int codiProvincia) {
        List<Proveidor> llista = new ArrayList<>();
        String sql = "SELECT CODI_PROVEIDOR, CIF, RAO_SOCIAL, LINIA_ADRECA_FACTURACIO, PERSONA_CONTACTE, TELF_CONTACTE " +
                     "FROM PROVEIDOR WHERE CODI_MUNICIPI = ? AND CODI_PROVINCIA = ?";

        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codiMunicipi);
            ps.setInt(2, codiProvincia);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Proveidor p = new Proveidor();
                p.setcodiProveidor(rs.getInt("CODI_PROVEIDOR"));
                p.setcif(rs.getString("CIF"));
                p.setraoSocial(rs.getString("RAO_SOCIAL"));
                p.setAdreçaFacturacio(rs.getString("LINIA_ADRECA_FACTURACIO"));
                p.setpersonaContacte(rs.getString("PERSONA_CONTACTE"));
                p.settelfContacte(rs.getString("TELF_CONTACTE"));
                llista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return llista;
    }

    /**
     * 
     * @param p
     */
    public void insert(Proveidor p) {
        String sql = "INSERT INTO PROVEIDOR (CODI_PROVEIDOR, CIF, RAO_SOCIAL, LINIA_ADRECA_FACTURACIO, PERSONA_CONTACTE, TELF_CONTACTE, CODI_MUNICIPI, CODI_PROVINCIA) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getcodiProveidor());
            ps.setString(2, p.getcif());
            ps.setString(3, p.getraoSocial());
            ps.setString(4, p.getAdreçaFacturacio());
            ps.setString(5, p.getpersonaContacte());
            ps.setString(6, p.gettelfContacte());
            ps.setInt(7, 1); // ejemplo: codiMunicipi
            ps.setInt(8, 1); // ejemplo: codiProvincia
            ps.executeUpdate();

            System.out.println("Proveidor inserit correctament.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 
     * @param p
     */
    public void update(Proveidor p) {
        String sql = "UPDATE PROVEIDOR SET CIF = ?, RAO_SOCIAL = ?, LINIA_ADRECA_FACTURACIO = ?, PERSONA_CONTACTE = ?, TELF_CONTACTE = ? WHERE CODI_PROVEIDOR = ?";
        try (Connection conn = ConexionDataBase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getcif());
            ps.setString(2, p.getraoSocial());
            ps.setString(3, p.getAdreçaFacturacio());
            ps.setString(4, p.getpersonaContacte());
            ps.setString(5, p.gettelfContacte());
            ps.setInt(6, p.getcodiProveidor());
            ps.executeUpdate();

            System.out.println("Proveidor actualitzat correctament.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}//end DAOProveidor