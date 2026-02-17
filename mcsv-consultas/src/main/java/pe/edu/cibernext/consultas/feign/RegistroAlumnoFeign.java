package pe.edu.cibernext.consultas.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.consultas.config.FeignTokenRelayConfig;
import pe.edu.cibernext.consultas.dto.feign.RegistroAlumnoDto;

import java.util.List;

@FeignClient(name = "mcsv-matricula", contextId = "RegistroAlumnoFeign", path = "/api/registro-alumno", configuration = FeignTokenRelayConfig.class)
public interface RegistroAlumnoFeign {

    @GetMapping("/{id}")
    RegistroAlumnoDto obtenerPorId(@PathVariable("id") Long id);

    @GetMapping("/profesor/{idProfesor}")
    List<RegistroAlumnoDto> obtenerPorProfesor(@PathVariable("idProfesor") Long idProfesor);

    @GetMapping("/alumno/{idAlumno}")
    List<RegistroAlumnoDto> obtenerPorAlumno(@PathVariable("idAlumno") Long idAlumno);
    
    @GetMapping("/curso/{cursoId}/alumno/{idAlumno}")
    RegistroAlumnoDto obtenerPorCursoYAlumno(@PathVariable("cursoId") Long cursoId, @PathVariable("idAlumno") Long idAlumno);

    @GetMapping("/{id}/existe")
    Boolean verificarExistenciaPorId(@PathVariable("id") Long id);
}
