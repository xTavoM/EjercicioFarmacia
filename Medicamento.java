package EjercicioFarmacia;

public class Medicamento extends Servicio {
    private String indicacion;
    private int cantidad;

    public Medicamento(int id, String nombre, double precio, String indicacion, int cantidad) {
        super(id, nombre, precio);
        this.indicacion = indicacion;
        this.cantidad = cantidad;
    }

    public String getIndicacion() {
        return indicacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void disminuirCantidad(int cant) {
        this.cantidad -= cant;
        if (this.cantidad < 0) {
            this.cantidad = 0;
        }
    }

    @Override
    public String getTipo() {
        return "Medicamento";
    }

    @Override
    public String toString() {
        return "[" + getId() + "] " + getTipo() + " - " + getNombre() + " - ₡" + getPrecio() + " - Indicación: " + indicacion + " - Stock: " + cantidad;
    }
}
