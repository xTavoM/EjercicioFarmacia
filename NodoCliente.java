package EjercicioFarmacia;

public class NodoCliente {
    Cliente cliente;
    NodoCliente sig;

    public NodoCliente(Cliente cliente) {
        this.cliente = cliente;
        this.sig = null;
    }
}
