package pe.edu.cibernext.auth.service;

import pe.edu.cibernext.auth.dto.ProfesorDto;

import java.util.List;

public interface ProfesorService {
    ProfesorDto buscarPorId(Long id);
    boolean verificarExistenciaPorId(Long id);
    List<ProfesorDto> listarTodos();
    ProfesorDto registrar(ProfesorDto dto);
    ProfesorDto actualizar(Long id, ProfesorDto profesorDto);
    void eliminarPorId(Long id);

   /* List<CursoDto> listarCursos(Long idProfesor);
    List<ProfesorDto> buscarPorFiltro(String filtro);*/

}
