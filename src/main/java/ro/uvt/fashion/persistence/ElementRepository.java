package ro.uvt.fashion.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.fashion.models.BaseElement;

/**
 * Used to find any node of the tree by id (a look, a garment...).
 */
@Repository
public interface ElementRepository extends JpaRepository<BaseElement, Integer> {
}
