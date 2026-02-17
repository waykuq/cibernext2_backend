package pe.edu.cibernext.catalogoacademico.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.catalogoacademico.config.FeignTokenRelayConfig;
import pe.edu.cibernext.catalogoacademico.dto.feign.AlumnoDto;

import java.util.List;

@FeignClient(name = "mcsv-auth",contextId = "AlumnoFeign", path = "/api/alumnos", configuration = FeignTokenRelayConfig.class)
public interface AlumnoFeign {

    @PostMapping
    AlumnoDto registrarAlumno(@RequestBody AlumnoDto dto);

    @PutMapping("/{id}")
    AlumnoDto actualizarAlumno(@RequestBody AlumnoDto dto, @PathVariable("id") Long id);

    @GetMapping("/{id}")
    AlumnoDto obtenerAlumnoPorId(@PathVariable("id") Long id);

    @GetMapping("/{id}/existe")
    Boolean verificarExistenciaPorId(@PathVariable("id") Long id);

    @GetMapping
    List<AlumnoDto> listarAlumnos();

    @DeleteMapping("/{id}")
    Void eliminarAlumno(@PathVariable("id") Long id);
}
