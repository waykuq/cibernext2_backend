package pe.edu.cibernext.consultas.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.consultas.config.FeignTokenRelayConfig;
import pe.edu.cibernext.consultas.dto.feign.UnidadAprendizajeDto;

import java.util.List;

@FeignClient(name = "mcsv-catalogo-academico", contextId = "UnidadAprendizajeFeign", path = "/api/unidad-aprendizaje", configuration = FeignTokenRelayConfig.class)
public interface UnidadAprendizajeFeign {

    @GetMapping("/{id}")
    UnidadAprendizajeDto obtenerPorId(@PathVariable("id") Long id);

    @GetMapping
    List<UnidadAprendizajeDto> listarTodas();

    @GetMapping("/{id}/existe")
    Boolean verificarExistenciaPorId(@PathVariable("id") Long id);
}
