package cl.syncpass.ms.actividades.dto;

import java.time.LocalDate;

public record ProyectoResponse(
        Long id, String titulo, String descripcion, String area, String unidadVecinal,
        LocalDate fechaInicio, LocalDate fechaTermino, String estado, Long updatedAt, boolean eliminado
) {}
