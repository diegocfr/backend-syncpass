package cl.syncpass.ms.actividades.dto;

import java.util.List;

public record CatalogoResponse(
        Long serverTime, List<ProyectoResponse> proyectos, List<ActividadResponse> actividades,
        List<AsignacionResponse> asignaciones
) {}
