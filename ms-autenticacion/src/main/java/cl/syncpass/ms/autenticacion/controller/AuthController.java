package cl.syncpass.ms.autenticacion.controller;

import cl.syncpass.ms.autenticacion.dto.*;
import cl.syncpass.ms.autenticacion.security.UsuarioToken;
import cl.syncpass.ms.autenticacion.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación")
public class AuthController {
    private final AuthService service;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar usuario")
    public AuthResponse registrar(@Valid @RequestBody RegistroRequest request) {
        return service.registrar(request);
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión (devuelve el token JWT)")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return service.login(request);
    }

    @GetMapping("/me")
    @Operation(summary = "Datos del usuario conectado", security = @SecurityRequirement(name = "bearerAuth"))
    public UsuarioResponse perfil(@AuthenticationPrincipal UsuarioToken usuario) {
        return service.perfil(usuario.id());
    }
}
