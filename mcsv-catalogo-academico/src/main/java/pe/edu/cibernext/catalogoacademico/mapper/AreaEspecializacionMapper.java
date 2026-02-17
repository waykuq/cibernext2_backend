package pe.edu.cibernext.catalogoacademico.mapper;

import org.springframework.stereotype.Component;
import pe.edu.cibernext.catalogoacademico.dto.AreaEspecializacionDto;
import pe.edu.cibernext.catalogoacademico.entity.AreaEspecializacionEntity;
@Component
public class AreaEspecializacionMapper {

    public AreaEspecializacionDto toDto(AreaEspecializacionEntity entity) {
        if (entity == null) return null;

        AreaEspecializacionDto dto = new AreaEspecializacionDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

}
