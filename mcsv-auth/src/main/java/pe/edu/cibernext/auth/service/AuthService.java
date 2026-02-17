package pe.edu.cibernext.auth.service;

import org.springframework.stereotype.Component;
import pe.edu.cibernext.auth.dto.UsuarioLoginDto;
import pe.edu.cibernext.auth.dto.UsuarioPasswordDto;
import pe.edu.cibernext.auth.dto.UsuarioRegisterDto;
import pe.edu.cibernext.auth.dto.UsuarioUpdateDto;
import pe.edu.cibernext.auth.entity.UsuarioEntity;

@Component
public interface AuthService {
    UsuarioEntity register(UsuarioRegisterDto usuario);
    UsuarioEntity login(UsuarioLoginDto usuario);
    String generatePasswordInitial();

    UsuarioEntity updateProfile(String email, UsuarioUpdateDto dto);
    void changePassword(String email, UsuarioPasswordDto dto);

    UsuarioEntity userFindById(Long id);
}