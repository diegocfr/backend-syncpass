package cl.syncpass.ms.sincronizacion.dto;

public record AsistenciaResponse(
        String uuid, Long actividadId, String codigoParticipante, String tipoParticipante, String metodo,
        Long marcadoEn, Double latitud, Double longitud, Double distanciaMetros, String estadoValidacion,
        Long registradoPorId, String registradoPorNombre, Long updatedAt, Long serverUpdatedAt
) {}
