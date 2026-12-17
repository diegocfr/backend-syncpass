package cl.syncpass.ms.actividades.controller;

import cl.syncpass.ms.actividades.dto.*;
import cl.syncpass.ms.actividades.service.ActividadService;
import cl.syncpass.ms.actividades.service.ProyectoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
@Tag(name = "Proyectos")
public class ProyectoController {
    private final ProyectoService service;
    private final ActividadService actividadService;

    @GetMapping
    @Operation(summary = "Listar proyectos", security = @SecurityRequirement(name = "bearerAuth"))
    public List<ProyectoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", security = @SecurityRequirement(name = "bearerAuth"))
    public ProyectoResponse buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @GetMapping("/{id}/actividades")
    @Operation(summary = "Actividades del proyecto", security = @SecurityRequirement(name = "bearerAuth"))
    public List<ActividadResponse> actividades(@PathVariable("id") Long id) {
        return actividadService.porProyecto(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public ProyectoResponse crear(@Valid @RequestBody ProyectoRequest request) {
        return service.crear(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public ProyectoResponse actualizar(@PathVariable("id") Long id, @Valid @RequestBody ProyectoRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar (docente)", security = @SecurityRequirement(name = "bearerAuth"))
    public void eliminar(@PathVariable("id") Long id) {
        service.eliminar(id);
    }
}
