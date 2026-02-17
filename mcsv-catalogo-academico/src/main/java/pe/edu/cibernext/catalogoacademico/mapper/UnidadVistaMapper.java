package pe.edu.cibernext.catalogoacademico.mapper;

import pe.edu.cibernext.catalogoacademico.dto.UnidadVistaDto;
import pe.edu.cibernext.catalogoacademico.entity.UnidadVista;

public class UnidadVistaMapper {

    public static UnidadVista toEntity(UnidadVistaDto dto, Long registroAlumnoId) {
        return UnidadVista.builder()
                .unidadAprendizajeId(dto.getUnidadAprendizajeId())
                .registroAlumnoId(registroAlumnoId)
                .build();
    }
}
