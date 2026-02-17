package pe.edu.cibernext.matricula.service;

import pe.edu.cibernext.matricula.dto.RegistroAlumnoRequestDto;
import pe.edu.cibernext.matricula.dto.RegistroAlumnoResponseDto;

import java.util.List;

public interface RegistroAlumnoService {
    RegistroAlumnoResponseDto registrar(RegistroAlumnoRequestDto request);
    List<RegistroAlumnoResponseDto> listar();
    RegistroAlumnoResponseDto obtenerPorId(Long id);
    void eliminar(Long id);

    List<RegistroAlumnoResponseDto> buscarPorFiltro(String filtro);
    
    List<RegistroAlumnoResponseDto> obtenerPorProfesor(Long idProfesor);
    List<RegistroAlumnoResponseDto> obtenerPorAlumno(Long idAlumno);
    RegistroAlumnoResponseDto obtenerPorCursoYAlumno(Long cursoId, Long idAlumno);
    Boolean verificarExistenciaPorId(Long id);

}
