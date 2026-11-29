package ro.uvt.fashion.persistence;

import org.springframework.stereotype.Component;
import ro.uvt.fashion.models.FashionCollection;

import java.util.List;
import java.util.Optional;

@Component
public class FashionCollectionRepositoryAdapter implements CrudRepository<FashionCollection, Integer> {

    private final FashionCollectionRepository fashionCollectionRepository;

    public FashionCollectionRepositoryAdapter(FashionCollectionRepository fashionCollectionRepository) {
        this.fashionCollectionRepository = fashionCollectionRepository;
    }

    @Override
    public List<FashionCollection> findAll() {
        return fashionCollectionRepository.findAll();
    }

    @Override
    public Optional<FashionCollection> findById(Integer id) {
        return fashionCollectionRepository.findById(id);
    }

    @Override
    public FashionCollection save(FashionCollection entity) {
        return fashionCollectionRepository.save(entity);
    }

    @Override
    public void deleteById(Integer id) {
        fashionCollectionRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return fashionCollectionRepository.existsById(id);
    }
}
