package pe.edu.cibernext.catalogoacademico.dto.feign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDto {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;

    private String telefono;
    private String fotoPerfil;
    private String password;

    private Set<RolDto> roles;


}