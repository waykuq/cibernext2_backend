package pe.edu.cibernext.matricula.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibernext.matricula.entity.RegistroAlumnoEntity;

import java.util.List;
import java.util.Optional;

public interface RegistroAlumnoRepository extends JpaRepository<RegistroAlumnoEntity,Long> {
   /* Optional<RegistroAlumnoEntity> findByCursoIdAndIdAlumno(Long cursoId, Long alumnoId);*/

    Optional<RegistroAlumnoEntity> findByIdCursoAndIdAlumno(Long cursoId, Long alumnoId);

    // Buscar registros por profesor
    List<RegistroAlumnoEntity> findByIdProfesor(Long idProfesor);

    // Buscar registros por alumno
    List<RegistroAlumnoEntity> findByIdAlumno(Long idAlumno);

    //RegistroAlumnoEntity findByAlumnoIdAndCursoId(Long alumnoId, Long cursoId);


    /*
    @Query("""
        select r
        from RegistroAlumnoEntity r
        join r.alumno a
        join r.curso c
        join c.profesores p
        where lower(a.nombre) like lower(concat('%', :filtro, '%'))
           or lower(c.nombre) like lower(concat('%', :filtro, '%'))
           or lower(p.nombre) like lower(concat('%', :filtro, '%'))
    """)
    List<RegistroAlumnoEntity> buscarPorFiltro(@Param("filtro") String filtro);*/



}
