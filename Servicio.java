package EjercicioFarmacia;

public abstract class Servicio {
    private int id;
    private String nombre;
    private double precio;

    public Servicio(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "[" + id + "] " + getTipo() + " - " + nombre + " - ₡" + precio;
    }
}

