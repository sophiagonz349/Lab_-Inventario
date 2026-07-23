package persistencia;

import interfaces.IMantenimientoDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Mantenimiento;

public class MantenimientoDAO implements IMantenimientoDAO {

    @Override
    public void insertar(Mantenimiento mantenimiento) {
        String sql = "INSERT INTO mantenimiento(activoId, fecha, descripcion, costo) VALUES(?,?,?,?)";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, mantenimiento.getActivoId());
            ps.setString(2, mantenimiento.getFecha());
            ps.setString(3, mantenimiento.getDescripcion());
            ps.setDouble(4, mantenimiento.getCosto());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al insertar mantenimiento: " + e.getMessage());
        }
    }

    @Override
    public List<Mantenimiento> listar() {
        List<Mantenimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimiento";

        try (Connection con = ConexionSQLite.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Mantenimiento mantenimiento = new Mantenimiento(
                        rs.getInt("id"),
                        rs.getInt("activoId"),
                        rs.getString("fecha"),
                        rs.getString("descripcion"),
                        rs.getDouble("costo")
                );
                lista.add(mantenimiento);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar mantenimientos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public void actualizar(Mantenimiento mantenimiento) {
        String sql = "UPDATE mantenimiento SET fecha=?, descripcion=?, costo=? WHERE id=?";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mantenimiento.getFecha());
            ps.setString(2, mantenimiento.getDescripcion());
            ps.setDouble(3, mantenimiento.getCosto());
            ps.setInt(4, mantenimiento.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar mantenimiento: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM mantenimiento WHERE id=?";

        try (Connection con = ConexionSQLite.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar mantenimiento: " + e.getMessage());
        }
    }
}