package pe.edu.cibernext.catalogoacademico.dto;

import lombok.Data;

@Data
public class UnidadAprendizajeDto {
    private Long id;
    private String nombre;
    private String codigo;
    private String descripcion;
    private String estado;
    private Long cursoId;
    private String cursoNombre;
}
