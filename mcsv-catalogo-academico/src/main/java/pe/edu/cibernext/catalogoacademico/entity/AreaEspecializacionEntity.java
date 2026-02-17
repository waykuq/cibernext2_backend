package pe.edu.cibernext.catalogoacademico.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString(exclude = "curriculas")
@EqualsAndHashCode(exclude = "curriculas")
@Entity
@Table(name = "area_especializacion")
public class AreaEspecializacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // Relaciones .............................................................

    @OneToMany(mappedBy = "areaEspecializacion", fetch = FetchType.LAZY)
    private List<CurriculaEntity> curriculas;

}