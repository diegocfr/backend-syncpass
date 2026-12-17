package cl.syncpass.ms.actividades.dto;

import jakarta.validation.constraints.*;

public record AsignacionRequest(
        @NotNull @Positive Long voluntarioId,
        @NotBlank @Size(max = 80) String voluntarioNombre
) {}
