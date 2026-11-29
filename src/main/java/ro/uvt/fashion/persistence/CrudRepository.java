package ro.uvt.fashion.persistence;

import java.util.List;
import java.util.Optional;

/**
 * Our own repository interface. The adapters below implement it
 * on top of the Spring Data JPA repositories (Adapter pattern).
 */
public interface CrudRepository<T, ID> {

    List<T> findAll();

    Optional<T> findById(ID id);

    T save(T entity);

    void deleteById(ID id);

    boolean existsById(ID id);
}
