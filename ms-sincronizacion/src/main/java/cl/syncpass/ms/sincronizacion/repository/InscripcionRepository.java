package cl.syncpass.ms.sincronizacion.repository;

import cl.syncpass.ms.sincronizacion.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface InscripcionRepository extends JpaRepository<Inscripcion, String> {
    Optional<Inscripcion> findByActividadIdAndCodigoParticipante(Long actividadId, String codigoParticipante);
    List<Inscripcion> findByServerUpdatedAtGreaterThan(Long desde);
    List<Inscripcion> findByServerUpdatedAtGreaterThanAndCodigoParticipante(Long desde, String codigoParticipante);
}
