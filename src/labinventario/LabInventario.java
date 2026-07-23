/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labinventario;

import controlador.Menu;
import persistencia.CrearTabla;

public class LabInventario {

    public static void main(String[] args) {
       
        CrearTabla.crearTabla();

        Menu menu = new Menu();
        menu.iniciar();
    }
}