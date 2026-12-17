package cl.syncpass.ms.sincronizacion.dto;

public record EncuestaResponse(
        String uuid, Long actividadId, String codigoParticipante, Integer satisfaccion, Integer utilidad,
        String comentario, Long enviadoEn, Long updatedAt, Long serverUpdatedAt
) {}
