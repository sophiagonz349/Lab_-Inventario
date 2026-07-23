package modelo;

public class Mantenimiento {

    private int id;
    private int activoId;
    private String fecha;
    private String descripcion;
    private double costo;

    public Mantenimiento(int id, int activoId, String fecha, String descripcion, double costo) {
        this.id = id;
        this.activoId = activoId;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.costo = costo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getActivoId() { return activoId; }
    public void setActivoId(int activoId) { this.activoId = activoId; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }
}