package cl.syncpass.ms.sincronizacion.dto;

public record InscripcionResponse(
        String uuid, Long actividadId, String codigoParticipante, String nombreParticipante,
        String tipoParticipante, String estado, Long creadoEn, Long updatedAt, Long serverUpdatedAt
) {}
