package pe.edu.cibernext.catalogoacademico.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.catalogoacademico.dto.CursoDto;
import pe.edu.cibernext.catalogoacademico.entity.CursoEntity;
import pe.edu.cibernext.catalogoacademico.exceptions.RecursoNoEncontradoException;
import pe.edu.cibernext.catalogoacademico.feign.ProfesorFeign;
import pe.edu.cibernext.catalogoacademico.mapper.CursoMapper;
import pe.edu.cibernext.catalogoacademico.repository.CursoRepository;
import pe.edu.cibernext.catalogoacademico.service.ProfesorRRService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfesorRRServiceImpl implements ProfesorRRService {

    private final CursoRepository cursoRepository;
    private final ProfesorFeign profesorFeign;

    @Override
    public List<CursoDto> listarCursos(Long idProfesor) {
        if (!profesorFeign.verificarExistenciaPorId(idProfesor)) {
            throw new RecursoNoEncontradoException("Profesor no encontrado con ID: " + idProfesor);
        }
        // Migrar consulta a la tabla intermedia y si se necesita datos del profesor llamar del otro ms
        //List<CursoEntity> cursos = cursoRepository.findByProfesores_Id(idProfesor);
        List<CursoEntity> cursos = new ArrayList<>();
        return CursoMapper.toDtoList(cursos);
    }



}
