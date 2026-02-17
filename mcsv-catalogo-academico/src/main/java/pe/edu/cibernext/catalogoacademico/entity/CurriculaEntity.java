package pe.edu.cibernext.catalogoacademico.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(exclude = {"curso", "areaEspecializacion"})
@EqualsAndHashCode(exclude = {"curso", "areaEspecializacion"})
@Entity
@Table(name = "curricula")
public class CurriculaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private Integer orden;

    // Relaciones .............................................................

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private CursoEntity curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_especializacion_id", nullable = false)
    private AreaEspecializacionEntity areaEspecializacion;
}