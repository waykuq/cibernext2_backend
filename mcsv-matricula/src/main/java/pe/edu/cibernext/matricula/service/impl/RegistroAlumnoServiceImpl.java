package pe.edu.cibernext.matricula.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.matricula.dto.RegistroAlumnoRequestDto;
import pe.edu.cibernext.matricula.dto.RegistroAlumnoResponseDto;
import pe.edu.cibernext.matricula.dto.feign.AlumnoDto;
import pe.edu.cibernext.matricula.dto.feign.CursoDto;
import pe.edu.cibernext.matricula.dto.feign.ProfesorDto;
import pe.edu.cibernext.matricula.entity.RegistroAlumnoEntity;
import pe.edu.cibernext.matricula.feign.AlumnoFeign;
import pe.edu.cibernext.matricula.feign.CursoFeign;
import pe.edu.cibernext.matricula.feign.ProfesorFeign;
import pe.edu.cibernext.matricula.mapper.RegistroAlumnoMapper;
import pe.edu.cibernext.matricula.repository.RegistroAlumnoRepository;
import pe.edu.cibernext.matricula.service.RegistroAlumnoService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroAlumnoServiceImpl implements RegistroAlumnoService {

    private final RegistroAlumnoRepository registroRepo;
    private final CursoFeign cursoFeign;
    private final AlumnoFeign alumnoFeign;
    private final ProfesorFeign profesorFeign;

    @Override
    public RegistroAlumnoResponseDto registrar(RegistroAlumnoRequestDto request) {
        var curso = cursoFeign.obtenerPorId(request.getCursoId());

        var alumno = alumnoFeign.obtenerAlumnoPorId(request.getAlumnoId());

        var profesor = profesorFeign.obtenerProfesorPorId(request.getProfesorId());

        /*
        // La consulta se debe hacer sobre la tabla INTERMEDIA curso_profesor
        boolean profesorAsignado = curso.getProfesores().stream()
                .anyMatch(p -> p.getId().equals(profesor.getId()));

        if (!profesorAsignado) {
            throw new RuntimeException("El profesor con ID " + profesor.getId() +
                    " no está asignado al curso con ID " + curso.getId());
        }

        */

        RegistroAlumnoEntity entity = new RegistroAlumnoEntity();
        entity.setIdCurso(curso.getId());
        entity.setIdAlumno(alumno.getId());
        entity.setIdProfesor(profesor.getId());

        RegistroAlumnoEntity saved = registroRepo.save(entity);

        AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(saved.getIdAlumno());
        ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(saved.getIdProfesor());
        CursoDto cursoDto = cursoFeign.obtenerPorId(saved.getIdCurso());

        return RegistroAlumnoMapper.toDto(saved,alumnoDto,profesorDto,cursoDto);
    }

    @Override
    public List<RegistroAlumnoResponseDto> listar() {
        return registroRepo.findAll().stream()
                .map(
                        e->{
                            AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getIdAlumno());
                            ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(e.getIdProfesor());
                            CursoDto cursoDto = cursoFeign.obtenerPorId(e.getIdCurso());
                            return RegistroAlumnoMapper.toDto(e,alumnoDto,profesorDto,cursoDto);
                        }


                )
                .toList();
    }

    @Override
    public RegistroAlumnoResponseDto obtenerPorId(Long id) {
        return registroRepo.findById(id)
                .map(
                        e->{
                            AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getIdAlumno());
                            ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(e.getIdProfesor());
                            CursoDto cursoDto = cursoFeign.obtenerPorId(e.getIdCurso());
                            return RegistroAlumnoMapper.toDto(e,alumnoDto,profesorDto,cursoDto);
                        })
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));
    }

    @Override
    public void eliminar(Long id) {
        registroRepo.deleteById(id);
    }

    @Override
    public List<RegistroAlumnoResponseDto> buscarPorFiltro(String filtro) {
        return null;
      /*  return registroRepo.buscarPorFiltro(filtro)
                .stream()
                .map(registro -> {
                    RegistroAlumnoResponseDto dto = new RegistroAlumnoResponseDto();
                    dto.setId(registro.getId());
                    dto.setFechaInscripcion(registro.getFechaInscripcion());

                    dto.setCursoId(registro.getCurso().getId());
                    dto.setNombreCurso(registro.getCurso().getNombre());

                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(registro.getIdAlumno());

                    dto.setAlumnoId(alumnoDto.getId());
                    dto.setNombreAlumno(alumnoDto.getNombre() + " " + alumnoDto.getApellido());
                    dto.setCorreoAlumno(alumnoDto.getEmail());
                    dto.setCodigoAlumno(alumnoDto.getCodigoAlumno());

                    ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(registro.getIdProfesor());


                    // Se debe obtener los profesores de la tabla intermedia curso_profesor
                    registro.getCurso().getProfesores().stream().findFirst().ifPresent(prof -> {
                        dto.setProfesorId(prof.getId());
                        dto.setNombreProfesor(prof.getNombre() + " " + prof.getApellido());
                        dto.setCorreoProfesor(prof.getEmail());
                        dto.setCodigoProfesor(prof.getCodigoProfesor());
                    });



                    return dto;
                })
                .toList();*/
    }

    @Override
    public List<RegistroAlumnoResponseDto> obtenerPorProfesor(Long idProfesor) {
        return registroRepo.findByIdProfesor(idProfesor).stream()
                .map(e -> {
                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getIdAlumno());
                    ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(e.getIdProfesor());
                    CursoDto cursoDto = cursoFeign.obtenerPorId(e.getIdCurso());

                    return RegistroAlumnoMapper.toDto(e, alumnoDto, profesorDto,cursoDto);
                })
                .toList();
    }

    @Override
    public List<RegistroAlumnoResponseDto> obtenerPorAlumno(Long idAlumno) {

        List<RegistroAlumnoEntity> registroAlumnoEntity =  registroRepo.findByIdAlumno(idAlumno);

        List<RegistroAlumnoResponseDto> responseDtos = registroAlumnoEntity.stream()
                .map(e -> {
                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getIdAlumno());
                    ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(e.getIdProfesor());
                    CursoDto cursoDto = cursoFeign.obtenerPorId(e.getIdCurso());
                    return RegistroAlumnoMapper.toDto(e, alumnoDto, profesorDto,cursoDto);
                })
                .toList();

        return  responseDtos;
    }

    @Override
    public RegistroAlumnoResponseDto obtenerPorCursoYAlumno(Long cursoId, Long idAlumno) {
        return registroRepo.findByIdCursoAndIdAlumno(cursoId, idAlumno)
                .map(e -> {
                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getIdAlumno());
                    ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(e.getIdProfesor());
                    CursoDto cursoDto = cursoFeign.obtenerPorId(e.getIdCurso());
                    return RegistroAlumnoMapper.toDto(e, alumnoDto, profesorDto,cursoDto);
                })
                .orElseThrow(() -> new RuntimeException("Registro no encontrado para curso " + cursoId + " y alumno " + idAlumno));
    }

    @Override
    public Boolean verificarExistenciaPorId(Long id) {
        return registroRepo.existsById(id);
    }

}