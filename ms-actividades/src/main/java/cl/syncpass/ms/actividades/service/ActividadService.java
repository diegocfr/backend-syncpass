package cl.syncpass.ms.actividades.service;

import cl.syncpass.ms.actividades.dto.*;
import cl.syncpass.ms.actividades.model.*;
import cl.syncpass.ms.actividades.repository.*;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ActividadService {
    private final ActividadRepository repository;
    private final AsignacionRepository asignacionRepository;
    private final ProyectoService proyectoService;

    public List<ActividadResponse> listar() {
        return repository.findByEliminadoFalseOrderByFechaHoraAsc().stream().map(ActividadService::toResponse).toList();
    }

    public ActividadResponse buscar(Long id) {
        return toResponse(obtener(id));
    }

    public List<ActividadResponse> porProyecto(Long proyectoId) {
        return repository.findByProyecto_IdAndEliminadoFalseOrderByFechaHoraAsc(proyectoId).stream()
                .map(ActividadService::toResponse).toList();
    }

    @Transactional
    public ActividadResponse crear(ActividadRequest request) {
        Actividad entidad = new Actividad();
        cargarDatos(entidad, request);
        return toResponse(repository.save(entidad));
    }

    @Transactional
    public ActividadResponse actualizar(Long id, ActividadRequest request) {
        Actividad entidad = obtener(id);
        cargarDatos(entidad, request);
        return toResponse(repository.save(entidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Actividad entidad = obtener(id);
        entidad.setEliminado(true);
        repository.save(entidad);
    }

    public List<AsignacionResponse> voluntarios(Long actividadId) {
        obtener(actividadId);
        return asignacionRepository.findByActividad_IdAndEliminadoFalseOrderByVoluntarioNombreAsc(actividadId).stream()
                .map(ActividadService::toResponse).toList();
    }

    @Transactional
    public AsignacionResponse asignarVoluntario(Long actividadId, AsignacionRequest request) {
        Actividad actividad = obtener(actividadId);
        Asignacion entidad = asignacionRepository.findByActividad_IdAndVoluntarioId(actividadId, request.voluntarioId())
                .orElseGet(Asignacion::new);
        entidad.setActividad(actividad);
        entidad.setVoluntarioId(request.voluntarioId());
        entidad.setVoluntarioNombre(request.voluntarioNombre().trim());
        entidad.setEliminado(false);
        return toResponse(asignacionRepository.save(entidad));
    }

    @Transactional
    public void quitarVoluntario(Long actividadId, Long voluntarioId) {
        Asignacion entidad = asignacionRepository.findByActividad_IdAndVoluntarioId(actividadId, voluntarioId)
                .filter(a -> !a.isEliminado())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "El voluntario no está asignado"));
        entidad.setEliminado(true);
        asignacionRepository.save(entidad);
    }

    private Actividad obtener(Long id) {
        return repository.findByIdAndEliminadoFalse(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Actividad no encontrada"));
    }

    private void cargarDatos(Actividad entidad, ActividadRequest request) {
        entidad.setProyecto(proyectoService.obtener(request.proyectoId()));
        entidad.setNombre(request.nombre().trim());
        entidad.setDescripcion(request.descripcion());
        entidad.setFechaHora(request.fechaHora());
        entidad.setCupos(request.cupos());
        entidad.setLugar(request.lugar().trim());
        entidad.setLatitud(request.latitud());
        entidad.setLongitud(request.longitud());
        entidad.setRadioMetros(request.radioMetros());
        entidad.setEstado(request.estado() == null ? "PROGRAMADA" : request.estado());
    }

    static ActividadResponse toResponse(Actividad entidad) {
        return new ActividadResponse(entidad.getId(), entidad.getProyecto().getId(), entidad.getNombre(),
                entidad.getDescripcion(), entidad.getFechaHora(), entidad.getCupos(), entidad.getLugar(),
                entidad.getLatitud(), entidad.getLongitud(), entidad.getRadioMetros(), entidad.getEstado(),
                entidad.getUpdatedAt(), entidad.isEliminado());
    }

    static AsignacionResponse toResponse(Asignacion entidad) {
        return new AsignacionResponse(entidad.getId(), entidad.getActividad().getId(), entidad.getVoluntarioId(),
                entidad.getVoluntarioNombre(), entidad.getUpdatedAt(), entidad.isEliminado());
    }
}
