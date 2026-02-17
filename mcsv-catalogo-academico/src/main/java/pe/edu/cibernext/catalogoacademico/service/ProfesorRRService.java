package pe.edu.cibernext.catalogoacademico.service;

import pe.edu.cibernext.catalogoacademico.dto.CursoDto;

import java.util.List;

public interface ProfesorRRService {


    List<CursoDto> listarCursos(Long idProfesor);

}
