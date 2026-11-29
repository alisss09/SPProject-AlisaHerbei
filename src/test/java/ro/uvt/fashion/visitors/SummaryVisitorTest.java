package ro.uvt.fashion.visitors;

import org.junit.jupiter.api.Test;
import ro.uvt.fashion.models.DesignNote;
import ro.uvt.fashion.models.Fabric;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.models.ProductionCost;
import ro.uvt.fashion.models.SewingTime;
import ro.uvt.fashion.models.SketchImageProxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeout;

import java.time.Duration;

class SummaryVisitorTest {

    private FashionCollection buildCollection() {
        Garment garmentA = new Garment("Garment A", "Category A");
        garmentA.add(new Fabric("Material A", 0.1));
        garmentA.add(new Fabric("Material B", 1));
        garmentA.add(new ProductionCost(10));
        garmentA.add(new SewingTime(2));
        garmentA.add(new DesignNote("Note A"));
        garmentA.add(new SketchImageProxy("sketch-a.png"));

        Garment garmentB = new Garment("Garment B", "Category B");
        garmentB.add(new Fabric("Material A", 0.2));
        garmentB.add(new ProductionCost(5.5));

        Garment garmentC = new Garment("Garment C", "Category C");
        garmentC.add(new SewingTime(1.5));

        Look lookA = new Look("Look A", "Theme A");
        lookA.add(garmentA);
        lookA.add(garmentB);
        Look lookB = new Look("Look B", "Theme B");
        lookB.add(garmentC);

        FashionCollection collection = new FashionCollection("Collection A", "Season A", "Designer A");
        collection.add(lookA);
        collection.add(lookB);
        return collection;
    }

    @Test
    void addsUpTheWholeCollection() {
        SummaryVisitor visitor = new SummaryVisitor();
        buildCollection().accept(visitor);
        Summary summary = visitor.getSummary("Collection A");

        assertEquals(2, summary.getLooks());
        assertEquals(3, summary.getGarments());
        assertEquals(1, summary.getNotes());
        assertEquals(1, summary.getSketches());
        assertEquals(1.3, summary.getFabricMeters());
        assertEquals(15.5, summary.getProductionCost());
        assertEquals(3.5, summary.getSewingHours());
    }

    @Test
    void groupsFabricByMaterial() {
        SummaryVisitor visitor = new SummaryVisitor();
        buildCollection().accept(visitor);
        Summary summary = visitor.getSummary("Collection A");

        assertEquals(0.3, summary.getFabricByMaterial().get("Material A"));
        assertEquals(1.0, summary.getFabricByMaterial().get("Material B"));
    }

    @Test
    void summaryOfOneLook() {
        Look lookB = (Look) buildCollection().get(1);
        SummaryVisitor visitor = new SummaryVisitor();
        lookB.accept(visitor);
        Summary summary = visitor.getSummary(lookB.getName());

        assertEquals(1, summary.getLooks());
        assertEquals(1, summary.getGarments());
        assertEquals(1.5, summary.getSewingHours());
        assertEquals(0, summary.getProductionCost());
    }

    @Test
    void doesNotLoadSketches() {
        // the real SketchImage takes 2 seconds to load, the proxy should not load it
        assertTimeout(Duration.ofMillis(500), () -> buildCollection().accept(new SummaryVisitor()));
    }
}
