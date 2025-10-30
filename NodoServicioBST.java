package EjercicioFarmacia;

public class NodoServicioBST {
    Servicio servicio;
    NodoServicioBST izq;
    NodoServicioBST der;

    public NodoServicioBST(Servicio servicio) {
        this.servicio = servicio;
        this.izq = null;
        this.der = null;
    }
}

