package cl.syncpass.ms.sincronizacion.dto;

import java.util.List;

public record PushRequest(
        List<InscripcionRequest> inscripciones,
        List<AsistenciaRequest> asistencias,
        List<EncuestaRequest> encuestas
) {}
