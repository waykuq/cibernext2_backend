package pe.edu.cibernext.catalogoacademico.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.catalogoacademico.dto.CursoAlumnoAvanceDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadVistaDto;
import pe.edu.cibernext.catalogoacademico.service.CursoAvanceService;

@RestController
@RequestMapping("/api/avance")
@RequiredArgsConstructor
public class CursoAvanceController {

    private final CursoAvanceService cursoAvanceService;

    @GetMapping("/curso/{cursoId}/alumno/{alumnoId}")
    public ResponseEntity<CursoAlumnoAvanceDto> obtenerAvance(
            @PathVariable Long cursoId,
            @PathVariable Long alumnoId
    ) {
        return ResponseEntity.ok(cursoAvanceService.calcularAvance(cursoId, alumnoId));
    }

    @PostMapping("/registrar-vista")
    public ResponseEntity<String> registrarUnidadVista(@RequestBody UnidadVistaDto request) {
        cursoAvanceService.registrarUnidadVista(request);
        return ResponseEntity.ok("Unidad visualizada correctamente");
    }
}
