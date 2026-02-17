package pe.edu.cibernext.catalogoacademico.mapper;

import org.springframework.stereotype.Component;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeJerarquicoDto;
import pe.edu.cibernext.catalogoacademico.entity.UnidadAprendizajeEntity;
import java.util.stream.Collectors;

@Component
public class UnidadAprendizajeJerarquicoMapper {

    public static UnidadAprendizajeJerarquicoDto toDto(UnidadAprendizajeEntity entity) {
        UnidadAprendizajeJerarquicoDto dto = new UnidadAprendizajeJerarquicoDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        if (entity.getSubUnidades() != null) {
            dto.setSubUnidades(
                    entity.getSubUnidades().stream()
                            .map(UnidadAprendizajeJerarquicoMapper::toDto)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }




}
