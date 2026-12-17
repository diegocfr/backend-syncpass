package cl.syncpass.ms.autenticacion.config;

import cl.syncpass.ms.autenticacion.model.Rol;
import cl.syncpass.ms.autenticacion.repository.UsuarioRepository;
import cl.syncpass.ms.autenticacion.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatosIniciales implements CommandLineRunner {
    private final UsuarioRepository repository;
    private final AuthService authService;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        authService.crearUsuario("Docente Demo", "docente@syncpass.test", "Demo1234", Rol.DOCENTE);
        authService.crearUsuario("Voluntario Uno", "alumno@syncpass.test", "Demo1234", Rol.ALUMNO);
        authService.crearUsuario("Voluntario Dos", "alumno2@syncpass.test", "Demo1234", Rol.ALUMNO);
        authService.crearUsuario("Vecina Demo", "asistente@syncpass.test", "Demo1234", Rol.ASISTENTE);
        authService.crearUsuario("Vecino Demo", "asistente2@syncpass.test", "Demo1234", Rol.ASISTENTE);
    }
}
