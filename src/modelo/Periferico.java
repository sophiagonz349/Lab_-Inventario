/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Periferico extends Activo {

    public Periferico(int id, String nombre, String marca, double valor) {
        super(id, nombre, marca, valor);
    }

    @Override
    public double calcularMantenimiento() {
        return valor * 0.05; // 5%
    }
}