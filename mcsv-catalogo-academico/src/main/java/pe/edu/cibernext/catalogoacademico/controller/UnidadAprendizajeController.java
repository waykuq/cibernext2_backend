package pe.edu.cibernext.catalogoacademico.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibernext.catalogoacademico.dto.ConsultaPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.DocumentoPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeJerarquicoDto;
import pe.edu.cibernext.catalogoacademico.service.UnidadAprendizajeService;

import java.util.List;

@RestController
@RequestMapping("/api/unidad-aprendizaje")
@RequiredArgsConstructor
public class UnidadAprendizajeController {

    private final UnidadAprendizajeService unidadService;

    @GetMapping("/{id}")
    public ResponseEntity<UnidadAprendizajeDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(unidadService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<UnidadAprendizajeDto>> listarTodas() {
        return ResponseEntity.ok(unidadService.listarTodas());
    }

    @GetMapping("/{id}/existe")
    public ResponseEntity<Boolean> verificarExistenciaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(unidadService.verificarExistenciaPorId(id));
    }

    @GetMapping("/jerarquico/{id}")
    public ResponseEntity<UnidadAprendizajeJerarquicoDto> obtenerJerarquicoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(unidadService.buscarJerarquicoPorId(id));
    }

    @PostMapping
    public ResponseEntity<UnidadAprendizajeDto> registrar(@RequestBody UnidadAprendizajeDto dto) {
        return ResponseEntity.ok(unidadService.registrar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UnidadAprendizajeDto> actualizar(@RequestBody UnidadAprendizajeDto dto) {
        return ResponseEntity.ok(unidadService.actualizar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        unidadService.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/consultas")
    public ResponseEntity<List<ConsultaPorUnidadAprendizajeDto>> listarConsultasPorUnidad(
            @PathVariable("id") Long idUnidad) {
        return ResponseEntity.ok(unidadService.listarConsultasArbolPorUnidad(idUnidad));
    }

    @GetMapping("/{id}/documentos")
    public ResponseEntity<List<DocumentoPorUnidadAprendizajeDto>> listarDocumentos(
            @PathVariable("id") Long idUnidad) {
        return ResponseEntity.ok(unidadService.listarDocumentosPorUnidad(idUnidad));
    }

}
