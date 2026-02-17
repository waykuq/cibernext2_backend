package pe.edu.cibernext.consultas.dto.feign;

import lombok.Data;

@Data
public class ProfesorDto {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private String email;
    private String password;
    private String fotoPerfil;
    private String especialidad;
    private String grado;
    private Long rolId;
}
