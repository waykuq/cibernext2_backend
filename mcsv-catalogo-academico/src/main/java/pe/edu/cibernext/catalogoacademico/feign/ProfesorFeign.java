package pe.edu.cibernext.catalogoacademico.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.catalogoacademico.config.FeignTokenRelayConfig;
import pe.edu.cibernext.catalogoacademico.dto.feign.ProfesorDto;

import java.util.List;

@FeignClient(name = "mcsv-auth",contextId = "ProfesorFeign", path = "/api/profesores", configuration = FeignTokenRelayConfig.class)
public interface ProfesorFeign {


    @PostMapping
    ProfesorDto registrarProfesor(@RequestBody ProfesorDto profesorrDto);

    @PutMapping("/{id}")
    ProfesorDto actualizarProfesor(@RequestBody ProfesorDto dto, @PathVariable("id") Long id);

    @GetMapping("/{id}")
    ProfesorDto obtenerProfesorPorId(@PathVariable("id") Long id);

    @GetMapping("/{id}/existe")
    Boolean verificarExistenciaPorId(@PathVariable("id") Long id);

    @GetMapping
    List<ProfesorDto> listarProfesores();

    @DeleteMapping("/{id}")
    Void eliminarProfesor(@PathVariable("id") Long id);

}
