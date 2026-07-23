package interfaces;

import java.util.List;
import modelo.Mantenimiento;

public interface IMantenimientoDAO {
    void insertar(Mantenimiento mantenimiento);
    List<Mantenimiento> listar();
    void actualizar(Mantenimiento mantenimiento);
    void eliminar(int id);
}