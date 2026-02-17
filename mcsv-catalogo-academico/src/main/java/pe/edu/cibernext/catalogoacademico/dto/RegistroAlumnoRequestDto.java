package pe.edu.cibernext.catalogoacademico.dto;

import lombok.Data;

@Data
public class RegistroAlumnoRequestDto {
    private Long cursoId;
    private Long alumnoId;
    private Long profesorId;
}
