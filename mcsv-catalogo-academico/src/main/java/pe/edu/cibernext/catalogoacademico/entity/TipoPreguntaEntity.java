package pe.edu.cibernext.catalogoacademico.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Getter
@Setter
@ToString(exclude = "preguntas")
@EqualsAndHashCode(exclude = "preguntas")
@Entity
@Table(name = "tipo_pregunta")
public class TipoPreguntaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // Relaciones .............................................................

    @OneToMany(mappedBy = "tipoPregunta", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<PreguntaEntity> preguntas;

}