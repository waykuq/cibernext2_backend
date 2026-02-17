package pe.edu.cibernext.consultas.dto.feign;

import lombok.Data;

@Data
public class UnidadAprendizajeDto {
    private Long id;
    private String nombre;
    private String codigo;
    private String descripcion;
    private Long cursoId;
    private String cursoNombre;
}
