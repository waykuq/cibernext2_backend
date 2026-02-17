package pe.edu.cibernext.catalogoacademico.dto.help;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConsultaJerarquicaHelpDto {
    private Long idConsulta;
    private Long autor; //id_usuario
    private String nombre; // nombre del id_usuario o autor
}
