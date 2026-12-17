package cl.syncpass.ms.sincronizacion.repository;

import cl.syncpass.ms.sincronizacion.model.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AsistenciaRepository extends JpaRepository<Asistencia, String> {
    Optional<Asistencia> findByActividadIdAndCodigoParticipante(Long actividadId, String codigoParticipante);
    List<Asistencia> findByServerUpdatedAtGreaterThan(Long desde);
    List<Asistencia> findByServerUpdatedAtGreaterThanAndCodigoParticipante(Long desde, String codigoParticipante);
}
