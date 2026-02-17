package pe.edu.cibernext.catalogoacademico.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibernext.catalogoacademico.entity.TipoDocumentoEntity;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumentoEntity, Long> {
}