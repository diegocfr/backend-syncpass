package cl.syncpass.ms.actividades.service;

import cl.syncpass.ms.actividades.dto.CatalogoResponse;
import cl.syncpass.ms.actividades.repository.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CatalogoService {
    private final ProyectoRepository proyectoRepository;
    private final ActividadRepository actividadRepository;
    private final AsignacionRepository asignacionRepository;

    public CatalogoResponse cambiosDesde(Long desde) {
        long ahora = System.currentTimeMillis();
        return new CatalogoResponse(ahora,
                proyectoRepository.findByUpdatedAtGreaterThanOrderByIdAsc(desde).stream().map(ProyectoService::toResponse).toList(),
                actividadRepository.findByUpdatedAtGreaterThanOrderByIdAsc(desde).stream().map(ActividadService::toResponse).toList(),
                asignacionRepository.findByUpdatedAtGreaterThanOrderByIdAsc(desde).stream().map(ActividadService::toResponse).toList());
    }
}
