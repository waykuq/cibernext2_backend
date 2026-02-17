package pe.edu.cibernext.auth.service;


import pe.edu.cibernext.auth.dto.AlumnoDto;

import java.util.List;

public interface AlumnoService {
    AlumnoDto buscarPorId(Long id);
    boolean verificarExistenciaPorId(Long id);
    List<AlumnoDto> listarTodos();
    AlumnoDto registrar(AlumnoDto dto);
    AlumnoDto actualizar(Long id, AlumnoDto dto);
    void eliminarPorId(Long id);
 /*   List<CursoDto> listarCursos(Long idAlumno);

    List<CursoDocumentoDto> listarCursosConDocumentos(Long idAlumno);

    List<AlumnoDto> buscarPorFiltro(String filtro);*/
 List<AlumnoDto> buscarPorFiltro(String filtro);


}
