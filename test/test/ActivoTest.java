package test;

import modelo.Hardware;
import modelo.Licencia;
import modelo.Periferico;
import org.junit.Test;
import static org.junit.Assert.*;

public class ActivoTest {

    @Test
    public void probarCalculoMantenimientoHardware() {
        Hardware hardware = new Hardware(1, "Laptop Dell", "Dell", 1000.0);
        double resultado = hardware.calcularMantenimiento();
        assertEquals(100.0, resultado, 0.01);
    }

    @Test
    public void probarPolimorfismoActivo() {
        Licencia licencia = new Licencia(2, "Windows", "Microsoft", 500.0);
        double resultado = licencia.calcularMantenimiento();
        assertEquals(75.0, resultado, 0.01);
    }

    @Test
    public void probarPeriferico() {
        Periferico periferico = new Periferico(3, "Mouse", "Logitech", 50.0);
        assertEquals(50.0, periferico.getValor(), 0.01);
        assertEquals(2.5, periferico.calcularMantenimiento(), 0.01);
    }
}