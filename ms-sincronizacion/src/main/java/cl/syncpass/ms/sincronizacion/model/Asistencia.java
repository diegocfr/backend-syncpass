package cl.syncpass.ms.sincronizacion.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "asistencias", uniqueConstraints = @UniqueConstraint(name = "uq_asistencia_participante",
        columnNames = {"actividad_id", "codigo_participante"}))
@Getter
@Setter
@NoArgsConstructor
public class Asistencia extends RegistroSincronizable {
    @Column(name = "tipo_participante", nullable = false, length = 20)
    private String tipoParticipante;
    @Column(nullable = false, length = 10)
    private String metodo;
    @Column(name = "marcado_en", nullable = false)
    private Long marcadoEn;
    private Double latitud;
    private Double longitud;
    @Column(name = "distancia_metros")
    private Double distanciaMetros;
    @Column(name = "estado_validacion", nullable = false, length = 20)
    private String estadoValidacion;
    @Column(name = "registrado_por_id", nullable = false)
    private Long registradoPorId;
    @Column(name = "registrado_por_nombre", length = 80)
    private String registradoPorNombre;
}
