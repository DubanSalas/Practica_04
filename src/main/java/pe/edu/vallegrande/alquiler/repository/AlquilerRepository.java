package pe.edu.vallegrande.alquiler.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.alquiler.model.Alquiler;

@Repository
public interface AlquilerRepository extends ReactiveCrudRepository<Alquiler, Long> {
}
