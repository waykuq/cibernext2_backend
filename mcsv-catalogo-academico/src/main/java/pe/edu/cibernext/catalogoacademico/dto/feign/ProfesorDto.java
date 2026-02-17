package pe.edu.cibernext.catalogoacademico.dto.feign;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProfesorDto {
    private Long id;
    private String nombre;
    private String dni;
    private String apellido;
    private String telefono;
    private String email;
    private String password;
    private String codigoProfesor;
    private String correoProfesional;
    private String biografia;
    private String fotoPerfil;

    private Long rolId;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String rolNombre;
}
