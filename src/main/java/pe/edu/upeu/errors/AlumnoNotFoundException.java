package pe.edu.upeu.errors;

public class AlumnoNotFoundException extends RuntimeException {

    public AlumnoNotFoundException(Long id) {
        super("Alumno no encontrado con id: " + id);
    }
}
