package parte2_abstractas;

public abstract class Mecanico {

    protected String nombre;
    protected int añosExperiencia;

    // Constructor
    public Mecanico(String nombre, int añosExperiencia) {
        this.nombre = nombre;
        this.añosExperiencia = añosExperiencia;
    }

    // Método concreto compartido
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Años de experiencia: " + añosExperiencia);
    }

    // Método abstracto (obligatorio implementar en las subclases)
    public abstract void repararVehiculo();
}