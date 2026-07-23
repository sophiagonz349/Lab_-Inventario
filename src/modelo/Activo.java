package modelo;

public abstract class Activo {

    protected int id;
    protected String nombre;
    protected String marca;
    protected double valor;

    public Activo(int id, String nombre, String marca, double valor) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.valor = valor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public abstract double calcularMantenimiento();
}