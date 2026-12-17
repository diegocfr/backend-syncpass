package cl.syncpass.ms.autenticacion.controller;

import cl.syncpass.ms.autenticacion.dto.UsuarioResponse;
import cl.syncpass.ms.autenticacion.model.Rol;
import cl.syncpass.ms.autenticacion.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios")
public class UsuarioController {
    private final UsuarioService service;

    @GetMapping
    @Operation(summary = "Listar usuarios por rol (para asignar voluntarios)", security = @SecurityRequirement(name = "bearerAuth"))
    public List<UsuarioResponse> porRol(@RequestParam(name = "rol", defaultValue = "ALUMNO") Rol rol) {
        return service.porRol(rol);
    }
}
