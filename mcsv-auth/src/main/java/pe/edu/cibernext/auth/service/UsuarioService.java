package pe.edu.cibernext.auth.service;

import pe.edu.cibernext.auth.dto.UsuarioDto;

import java.util.List;

public interface UsuarioService {

    UsuarioDto buscarPorId(Long id);
    void verificarExistenciaPorId(Long id);
    List<UsuarioDto> listarTodos();
    UsuarioDto registrar(UsuarioDto dto);
    UsuarioDto actualizar(UsuarioDto dto);
    void eliminarPorId(Long id);
    List<UsuarioDto> buscarPorFiltro(String filtro);

    UsuarioDto findByEmail(String email);

}
