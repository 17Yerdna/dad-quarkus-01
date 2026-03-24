package pe.edu.upeu.errors;

public class EscuelaNotFoundException extends RuntimeException {

    public EscuelaNotFoundException(Long id) {
        super("Escuela no encontrada con id: " + id);
    }
}
