package cl.syncpass.ms.sincronizacion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inscripciones", uniqueConstraints = @UniqueConstraint(name = "uq_inscripcion_participante",
        columnNames = {"actividad_id", "codigo_participante"}))
@Getter
@Setter
@NoArgsConstructor
public class Inscripcion extends RegistroSincronizable {
    @Column(name = "nombre_participante", length = 80)
    private String nombreParticipante;
    @Column(name = "tipo_participante", nullable = false, length = 20)
    private String tipoParticipante;
    @Column(nullable = false, length = 20)
    private String estado;
    @Column(name = "creado_en", nullable = false)
    private Long creadoEn;
}
