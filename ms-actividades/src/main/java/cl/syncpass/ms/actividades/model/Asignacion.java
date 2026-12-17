package cl.syncpass.ms.actividades.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "asignaciones", uniqueConstraints = @UniqueConstraint(name = "uq_asignacion_voluntario",
        columnNames = {"actividad_id", "voluntario_id"}))
@Getter
@Setter
@NoArgsConstructor
public class Asignacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "actividad_id", nullable = false)
    private Actividad actividad;
    @Column(name = "voluntario_id", nullable = false)
    private Long voluntarioId;
    @Column(name = "voluntario_nombre", nullable = false, length = 80)
    private String voluntarioNombre;
    @Column(name = "updated_at", nullable = false)
    private Long updatedAt;
    @Column(nullable = false)
    private boolean eliminado;

    @PrePersist
    @PreUpdate
    void marcarCambio() {
        updatedAt = System.currentTimeMillis();
    }
}
