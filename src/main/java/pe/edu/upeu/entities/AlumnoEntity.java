package pe.edu.upeu.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "ALUMNO")
public class AlumnoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDALUMNO")
    private Long idAlumno;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ESCUELA_ID")
    private EscuelaEntity escuela;

    @NotBlank(message = "El DNI no puede estar vacío")
    @Size(min = 8, max = 8, message = "El DNI debe tener 8 caracteres")
    @Column(name = "DNI", length = 8, nullable = false)
    private String dni;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 40)
    @Column(name = "APELLIDOS", length = 40, nullable = false)
    private String apellidos;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 40)
    @Column(name = "NOMBRES", length = 40, nullable = false)
    private String nombres;

    @Column(name = "FECHA_NAC")
    private LocalDate fechaNac;

    @Size(max = 100)
    @Column(name = "DIRECCION", length = 100)
    private String direccion;

    @Size(max = 9)
    @Column(name = "TELEFONO", length = 9)
    private String telefono;

    @Email(message = "Debe ser un correo válido")
    @Size(max = 40)
    @Column(name = "CORREO", length = 40)
    private String correo;

    public AlumnoEntity() {
    }

    public Long getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(Long idAlumno) {
        this.idAlumno = idAlumno;
    }

    public EscuelaEntity getEscuela() {
        return escuela;
    }

    public void setEscuela(EscuelaEntity escuela) {
        this.escuela = escuela;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
