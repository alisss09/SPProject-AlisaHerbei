package ro.uvt.fashion.commands;

import org.springframework.stereotype.Component;
import ro.uvt.fashion.exceptions.ElementNotFoundException;
import ro.uvt.fashion.models.BaseElement;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.persistence.CrudRepository;

/**
 * Everything a command needs to do its job (the repositories).
 */
@Component
public class CommandContext {

    private final CrudRepository<FashionCollection, Integer> collectionsRepository;
    private final CrudRepository<BaseElement, Integer> elementsRepository;

    public CommandContext(CrudRepository<FashionCollection, Integer> collectionsRepository,
                          CrudRepository<BaseElement, Integer> elementsRepository) {
        this.collectionsRepository = collectionsRepository;
        this.elementsRepository = elementsRepository;
    }

    public CrudRepository<FashionCollection, Integer> getCollectionsRepository() {
        return collectionsRepository;
    }

    public CrudRepository<BaseElement, Integer> getElementsRepository() {
        return elementsRepository;
    }

    /**
     * Finds an element by id and checks it has the expected type
     * (for example, garments can only be added to a Look).
     */
    public <T extends BaseElement> T findElement(Integer id, Class<T> type) {
        return elementsRepository.findById(id)
                .filter(type::isInstance)
                .map(type::cast)
                .orElseThrow(() -> new ElementNotFoundException(
                        type.getSimpleName() + " with id " + id + " not found"));
    }
}
