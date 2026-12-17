package cl.syncpass.ms.autenticacion.dto;

import cl.syncpass.ms.autenticacion.model.Rol;
import jakarta.validation.constraints.*;

public record RegistroRequest(
        @NotBlank @Size(max = 80) String nombre,
        @NotBlank @Email @Size(max = 120) String email,
        @NotBlank @Size(min = 8, max = 64) String password,
        @NotNull Rol rol,
        @Size(max = 30) String codigoDocente
) {}
