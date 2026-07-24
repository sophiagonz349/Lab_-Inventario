/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labinventario;


import controlador.ActivoController;
import controlador.Menu;
import persistencia.ActivoDAO;
import persistencia.CrearTabla;
import servicios.ServicioActivo;


public class LabInventario {


    public static void main(String[] args) {


        CrearTabla.crearTabla();


        ActivoDAO activoDAO = new ActivoDAO();

        ServicioActivo servicioActivo =
                new ServicioActivo(activoDAO);


        ActivoController controller =
                new ActivoController(servicioActivo);


     
        Menu menu =
                new Menu(controller);


        menu.iniciar();

    }

}