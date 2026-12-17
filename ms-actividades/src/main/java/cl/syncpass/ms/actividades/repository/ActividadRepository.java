package cl.syncpass.ms.actividades.repository;

import cl.syncpass.ms.actividades.model.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByEliminadoFalseOrderByFechaHoraAsc();
    Optional<Actividad> findByIdAndEliminadoFalse(Long id);
    List<Actividad> findByProyecto_IdAndEliminadoFalseOrderByFechaHoraAsc(Long proyectoId);
    List<Actividad> findByUpdatedAtGreaterThanOrderByIdAsc(Long desde);
}
