package cl.syncpass.ms.actividades.repository;

import cl.syncpass.ms.actividades.model.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {
    List<Asignacion> findByActividad_IdAndEliminadoFalseOrderByVoluntarioNombreAsc(Long actividadId);
    Optional<Asignacion> findByActividad_IdAndVoluntarioId(Long actividadId, Long voluntarioId);
    List<Asignacion> findByUpdatedAtGreaterThanOrderByIdAsc(Long desde);
}
