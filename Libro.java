package tp3;

import java.time.LocalDate; // para obtener el año actual

// Clase que modela un libro. Aquí aplicamos ENCAPSULAMIENTO:
// los atributos son privados y sólo se accede a ellos mediante métodos públicos (getters/setters).
public class Libro {

    // atributos privados: nadie fuera de esta clase puede accederlos directamente
    private String titulo;
    private String autor;
    private int anioPublicacion;

    // CONSTRUCTOR: se usa para crear un objeto Libro con valores iniciales.
    // Observación importante: usamos setAnioPublicacion(...) para validar el año al crear el objeto.
    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;            // asignación directa porque no necesita validación
        this.autor = autor;              // asignación directa
        setAnioPublicacion(anioPublicacion); // usar el setter para garantizar la validación
    }

    // GETTERS: métodos públicos para LEER (acceder) los atributos privados.
    // Se llaman "getX" por convención. No modifican el estado.
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    // SETTER con VALIDACIÓN: método público para MODIFICAR el atributo 'anioPublicacion'.
    // Aquí controlamos que el año sea razonable (no anterior a 1451 y no mayor al año actual).
    // Si el valor es inválido, NO cambiamos el atributo y avisamos por pantalla.
    public void setAnioPublicacion(int anioPublicacion) {
        int actual = LocalDate.now().getYear(); // año actual del sistema
        // regla de validación:
        // - mayor que 1450 (evita años ridículos anteriores a la imprenta)
        // - menor o igual al año actual (no permitimos años futuros)
        if (anioPublicacion > 1450 && anioPublicacion <= actual) {
            this.anioPublicacion = anioPublicacion; // asignación segura
        } else {
            // Mensaje informativo: no arrojamos excepción en este ejemplo didáctico,
            // solo evitamos la asignación y notificamos al usuario/docente.
            System.out.println("Año inválido (" + anioPublicacion + "). No se actualizó. Debe estar entre 1451 y " + actual + ".");
        }
    }

    // Método auxiliar para mostrar la información del libro por pantalla.
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicación: " + anioPublicacion);
        System.out.println("---------------------------");
    }

    // Sobrescribimos toString() para que imprimir el objeto sea legible:
    // System.out.println(libro) mostrará una línea con los datos principales.
    @Override
    public String toString() {
        return titulo + " - " + autor + " - " + anioPublicacion;
    }
}
