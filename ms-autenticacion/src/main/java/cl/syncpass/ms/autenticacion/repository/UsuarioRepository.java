package cl.syncpass.ms.autenticacion.repository;

import cl.syncpass.ms.autenticacion.model.Rol;
import cl.syncpass.ms.autenticacion.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Usuario> findByRolOrderByNombreAsc(Rol rol);
}
