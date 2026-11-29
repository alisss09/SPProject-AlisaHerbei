package ro.uvt.fashion.persistence;

import org.springframework.stereotype.Component;
import ro.uvt.fashion.models.BaseElement;

import java.util.List;
import java.util.Optional;

@Component
public class ElementRepositoryAdapter implements CrudRepository<BaseElement, Integer> {

    private final ElementRepository elementRepository;

    public ElementRepositoryAdapter(ElementRepository elementRepository) {
        this.elementRepository = elementRepository;
    }

    @Override
    public List<BaseElement> findAll() {
        return elementRepository.findAll();
    }

    @Override
    public Optional<BaseElement> findById(Integer id) {
        return elementRepository.findById(id);
    }

    @Override
    public BaseElement save(BaseElement entity) {
        return elementRepository.save(entity);
    }

    @Override
    public void deleteById(Integer id) {
        elementRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return elementRepository.existsById(id);
    }
}
