package parte2_abstractas;

public class MecanicoNaval extends Mecanico {

    public MecanicoNaval(String nombre, int añosExperiencia) {
        super(nombre, añosExperiencia);
    }

    @Override
    public void repararVehiculo() {
        System.out.println("El mecánico naval está realizando mantenimiento al sistema de propulsión, revisando el casco y optimizando el rendimiento del barco.");
    }
}