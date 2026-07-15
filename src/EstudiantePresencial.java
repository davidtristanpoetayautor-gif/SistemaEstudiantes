/**
 * Clase derivada de Estudiante.
 * Representa a un estudiante que asiste físicamente al plantel.
 */
public class EstudiantePresencial extends Estudiante {

    private String campus;
    private int porcentajeAsistencia;

    /**
     * super llama al constructor de la clase base Estudiante.
     */
    public EstudiantePresencial(String nombre, int edad, String carrera,
                                String campus, int porcentajeAsistencia) {
        super(nombre, edad, carrera);
        this.campus = campus;
        this.porcentajeAsistencia = porcentajeAsistencia;
    }

    /**
     * Sobrescribe el método heredado para agregar datos propios.
     */
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Modalidad: Presencial");
        System.out.println("Campus: " + campus);
        System.out.println("Asistencia: " + porcentajeAsistencia + "%");
        System.out.println("-------------------------------");
    }

    /**
     * Método exclusivo de la clase EstudiantePresencial.
     */
    public void registrarAsistencia() {
        System.out.println(nombre + " registró su asistencia en el campus " + campus + ".");
    }

    /**
     * Sobrescritura de un comportamiento de la clase base.
     */
    @Override
    public void realizarActividad() {
        System.out.println(nombre + " está trabajando en el salón de clases.");
    }
}
