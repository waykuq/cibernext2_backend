package pe.edu.cibernext.catalogoacademico.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.cibernext.catalogoacademico.dto.ConsultaPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.DocumentoPorUnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadAprendizajeJerarquicoDto;
import pe.edu.cibernext.catalogoacademico.entity.CursoEntity;
import pe.edu.cibernext.catalogoacademico.entity.UnidadAprendizajeEntity;
import pe.edu.cibernext.catalogoacademico.feign.ConsultaFeign;
import pe.edu.cibernext.catalogoacademico.mapper.UnidadAprendizajeJerarquicoMapper;
import pe.edu.cibernext.catalogoacademico.mapper.UnidadAprendizajeMapper;
import pe.edu.cibernext.catalogoacademico.repository.CursoRepository;
import pe.edu.cibernext.catalogoacademico.repository.UnidadAprendizajeRepository;
import pe.edu.cibernext.catalogoacademico.service.UnidadAprendizajeService;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UnidadAprendizajeServiceImpl implements UnidadAprendizajeService {

    private final UnidadAprendizajeRepository unidadRepo;
    private final CursoRepository cursoRepo;
    private final UnidadAprendizajeMapper mapper;
    private final ConsultaFeign consultaFeign;


    @Override
    public UnidadAprendizajeDto registrar(UnidadAprendizajeDto dto) {
        CursoEntity curso = cursoRepo.findById(dto.getCursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        UnidadAprendizajeEntity entity = mapper.toEntity(dto, curso);
        return mapper.toDto(unidadRepo.save(entity));
    }

    @Override
    public UnidadAprendizajeDto actualizar(UnidadAprendizajeDto dto) {
        UnidadAprendizajeEntity existente = unidadRepo.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Unidad no encontrada"));

        CursoEntity curso = cursoRepo.findById(dto.getCursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        UnidadAprendizajeEntity actualizado = mapper.toEntity(dto, curso);
        actualizado.setId(existente.getId());

        return mapper.toDto(unidadRepo.save(actualizado));
    }

    @Override
    public void eliminarPorId(Long id) {
        unidadRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public UnidadAprendizajeDto obtenerPorId(Long id) {
        UnidadAprendizajeEntity entity = unidadRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad no encontrada con ID: " + id));
        return UnidadAprendizajeMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadAprendizajeDto> listarTodas() {
        return unidadRepo.findAll().stream()
                .map(UnidadAprendizajeMapper::toDto)
                .toList();
    }

    @Override
    public Boolean verificarExistenciaPorId(Long id) {
        return unidadRepo.existsById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public UnidadAprendizajeJerarquicoDto buscarJerarquicoPorId(Long id) {
        UnidadAprendizajeEntity entity = unidadRepo.findWithTreeById(id)
                .orElseThrow(() -> new RuntimeException("Unidad no encontrada"));
        return UnidadAprendizajeJerarquicoMapper.toDto(entity);
    }

    @Override
    public List<ConsultaPorUnidadAprendizajeDto> listarConsultasArbolPorUnidad(Long idUnidad) {
        if (!unidadRepo.existsById(idUnidad)) {
            throw new RuntimeException("Unidad de aprendizaje no encontrada con ID: " + idUnidad);
        }
        return consultaFeign.obtenerConsultasArbolPorUnidad(idUnidad);
    }

    @Override
    public List<DocumentoPorUnidadAprendizajeDto> listarDocumentosPorUnidad(Long idUnidad) {
        if (!unidadRepo.existsById(idUnidad)) {
            throw new RuntimeException("Unidad de aprendizaje no encontrada con ID: " + idUnidad);
        }
        var documentos = unidadRepo.listarDocumentosPorUnidad(idUnidad);
        return UnidadAprendizajeMapper.toDocumentoList(documentos);
    }
}
