package cl.syncpass.ms.sincronizacion.security;

public record UsuarioToken(Long id, String nombre, String rol, String codigo) {
    public boolean esAsistente() {
        return "ASISTENTE".equals(rol);
    }
}
