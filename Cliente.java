package EjercicioFarmacia;

public class Cliente {
    private String nombreCompleto;
    private String cedula;
    private boolean preferencial;
    private NodoCarrito carrito;

    public Cliente(String nombreCompleto, String cedula, boolean preferencial) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.preferencial = preferencial;
        this.carrito = null;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public boolean isPreferencial() {
        return preferencial;
    }

    public NodoCarrito getCarrito() {
        return carrito;
    }

    public void agregarAlCarrito(Servicio servicio, int cantidad) {
        NodoCarrito nuevo = new NodoCarrito(servicio, cantidad);
        if (carrito == null) {
            carrito = nuevo;
        } else {
            NodoCarrito aux = carrito;
            while (aux.sig != null) {
                aux = aux.sig;
            }
            aux.sig = nuevo;
        }
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + cedula + ") " + (preferencial ? "[PREFERENCIAL]" : "");
    }
}
