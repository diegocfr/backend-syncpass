package cl.syncpass.ms.sincronizacion.dto;

import java.util.List;

public record PushResponse(
        Long serverTime, Integer recibidos, List<ResultadoSyncResponse> resultados
) {}
