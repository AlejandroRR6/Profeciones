package parte2_abstractas;

public class MecanicoAviacion extends Mecanico {

    public MecanicoAviacion(String nombre, int añosExperiencia) {
        super(nombre, añosExperiencia);
    }

    @Override
    public void repararVehiculo() {
        System.out.println("El mecánico de aviación está inspeccionando las turbinas, revisando el sistema hidráulico y asegurando el correcto funcionamiento del avión.");
    }
}