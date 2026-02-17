package pe.edu.cibernext.catalogoacademico.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibernext.catalogoacademico.dto.CursoAlumnoAvanceDto;
import pe.edu.cibernext.catalogoacademico.dto.RegistroAlumnoResponseDto;
import pe.edu.cibernext.catalogoacademico.dto.UnidadVistaDto;
import pe.edu.cibernext.catalogoacademico.entity.UnidadVista;
import pe.edu.cibernext.catalogoacademico.feign.RegistroAlumnoFeign;
import pe.edu.cibernext.catalogoacademico.mapper.UnidadVistaMapper;
import pe.edu.cibernext.catalogoacademico.repository.UnidadAprendizajeRepository;
import pe.edu.cibernext.catalogoacademico.repository.UnidadVistaRepository;
import pe.edu.cibernext.catalogoacademico.service.CursoAvanceService;

@Service
@RequiredArgsConstructor
public class CursoAvanceServiceImpl implements CursoAvanceService {

    private final UnidadVistaRepository vistaRepo;
    private final RegistroAlumnoFeign registroAlumnoFeign;
    private final UnidadAprendizajeRepository unidadRepo;

    @Override
    public CursoAlumnoAvanceDto calcularAvance(Long cursoId, Long alumnoId) {
        RegistroAlumnoResponseDto registro = registroAlumnoFeign.obtenerPorCursoYAlumno(cursoId, alumnoId);

        long total = unidadRepo.countByCursoId(cursoId);
        int vistas = vistaRepo.countByRegistroAlumnoId(registro.getId());

        int porcentaje = total == 0 ? 0 : (int) ((vistas * 100.0) / total);

        return CursoAlumnoAvanceDto.builder()
                .porcentajeAvance(porcentaje)
                .totalUnidades(total)
                .unidadesVistas(vistas)
                .build();
    }

    @Override
    public void registrarUnidadVista(UnidadVistaDto request) {
        RegistroAlumnoResponseDto registro = registroAlumnoFeign.obtenerPorCursoYAlumno(request.getCursoId(), request.getAlumnoId());


        boolean yaVista = vistaRepo.existsByUnidadAprendizajeIdAndRegistroAlumnoId(
                request.getUnidadAprendizajeId(), registro.getId());

        if (!yaVista) {
            UnidadVista vista = UnidadVistaMapper.toEntity(request, registro.getId());
            vistaRepo.save(vista);
        }
    }
}
