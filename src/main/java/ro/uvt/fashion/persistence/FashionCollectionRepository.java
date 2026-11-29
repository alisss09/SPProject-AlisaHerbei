package ro.uvt.fashion.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.fashion.models.FashionCollection;

@Repository
public interface FashionCollectionRepository extends JpaRepository<FashionCollection, Integer> {
}
