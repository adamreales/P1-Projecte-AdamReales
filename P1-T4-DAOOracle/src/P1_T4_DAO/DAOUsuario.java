package P1_T4_DAO;

import java.sql.*;
import BD.ConexionDataBase;

public class DAOUsuario {

    public boolean validarLogin(String usuario, String password) {
        boolean valido = false;
        String sql = "SELECT * FROM USUARIOS WHERE USUARIO = ? AND PASSWORD = ?";

        try (Connection con = ConexionDataBase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Se a encontrado cojncidencia");
                    valido = true;
                    return valido;
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error en validarLogin(): " + e.getMessage());
        }

        System.out.println("🧩 Validación: usuario=" + usuario + " password=" + password + " → " + valido);
        return valido;
    }
}