package cl.syncpass.ms.actividades.config;

import cl.syncpass.ms.actividades.dto.*;
import cl.syncpass.ms.actividades.repository.ProyectoRepository;
import cl.syncpass.ms.actividades.service.ActividadService;
import cl.syncpass.ms.actividades.service.ProyectoService;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatosIniciales implements CommandLineRunner {
    private static final ZoneId CHILE = ZoneId.of("America/Santiago");

    private final ProyectoRepository proyectoRepository;
    private final ProyectoService proyectoService;
    private final ActividadService actividadService;

    @Override
    public void run(String... args) {
        if (proyectoRepository.count() > 0) {
            return;
        }
        LocalDate hoy = LocalDate.now(CHILE);

        ProyectoResponse p1 = proyectoService.crear(new ProyectoRequest("Comunidad conectada",
                "Acompañamiento a vecinos para aprender a usar herramientas digitales.", "Tecnología",
                "Unidad Vecinal Centro", hoy.minusDays(30), hoy.plusDays(60), "EN_EJECUCION"));
        ProyectoResponse p2 = proyectoService.crear(new ProyectoRequest("Impulso local",
                "Apoyo a ideas de emprendimiento de los vecinos del sector.", "Emprendimiento",
                "Unidad Vecinal Villa Norte", hoy.minusDays(15), hoy.plusDays(75), "EN_EJECUCION"));
        ProyectoResponse p3 = proyectoService.crear(new ProyectoRequest("Redes que cuidan",
                "Actividades para promover el bienestar y fortalecer el apoyo entre vecinos.", "Salud",
                "Unidad Vecinal Los Aromos", hoy, hoy.plusDays(90), "PLANIFICADO"));

        ActividadResponse a1 = actividadService.crear(new ActividadRequest(p1.id(), "Tu primer paso digital",
                "Aprendamos a usar el teléfono, reconocer mensajes seguros y compartir archivos.",
                epoch(hoy, 10, 0), 30, "Centro Comunitario · Sala A", -33.5205, -70.5990, 300, "PROGRAMADA"));
        ActividadResponse a2 = actividadService.crear(new ActividadRequest(p2.id(), "Ideas que emprenden",
                "Taller para convertir una idea en una propuesta simple e identificar sus costos.",
                epoch(hoy.plusDays(3), 11, 30), 20, "Sede Vecinal · Sala B", -33.5150, -70.5935, 300, "PROGRAMADA"));
        ActividadResponse a3 = actividadService.crear(new ActividadRequest(p3.id(), "Bienestar en comunidad",
                "Jornada para conversar sobre hábitos de bienestar y redes de apoyo.",
                epoch(hoy.plusDays(7), 16, 0), 25, "Espacio Comunitario · Patio", -33.5260, -70.6040, 300, "PROGRAMADA"));

        actividadService.asignarVoluntario(a1.id(), new AsignacionRequest(2L, "Voluntario Uno"));
        actividadService.asignarVoluntario(a2.id(), new AsignacionRequest(2L, "Voluntario Uno"));
        actividadService.asignarVoluntario(a2.id(), new AsignacionRequest(3L, "Voluntario Dos"));
        actividadService.asignarVoluntario(a3.id(), new AsignacionRequest(3L, "Voluntario Dos"));
    }

    private static Long epoch(LocalDate dia, int hora, int minuto) {
        return dia.atTime(LocalTime.of(hora, minuto)).atZone(CHILE).toInstant().toEpochMilli();
    }
}
