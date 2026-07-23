package controlador;

import java.util.List;
import modelo.Activo;
import servicios.ServicioActivo;

public class ActivoController {

    private final ServicioActivo servicio;

    public ActivoController(ServicioActivo servicio) {
        this.servicio = servicio;
    }

    public void registrarActivo(Activo activo) {
        servicio.registrarActivo(activo);
    }

    public List<Activo> listarActivos() {
        return servicio.obtenerActivos();
    }

    public void actualizarActivo(Activo activo) {
        servicio.actualizarActivo(activo);
    }

    public void eliminarActivo(int id) {
        servicio.eliminarActivo(id);
    }
}