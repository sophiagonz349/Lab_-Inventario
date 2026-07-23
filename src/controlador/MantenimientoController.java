package controlador;

import java.util.List;
import modelo.Mantenimiento;
import servicios.ServicioMantenimiento;

public class MantenimientoController {

    private final ServicioMantenimiento servicio;

    public MantenimientoController(ServicioMantenimiento servicio) {
        this.servicio = servicio;
    }

    public void registrar(Mantenimiento mantenimiento) {
        servicio.registrarMantenimiento(mantenimiento);
    }

    public List<Mantenimiento> listar() {
        return servicio.obtenerMantenimientos();
    }
}