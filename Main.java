package EjercicioFarmacia;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Farmacia farmacia = new Farmacia();
        boolean salir = false;
        while (!salir) {
            System.out.println("=====================================");
            System.out.println("         SISTEMA DE FARMACIA");
            System.out.println("=====================================");
            System.out.println("1) Agregar Servicio al catálogo");
            System.out.println("2) Agregar Cliente a la cola");
            System.out.println("3) Atender siguiente Cliente");
            System.out.println("4) Mostrar catálogo completo");
            System.out.println("5) Mostrar cola de clientes");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opción: ");
            String op = sc.nextLine();
            switch (op) {
                case "1":
                    agregarServicio(sc, farmacia);
                    break;
                case "2":
                    agregarCliente(sc, farmacia);
                    break;
                case "3":
                    farmacia.atenderCliente();
                    break;
                case "4":
                    farmacia.imprimirCatalogo();
                    break;
                case "5":
                    farmacia.imprimirCola();
                    break;
                case "6":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void agregarServicio(Scanner sc, Farmacia farmacia) {
        System.out.println("1) Tratamiento");
        System.out.println("2) Medicamento");
        System.out.print("Seleccione el tipo de servicio: ");
        String tipo = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = Double.parseDouble(sc.nextLine());
        if (tipo.equals("1")) {
            Tratamiento t = new Tratamiento(0, nombre, precio);
            farmacia.agregarServicio(t);
            System.out.println("Tratamiento agregado.");
        } else if (tipo.equals("2")) {
            System.out.print("Indicación: ");
            String indicacion = sc.nextLine();
            System.out.print("Cantidad en inventario: ");
            int cantidad = Integer.parseInt(sc.nextLine());
            Medicamento m = new Medicamento(0, nombre, precio, indicacion, cantidad);
            farmacia.agregarServicio(m);
            System.out.println("Medicamento agregado.");
        } else {
            System.out.println("Tipo inválido.");
        }
    }

    private static void agregarCliente(Scanner sc, Farmacia farmacia) {
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();
        System.out.print("Cédula: ");
        String cedula = sc.nextLine();
        if (farmacia.existeClienteEnCola(cedula)) {
            System.out.println("Ya existe un cliente en cola con esa cédula.");
            return;
        }
        System.out.print("¿Es preferencial? (S/N): ");
        boolean preferencial = sc.nextLine().trim().equalsIgnoreCase("S");
        Cliente cliente = new Cliente(nombre, cedula, preferencial);
        boolean seguir = true;
        while (seguir) {
            System.out.println("Catálogo de Tratamientos:");
            farmacia.imprimirCatalogoPorTipo("Tratamiento");
            System.out.println("Catálogo de Medicamentos:");
            farmacia.imprimirCatalogoPorTipo("Medicamento");
            System.out.print("Digite el ID del servicio a agregar (o 0 para terminar): ");
            int id = Integer.parseInt(sc.nextLine());
            if (id == 0) {
                seguir = false;
            } else {
                Servicio s = farmacia.buscarServicio(id);
                if (s == null) {
                    System.out.println("Servicio no encontrado.");
                } else {
                    if (s instanceof Medicamento) {
                        Medicamento med = (Medicamento) s;
                        System.out.print("Cantidad requerida: ");
                        int cant = Integer.parseInt(sc.nextLine());
                        if (cant <= 0) {
                            System.out.println("Cantidad inválida.");
                        } else if (med.getCantidad() < cant) {
                            System.out.println("No hay suficiente inventario. Disponible: " + med.getCantidad());
                        } else {
                            cliente.agregarAlCarrito(s, cant);
                            med.disminuirCantidad(cant);
                            System.out.println("Medicamento agregado al carrito.");
                        }
                    } else {
                        cliente.agregarAlCarrito(s, 1);
                        System.out.println("Tratamiento agregado al carrito.");
                    }
                }
            }
        }
        farmacia.agregarCliente(cliente);
        System.out.println("Cliente agregado a la cola.");
    }
}
