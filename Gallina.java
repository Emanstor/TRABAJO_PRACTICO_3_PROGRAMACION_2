package tp3;

/**
 * Clase que representa una Gallina en la granja digital
 */
public class Gallina {
    // Atributos
    private int idGallina;    // Identificador único de la gallina
    private int edad;         // Edad en años
    private int huevosPuestos; // Contador de huevos puestos

    // Constructor para inicializar la gallina con ID y edad inicial
    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0; // al crear la gallina, no ha puesto huevos aún
    }

    // Método para simular que la gallina pone un huevo
    public void ponerHuevo() {
        huevosPuestos++; // incrementa el contador
        System.out.println("Gallina " + idGallina + " puso un huevo. Total: " + huevosPuestos);
    }

    // Método para simular el envejecimiento de la gallina
    public void envejecer() {
        edad++; // suma un año
        System.out.println("Gallina " + idGallina + " ahora tiene " + edad + " años.");
    }

    // Método para mostrar el estado actual de la gallina
    public void mostrarEstado() {
        System.out.println("Gallina ID: " + idGallina);
        System.out.println("Edad: " + edad);
        System.out.println("Huevos puestos: " + huevosPuestos);
        System.out.println("--------------------------");
    }

    // Getters y setters opcionales si necesitamos acceder desde Main
    public int getEdad() { return edad; }
    public int getHuevosPuestos() { return huevosPuestos; }
}
