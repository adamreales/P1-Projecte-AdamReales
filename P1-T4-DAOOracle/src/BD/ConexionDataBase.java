package BD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDataBase {

    private static final String URL = "jdbc:oracle:thin:@10.2.136.134:1521/XEPDB1";
    private static final String USER = "alumne";
    private static final String PASSWORD = "alumne";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión establecida con Oracle.");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver Oracle no encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con Oracle.");
            e.printStackTrace();
        }
        return conn;
    }
}
