package cl.syncpass.ms.actividades.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ProyectoRequest(
        @NotBlank @Size(max = 120) String titulo,
        @Size(max = 1000) String descripcion,
        @NotBlank @Size(max = 60) String area,
        @NotBlank @Size(max = 120) String unidadVecinal,
        LocalDate fechaInicio,
        LocalDate fechaTermino,
        @NotBlank @Pattern(regexp = "PLANIFICADO|EN_EJECUCION|FINALIZADO") String estado
) {}
