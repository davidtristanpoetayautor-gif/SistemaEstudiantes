/**
 * Clase principal para probar la herencia.
 */
public class Main {

    public static void main(String[] args) {

        // Se crean objetos de las clases derivadas.
        EstudiantePresencial estudiante1 = new EstudiantePresencial(
                "Juan Pérez",
                20,
                "Ingeniería en Sistemas",
                "Campus Monterrey",
                95
        );

        EstudianteEnLinea estudiante2 = new EstudianteEnLinea(
                "María López",
                22,
                "Administración",
                "Aula Virtual",
                18
        );

        System.out.println("===== ESTUDIANTE PRESENCIAL =====");
        estudiante1.mostrarInfo();
        estudiante1.registrarAsistencia();
        estudiante1.realizarActividad();

        System.out.println("\n===== ESTUDIANTE EN LÍNEA =====");
        estudiante2.mostrarInfo();
        estudiante2.ingresarPlataforma();
        estudiante2.realizarActividad();

        /*
         * Prueba de polimorfismo:
         * Una referencia de la clase base puede contener
         * objetos de sus clases derivadas.
         */
        System.out.println("\n===== PRUEBA DE HERENCIA Y POLIMORFISMO =====");

        Estudiante[] estudiantes = {estudiante1, estudiante2};

        for (Estudiante estudiante : estudiantes) {
            estudiante.realizarActividad();
        }
    }
}
