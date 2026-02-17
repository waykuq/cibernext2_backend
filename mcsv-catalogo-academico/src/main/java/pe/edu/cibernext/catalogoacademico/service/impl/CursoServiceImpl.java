package pe.edu.cibernext.catalogoacademico.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.catalogoacademico.dto.AlumnoCursoDto;
import pe.edu.cibernext.catalogoacademico.dto.CursoDto;
import pe.edu.cibernext.catalogoacademico.dto.ProfesorCursoDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajePorCursoDto;
import pe.edu.cibernext.catalogoacademico.dto.feign.AlumnoDto;
import pe.edu.cibernext.catalogoacademico.dto.feign.ProfesorDto;
import pe.edu.cibernext.catalogoacademico.entity.CursoEntity;
import pe.edu.cibernext.catalogoacademico.feign.AlumnoFeign;
import pe.edu.cibernext.catalogoacademico.feign.ProfesorFeign;
import pe.edu.cibernext.catalogoacademico.mapper.CursoMapper;
import pe.edu.cibernext.catalogoacademico.repository.CursoRepository;
import pe.edu.cibernext.catalogoacademico.service.CursoService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;
    private final AlumnoFeign alumnoFeign;
    private final ProfesorFeign profesorFeign;

    @Override
    public CursoDto buscarPorId(Long id) {
        CursoEntity curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
        return CursoMapper.toDto(curso);
    }

    @Override
    public boolean verificarExistenciaPorId(Long id) {
        return cursoRepository.existsById(id);
    }

    @Override
    public List<CursoDto> listarTodos() {
        return CursoMapper.toDtoList(cursoRepository.findAll());
    }

    @Override
    public CursoDto registrar(CursoDto dto) {
        if (cursoRepository.existsByCodigo(dto.getCodigo())) {
            throw new RuntimeException("El código ya está registrado");
        }
        CursoEntity nuevo = CursoMapper.toEntity(dto);
        return CursoMapper.toDto(cursoRepository.save(nuevo));
    }

    @Override
    public CursoDto actualizar(CursoDto dto) {
        CursoEntity curso = cursoRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        curso.setCodigo(dto.getCodigo());
        curso.setNombre(dto.getNombre());
        curso.setDescripcion(dto.getDescripcion());
        return CursoMapper.toDto(cursoRepository.save(curso));
    }

    @Override
    public void eliminarPorId(Long id) {
        cursoRepository.deleteById(id);
    }

    @Override
    public List<AlumnoCursoDto> listarAlumnosPorCurso(Long idCurso) {
        CursoEntity curso = cursoRepository.findById(idCurso)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + idCurso));

        /*List<AlumnoDto> alumnos = curso.getRegistrosAlumnos().stream()
                .map(e->{
                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getIdAlumno());
                    return alumnoDto;
                })
                .toList();*/

        List<AlumnoDto> alumnos = new ArrayList<>();

        return CursoMapper.toAlumnoCursoList(alumnos);
    }

    @Override
    public List<ProfesorCursoDto> listarProfesoresPorCurso(Long idCurso) {
        if (!cursoRepository.existsById(idCurso)) {
            throw new RuntimeException("Curso no encontrado con ID: " + idCurso);
        }
       // return cursoRepository.listarProfesoresPorCurso(idCurso);
        return null;
    }

    @Override
    public List<UnidadAprendizajePorCursoDto> listarUnidadesArbolPorCurso(Long idCurso) {
        if (!cursoRepository.existsById(idCurso)) {
            throw new RuntimeException("Curso no encontrado con ID: " + idCurso);
        }
        // Trae todas las unidades del curso (con su padre) y construye el árbol vía mapper
        var unidades = cursoRepository.listarUnidadesPorCurso(idCurso);
        return CursoMapper.toUnidadesArbolPorCurso(unidades);
    }

    @Override
    public List<CursoDto> buscarPorFiltro(String filtro) {
        var cursos = cursoRepository.buscarPorFiltro(filtro);
        return CursoMapper.toDtoList(cursos);
    }

    @Override
    public void asignarProfesor(Long cursoId, Long profesorId) {
        CursoEntity curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + cursoId));

        ProfesorDto profesor = profesorFeign.obtenerProfesorPorId(profesorId);

        //curso.getProfesores().add(profesor);  // Debemos crearr la tabla intermedia y
        cursoRepository.save(curso);
    }



}
