package pe.edu.cibernext.catalogoacademico.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.cibernext.catalogoacademico.dto.ConsultaPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.DocumentoPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeRespuestaDto;
import pe.edu.cibernext.catalogoacademico.dto.feign.AlumnoDto;
import pe.edu.cibernext.catalogoacademico.dto.feign.ProfesorDto;
import pe.edu.cibernext.catalogoacademico.dto.feign.UsuarioDto;
import pe.edu.cibernext.catalogoacademico.entity.*;
import pe.edu.cibernext.catalogoacademico.feign.AlumnoFeign;
import pe.edu.cibernext.catalogoacademico.feign.ProfesorFeign;
import pe.edu.cibernext.catalogoacademico.feign.UsuarioFeign;

import java.util.*;

@Component
@RequiredArgsConstructor
public class UnidadAprendizajeMapper {

    private final CursoMapper cursoMapper;

    private final AlumnoFeign alumnoFeign;
    private final ProfesorFeign profesorFeign;
    private final UsuarioFeign usuarioFeign;

    public static UnidadAprendizajeDto toDto(UnidadAprendizajeEntity entity) {
        UnidadAprendizajeDto dto = new UnidadAprendizajeDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setCodigo(entity.getCodigo());
        dto.setDescripcion(entity.getDescripcion());
        dto.setEstado(entity.getEstado());
        dto.setCursoId(entity.getCurso() != null ? entity.getCurso().getId() : null);
        dto.setCursoNombre(entity.getCurso() != null ? entity.getCurso().getNombre() : null);
        return dto;
    }

    public UnidadAprendizajeRespuestaDto toRespuestaDto(UnidadAprendizajeEntity entity) {
        UnidadAprendizajeRespuestaDto dto = new UnidadAprendizajeRespuestaDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setCodigo(entity.getCodigo());
        dto.setDescripcion(entity.getDescripcion());
        dto.setEstado(entity.getEstado());
        dto.setCurso(cursoMapper.toDto(entity.getCurso()));
        return dto;
    }

    public UnidadAprendizajeEntity toEntity(UnidadAprendizajeDto dto, CursoEntity curso) {
        UnidadAprendizajeEntity entity = new UnidadAprendizajeEntity();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
        entity.setDescripcion(dto.getDescripcion());
        entity.setEstado(dto.getEstado());
        entity.setCurso(curso);
        return entity;
    }

    /*
    public  ConsultaPorUnidadAprendizajeDto toConsultaDto(ConsultaEntity e) {
        ConsultaPorUnidadAprendizajeDto dto = new ConsultaPorUnidadAprendizajeDto();
        dto.setId(e.getId());
        dto.setTitulo(e.getTitulo());
        dto.setMensaje(e.getMensaje());
        dto.setFecha(e.getFecha());
       // dto.setEstado(e.isEstado());

        if (e.getAutor() != null) {
            Boolean alumnExist = alumnoFeign.verificarExistenciaPorId(e.getAutor());
            Boolean profesorExist = profesorFeign.verificarExistenciaPorId(e.getAutor());

            if(alumnExist){
                AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(e.getAutor());
                dto.setAutorId(alumnoDto.getId());
                dto.setAutorNombre(alumnoDto.getNombre());
                dto.setAutorApellido(alumnoDto.getApellido());
                dto.setAutorEmail(alumnoDto.getEmail());
            }else if (profesorExist){
                ProfesorDto profesorDto = profesorFeign.obtenerProfesorPorId(e.getAutor());
                dto.setAutorId(profesorDto.getId());
                dto.setAutorNombre(profesorDto.getNombre());
                dto.setAutorApellido(profesorDto.getApellido());
                dto.setAutorEmail(profesorDto.getEmail());
            }else{
                UsuarioDto usuarioDto = usuarioFeign.obtenerUsuarioPorId(e.getAutor());
                dto.setAutorId(usuarioDto.getId());
                dto.setAutorNombre(usuarioDto.getNombre());
                dto.setAutorApellido(usuarioDto.getApellido());
                dto.setAutorEmail(usuarioDto.getEmail());
            }

        } else {
            dto.setAutorTipo("USUARIO");
        }
        return dto;

    }*/

    /** Construye el árbol consulta -> respuestas a partir de todas las consultas de la unidad. */
   /* public List<ConsultaPorUnidadAprendizajeDto> toConsultaArbol(List<ConsultaEntity> consultas) {
        Map<Long, ConsultaPorUnidadAprendizajeDto> mapa = new HashMap<>();
        for (ConsultaEntity c : consultas) {
            mapa.put(c.getId(), toConsultaDto(c));
        }

        List<ConsultaPorUnidadAprendizajeDto> raices = new ArrayList<>();
        for (ConsultaEntity c : consultas) {
            if (c.getConsultaPadre() != null) {
                ConsultaPorUnidadAprendizajeDto padreDto = mapa.get(c.getConsultaPadre().getId());
                if (padreDto != null) {
                    padreDto.getRespuestas().add(mapa.get(c.getId()));
                } else {
                    raices.add(mapa.get(c.getId()));
                }
            } else {
                raices.add(mapa.get(c.getId()));
            }
        }
        ordenarRecursivoPorFechaDesc(raices);
        return raices;
    }*/


    private static void ordenarRecursivoPorFechaDesc(List<ConsultaPorUnidadAprendizajeDto> nodos) {
        nodos.sort(Comparator.comparing(ConsultaPorUnidadAprendizajeDto::getFecha,
                Comparator.nullsLast(Comparator.naturalOrder())).reversed());
        for (ConsultaPorUnidadAprendizajeDto n : nodos) {
            ordenarRecursivoPorFechaDesc(n.getRespuestas());
        }
    }

    public static DocumentoPorUnidadAprendizajeDto toDocumentoDto(DocumentoEntity e) {
        DocumentoPorUnidadAprendizajeDto dto = new DocumentoPorUnidadAprendizajeDto();
        dto.setId(e.getId());
        dto.setNombre(e.getNombre());
        dto.setDescripcion(e.getDescripcion());
        dto.setArchivo(e.getArchivo());
        if (e.getTipoDocumento() != null) {
            dto.setTipoDocumentoId(e.getTipoDocumento().getId());
            dto.setTipoDocumentoNombre(e.getTipoDocumento().getNombre());
            dto.setTipoDocumentoExtension(e.getTipoDocumento().getExtension());
        }
        return dto;
    }

    public static List<DocumentoPorUnidadAprendizajeDto> toDocumentoList(List<DocumentoEntity> entities) {
        List<DocumentoPorUnidadAprendizajeDto> list = new ArrayList<>();
        for (DocumentoEntity e : entities) {
            list.add(toDocumentoDto(e));
        }
        return list;
    }
}