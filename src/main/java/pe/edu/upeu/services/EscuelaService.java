package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.EscuelaRequest;
import pe.edu.upeu.dtos.EscuelaResponse;
import pe.edu.upeu.entities.EscuelaEntity;
import pe.edu.upeu.errors.EscuelaNotFoundException;
import pe.edu.upeu.mappers.EscuelaMapper;
import pe.edu.upeu.repositories.EscuelaRepository;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class EscuelaService {

    @Inject
    EscuelaRepository repository;

    @Inject
    EscuelaMapper mapper;

    public List<EscuelaResponse> findAll() {
        return repository.listAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public EscuelaResponse findById(Long id) {
        EscuelaEntity entity = repository.findByIdOptional(id)
                .orElseThrow(() -> new EscuelaNotFoundException(id));
        return mapper.toResponse(entity);
    }

    @Transactional
    public EscuelaResponse save(EscuelaRequest request) {
        EscuelaEntity entity = mapper.toEntity(request);
        repository.persist(entity);
        return mapper.toResponse(entity);
    }

    @Transactional
    public EscuelaResponse update(Long id, EscuelaRequest request) {
        EscuelaEntity entity = repository.findByIdOptional(id)
                .orElseThrow(() -> new EscuelaNotFoundException(id));
        mapper.updateEntity(entity, request);
        repository.persist(entity);
        return mapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        EscuelaEntity entity = repository.findByIdOptional(id)
                .orElseThrow(() -> new EscuelaNotFoundException(id));
        repository.delete(entity);
    }
}
