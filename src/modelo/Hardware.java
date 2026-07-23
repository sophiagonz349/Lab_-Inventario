package modelo;

public class Hardware extends Activo {

    public Hardware(int id, String nombre, String marca, double valor) {
        super(id, nombre, marca, valor);
    }

    @Override
    public double calcularMantenimiento() {
        return valor * 0.10; // 10%
    }
}