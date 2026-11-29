package ro.uvt.fashion.persistence;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import ro.uvt.fashion.models.Fabric;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.models.SketchImageProxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks that a whole tree is saved and loaded back from the database
 * (uses an in-memory H2 database, not the real one).
 */
@DataJpaTest
class FashionCollectionRepositoryTest {

    @Autowired
    private FashionCollectionRepository collectionRepository;

    @Autowired
    private ElementRepository elementRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void savesAndLoadsWholeTree() {
        FashionCollection collection = new FashionCollection("Collection A", "Season A", "Designer A");
        Look look = new Look("Look A", "Theme A");
        Garment garment = new Garment("Garment A", "Category A");
        garment.add(new Fabric("Material A", 2.5));
        garment.add(new SketchImageProxy("sketch-a.png"));
        look.add(garment);
        collection.add(look);

        Integer id = collectionRepository.saveAndFlush(collection).getId();
        entityManager.clear(); // forget the cached objects, so we really read from the database

        FashionCollection loaded = collectionRepository.findById(id).orElseThrow();
        Look loadedLook = (Look) loaded.get(0);
        Garment loadedGarment = (Garment) loadedLook.get(0);

        assertEquals("Theme A", loadedLook.getTheme());
        assertEquals(2, loadedGarment.getChildren().size());
        assertTrue(elementRepository.findById(loadedGarment.getId()).isPresent());
    }
}
