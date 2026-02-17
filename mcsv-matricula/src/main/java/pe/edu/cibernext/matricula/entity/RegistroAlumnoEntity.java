package pe.edu.cibernext.matricula.entity;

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
@ToString(exclude = {"curso", "alumno", "profesor", "intentos", "consultas"})
@EqualsAndHashCode(exclude = {"curso", "alumno", "profesor", "intentos", "consultas"})
@Entity
@Table(name = "registro_alumno")
public class RegistroAlumnoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreationTimestamp
    private LocalDateTime fechaInscripcion;

    // Relaciones .............................................................
/*
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "curso_id", nullable = false)
    private CursoEntity curso;*/

  /*  @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "alumno_usuario_id", nullable = false)
    private AlumnoEntity idAlumno;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "profesor_usuario_id", nullable = false)
    private ProfesorEntity profesor;*/

    @Column(name = "curso_id",nullable = false)
    private Long idCurso;

    @Column(name = "alumno_usuario_id",nullable = false)
    private Long idAlumno;

    @Column(name = "profesor_usuario_id",nullable = false)
    private Long idProfesor;

    /*
    @OneToMany(mappedBy = "registroAlumno", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<IntentoEntity> intentos;
*/


}