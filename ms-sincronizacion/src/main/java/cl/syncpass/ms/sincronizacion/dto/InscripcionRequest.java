package cl.syncpass.ms.sincronizacion.dto;

import jakarta.validation.constraints.*;

public record InscripcionRequest(
        @NotBlank @Pattern(regexp = "[0-9a-fA-F-]{36}") String uuid,
        @NotNull @Positive Long actividadId,
        @NotBlank @Pattern(regexp = "[A-Z0-9-]{3,20}") String codigoParticipante,
        @Size(max = 80) String nombreParticipante,
        @NotBlank @Pattern(regexp = "ESTUDIANTE|VECINO|DOCENTE") String tipoParticipante,
        @NotBlank @Pattern(regexp = "INSCRITO|ANULADA") String estado,
        @PositiveOrZero Long creadoEn,
        @NotNull @Positive Long updatedAt
) {}
