package pe.edu.cibernext.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibernext.auth.entity.RolEntity;

import java.util.Optional;

public interface RolRepository extends JpaRepository<RolEntity, Long> {
    Optional<RolEntity> findByNombre(String nombre);
}
