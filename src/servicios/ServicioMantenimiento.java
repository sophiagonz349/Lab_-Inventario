/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

import interfaces.IMantenimientoDAO;
import java.util.List;
import modelo.Mantenimiento;

public class ServicioMantenimiento {

    private final IMantenimientoDAO dao;

    
    public ServicioMantenimiento(IMantenimientoDAO dao) {
        this.dao = dao;
    }

    public void registrarMantenimiento(Mantenimiento mantenimiento) {
        dao.insertar(mantenimiento);
    }

    public List<Mantenimiento> obtenerMantenimientos() {
        return dao.listar();
    }

    public void actualizarMantenimiento(Mantenimiento mantenimiento) {
        dao.actualizar(mantenimiento);
    }

    public void eliminarMantenimiento(int id) {
        dao.eliminar(id);
    }
}