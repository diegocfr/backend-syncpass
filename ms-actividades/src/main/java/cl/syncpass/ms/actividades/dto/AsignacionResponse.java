package cl.syncpass.ms.actividades.dto;

public record AsignacionResponse(
        Long id, Long actividadId, Long voluntarioId, String voluntarioNombre, Long updatedAt, boolean eliminado
) {}
