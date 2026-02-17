package pe.edu.cibernext.catalogoacademico.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.cibernext.catalogoacademico.dto.feign.UsuarioDto;
import pe.edu.cibernext.catalogoacademico.feign.UsuarioFeign;

@RestController
@RequestMapping("api/prueba")
@RequiredArgsConstructor
public class PruebaController {

    private final UsuarioFeign usuarioFeign;

    @GetMapping("usuario/{id}")
    public UsuarioDto findByEmail(@PathVariable("id")  Long id){
        return usuarioFeign.obtenerUsuarioPorId(id);
    }
}
