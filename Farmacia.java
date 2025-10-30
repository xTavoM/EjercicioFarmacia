package EjercicioFarmacia;

import java.util.Random;

public class Farmacia {
    private NodoServicioBST raiz;
    private NodoCliente frenteCola;
    private NodoCliente finalCola;
    private Random random;

    public Farmacia() {
        this.raiz = null;
        this.frenteCola = null;
        this.finalCola = null;
        this.random = new Random();
    }

    public void agregarServicio(Servicio servicio) {
        int id = generarIdUnico();
        servicio.setId(id);
        raiz = insertarBST(raiz, servicio);
    }

    private int generarIdUnico() {
        int intentos = 0;
        while (intentos < 150) {
            int id = random.nextInt(100) + 1;
            if (buscarServicio(id) == null) {
                return id;
            }
            intentos++;
        }
        throw new RuntimeException("No hay IDs disponibles.");
    }

    private NodoServicioBST insertarBST(NodoServicioBST nodo, Servicio servicio) {
        if (nodo == null) {
            return new NodoServicioBST(servicio);
        }
        if (servicio.getId() < nodo.servicio.getId()) {
            nodo.izq = insertarBST(nodo.izq, servicio);
        } else if (servicio.getId() > nodo.servicio.getId()) {
            nodo.der = insertarBST(nodo.der, servicio);
        }
        return nodo;
    }

    public Servicio buscarServicio(int id) {
        NodoServicioBST actual = raiz;
        while (actual != null) {
            if (id == actual.servicio.getId()) {
                return actual.servicio;
            } else if (id < actual.servicio.getId()) {
                actual = actual.izq;
            } else {
                actual = actual.der;
            }
        }
        return null;
    }

    public void imprimirCatalogo() {
        if (raiz == null) {
            System.out.println("Catálogo vacío.");
        } else {
            imprimirEnOrden(raiz);
        }
    }

    public void imprimirCatalogoPorTipo(String tipo) {
        imprimirEnOrdenPorTipo(raiz, tipo);
    }

    private void imprimirEnOrden(NodoServicioBST nodo) {
        if (nodo != null) {
            imprimirEnOrden(nodo.izq);
            System.out.println(nodo.servicio);
            imprimirEnOrden(nodo.der);
        }
    }

    private void imprimirEnOrdenPorTipo(NodoServicioBST nodo, String tipo) {
        if (nodo != null) {
            imprimirEnOrdenPorTipo(nodo.izq, tipo);
            if (tipo.equals("Tratamiento") && nodo.servicio instanceof Tratamiento) {
                System.out.println(nodo.servicio);
            } else if (tipo.equals("Medicamento") && nodo.servicio instanceof Medicamento) {
                System.out.println(nodo.servicio);
            }
            imprimirEnOrdenPorTipo(nodo.der, tipo);
        }
    }

    public void agregarCliente(Cliente cliente) {
        NodoCliente nuevo = new NodoCliente(cliente);
        if (frenteCola == null) {
            frenteCola = nuevo;
            finalCola = nuevo;
        } else {
            finalCola.sig = nuevo;
            finalCola = nuevo;
        }
    }

    public boolean existeClienteEnCola(String cedula) {
        NodoCliente aux = frenteCola;
        while (aux != null) {
            if (aux.cliente.getCedula().equals(cedula)) {
                return true;
            }
            aux = aux.sig;
        }
        return false;
    }

    public void atenderCliente() {
        if (frenteCola == null) {
            System.out.println("No hay clientes en la cola.");
            return;
        }
        NodoCliente nodoAtender = obtenerClientePreferencial();
        if (nodoAtender == null) {
            nodoAtender = frenteCola;
            frenteCola = frenteCola.sig;
            if (frenteCola == null) {
                finalCola = null;
            }
        }
        Cliente c = nodoAtender.cliente;
        System.out.println("=====================================");
        System.out.println("Factura para: " + c.getNombreCompleto() + " | Cédula: " + c.getCedula());
        System.out.println("Preferencial: " + (c.isPreferencial() ? "Sí" : "No"));
        System.out.println("-------------------------------------");
        double total = 0;
        NodoCarrito aux = c.getCarrito();
        if (aux == null) {
            System.out.println("El cliente no tiene servicios en el carrito.");
        } else {
            while (aux != null) {
                Servicio s = aux.servicio;
                int cant = aux.cantidad;
                double subtotal = s.getPrecio() * cant;
                System.out.println("ID " + s.getId() + " - " + s.getNombre() + " x" + cant + " = " + subtotal);
                total += subtotal;
                aux = aux.sig;
            }
        }
        System.out.println("-------------------------------------");
        System.out.println("TOTAL: " + total);
        System.out.println("=====================================");
    }

    private NodoCliente obtenerClientePreferencial() {
        NodoCliente actual = frenteCola;
        NodoCliente anterior = null;
        NodoCliente anteriorPreferencial = null;
        NodoCliente preferencial = null;
        while (actual != null) {
            if (actual.cliente.isPreferencial()) {
                preferencial = actual;
                anteriorPreferencial = anterior;
                break;
            }
            anterior = actual;
            actual = actual.sig;
        }
        if (preferencial == null) {
            return null;
        }
        if (preferencial == frenteCola) {
            frenteCola = frenteCola.sig;
            if (frenteCola == null) {
                finalCola = null;
            }
        } else {
            anteriorPreferencial.sig = preferencial.sig;
            if (preferencial == finalCola) {
                finalCola = anteriorPreferencial;
            }
        }
        preferencial.sig = null;
        return preferencial;
    }

    public void imprimirCola() {
        if (frenteCola == null) {
            System.out.println("Cola vacía.");
            return;
        }
        NodoCliente aux = frenteCola;
        System.out.println("Clientes en cola:");
        while (aux != null) {
            System.out.println(aux.cliente);
            aux = aux.sig;
        }
    }
}
