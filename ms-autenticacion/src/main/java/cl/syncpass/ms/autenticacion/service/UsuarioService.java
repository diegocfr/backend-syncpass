package cl.syncpass.ms.autenticacion.service;

import cl.syncpass.ms.autenticacion.dto.UsuarioResponse;
import cl.syncpass.ms.autenticacion.model.Rol;
import cl.syncpass.ms.autenticacion.model.Usuario;
import cl.syncpass.ms.autenticacion.repository.UsuarioRepository;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UsuarioService {
    private final UsuarioRepository repository;

    public List<UsuarioResponse> porRol(Rol rol) {
        return repository.findByRolOrderByNombreAsc(rol).stream().map(UsuarioService::toResponse).toList();
    }

    static UsuarioResponse toResponse(Usuario entidad) {
        return new UsuarioResponse(entidad.getId(), entidad.getNombre(), entidad.getEmail(), entidad.getRol(),
                entidad.getCodigoParticipante());
    }
}
