package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.dtos.EscuelaResponse;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.entities.EscuelaEntity;
import pe.edu.upeu.errors.AlumnoNotFoundException;
import pe.edu.upeu.errors.EscuelaNotFoundException;
import pe.edu.upeu.mappers.AlumnoMapper;
import pe.edu.upeu.mappers.EscuelaMapper;
import pe.edu.upeu.repositories.AlumnoRepository;
import pe.edu.upeu.repositories.EscuelaRepository;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class AlumnoService {

    @Inject
    AlumnoRepository repository;

    @Inject
    EscuelaRepository escuelaRepository;

    @Inject
    AlumnoMapper mapper;

    @Inject
    EscuelaMapper escuelaMapper;

    public List<AlumnoResponse> findAll() {
        return repository.listAll().stream()
                .map(this::toResponseWithEscuela)
                .collect(Collectors.toList());
    }

    public AlumnoResponse findById(Long id) {
        AlumnoEntity entity = repository.findByIdOptional(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));
        return toResponseWithEscuela(entity);
    }

    @Transactional
    public AlumnoResponse save(AlumnoRequest request) {
        EscuelaEntity escuela = escuelaRepository.findByIdOptional(request.getEscuelaId())
                .orElseThrow(() -> new EscuelaNotFoundException(request.getEscuelaId()));

        AlumnoEntity entity = new AlumnoEntity();
        entity.setEscuela(escuela);
        mapper.updateEntity(entity, request);
        repository.persist(entity);
        return toResponseWithEscuela(entity);
    }

    @Transactional
    public AlumnoResponse update(Long id, AlumnoRequest request) {
        AlumnoEntity entity = repository.findByIdOptional(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        EscuelaEntity escuela = escuelaRepository.findByIdOptional(request.getEscuelaId())
                .orElseThrow(() -> new EscuelaNotFoundException(request.getEscuelaId()));

        entity.setEscuela(escuela);
        mapper.updateEntity(entity, request);
        repository.persist(entity);
        return toResponseWithEscuela(entity);
    }

    @Transactional
    public void delete(Long id) {
        AlumnoEntity entity = repository.findByIdOptional(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));
        repository.delete(entity);
    }

    private AlumnoResponse toResponseWithEscuela(AlumnoEntity entity) {
        AlumnoResponse response = mapper.toResponse(entity);
        if (entity.getEscuela() != null) {
            EscuelaResponse escuelaResponse = escuelaMapper.toResponse(entity.getEscuela());
            response.setEscuela(escuelaResponse);
        }
        return response;
    }
}
