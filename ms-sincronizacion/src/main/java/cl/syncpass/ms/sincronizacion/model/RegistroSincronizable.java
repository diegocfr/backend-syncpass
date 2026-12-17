package cl.syncpass.ms.sincronizacion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class RegistroSincronizable {
    @Id
    @Column(length = 36)
    private String uuid;
    @Column(name = "actividad_id", nullable = false)
    private Long actividadId;
    @Column(name = "codigo_participante", nullable = false, length = 20)
    private String codigoParticipante;
    @Column(name = "updated_at", nullable = false)
    private Long updatedAt;
    @Column(name = "server_updated_at", nullable = false)
    private Long serverUpdatedAt;

    @PrePersist
    @PreUpdate
    void marcarServidor() {
        serverUpdatedAt = System.currentTimeMillis();
    }
}
