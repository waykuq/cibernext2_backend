package pe.edu.cibernext.catalogoacademico.service;

import pe.edu.cibernext.catalogoacademico.dto.CursoAlumnoAvanceDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadVistaDto;

public interface CursoAvanceService {
    CursoAlumnoAvanceDto calcularAvance(Long cursoId, Long alumnoId);
    void registrarUnidadVista(UnidadVistaDto request);
}
