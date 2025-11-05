package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Repositories;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities.ProductosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductosRepository extends JpaRepository<ProductosEntity, Long> {
    boolean existsByNombre(String nombre);
    Optional<ProductosEntity> findByNombre(String nombre);
}