package servicios;

import interfaces.IActivoDAO;
import java.util.List;
import modelo.Activo;

public class ServicioActivo {

    private final IActivoDAO dao;

 
    public ServicioActivo(IActivoDAO dao) {
        this.dao = dao;
    }

    public void registrarActivo(Activo activo) {
        dao.insertar(activo);
    }

    public List<Activo> obtenerActivos() {
        return dao.listar();
    }

    public void actualizarActivo(Activo activo) {
        dao.actualizar(activo);
    }

    public void eliminarActivo(int id) {
        dao.eliminar(id);
    }
}