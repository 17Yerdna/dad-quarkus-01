package pe.edu.upeu.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EscuelaRequest {

    @NotBlank(message = "El nombre de la escuela es obligatorio")
    @Size(max = 20)
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
