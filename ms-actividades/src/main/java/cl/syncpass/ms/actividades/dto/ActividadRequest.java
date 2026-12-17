package cl.syncpass.ms.actividades.dto;

import jakarta.validation.constraints.*;

public record ActividadRequest(
        @NotNull @Positive Long proyectoId,
        @NotBlank @Size(max = 120) String nombre,
        @Size(max = 1000) String descripcion,
        @NotNull @Positive Long fechaHora,
        @NotNull @Min(1) @Max(1000) Integer cupos,
        @NotBlank @Size(max = 160) String lugar,
        @NotNull @DecimalMin("-90") @DecimalMax("90") Double latitud,
        @NotNull @DecimalMin("-180") @DecimalMax("180") Double longitud,
        @NotNull @Min(20) @Max(5000) Integer radioMetros,
        @Pattern(regexp = "PROGRAMADA|EN_CURSO|FINALIZADA|SUSPENDIDA") String estado
) {}
