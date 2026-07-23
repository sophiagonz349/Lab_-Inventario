package interfaces;

import java.util.List;
import modelo.Activo;

public interface IActivoDAO {
    void insertar(Activo activo);
    List<Activo> listar();
    void actualizar(Activo activo);
    void eliminar(int id);
}