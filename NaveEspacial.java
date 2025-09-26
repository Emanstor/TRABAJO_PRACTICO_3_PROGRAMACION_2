package tp3;

/**
 * Clase que representa una nave espacial
 */
public class NaveEspacial {
    // Atributos
    private String nombre;
    private double combustible; // cantidad de combustible disponible
    private final double maxCombustible = 100; // límite máximo de combustible

    // Constructor
    public NaveEspacial(String nombre, double combustibleInicial) {
        this.nombre = nombre;
        if(combustibleInicial > maxCombustible) {
            this.combustible = maxCombustible;
        } else {
            this.combustible = combustibleInicial;
        }
    }

    // Método para despegar (requiere mínimo 10 unidades de combustible)
    public void despegar() {
        if(combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para despegar.");
        }
    }

    // Método para avanzar cierta distancia (consume 5 unidades por km)
    public void avanzar(double distancia) {
        double consumo = distancia * 5;
        if(consumo <= combustible) {
            combustible -= consumo;
            System.out.println(nombre + " avanzó " + distancia + " km. Combustible restante: " + combustible);
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para avanzar " + distancia + " km.");
        }
    }

    // Método para recargar combustible (no supera el máximo)
    public void recargarCombustible(double cantidad) {
        if(combustible + cantidad > maxCombustible) {
            combustible = maxCombustible;
        } else {
            combustible += cantidad;
        }
        System.out.println(nombre + " recargó combustible. Nivel actual: " + combustible);
    }

    // Método para mostrar estado
    public void mostrarEstado() {
        System.out.println("Nave: " + nombre);
        System.out.println("Combustible: " + combustible);
        System.out.println("------------------------");
    }
}

