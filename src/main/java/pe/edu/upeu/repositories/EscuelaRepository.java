package pe.edu.upeu.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.EscuelaEntity;

@ApplicationScoped
public class EscuelaRepository implements PanacheRepository<EscuelaEntity> {
}
