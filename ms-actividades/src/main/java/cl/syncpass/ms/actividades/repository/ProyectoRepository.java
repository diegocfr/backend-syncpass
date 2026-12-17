package cl.syncpass.ms.actividades.repository;

import cl.syncpass.ms.actividades.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    List<Proyecto> findByEliminadoFalseOrderByIdAsc();
    Optional<Proyecto> findByIdAndEliminadoFalse(Long id);
    List<Proyecto> findByUpdatedAtGreaterThanOrderByIdAsc(Long desde);
}
