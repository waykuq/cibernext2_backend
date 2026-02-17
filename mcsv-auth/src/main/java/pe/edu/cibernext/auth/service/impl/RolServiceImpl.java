package pe.edu.cibernext.auth.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.auth.dto.RolDto;
import pe.edu.cibernext.auth.mapper.RolMapper;
import pe.edu.cibernext.auth.repository.RolRepository;
import pe.edu.cibernext.auth.service.RolService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;
    private final RolMapper rolMapper;

    @Override
    public List<RolDto> listarRoles() {
        return rolRepository.findAll()
                .stream()
                .map(rolMapper::toDto)
                .collect(Collectors.toList());
    }
}
