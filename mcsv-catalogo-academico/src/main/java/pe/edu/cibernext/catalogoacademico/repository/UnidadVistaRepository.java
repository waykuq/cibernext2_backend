package pe.edu.cibernext.catalogoacademico.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibernext.catalogoacademico.entity.UnidadVista;

public interface UnidadVistaRepository extends JpaRepository<UnidadVista, Long> {

    int countByRegistroAlumnoId(Long registroAlumnoId);

    boolean existsByUnidadAprendizajeIdAndRegistroAlumnoId(Long unidadId, Long registroAlumnoId);
}
