package cl.syncpass.ms.sincronizacion.dto;

import java.util.List;

public record PullResponse(
        Long serverTime, List<InscripcionResponse> inscripciones, List<AsistenciaResponse> asistencias,
        List<EncuestaResponse> encuestas
) {}
