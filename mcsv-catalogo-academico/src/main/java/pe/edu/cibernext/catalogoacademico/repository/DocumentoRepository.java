package pe.edu.cibernext.catalogoacademico.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibernext.catalogoacademico.entity.DocumentoEntity;

import java.util.List;

public interface DocumentoRepository extends JpaRepository<DocumentoEntity, Long> {
    List<DocumentoEntity> findByUnidadAprendizajeId(Long unidadAprendizajeId);
}