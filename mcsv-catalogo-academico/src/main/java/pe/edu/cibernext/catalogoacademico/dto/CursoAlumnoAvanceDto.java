package pe.edu.cibernext.catalogoacademico.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoAlumnoAvanceDto {
    private long porcentajeAvance;
    private long totalUnidades;
    private long unidadesVistas;
}