package pe.edu.cibernext.matricula.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibernext.matricula.config.FeignTokenRelayConfig;
import pe.edu.cibernext.matricula.dto.feign.AlumnoDto;
import pe.edu.cibernext.matricula.dto.feign.CursoDto;

@FeignClient(name = "mcsv-catalogo-academico",contextId = "CursoFeign", path = "/api/cursos", configuration = FeignTokenRelayConfig.class)
public interface CursoFeign {


    @GetMapping("/{id}")
    CursoDto obtenerPorId(@PathVariable("id") Long id);

    @GetMapping("/{id}/existe")
    Boolean verificarExistenciaPorId(@PathVariable("id") Long id);


}
