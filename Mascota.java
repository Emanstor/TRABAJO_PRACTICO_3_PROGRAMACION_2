package tp3;

/**
 *
 * @author Emanuel
 */
// Clase que representa una mascota
public class Mascota {
    // Atributos
    String nombre;
    String tipo;   // ejemplo: perro, gato
    int edad;

    // Método para mostrar la info de la mascota
    void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Edad: " + edad + " años");
        System.out.println("----------------------");
    }

    // Método para cumplir años
    void cumplirAnios() {
        edad++; // suma 1 año
    }

    // Método para cambiar el nombre
    void cambiarNombre(String nuevoNombre) {
        nombre = nuevoNombre;
    }
}

