package cl.syncpass.ms.autenticacion.service;

import cl.syncpass.ms.autenticacion.dto.*;
import cl.syncpass.ms.autenticacion.model.*;
import cl.syncpass.ms.autenticacion.repository.UsuarioRepository;
import cl.syncpass.ms.autenticacion.security.JwtService;
import java.util.Locale;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Value("${app.codigo-docente}")
    private String codigoDocente;

    @Transactional
    public AuthResponse registrar(RegistroRequest request) {
        if (request.rol() == Rol.DOCENTE && !codigoDocente.equals(request.codigoDocente())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Código institucional de docente inválido");
        }
        Usuario usuario = crearUsuario(request.nombre(), request.email(), request.password(), request.rol());
        return toAuthResponse(usuario, "Registro exitoso");
    }

    public AuthResponse login(LoginRequest request) {
        Usuario usuario = repository.findByEmail(normalizar(request.email()))
                .filter(u -> passwordEncoder.matches(request.password(), u.getPasswordHash()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"));
        return toAuthResponse(usuario, "Login exitoso");
    }

    public UsuarioResponse perfil(Long id) {
        return UsuarioService.toResponse(repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado")));
    }

    @Transactional
    public Usuario crearUsuario(String nombre, String email, String password, Rol rol) {
        String correo = normalizar(email);
        if (repository.existsByEmail(correo)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este correo ya está registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre.trim());
        usuario.setEmail(correo);
        usuario.setPasswordHash(passwordEncoder.encode(password));
        usuario.setRol(rol);
        usuario.setCreadoEn(System.currentTimeMillis());
        usuario = repository.save(usuario);
        usuario.setCodigoParticipante(String.format("P-%04d", usuario.getId()));
        return repository.save(usuario);
    }

    private AuthResponse toAuthResponse(Usuario usuario, String mensaje) {
        long expiraEn = jwtService.calcularExpiracion();
        return new AuthResponse(jwtService.generarToken(usuario, expiraEn), mensaje, expiraEn,
                UsuarioService.toResponse(usuario));
    }

    private static String normalizar(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
