package pe.edu.cibernext.consultas.mapper;

import pe.edu.cibernext.consultas.dto.*;
import pe.edu.cibernext.consultas.dto.feign.RolDto;
import pe.edu.cibernext.consultas.dto.feign.UsuarioDto;
import pe.edu.cibernext.consultas.entity.ConsultaEntity;

import java.util.List;
import java.util.stream.Collectors;

public class ConsultaMapper {

    public static ConsultaConRespuestaDto toDto(ConsultaEntity consulta, String nombreAlumno, String nombreUnidad, String nombreCurso, Long idProfesor) {
        ConsultaConRespuestaDto dto = new ConsultaConRespuestaDto();
        dto.setId(consulta.getId());
        dto.setTitulo(consulta.getTitulo());
        dto.setMensaje(consulta.getMensaje());
        dto.setFecha(consulta.getFecha().toString());
        dto.setUnidad(nombreUnidad);
        dto.setNombreAlumno(nombreAlumno);
        dto.setCurso(nombreCurso);

        if (consulta.getRespuestas() != null) {
            consulta.getRespuestas().stream()
                    .filter(r -> r.getAutor().equals(idProfesor))
                    .findFirst()
                    .ifPresent(r -> dto.setRespuesta(r.getMensaje()));
        }

        return dto;
    }

    public static ConsultaJerarquicaDto toJerarquicoDto(ConsultaEntity consulta, String nombreAutor, String nombreUnidad, String nombreCurso) {
        ConsultaJerarquicaDto dto = new ConsultaJerarquicaDto();
        dto.setId(consulta.getId());
        dto.setTitulo(consulta.getTitulo());
        dto.setMensaje(consulta.getMensaje());
        dto.setFecha(consulta.getFecha().toString());
        dto.setNombreAutor(nombreAutor);
        dto.setUnidad(nombreUnidad);
        dto.setCurso(nombreCurso);

        dto.setIdAutor(consulta.getAutor());
        dto.setIdUnidad(consulta.getUnidadAprendizajeId());
        dto.setIdRegistroAlumno(consulta.getRegistroAlumnoId());

        if (consulta.getRespuestas() != null && !consulta.getRespuestas().isEmpty()) {
            List<ConsultaJerarquicaDto> respuestasDto = consulta.getRespuestas().stream()
                    .map(e -> ConsultaMapper.toJerarquicoDto(e, nombreAutor, nombreUnidad, nombreCurso))
                    .collect(Collectors.toList());
            dto.setRespuestas(respuestasDto);
        }
        return dto;
    }

    public static List<ConsultaJerarquicaDto> toJerarquicoDtoList(
            List<ConsultaEntity> consultas,
            List<ConsultaJerarquicaHelpDto> listConsultaConNombreAutor,
            String nombreUnidad,
            String nombreCurso) {
        return consultas.stream()
                .map(consult -> {
                    ConsultaJerarquicaHelpDto consultaEncontradaConAutor = listConsultaConNombreAutor.stream()
                            .filter(cons ->
                                    cons.getIdConsulta().equals(consult.getId()) &&
                                            cons.getAutor().equals(consult.getAutor())
                            ).findFirst().orElse(null);

                    String nombreAutor = consultaEncontradaConAutor != null 
                            ? consultaEncontradaConAutor.getNombre() 
                            : "Desconocido";
                    
                    return ConsultaMapper.toJerarquicoDto(consult, nombreAutor, nombreUnidad, nombreCurso);
                })
                .collect(Collectors.toList());
    }

    public static ConsultaResponseDto toResponseDto(ConsultaEntity consulta) {
        if (consulta == null) return null;
        ConsultaResponseDto dto = new ConsultaResponseDto();
        dto.setId(consulta.getId());
        dto.setTitulo(consulta.getTitulo());
        dto.setMensaje(consulta.getMensaje());
        dto.setFecha(consulta.getFecha());
        dto.setEstado(Boolean.TRUE.equals(consulta.getEstado()));

        dto.setAutorId(consulta.getAutor() != null ? consulta.getAutor() : null);
        dto.setUnidadAprendizajeId(consulta.getUnidadAprendizajeId());
        dto.setConsultaPadreId(consulta.getConsultaPadre() != null ? consulta.getConsultaPadre().getId() : null);

        return dto;
    }

    public static ConsultaPorUnidadAprendizajeDto toConsultaPorUnidadDto(
            ConsultaEntity consulta,
            UsuarioDto autor) {
        if (consulta == null) return null;
        
        ConsultaPorUnidadAprendizajeDto dto = new ConsultaPorUnidadAprendizajeDto();
        dto.setId(consulta.getId());
        dto.setTitulo(consulta.getTitulo());
        dto.setMensaje(consulta.getMensaje());
        dto.setFecha(consulta.getFecha());
        dto.setEstado(Boolean.TRUE.equals(consulta.getEstado()));

        // Información del autor
        if (autor != null) {
            dto.setAutorId(autor.getId());
            dto.setAutorNombre(autor.getNombre());
            dto.setAutorApellido(autor.getApellido());
            dto.setAutorEmail(autor.getEmail());
            
            // Determinar tipo de autor basado en roles
            if (autor.getRoles() != null && !autor.getRoles().isEmpty()) {
                String tipoAutor = autor.getRoles().stream()
                        .map(RolDto::getNombre)
                        .filter(rol -> rol.equalsIgnoreCase("PROFESOR") || rol.equalsIgnoreCase("ALUMNO"))
                        .findFirst()
                        .orElse("USUARIO");
                dto.setAutorTipo(tipoAutor);
            } else {
                dto.setAutorTipo("USUARIO");
            }
        }

        return dto;
    }
}

