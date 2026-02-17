package pe.edu.cibernext.catalogoacademico.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.catalogoacademico.dto.CursoDocumentoDto;
import pe.edu.cibernext.catalogoacademico.dto.CursoDto;
import pe.edu.cibernext.catalogoacademico.entity.CursoEntity;
import pe.edu.cibernext.catalogoacademico.exceptions.RecursoNoEncontradoException;
import pe.edu.cibernext.catalogoacademico.feign.AlumnoFeign;
import pe.edu.cibernext.catalogoacademico.mapper.CursoMapper;
import pe.edu.cibernext.catalogoacademico.service.AlumnoRRService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumnoRRServiceImpl implements AlumnoRRService {

    //private final AlumnoRepository alumnoRepository;
   /* private final AlumnoFeign alumnoFeign;
    private final RegistroAlumnoRepository registroAlumnoRepository;



    @Override
    public List<CursoDto> listarCursos(Long idAlumno) {
        if (!alumnoFeign.verificarExistenciaPorId(idAlumno)) {
            throw new RecursoNoEncontradoException("Alumno no encontrado con ID: " + idAlumno);
        }
        List<CursoEntity> cursos = registroAlumnoRepository.listarCursosPorAlumno(idAlumno);
        return CursoMapper.toDtoList(cursos);
    }

    @Override
    public List<CursoDocumentoDto> listarCursosConDocumentos(Long idAlumno) {
        if (!alumnoFeign.verificarExistenciaPorId(idAlumno)) {
            throw new RecursoNoEncontradoException("Alumno no encontrado con ID: " + idAlumno);
        }

        List<CursoEntity> cursos = registroAlumnoRepository.listarCursosPorAlumno(idAlumno);

        return cursos.stream()
                .flatMap(curso -> curso.getUnidades().stream()
                        .flatMap(unidad -> unidad.getDocumentos().stream().map(documento -> {
                            CursoDocumentoDto dto = new CursoDocumentoDto();

                            dto.setCursoId(curso.getId());
                            dto.setCursoCodigo(curso.getCodigo());
                            dto.setCursoNombre(curso.getNombre());
                            dto.setCursoDescripcion(curso.getDescripcion());

                            dto.setUnidadId(unidad.getId());
                            dto.setUnidadNombre(unidad.getNombre());
                            dto.setUnidadCodigo(unidad.getCodigo());
                            dto.setUnidadDescripcion(unidad.getDescripcion());
                            dto.setUnidadEstado(unidad.getEstado());

                            dto.setDocumentoId(documento.getId());
                            dto.setDocumentoNombre(documento.getNombre());
                            dto.setDocumentoArchivo(documento.getArchivo());
                            dto.setDocumentoDescripcion(documento.getDescripcion());

                            if (documento.getTipoDocumento() != null) {
                                dto.setTipoDocumentoId(documento.getTipoDocumento().getId());
                                dto.setTipoDocumentoNombre(documento.getTipoDocumento().getNombre());
                                dto.setTipoDocumentoExtension(documento.getTipoDocumento().getExtension());
                            }

                            return dto;
                        })))
                .toList();
    }*/


}
