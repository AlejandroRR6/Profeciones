package parte2_abstractas;

public class MecanicoAutomotriz extends Mecanico {

    public MecanicoAutomotriz(String nombre, int añosExperiencia) {
        super(nombre, añosExperiencia); // Llamada al constructor de la clase abstracta
    }

    @Override
    public void repararVehiculo() {
        System.out.println("El mecánico automotriz está reparando el motor, alineando la dirección y cambiando el sistema de frenos de un automóvil.");
    }
}