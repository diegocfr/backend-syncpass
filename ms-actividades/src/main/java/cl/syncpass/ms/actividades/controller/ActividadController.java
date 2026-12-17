package cl.syncpass.ms.actividades.controller;

import cl.syncpass.ms.actividades.dto.*;
import cl.syncpass.ms.actividades.service.ActividadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/actividades")
@RequiredArgsConstructor
@Tag(name = "Actividades")
public class ActividadController {
    private final ActividadService service;

    @GetMapping
    @Operation(summary = "Listar actividades", security = @SecurityRequirement(name = "bearerAuth"))
    public List<ActividadResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", security = @SecurityRequirement(name = "bearerAuth"))
    public ActividadResponse buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public ActividadResponse crear(@Valid @RequestBody ActividadRequest request) {
        return service.crear(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public ActividadResponse actualizar(@PathVariable("id") Long id, @Valid @RequestBody ActividadRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public void eliminar(@PathVariable("id") Long id) {
        service.eliminar(id);
    }

    @GetMapping("/{id}/voluntarios")
    @Operation(summary = "Voluntarios asignados", security = @SecurityRequirement(name = "bearerAuth"))
    public List<AsignacionResponse> voluntarios(@PathVariable("id") Long id) {
        return service.voluntarios(id);
    }

    @PostMapping("/{id}/voluntarios")
    @Operation(summary = "Asignar voluntario (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public AsignacionResponse asignar(@PathVariable("id") Long id, @Valid @RequestBody AsignacionRequest request) {
        return service.asignarVoluntario(id, request);
    }

    @DeleteMapping("/{id}/voluntarios/{voluntarioId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Quitar voluntario (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public void quitar(@PathVariable("id") Long id, @PathVariable("voluntarioId") Long voluntarioId) {
        service.quitarVoluntario(id, voluntarioId);
    }
}
