package cl.syncpass.ms.sincronizacion.dto;

import jakarta.validation.constraints.*;

public record EncuestaRequest(
        @NotBlank @Pattern(regexp = "[0-9a-fA-F-]{36}") String uuid,
        @NotNull @Positive Long actividadId,
        @NotBlank @Pattern(regexp = "[A-Z0-9-]{3,20}") String codigoParticipante,
        @NotNull @Min(1) @Max(5) Integer satisfaccion,
        @NotNull @Min(1) @Max(5) Integer utilidad,
        @Size(max = 300) String comentario,
        @PositiveOrZero Long enviadoEn,
        @NotNull @Positive Long updatedAt
) {}
