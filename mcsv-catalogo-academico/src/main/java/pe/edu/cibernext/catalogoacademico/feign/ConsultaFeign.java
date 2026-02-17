package pe.edu.cibernext.catalogoacademico.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibernext.catalogoacademico.config.FeignTokenRelayConfig;
import pe.edu.cibernext.catalogoacademico.dto.ConsultaPorUnidadAprendizajeDto;

import java.util.List;

@FeignClient(name = "mcsv-consultas", contextId = "ConsultaFeign", path = "/api/consultas", configuration = FeignTokenRelayConfig.class)
public interface ConsultaFeign {

    @GetMapping("/unidad/{idUnidad}/arbol")
    List<ConsultaPorUnidadAprendizajeDto> obtenerConsultasArbolPorUnidad(@PathVariable("idUnidad") Long idUnidad);
}

