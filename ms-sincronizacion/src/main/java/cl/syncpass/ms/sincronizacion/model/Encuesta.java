package cl.syncpass.ms.sincronizacion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "encuestas", uniqueConstraints = @UniqueConstraint(name = "uq_encuesta_participante",
        columnNames = {"actividad_id", "codigo_participante"}))
@Getter
@Setter
@NoArgsConstructor
public class Encuesta extends RegistroSincronizable {
    @Column(nullable = false)
    private Integer satisfaccion;
    @Column(nullable = false)
    private Integer utilidad;
    @Column(length = 300)
    private String comentario;
    @Column(name = "enviado_en", nullable = false)
    private Long enviadoEn;
}
