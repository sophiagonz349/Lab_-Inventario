package persistencia;

import interfaces.IActivoDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Activo;
import modelo.Hardware;
import modelo.Licencia;
import modelo.Periferico;

public class ActivoDAO implements IActivoDAO {

    @Override
    public void insertar(Activo activo) {
        String sql = "INSERT INTO activos(nombre, marca, tipo, valor) VALUES(?,?,?,?)";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, activo.getNombre());
            ps.setString(2, activo.getMarca());
            ps.setString(3, activo.getClass().getSimpleName());
            ps.setDouble(4, activo.getValor());

            ps.executeUpdate();
            System.out.println("Activo registrado en la base de datos.");

        } catch (SQLException e) {
            System.out.println("Error al insertar activo: " + e.getMessage());
        }
    }

    @Override
    public List<Activo> listar() {
        List<Activo> lista = new ArrayList<>();
        String sql = "SELECT * FROM activos";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String marca = rs.getString("marca");
                String tipo = rs.getString("tipo");
                double valor = rs.getDouble("valor");

                Activo activo = switch (tipo) {
                    case "Periferico" -> new Periferico(id, nombre, marca, valor);
                    case "Licencia" -> new Licencia(id, nombre, marca, valor);
                    default -> new Hardware(id, nombre, marca, valor);
                };

                lista.add(activo);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar activos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public void actualizar(Activo activo) {
        String sql = "UPDATE activos SET nombre=?, marca=?, tipo=?, valor=? WHERE id=?";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, activo.getNombre());
            ps.setString(2, activo.getMarca());
            ps.setString(3, activo.getClass().getSimpleName());
            ps.setDouble(4, activo.getValor());
            ps.setInt(5, activo.getId());

            ps.executeUpdate();
            System.out.println("Activo actualizado en la base de datos.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar activo: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM activos WHERE id=?";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Activo eliminado de la base de datos.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar activo: " + e.getMessage());
        }
    }
}