package EjercicioFarmacia;

public class NodoCarrito {
    Servicio servicio;
    int cantidad;
    NodoCarrito sig;

    public NodoCarrito(Servicio servicio, int cantidad) {
        this.servicio = servicio;
        this.cantidad = cantidad;
        this.sig = null;
    }
}
