package pe.edu.cibernext.consultas.dto.feign;

import lombok.Data;

@Data
public class RegistroAlumnoDto {
    private Long id;
    private Long cursoId;
    private String nombreCurso;
    private Long alumnoId;
    private Long profesorId;
}
