package cl.syncpass.ms.sincronizacion.service;

import cl.syncpass.ms.sincronizacion.dto.*;
import cl.syncpass.ms.sincronizacion.model.*;
import cl.syncpass.ms.sincronizacion.repository.*;
import cl.syncpass.ms.sincronizacion.security.UsuarioToken;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class SyncService {
    private final InscripcionRepository inscripcionRepository;
    private final AsistenciaRepository asistenciaRepository;
    private final EncuestaRepository encuestaRepository;
    private final Validator validator;

    @Value("${app.max-lote}")
    private int maxLote;

    // Cada registro se guarda por separado: si uno viene malo, el resto del lote se guarda igual
    public PushResponse push(PushRequest request, UsuarioToken usuario) {
        List<InscripcionRequest> inscripciones = request.inscripciones() == null ? List.of() : request.inscripciones();
        List<AsistenciaRequest> asistencias = request.asistencias() == null ? List.of() : request.asistencias();
        List<EncuestaRequest> encuestas = request.encuestas() == null ? List.of() : request.encuestas();
        int total = inscripciones.size() + asistencias.size() + encuestas.size();
        if (total > maxLote) {
            throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE, "El lote supera " + maxLote + " registros");
        }

        List<ResultadoSyncResponse> resultados = new ArrayList<>();
        for (InscripcionRequest r : inscripciones) {
            try {
                resultados.add(guardarInscripcion(r, usuario));
            } catch (RuntimeException e) {
                resultados.add(rechazado(r.uuid(), "INSCRIPCION", e));
            }
        }
        for (AsistenciaRequest r : asistencias) {
            try {
                resultados.add(guardarAsistencia(r, usuario));
            } catch (RuntimeException e) {
                resultados.add(rechazado(r.uuid(), "ASISTENCIA", e));
            }
        }
        for (EncuestaRequest r : encuestas) {
            try {
                resultados.add(guardarEncuesta(r, usuario));
            } catch (RuntimeException e) {
                resultados.add(rechazado(r.uuid(), "ENCUESTA", e));
            }
        }
        return new PushResponse(System.currentTimeMillis(), total, resultados);
    }

    @Transactional(readOnly = true)
    public PullResponse pull(Long desde, UsuarioToken usuario) {
        long ahora = System.currentTimeMillis();
        List<Inscripcion> inscripciones;
        List<Asistencia> asistencias;
        List<Encuesta> encuestas;
        if (usuario.esAsistente()) {
            inscripciones = inscripcionRepository.findByServerUpdatedAtGreaterThanAndCodigoParticipante(desde, usuario.codigo());
            asistencias = asistenciaRepository.findByServerUpdatedAtGreaterThanAndCodigoParticipante(desde, usuario.codigo());
            encuestas = encuestaRepository.findByServerUpdatedAtGreaterThanAndCodigoParticipante(desde, usuario.codigo());
        } else {
            inscripciones = inscripcionRepository.findByServerUpdatedAtGreaterThan(desde);
            asistencias = asistenciaRepository.findByServerUpdatedAtGreaterThan(desde);
            encuestas = encuestaRepository.findByServerUpdatedAtGreaterThan(desde);
        }
        return new PullResponse(ahora,
                inscripciones.stream().map(this::toResponse).toList(),
                asistencias.stream().map(this::toResponse).toList(),
                encuestas.stream().map(this::toResponse).toList());
    }

    private ResultadoSyncResponse guardarInscripcion(InscripcionRequest r, UsuarioToken usuario) {
        validar(r);
        if (usuario.esAsistente() && !r.codigoParticipante().equals(usuario.codigo())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo puedes inscribirte a ti mismo");
        }
        Inscripcion entidad = inscripcionRepository.findById(r.uuid()).orElse(null);
        if (entidad == null) {
            entidad = inscripcionRepository.findByActividadIdAndCodigoParticipante(r.actividadId(), r.codigoParticipante()).orElse(null);
        }

        String resultado;
        if (entidad == null) {
            entidad = new Inscripcion();
            entidad.setUuid(r.uuid());
            entidad.setActividadId(r.actividadId());
            entidad.setCodigoParticipante(r.codigoParticipante());
            entidad.setCreadoEn(r.creadoEn() != null && r.creadoEn() > 0 ? r.creadoEn() : r.updatedAt());
            resultado = "CREADO";
        } else if (r.updatedAt() > entidad.getUpdatedAt()) {
            resultado = "ACTUALIZADO";
        } else {
            return sinCambios(r.uuid(), "INSCRIPCION", entidad.getUuid());
        }
        entidad.setNombreParticipante(r.nombreParticipante());
        entidad.setTipoParticipante(r.tipoParticipante());
        entidad.setEstado(r.estado());
        entidad.setUpdatedAt(r.updatedAt());
        inscripcionRepository.save(entidad);
        return new ResultadoSyncResponse(r.uuid(), "INSCRIPCION", resultado, entidad.getUuid(), "Guardado");
    }

    private ResultadoSyncResponse guardarAsistencia(AsistenciaRequest r, UsuarioToken usuario) {
        validar(r);
        if (usuario.esAsistente()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo voluntarios o docentes registran asistencia");
        }
        Asistencia entidad = asistenciaRepository.findById(r.uuid()).orElse(null);
        if (entidad == null) {
            entidad = asistenciaRepository.findByActividadIdAndCodigoParticipante(r.actividadId(), r.codigoParticipante()).orElse(null);
        }

        String resultado;
        if (entidad == null) {
            entidad = new Asistencia();
            entidad.setUuid(r.uuid());
            entidad.setActividadId(r.actividadId());
            entidad.setCodigoParticipante(r.codigoParticipante());
            resultado = "CREADO";
        } else if (r.updatedAt() > entidad.getUpdatedAt()) {
            resultado = "ACTUALIZADO";
        } else {
            return sinCambios(r.uuid(), "ASISTENCIA", entidad.getUuid());
        }
        entidad.setTipoParticipante(r.tipoParticipante());
        entidad.setMetodo(r.metodo());
        entidad.setMarcadoEn(r.marcadoEn());
        entidad.setLatitud(r.latitud());
        entidad.setLongitud(r.longitud());
        entidad.setDistanciaMetros(r.distanciaMetros());
        entidad.setEstadoValidacion(r.estadoValidacion());
        entidad.setRegistradoPorId(usuario.id());
        entidad.setRegistradoPorNombre(usuario.nombre());
        entidad.setUpdatedAt(r.updatedAt());
        asistenciaRepository.save(entidad);
        return new ResultadoSyncResponse(r.uuid(), "ASISTENCIA", resultado, entidad.getUuid(), "Guardado");
    }

    private ResultadoSyncResponse guardarEncuesta(EncuestaRequest r, UsuarioToken usuario) {
        validar(r);
        if (usuario.esAsistente() && !r.codigoParticipante().equals(usuario.codigo())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo puedes responder tu propia encuesta");
        }
        Encuesta entidad = encuestaRepository.findById(r.uuid()).orElse(null);
        if (entidad == null) {
            entidad = encuestaRepository.findByActividadIdAndCodigoParticipante(r.actividadId(), r.codigoParticipante()).orElse(null);
        }

        String resultado;
        if (entidad == null) {
            entidad = new Encuesta();
            entidad.setUuid(r.uuid());
            entidad.setActividadId(r.actividadId());
            entidad.setCodigoParticipante(r.codigoParticipante());
            resultado = "CREADO";
        } else if (r.updatedAt() > entidad.getUpdatedAt()) {
            resultado = "ACTUALIZADO";
        } else {
            return sinCambios(r.uuid(), "ENCUESTA", entidad.getUuid());
        }
        entidad.setSatisfaccion(r.satisfaccion());
        entidad.setUtilidad(r.utilidad());
        entidad.setComentario(r.comentario() == null || r.comentario().isBlank() ? null : r.comentario().trim());
        entidad.setEnviadoEn(r.enviadoEn() != null && r.enviadoEn() > 0 ? r.enviadoEn() : r.updatedAt());
        entidad.setUpdatedAt(r.updatedAt());
        encuestaRepository.save(entidad);
        return new ResultadoSyncResponse(r.uuid(), "ENCUESTA", resultado, entidad.getUuid(), "Guardado");
    }

    private void validar(Object item) {
        Set<ConstraintViolation<Object>> errores = validator.validate(item);
        if (!errores.isEmpty()) {
            ConstraintViolation<Object> error = errores.iterator().next();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Datos inválidos: " + error.getPropertyPath() + " " + error.getMessage());
        }
    }

    private ResultadoSyncResponse sinCambios(String uuid, String tipo, String uuidServidor) {
        return new ResultadoSyncResponse(uuid, tipo, "SIN_CAMBIOS", uuidServidor, "El servidor ya tenía una versión igual o más nueva");
    }

    private ResultadoSyncResponse rechazado(String uuid, String tipo, RuntimeException e) {
        String mensaje = "No se pudo guardar el registro";
        if (e instanceof ResponseStatusException) {
            mensaje = ((ResponseStatusException) e).getReason();
        }
        return new ResultadoSyncResponse(uuid, tipo, "RECHAZADO", null, mensaje);
    }

    private InscripcionResponse toResponse(Inscripcion e) {
        return new InscripcionResponse(e.getUuid(), e.getActividadId(), e.getCodigoParticipante(), e.getNombreParticipante(),
                e.getTipoParticipante(), e.getEstado(), e.getCreadoEn(), e.getUpdatedAt(), e.getServerUpdatedAt());
    }

    private AsistenciaResponse toResponse(Asistencia e) {
        return new AsistenciaResponse(e.getUuid(), e.getActividadId(), e.getCodigoParticipante(), e.getTipoParticipante(),
                e.getMetodo(), e.getMarcadoEn(), e.getLatitud(), e.getLongitud(), e.getDistanciaMetros(),
                e.getEstadoValidacion(), e.getRegistradoPorId(), e.getRegistradoPorNombre(), e.getUpdatedAt(),
                e.getServerUpdatedAt());
    }

    private EncuestaResponse toResponse(Encuesta e) {
        return new EncuestaResponse(e.getUuid(), e.getActividadId(), e.getCodigoParticipante(), e.getSatisfaccion(),
                e.getUtilidad(), e.getComentario(), e.getEnviadoEn(), e.getUpdatedAt(), e.getServerUpdatedAt());
    }
}
