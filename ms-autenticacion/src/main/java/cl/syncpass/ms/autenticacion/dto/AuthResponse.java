package cl.syncpass.ms.autenticacion.dto;

public record AuthResponse(
        String token, String message, Long expiraEn, UsuarioResponse usuario
) {}
