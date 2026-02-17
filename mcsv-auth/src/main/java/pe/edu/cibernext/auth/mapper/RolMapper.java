package pe.edu.cibernext.auth.mapper;

import org.mapstruct.Mapper;
import pe.edu.cibernext.auth.dto.RolDto;
import pe.edu.cibernext.auth.entity.RolEntity;

@Mapper(componentModel = "spring")
public interface RolMapper {
    RolDto toDto(RolEntity entity);
    RolEntity toEntity(RolDto dto);
}