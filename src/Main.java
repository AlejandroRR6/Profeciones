import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Mecanico> listaMecanicos = new ArrayList<>();

        listaMecanicos.add(new MecanicoAutomotriz());
        listaMecanicos.add(new MecanicoAviacion());
        listaMecanicos.add(new MecanicoNaval());

        System.out.println("=== DEMOSTRACIÓN DE POLIMORFISMO ===\n");

        for (Mecanico mecanico : listaMecanicos) {
            mecanico.repararVehiculo();
        }
    }
}