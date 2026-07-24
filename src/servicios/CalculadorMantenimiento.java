/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

import interfaces.ICalculadorMantenimiento;
import modelo.Activo;

public class CalculadorMantenimiento implements ICalculadorMantenimiento {


    @Override
    public double calcular(Activo activo) {

        return activo.calcularMantenimiento();

    }

}
