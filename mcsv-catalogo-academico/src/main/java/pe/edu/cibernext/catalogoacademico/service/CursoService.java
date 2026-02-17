package pe.edu.cibernext.catalogoacademico.service;

import pe.edu.cibernext.catalogoacademico.dto.AlumnoCursoDto;
import pe.edu.cibernext.catalogoacademico.dto.CursoDto;
import pe.edu.cibernext.catalogoacademico.dto.ProfesorCursoDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajePorCursoDto;

import java.util.List;

public interface CursoService {

    CursoDto buscarPorId(Long id);
    List<CursoDto> listarTodos();
    boolean verificarExistenciaPorId(Long id);
    CursoDto registrar(CursoDto dto);
    CursoDto actualizar(CursoDto dto);
    void eliminarPorId(Long id);
    List<AlumnoCursoDto> listarAlumnosPorCurso(Long idCurso);
    List<ProfesorCursoDto> listarProfesoresPorCurso(Long idCurso);
    List<UnidadAprendizajePorCursoDto> listarUnidadesArbolPorCurso(Long idCurso);
    List<CursoDto> buscarPorFiltro(String filtro);

    void asignarProfesor(Long cursoId, Long profesorId);

}
