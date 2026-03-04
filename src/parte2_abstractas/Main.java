package parte2_abstractas;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Mecanico> listaMecanicos = new ArrayList<>();

        listaMecanicos.add(new MecanicoAutomotriz("Carlos", 5));
        listaMecanicos.add(new MecanicoAviacion("Laura", 8));
        listaMecanicos.add(new MecanicoNaval("Andrés", 10));

        System.out.println("=== POLIMORFISMO CON CLASES ABSTRACTAS ===\n");

        for (Mecanico mecanico : listaMecanicos) {
            mecanico.mostrarInformacion();
            mecanico.repararVehiculo();
            System.out.println("------------------------------------");
        }
    }
}