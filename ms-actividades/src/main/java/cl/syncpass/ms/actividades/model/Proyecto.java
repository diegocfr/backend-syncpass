package cl.syncpass.ms.actividades.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "proyectos")
@Getter
@Setter
@NoArgsConstructor
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String titulo;
    @Column(length = 1000)
    private String descripcion;
    @Column(nullable = false, length = 60)
    private String area;
    @Column(name = "unidad_vecinal", nullable = false, length = 120)
    private String unidadVecinal;
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fecha_termino")
    private LocalDate fechaTermino;
    @Column(nullable = false, length = 30)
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
