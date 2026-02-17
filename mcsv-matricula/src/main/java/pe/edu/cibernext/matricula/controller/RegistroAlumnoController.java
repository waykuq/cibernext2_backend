package pe.edu.cibernext.matricula.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.matricula.dto.RegistroAlumnoRequestDto;
import pe.edu.cibernext.matricula.dto.RegistroAlumnoResponseDto;
import pe.edu.cibernext.matricula.service.RegistroAlumnoService;

import java.util.List;

@RestController
@RequestMapping("/api/registro-alumno")
@RequiredArgsConstructor
public class RegistroAlumnoController {

    private final RegistroAlumnoService registroService;

    @PostMapping
    public ResponseEntity<RegistroAlumnoResponseDto> registrar(@RequestBody RegistroAlumnoRequestDto request) {
        RegistroAlumnoResponseDto response = registroService.registrar(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<RegistroAlumnoResponseDto>> listar() {
        return ResponseEntity.ok(registroService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroAlumnoResponseDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(registroService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        registroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<RegistroAlumnoResponseDto>> buscarPorFiltro(@RequestParam("filtro") String filtro) {
        return ResponseEntity.ok(registroService.buscarPorFiltro(filtro));
    }

    @GetMapping("/profesor/{idProfesor}")
    public ResponseEntity<List<RegistroAlumnoResponseDto>> obtenerPorProfesor(@PathVariable Long idProfesor) {
        return ResponseEntity.ok(registroService.obtenerPorProfesor(idProfesor));
    }

    @GetMapping("/alumno/{idAlumno}")
    public ResponseEntity<List<RegistroAlumnoResponseDto>> obtenerPorAlumno(@PathVariable Long idAlumno) {
        return ResponseEntity.ok(registroService.obtenerPorAlumno(idAlumno));
    }

    @GetMapping("/curso/{cursoId}/alumno/{idAlumno}")
    public ResponseEntity<RegistroAlumnoResponseDto> obtenerPorCursoYAlumno(
            @PathVariable Long cursoId, 
            @PathVariable Long idAlumno) {
        return ResponseEntity.ok(registroService.obtenerPorCursoYAlumno(cursoId, idAlumno));
    }

    @GetMapping("/{id}/existe")
    public ResponseEntity<Boolean> verificarExistenciaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(registroService.verificarExistenciaPorId(id));
    }

}
