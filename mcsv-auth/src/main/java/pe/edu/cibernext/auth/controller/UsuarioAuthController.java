package pe.edu.cibernext.auth.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.auth.dto.UsuarioDto;
import pe.edu.cibernext.auth.dto.UsuarioPasswordDto;
import pe.edu.cibernext.auth.dto.UsuarioUpdateDto;
import pe.edu.cibernext.auth.jwt.JwtUtil;
import pe.edu.cibernext.auth.entity.UsuarioEntity;
import pe.edu.cibernext.auth.security.user.CustomUserDetails;
import pe.edu.cibernext.auth.service.AuthService;
import pe.edu.cibernext.auth.service.UsuarioService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsuarioAuthController {

    private final AuthService authService;
    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    @GetMapping("/me")
    public ResponseEntity<?> getProfile(
            @AuthenticationPrincipal Jwt  jwt) {

        UsuarioDto dto = usuarioService.findByEmail(jwt.getSubject());

        return ResponseEntity.ok(Map.of(
                "nombre",dto.getNombre(),
                "apellido",dto.getApellido(),
                "fotoPerfil",(dto.getFotoPerfil() != null
                        ? dto.getFotoPerfil()
                        : "No Ingresado (NULL)"),
                "nombreCompleto", dto.getNombre().concat(" ").concat(dto.getApellido()),
                "email", dto.getEmail(),
                "dni", dto.getDni(),
                "roles", dto.getRoles()
        ));
    }

    @GetMapping("/me2/{email}")
    public ResponseEntity<?> findByEmail(@PathVariable("email") String email) {
     //   UsuarioDto dto = usuarioService.findByEmail(jwt.getSubject());
        UsuarioDto dto = usuarioService.findByEmail(email);
        /*
        return ResponseEntity.ok(Map.of(
                "sub", jwt.getSubject(),
                "claims", jwt.getClaims()
        ));*/

        return ResponseEntity.ok(dto);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateProfile(
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestBody UsuarioUpdateDto dto) {
        try {
            UsuarioEntity updated = authService.updateProfile(user.getUsuario().getEmail(), dto);

            // Generar nuevo token con los datos actualizados
            Map<String, Object> claims = new HashMap<>();
            claims.put("roles", updated.getRoles());
            String newToken = jwtUtil.generateToken(updated.getEmail(), claims);

            return ResponseEntity.ok(Map.of(
                    "message", "Perfil actualizado con éxito",
                    "usuario", updated,
                    "token", newToken
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage())
            );
        }
    }


    @PutMapping("/update/password")
    public ResponseEntity<?> changePassword(
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestBody UsuarioPasswordDto dto) {
        try {
            authService.changePassword(user.getUsuario().getEmail(), dto);
            return ResponseEntity.ok(
                    Map.of("message", "Contraseña actualizada con éxito")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage())
            );
        }
    }
}