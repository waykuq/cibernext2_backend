package pe.edu.cibernext.catalogoacademico.service;


import pe.edu.cibernext.catalogoacademico.dto.DocumentoDto;

import java.util.List;

public interface DocumentoService {
    DocumentoDto buscarPorId(Long id);
    List<DocumentoDto> listarTodos();
    List<DocumentoDto> listarPorUnidad(Long unidadId);
    DocumentoDto registrar(DocumentoDto dto);
    DocumentoDto actualizar(DocumentoDto dto);
    void eliminar(Long id);
    List<DocumentoDto> listarDocumentosPorCurso(Long cursoId);
}