package cl.syncpass.ms.actividades.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "actividades")
@Getter
@Setter
@NoArgsConstructor
public class Actividad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private Proyecto proyecto;
    @Column(nullable = false, length = 120)
    private String nombre;
    @Column(length = 1000)
    private String descripcion;
    @Column(name = "fecha_hora", nullable = false)
    private Long fechaHora;
    @Column(nullable = false)
    private Integer cupos;
    @Column(nullable = false, length = 160)
    private String lugar;
    @Column(nullable = false)
    private Double latitud;
    @Column(nullable = false)
    private Double longitud;
    @Column(name = "radio_metros", nullable = false)
    private Integer radioMetros;
    @Column(nullable = false, length = 20)
    private String estado;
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
