package pe.edu.cibernext.consultas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.cibernext.consultas.dto.*;
import pe.edu.cibernext.consultas.dto.feign.AlumnoDto;
import pe.edu.cibernext.consultas.dto.feign.RegistroAlumnoDto;
import pe.edu.cibernext.consultas.dto.feign.UnidadAprendizajeDto;
import pe.edu.cibernext.consultas.dto.feign.UsuarioDto;
import pe.edu.cibernext.consultas.entity.ConsultaEntity;
import pe.edu.cibernext.consultas.exceptions.RecursoNoEncontradoException;
import pe.edu.cibernext.consultas.feign.*;
import pe.edu.cibernext.consultas.mapper.ConsultaMapper;
import pe.edu.cibernext.consultas.repository.ConsultaRepository;
import pe.edu.cibernext.consultas.service.ConsultaService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConsultaServiceImpl implements ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final ProfesorFeign profesorFeign;
    private final AlumnoFeign alumnoFeign;
    private final RegistroAlumnoFeign registroAlumnoFeign;
    private final UnidadAprendizajeFeign unidadAprendizajeFeign;
    private final UsuarioFeign usuarioFeign;

    @Override
    public List<ConsultaJerarquicaDto> listarConsultasProfesor(Long idProfesor) {
        if (!profesorFeign.verificarExistenciaPorId(idProfesor)) {
            throw new RecursoNoEncontradoException("Profesor no encontrado con ID: " + idProfesor);
        }
        
        // Obtener registros de alumno del profesor
        List<RegistroAlumnoDto> registros = registroAlumnoFeign.obtenerPorProfesor(idProfesor);
        List<Long> registroIds = registros.stream().map(RegistroAlumnoDto::getId).collect(Collectors.toList());
        
        if (registroIds.isEmpty()) {
            return List.of();
        }
        
        // Buscar consultas por esos registros
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByRegistroAlumnoIdIn(registroIds);

        List<ConsultaJerarquicaHelpDto> listConsultaConNombreAutor = consultas.stream().map(consult -> {
            UsuarioDto usuarioAutor = usuarioFeign.obtenerUsuarioPorId(consult.getAutor());
            return ConsultaJerarquicaHelpDto.builder()
                    .idConsulta(consult.getId())
                    .autor(consult.getAutor())
                    .nombre(usuarioAutor.getNombre())
                    .build();
        }).toList();

        // Obtener información de unidad y curso para cada consulta
        return consultas.stream().map(c -> {
            UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(c.getUnidadAprendizajeId());
            ConsultaJerarquicaHelpDto helpDto = listConsultaConNombreAutor.stream()
                    .filter(h -> h.getIdConsulta().equals(c.getId()))
                    .findFirst()
                    .orElse(null);
            String nombreAutor = helpDto != null ? helpDto.getNombre() : "Desconocido";
            return ConsultaMapper.toJerarquicoDto(c, nombreAutor, unidad.getNombre(), unidad.getCursoNombre());
        }).collect(Collectors.toList());
    }

    @Override
    public List<ConsultaJerarquicaDto> listarConsultasNoRespondidasProfesor(Long idProfesor) {
        if (!profesorFeign.verificarExistenciaPorId(idProfesor)) {
            throw new RecursoNoEncontradoException("Profesor no encontrado con ID: " + idProfesor);
        }
        
        // Obtener registros de alumno del profesor
        List<RegistroAlumnoDto> registros = registroAlumnoFeign.obtenerPorProfesor(idProfesor);
        List<Long> registroIds = registros.stream().map(RegistroAlumnoDto::getId).collect(Collectors.toList());
        
        if (registroIds.isEmpty()) {
            return List.of();
        }
        
        // Buscar consultas por esos registros
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByRegistroAlumnoIdIn(registroIds);
        
        // Filtrar las que no tienen respuesta del profesor
        consultas = consultas.stream()
                .filter(c -> c.getRespuestas() == null || 
                        c.getRespuestas().stream().noneMatch(r -> r.getAutor().equals(idProfesor)))
                .collect(Collectors.toList());

        List<ConsultaJerarquicaHelpDto> listConsultaConNombreAutor = consultas.stream().map(consult -> {
            UsuarioDto usuarioAutor = usuarioFeign.obtenerUsuarioPorId(consult.getAutor());
            return ConsultaJerarquicaHelpDto.builder()
                    .idConsulta(consult.getId())
                    .autor(consult.getAutor())
                    .nombre(usuarioAutor.getNombre())
                    .build();
        }).toList();

        return consultas.stream().map(c -> {
            UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(c.getUnidadAprendizajeId());
            ConsultaJerarquicaHelpDto helpDto = listConsultaConNombreAutor.stream()
                    .filter(h -> h.getIdConsulta().equals(c.getId()))
                    .findFirst()
                    .orElse(null);
            String nombreAutor = helpDto != null ? helpDto.getNombre() : "Desconocido";
            return ConsultaMapper.toJerarquicoDto(c, nombreAutor, unidad.getNombre(), unidad.getCursoNombre());
        }).collect(Collectors.toList());
    }

    @Override
    public List<ConsultaJerarquicaDto> listarConsultasAlumno(Long idAlumno) {
        if (!alumnoFeign.verificarExistenciaPorId(idAlumno)) {
            throw new RecursoNoEncontradoException("Alumno no encontrado con ID: " + idAlumno);
        }
        
        // Obtener registros del alumno
        List<RegistroAlumnoDto> registros = registroAlumnoFeign.obtenerPorAlumno(idAlumno);
        List<Long> registroIds = registros.stream().map(RegistroAlumnoDto::getId).collect(Collectors.toList());
        
        if (registroIds.isEmpty()) {
            return List.of();
        }
        
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByRegistroAlumnoIdIn(registroIds);
        
        List<ConsultaJerarquicaHelpDto> listConsultaConNombreAutor = consultas.stream().map(consult -> {
            UsuarioDto usuarioAutor = usuarioFeign.obtenerUsuarioPorId(consult.getAutor());
            return ConsultaJerarquicaHelpDto.builder()
                    .idConsulta(consult.getId())
                    .autor(consult.getAutor())
                    .nombre(usuarioAutor.getNombre())
                    .build();
        }).toList();

        return consultas.stream().map(c -> {
            UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(c.getUnidadAprendizajeId());
            ConsultaJerarquicaHelpDto helpDto = listConsultaConNombreAutor.stream()
                    .filter(h -> h.getIdConsulta().equals(c.getId()))
                    .findFirst()
                    .orElse(null);
            String nombreAutor = helpDto != null ? helpDto.getNombre() : "Desconocido";
            return ConsultaMapper.toJerarquicoDto(c, nombreAutor, unidad.getNombre(), unidad.getCursoNombre());
        }).collect(Collectors.toList());
    }

    @Override
    public List<ConsultaJerarquicaDto> listarConsultasNoRespondidasAlumno(Long idAlumno) {
        if (!alumnoFeign.verificarExistenciaPorId(idAlumno)) {
            throw new RecursoNoEncontradoException("Alumno no encontrado con ID: " + idAlumno);
        }
        
        // Obtener registros del alumno
        List<RegistroAlumnoDto> registros = registroAlumnoFeign.obtenerPorAlumno(idAlumno);
        List<Long> registroIds = registros.stream().map(RegistroAlumnoDto::getId).collect(Collectors.toList());
        
        if (registroIds.isEmpty()) {
            return List.of();
        }
        
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByRegistroAlumnoIdIn(registroIds);
        
        // Filtrar las que no tienen respuesta del profesor correspondiente
        consultas = consultas.stream()
                .filter(c -> {
                    RegistroAlumnoDto registro = registros.stream()
                            .filter(r -> r.getId().equals(c.getRegistroAlumnoId()))
                            .findFirst()
                            .orElse(null);
                    if (registro == null) return false;
                    
                    return c.getRespuestas() == null || 
                            c.getRespuestas().stream()
                                    .noneMatch(r -> r.getAutor().equals(registro.getProfesorId()));
                })
                .collect(Collectors.toList());

        List<ConsultaJerarquicaHelpDto> listConsultaConNombreAutor = consultas.stream().map(consult -> {
            UsuarioDto usuarioAutor = usuarioFeign.obtenerUsuarioPorId(consult.getAutor());
            return ConsultaJerarquicaHelpDto.builder()
                    .idConsulta(consult.getId())
                    .autor(consult.getAutor())
                    .nombre(usuarioAutor.getNombre())
                    .build();
        }).toList();

        return consultas.stream().map(c -> {
            UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(c.getUnidadAprendizajeId());
            ConsultaJerarquicaHelpDto helpDto = listConsultaConNombreAutor.stream()
                    .filter(h -> h.getIdConsulta().equals(c.getId()))
                    .findFirst()
                    .orElse(null);
            String nombreAutor = helpDto != null ? helpDto.getNombre() : "Desconocido";
            return ConsultaMapper.toJerarquicoDto(c, nombreAutor, unidad.getNombre(), unidad.getCursoNombre());
        }).collect(Collectors.toList());
    }

    @Override
    public List<ConsultaJerarquicaDto> listarConsultasUnidadAprendizaje(Long idUnidad) {
        if (!unidadAprendizajeFeign.verificarExistenciaPorId(idUnidad)) {
            throw new RecursoNoEncontradoException("Unidad de aprendizaje no encontrada con ID: " + idUnidad);
        }
        
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByUnidadAprendizaje(idUnidad);

        List<ConsultaJerarquicaHelpDto> listConsultaConNombreAutor = consultas.stream().map(consult -> {
            UsuarioDto usuarioAutor = usuarioFeign.obtenerUsuarioPorId(consult.getAutor());
            return ConsultaJerarquicaHelpDto.builder()
                    .idConsulta(consult.getId())
                    .autor(consult.getAutor())
                    .nombre(usuarioAutor.getNombre())
                    .build();
        }).toList();

        UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(idUnidad);
        
        return consultas.stream().map(c -> {
            ConsultaJerarquicaHelpDto helpDto = listConsultaConNombreAutor.stream()
                    .filter(h -> h.getIdConsulta().equals(c.getId()))
                    .findFirst()
                    .orElse(null);
            String nombreAutor = helpDto != null ? helpDto.getNombre() : "Desconocido";
            return ConsultaMapper.toJerarquicoDto(c, nombreAutor, unidad.getNombre(), unidad.getCursoNombre());
        }).collect(Collectors.toList());
    }

    @Override
    public List<ConsultaPorUnidadAprendizajeDto> listarConsultasArbolPorUnidad(Long idUnidad) {
        if (!unidadAprendizajeFeign.verificarExistenciaPorId(idUnidad)) {
            throw new RecursoNoEncontradoException("Unidad de aprendizaje no encontrada con ID: " + idUnidad);
        }
        
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByUnidadAprendizaje(idUnidad);
        
        return consultas.stream()
                .map(this::convertirConsultaConRespuestas)
                .collect(Collectors.toList());
    }

    private ConsultaPorUnidadAprendizajeDto convertirConsultaConRespuestas(ConsultaEntity consulta) {
        UsuarioDto autor = usuarioFeign.obtenerUsuarioPorId(consulta.getAutor());
        ConsultaPorUnidadAprendizajeDto dto = ConsultaMapper.toConsultaPorUnidadDto(consulta, autor);
        
        // Mapear respuestas recursivamente
        if (consulta.getRespuestas() != null && !consulta.getRespuestas().isEmpty()) {
            List<ConsultaPorUnidadAprendizajeDto> respuestasDto = consulta.getRespuestas().stream()
                    .map(this::convertirConsultaConRespuestas)
                    .collect(Collectors.toList());
            dto.setRespuestas(respuestasDto);
        }
        
        return dto;
    }

    @Override
    @Transactional
    public ConsultaResponseDto registrarConsulta(ConsultaRequestDto dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Solicitud nula");
        }

        String titulo = dto.getTitulo();
        if (titulo != null) {
            titulo = titulo.trim();
            if (titulo.isEmpty()) {
                titulo = null;
            } else if (titulo.length() > 200) {
                throw new IllegalArgumentException("Titulo excede 200 caracteres");
            }
        }

        // Validar mensaje
        String mensaje = dto.getMensaje();
        if (mensaje == null || (mensaje = mensaje.trim()).isEmpty()) {
            throw new IllegalArgumentException("Mensaje obligatorio");
        }
        if (mensaje.length() > 2000) {
            throw new IllegalArgumentException("Mensaje excede 2000 caracteres");
        }

        // Validar unidad
        Long unidadId = dto.getUnidadAprendizajeId();
        if (unidadId == null) {
            throw new IllegalArgumentException("unidadAprendizajeId obligatorio");
        }
        if (!unidadAprendizajeFeign.verificarExistenciaPorId(unidadId)) {
            throw new IllegalArgumentException("Unidad no encontrada");
        }
        
        UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(unidadId);

        // Usuario (puede ser alumno o profesor)
        Long usuarioId = dto.getUsuarioId();
        if (usuarioId == null) throw new IllegalArgumentException("usuarioId obligatorio");
        UsuarioDto autor = usuarioFeign.obtenerUsuarioPorId(usuarioId);

        // Validar registro alumno
        Long registroId = dto.getRegistroAlumnoId();
        if (registroId == null) {
            // obtenerlo con el id del alumno + id del curso
            RegistroAlumnoDto registro = registroAlumnoFeign.obtenerPorCursoYAlumno(unidad.getCursoId(), autor.getId());
            if (registro == null) {
                throw new IllegalArgumentException("No existe registro del alumno para esta unidad/curso");
            }
            registroId = registro.getId();
        } else {
            // Verificar que existe el registro
            if (!registroAlumnoFeign.verificarExistenciaPorId(registroId)) {
                throw new IllegalArgumentException("Registro alumno no encontrado");
            }
        }

        // Crear entidad
        ConsultaEntity consulta = new ConsultaEntity();
        consulta.setTitulo(titulo);
        consulta.setMensaje(mensaje);
        consulta.setAutor(autor.getId());
        consulta.setRegistroAlumnoId(registroId);
        consulta.setUnidadAprendizajeId(unidadId);

        // Validar y asignar consulta padre (opcional)
        Long padreId = dto.getConsultaPadreId();
        if (padreId != null) {
            ConsultaEntity padre = consultaRepository.findById(padreId)
                    .orElseThrow(() -> new IllegalArgumentException("Consulta padre no encontrada"));
            consulta.setConsultaPadre(padre);
        }

        ConsultaEntity guardada = consultaRepository.save(consulta);
        return ConsultaMapper.toResponseDto(guardada);
    }

    @Override
    @Transactional
    public ConsultaResponseDto registrarRespuesta(RespuestaProfesorDto dto) {
        UsuarioDto profesor = usuarioFeign.obtenerUsuarioPorId(dto.getProfesorId());

        ConsultaEntity consultaPadre = consultaRepository.findById(dto.getConsultaPadreId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Consulta padre no encontrada"));
        
        ConsultaEntity respuesta = new ConsultaEntity();
        respuesta.setMensaje(dto.getMensaje());
        respuesta.setTitulo(dto.getTitulo());
        respuesta.setFecha(LocalDateTime.now());
        respuesta.setEstado(true);
        respuesta.setAutor(profesor.getId());
        respuesta.setConsultaPadre(consultaPadre);
        respuesta.setUnidadAprendizajeId(consultaPadre.getUnidadAprendizajeId());
        
        return ConsultaMapper.toResponseDto(consultaRepository.save(respuesta));
    }

    @Override
    public List<ConsultaConRespuestaDto> listarRespondidasProfesor(Long idProfesor) {
        if (!profesorFeign.verificarExistenciaPorId(idProfesor)) {
            throw new RecursoNoEncontradoException("Profesor no encontrado con ID: " + idProfesor);
        }

        // Obtener registros de alumno del profesor
        List<RegistroAlumnoDto> registros = registroAlumnoFeign.obtenerPorProfesor(idProfesor);
        List<Long> registroIds = registros.stream().map(RegistroAlumnoDto::getId).collect(Collectors.toList());
        
        if (registroIds.isEmpty()) {
            return List.of();
        }
        
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByRegistroAlumnoIdIn(registroIds);

        // Filtrar solo las que ya tienen respuesta de ese profesor
        return consultas.stream()
                .filter(c ->
                        c.getRespuestas() != null &&
                        c.getRespuestas().stream()
                                .anyMatch(r -> r.getAutor().equals(idProfesor)))
                .map(c -> {
                    RegistroAlumnoDto registro = registroAlumnoFeign.obtenerPorId(c.getRegistroAlumnoId());
                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(registro.getAlumnoId());
                    UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(c.getUnidadAprendizajeId());
                    return ConsultaMapper.toDto(c, alumnoDto.getNombre(), unidad.getNombre(), registro.getNombreCurso(), idProfesor);
                })
                .toList();
    }

    @Override
    public List<ConsultaConRespuestaDto> listarNoRespondidasProfesor(Long idProfesor) {
        if (!profesorFeign.verificarExistenciaPorId(idProfesor)) {
            throw new RecursoNoEncontradoException("Profesor no encontrado con ID: " + idProfesor);
        }

        // Obtener registros de alumno del profesor
        List<RegistroAlumnoDto> registros = registroAlumnoFeign.obtenerPorProfesor(idProfesor);
        List<Long> registroIds = registros.stream().map(RegistroAlumnoDto::getId).collect(Collectors.toList());
        
        if (registroIds.isEmpty()) {
            return List.of();
        }
        
        List<ConsultaEntity> consultas = consultaRepository.findConsultasByRegistroAlumnoIdIn(registroIds);

        // Filtrar las que no tienen respuesta de ese profesor
        return consultas.stream()
                .filter(c -> c.getRespuestas() == null ||
                        c.getRespuestas().stream()
                                .noneMatch(r -> r.getAutor().equals(idProfesor)))
                .map(c -> {
                    RegistroAlumnoDto registro = registroAlumnoFeign.obtenerPorId(c.getRegistroAlumnoId());
                    AlumnoDto alumnoDto = alumnoFeign.obtenerAlumnoPorId(registro.getAlumnoId());
                    UnidadAprendizajeDto unidad = unidadAprendizajeFeign.obtenerPorId(c.getUnidadAprendizajeId());
                    return ConsultaMapper.toDto(c, alumnoDto.getNombre(), unidad.getNombre(), registro.getNombreCurso(), idProfesor);
                })
                .toList();
    }
}
