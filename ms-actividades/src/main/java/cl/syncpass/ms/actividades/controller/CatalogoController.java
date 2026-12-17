package cl.syncpass.ms.actividades.controller;

import cl.syncpass.ms.actividades.dto.CatalogoResponse;
import cl.syncpass.ms.actividades.service.CatalogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/catalogo")
@RequiredArgsConstructor
@Tag(name = "Catálogo (sincronización)")
public class CatalogoController {
    private final CatalogoService service;

    @GetMapping
    @Operation(summary = "Cambios desde una fecha (since=0 trae todo)", security = @SecurityRequirement(name = "bearerAuth"))
    public CatalogoResponse cambios(@RequestParam(name = "since", defaultValue = "0") Long since) {
        return service.cambiosDesde(since);
    }
}
