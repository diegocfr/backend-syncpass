package cl.syncpass.ms.sincronizacion.dto;

import jakarta.validation.constraints.*;

public record AsistenciaRequest(
        @NotBlank @Pattern(regexp = "[0-9a-fA-F-]{36}") String uuid,
        @NotNull @Positive Long actividadId,
        @NotBlank @Pattern(regexp = "[A-Z0-9-]{3,20}") String codigoParticipante,
        @NotBlank @Pattern(regexp = "ESTUDIANTE|VECINO|DOCENTE") String tipoParticipante,
        @NotBlank @Pattern(regexp = "QR|MANUAL") String metodo,
        @NotNull @Positive Long marcadoEn,
        @DecimalMin("-90") @DecimalMax("90") Double latitud,
        @DecimalMin("-180") @DecimalMax("180") Double longitud,
        @PositiveOrZero Double distanciaMetros,
        @NotBlank @Pattern(regexp = "VALIDA|FUERA_DE_RADIO|SIN_UBICACION") String estadoValidacion,
        @NotNull @Positive Long updatedAt
) {}
