package cl.syncpass.ms.sincronizacion.controller;

import cl.syncpass.ms.sincronizacion.dto.*;
import cl.syncpass.ms.sincronizacion.security.UsuarioToken;
import cl.syncpass.ms.sincronizacion.service.SyncService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sync")
@RequiredArgsConstructor
@Tag(name = "Sincronización")
public class SyncController {
    private final SyncService service;

    @PostMapping("/push")
    @Operation(summary = "Envío por lotes de lo registrado sin conexión", security = @SecurityRequirement(name = "bearerAuth"))
    public PushResponse push(@RequestBody PushRequest request, @AuthenticationPrincipal UsuarioToken usuario) {
        return service.push(request, usuario);
    }

    @GetMapping("/pull")
    @Operation(summary = "Cambios desde una fecha (since=0 trae todo)", security = @SecurityRequirement(name = "bearerAuth"))
    public PullResponse pull(@RequestParam(name = "since", defaultValue = "0") Long since,
                             @AuthenticationPrincipal UsuarioToken usuario) {
        return service.pull(since, usuario);
    }
}
