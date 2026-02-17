package pe.edu.cibernext.catalogoacademico.service;

import pe.edu.cibernext.catalogoacademico.dto.CurriculaDto;
import pe.edu.cibernext.catalogoacademico.dto.CurriculaRespuestaDto;

import java.util.List;

public interface CurriculaService {
    CurriculaRespuestaDto buscarPorId(Long id);
    List<CurriculaRespuestaDto> listarTodos();
    List<CurriculaRespuestaDto> listarPorCurso(Long cursoId);
    CurriculaDto registrar(CurriculaDto dto);
    CurriculaDto actualizar(CurriculaDto dto);
    void eliminar(Long id);
    List<CurriculaRespuestaDto> listarPorAreaEspecialidad(Long areaId);
}