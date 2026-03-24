package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.services.AlumnoService;

import java.net.URI;
import java.util.List;

@Path("/api/alumnos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Alumnos", description = "Operaciones CRUD para Alumnos")
public class AlumnoResource {

    private final AlumnoService alumnoService;

    public AlumnoResource(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GET
    public List<AlumnoResponse> listar() {
        return alumnoService.findAll();
    }

    @GET
    @Path("/{id}")
    public AlumnoResponse obtenerPorId(@PathParam("id") Long id) {
        return alumnoService.findById(id);
    }

    @POST
    public Response registrar(@Valid AlumnoRequest request) {
        AlumnoResponse response = alumnoService.save(request);
        return Response.created(URI.create("/api/alumnos/" + response.getIdAlumno()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    public AlumnoResponse actualizar(@PathParam("id") Long id,
                                     @Valid AlumnoRequest request) {
        return alumnoService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        alumnoService.delete(id);
        return Response.noContent().build();
    }
}
