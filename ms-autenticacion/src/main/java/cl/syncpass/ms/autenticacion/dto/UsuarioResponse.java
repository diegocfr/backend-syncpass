package cl.syncpass.ms.autenticacion.dto;

import cl.syncpass.ms.autenticacion.model.Rol;

public record UsuarioResponse(
        Long id, String nombre, String email, Rol rol, String codigoParticipante
) {}
