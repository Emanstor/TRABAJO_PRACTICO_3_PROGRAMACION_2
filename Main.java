
package tp3;

/**
 *
 * @author Emanuel
 */
public class Main {
        public static void main(String[] args) {
        Estudiante e1 = new Estudiante();
        e1.nombre = "Juan";
        e1.apellido = "Pérez";
        e1.curso = "Programación II";
        e1.calificacion = 7.5;

        e1.mostrarInfo();

        e1.subirCalificacion(1.5);
        e1.mostrarInfo();

        e1.bajarCalificacion(2.0);
        e1.mostrarInfo();
        // ---------- EJERCICIO 2: MASCOTA ----------
        Mascota m = new Mascota();
        m.nombre = "Firulais";
        m.tipo = "Perro";
        m.edad = 3;
        m.mostrarInfo();

        m.cumplirAnios();   // ahora edad = 4
        m.mostrarInfo();

        m.cambiarNombre("Rocky");
        m.mostrarInfo();
                // EJERCICIO 3
        // CREAR un libro con año válido (usa el constructor)
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 1605);
        libro1.mostrarInfo(); // muestra los datos iniciales

        // INTENTAR modificar el año a un valor inválido (ej. futuro)
        // El setter controla la validación y NO cambiará el valor si es inválido.
        libro1.setAnioPublicacion(3000); // ejemplo de año inválido
        System.out.println("Después de intentar setear 3000 -> Año: " + libro1.getAnioPublicacion());

        // MODIFICAR el año a un valor válido y comprobar el cambio
        libro1.setAnioPublicacion(2001);
        System.out.println("Después de setear 2001 -> Año: " + libro1.getAnioPublicacion());

        // Mostrar con toString() (demuestra que toString está implementado)
        System.out.println(libro1);

        // Fin del ejemplo: con esto se demuestra encapsulamiento, getters y setters con validación.
        // EJERCICIO 4
        Gallina g1 = new Gallina(1, 2);
Gallina g2 = new Gallina(2, 3);

g1.mostrarEstado();
g1.ponerHuevo();
g1.envejecer();
g1.mostrarEstado();

g2.mostrarEstado();
g2.ponerHuevo();
g2.ponerHuevo();
g2.envejecer();
g2.mostrarEstado();

// EJERCICIO 5
NaveEspacial nave1 = new NaveEspacial("Apollo", 50);

nave1.mostrarEstado();
nave1.despegar();        // debería restar 10
nave1.avanzar(5);        // 5*5=25 consumo
nave1.mostrarEstado();
nave1.recargarCombustible(40); // recarga hasta 100
nave1.avanzar(15);       // intenta avanzar más de lo que permite, falla
nave1.mostrarEstado();
  }
}
