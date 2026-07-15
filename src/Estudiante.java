/**
 * Clase base que representa a un estudiante.
 * Sus atributos y métodos serán reutilizados por las clases derivadas.
 */
public class Estudiante {

    // protected permite que las subclases accedan a estos atributos.
    protected String nombre;
    protected int edad;
    protected String carrera;

    /**
     * Constructor de la clase base.
     */
    public Estudiante(String nombre, int edad, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    /**
     * Muestra la información general del estudiante.
     * Este método puede ser sobrescrito por las clases derivadas.
     */
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
    }

    /**
     * Método general que describe la actividad del estudiante.
     */
    public void realizarActividad() {
        System.out.println(nombre + " está realizando una actividad académica.");
    }
}
