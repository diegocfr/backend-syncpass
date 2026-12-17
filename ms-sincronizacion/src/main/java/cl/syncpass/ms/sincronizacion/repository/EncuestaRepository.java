package cl.syncpass.ms.sincronizacion.repository;

import cl.syncpass.ms.sincronizacion.model.Encuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EncuestaRepository extends JpaRepository<Encuesta, String> {
    Optional<Encuesta> findByActividadIdAndCodigoParticipante(Long actividadId, String codigoParticipante);
    List<Encuesta> findByServerUpdatedAtGreaterThan(Long desde);
    List<Encuesta> findByServerUpdatedAtGreaterThanAndCodigoParticipante(Long desde, String codigoParticipante);
}
