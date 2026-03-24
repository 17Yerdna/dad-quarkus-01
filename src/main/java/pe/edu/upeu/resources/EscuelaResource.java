package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import pe.edu.upeu.dtos.EscuelaRequest;
import pe.edu.upeu.dtos.EscuelaResponse;
import pe.edu.upeu.services.EscuelaService;

import java.net.URI;
import java.util.List;

@Path("/api/escuelas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Escuelas", description = "Operaciones CRUD para Escuelas")
public class EscuelaResource {

    private final EscuelaService escuelaService;

    public EscuelaResource(EscuelaService escuelaService) {
        this.escuelaService = escuelaService;
    }

    @GET
    public List<EscuelaResponse> listar() {
        return escuelaService.findAll();
    }

    @GET
    @Path("/{id}")
    public EscuelaResponse obtenerPorId(@PathParam("id") Long id) {
        return escuelaService.findById(id);
    }

    @POST
    public Response registrar(@Valid EscuelaRequest request) {
        EscuelaResponse response = escuelaService.save(request);
        return Response.created(URI.create("/api/escuelas/" + response.getId()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    public EscuelaResponse actualizar(@PathParam("id") Long id,
                                      @Valid EscuelaRequest request) {
        return escuelaService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        escuelaService.delete(id);
        return Response.noContent().build();
    }
}
