package pe.edu.cibernext.catalogoacademico.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibernext.catalogoacademico.config.FeignTokenRelayConfig;
import pe.edu.cibernext.catalogoacademico.dto.RegistroAlumnoResponseDto;

@FeignClient(name = "mcsv-matricula",contextId = "RegistroAlumnoFeign", path = "/api/registro-alumno", configuration = FeignTokenRelayConfig.class)
public interface RegistroAlumnoFeign {


    @GetMapping("/curso/{cursoId}/alumno/{idAlumno}")
    RegistroAlumnoResponseDto obtenerPorCursoYAlumno(
            @PathVariable Long cursoId,
            @PathVariable Long idAlumno);
}
