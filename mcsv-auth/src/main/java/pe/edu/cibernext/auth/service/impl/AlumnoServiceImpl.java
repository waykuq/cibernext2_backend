package pe.edu.cibernext.auth.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.auth.dto.AlumnoDto;
import pe.edu.cibernext.auth.entity.AlumnoEntity;
import pe.edu.cibernext.auth.entity.RolEntity;
import pe.edu.cibernext.auth.exception.RecursoNoEncontradoException;
import pe.edu.cibernext.auth.mapper.AlumnoMapper;
import pe.edu.cibernext.auth.repository.AlumnoRepository;
import pe.edu.cibernext.auth.repository.RolRepository;
import pe.edu.cibernext.auth.service.AlumnoService;
import pe.edu.cibernext.auth.util.CodeGeneratorRandom;

import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final RolRepository rolRepository;
  //  private final CursoRepository cursoRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailSenderService emailSenderService;

    @Value("${spring.application.name}")
    private String nombreApp;

    @Override
    public AlumnoDto buscarPorId(Long id) {
        AlumnoEntity alumno = alumnoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alumno no encontrado con ID: " + id));
        return AlumnoMapper.toDto(alumno);
    }

    @Override
    public boolean verificarExistenciaPorId(Long id) {
        return alumnoRepository.existsById(id);
    }

    @Override
    public List<AlumnoDto> listarTodos() {
        return alumnoRepository.findAll()
                .stream()
                .map(AlumnoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AlumnoDto registrar(AlumnoDto dto) {
        RolEntity rol = rolRepository.findById(dto.getRolId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado con ID: " + dto.getRolId()));

        if (!"ALUMNO".equalsIgnoreCase(rol.getNombre())) {
            throw new IllegalArgumentException("El rol asignado no es válido para un Alumno.");
        }

        AlumnoEntity alumno = AlumnoMapper.toEntity(dto);

        String passwordInicial = UUID.randomUUID().toString().substring(0, 6);
        //String passwordEncriptada = passwordEncoder.encode(passwordInicial);
        String passwordEncriptada = "******";
        alumno.setPassword(passwordEncriptada);

        long totalAlumnos = alumnoRepository.count();
        String codigoAlumno = CodeGeneratorRandom.generarCodigoUnico("A", totalAlumnos);
        String correoInstitucional = codigoAlumno.toLowerCase() + "@cibernext.edu.pe";

        alumno.setCodigoAlumno(codigoAlumno);
        alumno.setCorreoInstitucional(correoInstitucional);

        alumno.setRoles(new HashSet<>(List.of(rol)));

        AlumnoEntity guardado = alumnoRepository.save(alumno);

        emailSenderService.enviarEmail(
                guardado.getEmail(),
                "Tu cuenta en " + nombreApp + " ha sido creada correctamente. Aquí tienes tu contraseña inicial para acceder a la plataforma.",
                guardado.getNombre(),
                passwordInicial
        );

        return AlumnoMapper.toDto(guardado);
    }

    @Override
    public AlumnoDto actualizar(Long id, AlumnoDto dto) {
        AlumnoEntity alumno = alumnoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alumno no encontrado con ID: " + id));

        alumno.setNombre(dto.getNombre());
        alumno.setApellido(dto.getApellido());
        alumno.setDni(dto.getDni());
        alumno.setTelefono(dto.getTelefono());
        alumno.setEmail(dto.getEmail());
        alumno.setCodigoAlumno(dto.getCodigoAlumno());
        alumno.setCorreoInstitucional(dto.getCorreoPersonal());
        alumno.setPais(dto.getPais());
        alumno.setFotoPerfil(dto.getFotoPerfil());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            //alumno.setPassword(passwordEncoder.encode(dto.getPassword()));
            alumno.setPassword("****");
        }

        if (dto.getRolId() != null) {
            RolEntity rol = rolRepository.findById(dto.getRolId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado con ID: " + dto.getRolId()));

            if (!"ALUMNO".equalsIgnoreCase(rol.getNombre())) {
                throw new IllegalArgumentException("El rol asignado no es válido para un Alumno.");
            }

            alumno.setRoles(new HashSet<>(List.of(rol)));
        }

        AlumnoEntity actualizado = alumnoRepository.save(alumno);
        return AlumnoMapper.toDto(actualizado);
    }


    @Override
    public void eliminarPorId(Long id) {
        if (!alumnoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Alumno no encontrado con ID: " + id);
        }
        alumnoRepository.deleteById(id);
    }


    @Override
    public List<AlumnoDto> buscarPorFiltro(String filtro) {
        List<AlumnoEntity> alumnos = alumnoRepository.buscarPorFiltro(filtro);
        return alumnos.stream()
                .map(AlumnoMapper::toDto)
                .toList();
    }

}
