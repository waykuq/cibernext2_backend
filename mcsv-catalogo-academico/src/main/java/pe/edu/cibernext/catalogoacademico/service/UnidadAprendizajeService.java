package pe.edu.cibernext.catalogoacademico.service;

import pe.edu.cibernext.catalogoacademico.dto.ConsultaPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.DocumentoPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeJerarquicoDto;

import java.util.List;

public interface UnidadAprendizajeService {

    UnidadAprendizajeDto registrar(UnidadAprendizajeDto dto);
    UnidadAprendizajeDto actualizar(UnidadAprendizajeDto dto);
    void eliminarPorId(Long id);

    UnidadAprendizajeDto obtenerPorId(Long id);
    List<UnidadAprendizajeDto> listarTodas();
    Boolean verificarExistenciaPorId(Long id);

    UnidadAprendizajeJerarquicoDto buscarJerarquicoPorId(Long id);

    List<ConsultaPorUnidadAprendizajeDto> listarConsultasArbolPorUnidad(Long idUnidad);

    List<DocumentoPorUnidadAprendizajeDto> listarDocumentosPorUnidad(Long idUnidad);

}
