package cl.syncpass.ms.sincronizacion.dto;

public record ResultadoSyncResponse(
        String uuid, String tipo, String resultado, String uuidServidor, String mensaje
) {}
