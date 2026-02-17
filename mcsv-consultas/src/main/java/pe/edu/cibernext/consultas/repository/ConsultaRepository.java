package pe.edu.cibernext.consultas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.edu.cibernext.consultas.entity.ConsultaEntity;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<ConsultaEntity, Long> {

    // Buscar consultas por registro alumno
    @Query("""
        SELECT c FROM ConsultaEntity c
        WHERE c.consultaPadre IS NULL
        AND c.registroAlumnoId = :registroAlumnoId
    """)
    List<ConsultaEntity> findConsultasByRegistroAlumnoId(Long registroAlumnoId);

    // Buscar todas las consultas principales (sin padre)
    @Query("""
        SELECT c FROM ConsultaEntity c
        WHERE c.consultaPadre IS NULL
    """)
    List<ConsultaEntity> findAllConsultasPrincipales();

    // Buscar consultas por unidad de aprendizaje
    @Query("""
        SELECT c FROM ConsultaEntity c
        WHERE c.consultaPadre IS NULL
        AND c.unidadAprendizajeId = :idUnidad
    """)
    List<ConsultaEntity> findConsultasByUnidadAprendizaje(Long idUnidad);
    
    // Buscar consultas por lista de registro de alumno IDs
    @Query("""
        SELECT c FROM ConsultaEntity c
        WHERE c.consultaPadre IS NULL
        AND c.registroAlumnoId IN :registroAlumnoIds
    """)
    List<ConsultaEntity> findConsultasByRegistroAlumnoIdIn(List<Long> registroAlumnoIds);
}
