package pe.edu.cibernext.auth.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "profesor")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class ProfesorEntity extends UsuarioEntity {


    @Column(name = "codigo_profesor", unique = true, length = 20)
    private String codigoProfesor;

    @Column(name = "correo_profesional", length = 100)
    private String correoProfesional;

    @Column(name = "biografia", columnDefinition = "TEXT")
    private String biografia;


    // Relaciones .............................................................

   /* @ManyToMany(mappedBy = "profesores")
    private Set<CursoEntity> cursos;

    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<RegistroAlumnoEntity> registros = new HashSet<>();*/

}