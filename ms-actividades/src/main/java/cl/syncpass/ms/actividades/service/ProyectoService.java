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
public class ProyectoService {
    private final ProyectoRepository repository;
    private final ActividadRepository actividadRepository;

    public List<ProyectoResponse> listar() {
        return repository.findByEliminadoFalseOrderByIdAsc().stream().map(ProyectoService::toResponse).toList();
    }

    public ProyectoResponse buscar(Long id) {
        return toResponse(obtener(id));
    }

    @Transactional
    public ProyectoResponse crear(ProyectoRequest request) {
        Proyecto entidad = new Proyecto();
        cargarDatos(entidad, request);
        return toResponse(repository.save(entidad));
    }

    @Transactional
    public ProyectoResponse actualizar(Long id, ProyectoRequest request) {
        Proyecto entidad = obtener(id);
        cargarDatos(entidad, request);
        return toResponse(repository.save(entidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Proyecto entidad = obtener(id);
        entidad.setEliminado(true);
        for (Actividad actividad : actividadRepository.findByProyecto_IdAndEliminadoFalseOrderByFechaHoraAsc(id)) {
            actividad.setEliminado(true);
        }
        repository.save(entidad);
    }

    Proyecto obtener(Long id) {
        return repository.findByIdAndEliminadoFalse(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado"));
    }

    private void cargarDatos(Proyecto entidad, ProyectoRequest request) {
        if (request.fechaInicio() != null && request.fechaTermino() != null
                && request.fechaTermino().isBefore(request.fechaInicio())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fecha de término no puede ser anterior al inicio");
        }
        entidad.setTitulo(request.titulo().trim());
        entidad.setDescripcion(request.descripcion());
        entidad.setArea(request.area().trim());
        entidad.setUnidadVecinal(request.unidadVecinal().trim());
        entidad.setFechaInicio(request.fechaInicio());
        entidad.setFechaTermino(request.fechaTermino());
        entidad.setEstado(request.estado());
    }

    static ProyectoResponse toResponse(Proyecto entidad) {
        return new ProyectoResponse(entidad.getId(), entidad.getTitulo(), entidad.getDescripcion(), entidad.getArea(),
                entidad.getUnidadVecinal(), entidad.getFechaInicio(), entidad.getFechaTermino(), entidad.getEstado(),
                entidad.getUpdatedAt(), entidad.isEliminado());
    }
}
