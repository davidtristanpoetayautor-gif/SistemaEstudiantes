/**
 * Clase derivada de Estudiante.
 * Representa a un estudiante que cursa sus materias en línea.
 */
public class EstudianteEnLinea extends Estudiante {

    private String plataforma;
    private int horasConexion;

    public EstudianteEnLinea(String nombre, int edad, String carrera,
                             String plataforma, int horasConexion) {
        super(nombre, edad, carrera);
        this.plataforma = plataforma;
        this.horasConexion = horasConexion;
    }

    /**
     * Sobrescribe mostrarInfo y reutiliza el método de la clase base.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Modalidad: En línea");
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Horas de conexión: " + horasConexion);
        System.out.println("-------------------------------");
    }

    /**
     * Método exclusivo de la clase EstudianteEnLinea.
     */
    public void ingresarPlataforma() {
        System.out.println(nombre + " ingresó a la plataforma " + plataforma + ".");
    }

    @Override
    public void realizarActividad() {
        System.out.println(nombre + " está realizando una actividad virtual.");
    }
}
