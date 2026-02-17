package pe.edu.cibernext.consultas.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString(exclude = {"consultaPadre", "respuestas"})
@EqualsAndHashCode(exclude = {"consultaPadre", "respuestas"})
@Entity
@Table(name = "consulta")
public class ConsultaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String mensaje;

    @CreationTimestamp
    @Column(name = "fecha", updatable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private Boolean estado;

    // IDs de entidades externas (sin relaciones JPA)
    @Column(name = "usuario_id", nullable = false)
    private Long autor;

    @Column(name = "registro_alumno_id")
    private Long registroAlumnoId;

    @Column(name = "unidad_aprendizaje_id", nullable = false)
    private Long unidadAprendizajeId;

    // Relación jerárquica (padre-hijos) dentro de la misma tabla
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consulta_padre_id")
    private ConsultaEntity consultaPadre;

    @OneToMany(mappedBy = "consultaPadre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConsultaEntity> respuestas;

    @PrePersist
    public void prePersist() {
        if (fecha == null) {
            fecha = LocalDateTime.now();
        }
        if (estado == null) {
            estado = Boolean.TRUE;
        }
    }
}
