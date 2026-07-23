package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLite {

    public static Connection conectar() {
        Connection con = null;
        try {
            String url = "jdbc:sqlite:labinventario.db";
            con = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println("Error en la conexión a la BD: " + e.getMessage());
        }
        return con;
    }
}