package pe.edu.cibernext.auth.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.cibernext.auth.dto.UsuarioDto;
import pe.edu.cibernext.auth.entity.UsuarioEntity;

@Mapper(componentModel = "spring",uses = RolMapper.class)
public interface UsuarioMapper {


    UsuarioDto toDto(UsuarioEntity entity);

    UsuarioEntity toEntity(UsuarioDto dto);
}