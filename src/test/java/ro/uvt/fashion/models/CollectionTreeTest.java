package ro.uvt.fashion.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollectionTreeTest {

    @Test
    void buildsValidTree() {
        FashionCollection collection = new FashionCollection("Collection A", "Season A", "Designer A");
        Look look = new Look("Look A", "Theme A");
        Garment garment = new Garment("Garment A", "Category A");
        garment.add(new DesignNote("Note A"));
        garment.add(new Fabric("Material A", 2.5));
        garment.add(new ProductionCost(45));
        garment.add(new SewingTime(6));
        look.add(garment);
        collection.add(look);

        assertEquals(1, collection.getChildren().size());
        assertEquals(garment, collection.get(0).get(0));
        assertEquals(4, garment.getChildren().size());
    }

    @Test
    void collectionAcceptsOnlyLooks() {
        FashionCollection collection = new FashionCollection("Collection A", "Season A", "Designer A");
        assertThrows(IllegalArgumentException.class, () -> collection.add(new Garment("Garment A", "Category A")));
    }

    @Test
    void lookAcceptsOnlyGarments() {
        Look look = new Look("Look A", "Theme A");
        assertThrows(IllegalArgumentException.class, () -> look.add(new Fabric("Material B", 1)));
    }

    @Test
    void garmentAcceptsOnlyDetails() {
        Garment garment = new Garment("Garment A", "Category A");
        assertThrows(IllegalArgumentException.class, () -> garment.add(new Look("Look A", "Theme A")));
    }

    @Test
    void detailsAreLeaves() {
        Fabric fabric = new Fabric("Material B", 1);
        assertThrows(UnsupportedOperationException.class, () -> fabric.add(new ProductionCost(10)));
    }

    @Test
    void jsonContainsElementType() throws Exception {
        Garment garment = new Garment("Garment A", "Category A");
        garment.add(new Fabric("Material A", 2.5));
        String json = new ObjectMapper().writeValueAsString(garment);

        assertTrue(json.contains("\"type\":\"garment\""));
        assertTrue(json.contains("\"type\":\"fabric\""));
    }
}
