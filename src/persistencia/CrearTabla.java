package persistencia;

import java.sql.Connection;
import java.sql.Statement;

public class CrearTabla {

    public static void crearTabla() {
        String sqlActivos = """
            CREATE TABLE IF NOT EXISTS activos(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                marca TEXT NOT NULL,
                tipo TEXT NOT NULL,
                valor REAL NOT NULL
            );
            """;

        String sqlMantenimiento = """
            CREATE TABLE IF NOT EXISTS mantenimiento(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                activoId INTEGER NOT NULL,
                fecha TEXT NOT NULL,
                descripcion TEXT NOT NULL,
                costo REAL NOT NULL,
                FOREIGN KEY(activoId) REFERENCES activos(id)
            );
            """;

        try (Connection con = ConexionSQLite.conectar();
             Statement stmt = con.createStatement()) {

            stmt.execute(sqlActivos);
            stmt.execute(sqlMantenimiento);
            System.out.println("Tablas de la base de datos verificadas/creadas correctamente.");

        } catch (Exception e) {
            System.out.println("Error creando tablas: " + e.getMessage());
        }
    }
}