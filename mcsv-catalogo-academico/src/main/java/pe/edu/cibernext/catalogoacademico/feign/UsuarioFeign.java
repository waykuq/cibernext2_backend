package pe.edu.cibernext.catalogoacademico.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.catalogoacademico.config.FeignTokenRelayConfig;
import pe.edu.cibernext.catalogoacademico.dto.feign.UsuarioDto;

import java.util.List;

@FeignClient(name = "mcsv-auth",contextId = "UsuarioFeign", path = "/api/usuarios", configuration = FeignTokenRelayConfig.class)
public interface UsuarioFeign {

    @GetMapping("/{id}")
    UsuarioDto obtenerUsuarioPorId(@PathVariable("id") Long id);

    @GetMapping
    List<UsuarioDto> listarUsuarios();

    @PostMapping
    UsuarioDto registrarUsuario(@RequestBody UsuarioDto dto);

    @PutMapping("/{id}")
   UsuarioDto actualizarUsuario(@PathVariable Long id, @RequestBody UsuarioDto dto);

    @DeleteMapping("/{id}")
    Void eliminarUsuario(@PathVariable Long id);

    @GetMapping("/buscar")
    List<UsuarioDto> buscarUsuariosPorFiltro(@RequestParam String filtro);
}
