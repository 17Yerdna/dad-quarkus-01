package pe.edu.upeu.mappers;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;

@ApplicationScoped
public class AlumnoMapper {

    public AlumnoResponse toResponse(AlumnoEntity entity) {
        AlumnoResponse response = new AlumnoResponse();
        response.setIdAlumno(entity.getIdAlumno());
        response.setDni(entity.getDni());
        response.setApellidos(entity.getApellidos());
        response.setNombres(entity.getNombres());
        response.setFechaNac(entity.getFechaNac());
        response.setDireccion(entity.getDireccion());
        response.setTelefono(entity.getTelefono());
        response.setCorreo(entity.getCorreo());
        return response;
    }

    public void updateEntity(AlumnoEntity entity, AlumnoRequest request) {
        entity.setDni(request.getDni());
        entity.setApellidos(request.getApellidos());
        entity.setNombres(request.getNombres());
        entity.setFechaNac(request.getFechaNac());
        entity.setDireccion(request.getDireccion());
        entity.setTelefono(request.getTelefono());
        entity.setCorreo(request.getCorreo());
    }
}
