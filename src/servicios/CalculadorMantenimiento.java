/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

import modelo.Activo;

public class CalculadorMantenimiento {

    public double calcular(Activo activo) {
        return activo.calcularMantenimiento();
    }
}