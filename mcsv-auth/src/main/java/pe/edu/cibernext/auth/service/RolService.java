package pe.edu.cibernext.auth.service;

import pe.edu.cibernext.auth.dto.RolDto;
import java.util.List;

public interface RolService {
    List<RolDto> listarRoles();
}