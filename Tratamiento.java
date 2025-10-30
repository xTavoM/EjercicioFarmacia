package EjercicioFarmacia;

public class Tratamiento extends Servicio {
    public Tratamiento(int id, String nombre, double precio) {
        super(id, nombre, precio);
    }

    @Override
    public String getTipo() {
        return "Tratamiento";
    }
}
