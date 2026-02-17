package pe.edu.cibernext.matricula.mapper;


import pe.edu.cibernext.matricula.dto.RegistroAlumnoResponseDto;
import pe.edu.cibernext.matricula.dto.feign.AlumnoDto;
import pe.edu.cibernext.matricula.dto.feign.CursoDto;
import pe.edu.cibernext.matricula.dto.feign.ProfesorDto;
import pe.edu.cibernext.matricula.entity.RegistroAlumnoEntity;

public class RegistroAlumnoMapper {

    public static RegistroAlumnoResponseDto toDto(RegistroAlumnoEntity entity, AlumnoDto alumnoDto, ProfesorDto profesorDto, CursoDto cursoDto) {
        RegistroAlumnoResponseDto dto = new RegistroAlumnoResponseDto();

        dto.setId(entity.getId());
        dto.setFechaInscripcion(entity.getFechaInscripcion());
        dto.setCursoId(entity.getIdCurso());
        dto.setNombreCurso(cursoDto.getNombre());

        dto.setAlumnoId(alumnoDto.getId());
        dto.setNombreAlumno(alumnoDto.getNombre());
       // dto.setCorreoAlumno(alumnoDto.getCorreoInstitucional()); Agregar en el dto
        dto.setCodigoAlumno(alumnoDto.getCodigoAlumno());

        dto.setProfesorId(profesorDto.getId());
        dto.setNombreProfesor(profesorDto.getNombre());
        dto.setCorreoProfesor(profesorDto.getCorreoProfesional());
        dto.setCodigoProfesor(profesorDto.getCodigoProfesor());

        return dto;
    }
}
