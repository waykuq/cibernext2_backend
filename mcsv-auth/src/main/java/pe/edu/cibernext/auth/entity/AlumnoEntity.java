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
@Table(name = "alumno")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class AlumnoEntity extends UsuarioEntity {

    @Column(name = "codigo_alumno", unique = true, length = 20)
    private String codigoAlumno;

    @Column(name = "correo_personal", length = 100)
    private String correoInstitucional;

    @Column(name = "pais", length = 100)
    private String pais;

    // Relaciones .............................................................

    /*@OneToMany(mappedBy = "alumno", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<RegistroAlumnoEntity> registros = new HashSet<>();*/

}