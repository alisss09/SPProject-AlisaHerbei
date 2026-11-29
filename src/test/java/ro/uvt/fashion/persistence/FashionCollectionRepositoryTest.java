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
        FashionCollection collection = new FashionCollection("Spring/Summer 2027", "SS27", "Alisa Herbei");
        Look look = new Look("Look 1", "Morning in Rome");
        Garment dress = new Garment("Linen midi dress", "Dress");
        dress.add(new Fabric("Linen", 2.5));
        dress.add(new SketchImageProxy("rochie_midi.png"));
        look.add(dress);
        collection.add(look);

        Integer id = collectionRepository.saveAndFlush(collection).getId();
        entityManager.clear(); // forget the cached objects, so we really read from the database

        FashionCollection loaded = collectionRepository.findById(id).orElseThrow();
        Look loadedLook = (Look) loaded.get(0);
        Garment loadedDress = (Garment) loadedLook.get(0);

        assertEquals("Morning in Rome", loadedLook.getTheme());
        assertEquals(2, loadedDress.getChildren().size());
        assertTrue(elementRepository.findById(loadedDress.getId()).isPresent());
    }
}
