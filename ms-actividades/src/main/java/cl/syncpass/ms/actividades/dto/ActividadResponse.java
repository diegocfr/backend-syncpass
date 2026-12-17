package cl.syncpass.ms.actividades.dto;

public record ActividadResponse(
        Long id, Long proyectoId, String nombre, String descripcion, Long fechaHora, Integer cupos,
        String lugar, Double latitud, Double longitud, Integer radioMetros, String estado,
        Long updatedAt, boolean eliminado
) {}
