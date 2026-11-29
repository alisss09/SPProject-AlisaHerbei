package ro.uvt.fashion.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollectionTreeTest {

    @Test
    void buildsValidTree() {
        FashionCollection collection = new FashionCollection("Spring/Summer 2027", "SS27", "Alisa Herbei");
        Look look = new Look("Look 1", "Morning in Rome");
        Garment dress = new Garment("Linen midi dress", "Dress");
        dress.add(new DesignNote("Relaxed fit, wooden buttons"));
        dress.add(new Fabric("Linen", 2.5));
        dress.add(new ProductionCost(45));
        dress.add(new SewingTime(6));
        look.add(dress);
        collection.add(look);

        assertEquals(1, collection.getChildren().size());
        assertEquals(dress, collection.get(0).get(0));
        assertEquals(4, dress.getChildren().size());
    }

    @Test
    void collectionAcceptsOnlyLooks() {
        FashionCollection collection = new FashionCollection("Test", "SS27", "Alisa");
        assertThrows(IllegalArgumentException.class, () -> collection.add(new Garment("Dress", "Dress")));
    }

    @Test
    void lookAcceptsOnlyGarments() {
        Look look = new Look("Look 1", "Test");
        assertThrows(IllegalArgumentException.class, () -> look.add(new Fabric("Silk", 1)));
    }

    @Test
    void garmentAcceptsOnlyDetails() {
        Garment garment = new Garment("Dress", "Dress");
        assertThrows(IllegalArgumentException.class, () -> garment.add(new Look("Look 1", "Test")));
    }

    @Test
    void detailsAreLeaves() {
        Fabric fabric = new Fabric("Silk", 1);
        assertThrows(UnsupportedOperationException.class, () -> fabric.add(new ProductionCost(10)));
    }

    @Test
    void jsonContainsElementType() throws Exception {
        Garment garment = new Garment("Dress", "Dress");
        garment.add(new Fabric("Linen", 2.5));
        String json = new ObjectMapper().writeValueAsString(garment);

        assertTrue(json.contains("\"type\":\"garment\""));
        assertTrue(json.contains("\"type\":\"fabric\""));
    }
}
