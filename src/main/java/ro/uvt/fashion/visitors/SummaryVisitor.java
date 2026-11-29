package ro.uvt.fashion.visitors;

import ro.uvt.fashion.models.DesignNote;
import ro.uvt.fashion.models.Fabric;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.models.ProductionCost;
import ro.uvt.fashion.models.SewingTime;
import ro.uvt.fashion.models.SketchImageProxy;

import java.util.TreeMap;

/**
 * Goes through the whole tree and adds up everything:
 * how many looks / garments, total fabric (also per material), total cost and sewing time.
 * Note: visiting a SketchImageProxy only counts it, the real image is NOT loaded.
 */
public class SummaryVisitor implements Visitor {

    private int looks;
    private int garments;
    private int notes;
    private int sketches;
    private double fabricMeters;
    private double productionCost;
    private double sewingHours;
    private final TreeMap<String, Double> fabricByMaterial = new TreeMap<>();

    @Override
    public void visit(FashionCollection collection) {
        // nothing to count for the collection itself
    }

    @Override
    public void visit(Look look) {
        looks++;
    }

    @Override
    public void visit(Garment garment) {
        garments++;
    }

    @Override
    public void visit(DesignNote note) {
        notes++;
    }

    @Override
    public void visit(SketchImageProxy sketch) {
        sketches++;
    }

    @Override
    public void visit(Fabric fabric) {
        fabricMeters += fabric.getMeters();
        fabricByMaterial.merge(fabric.getMaterial().trim(), fabric.getMeters(), Double::sum);
    }

    @Override
    public void visit(ProductionCost cost) {
        productionCost += cost.getAmount();
    }

    @Override
    public void visit(SewingTime time) {
        sewingHours += time.getHours();
    }

    public Summary getSummary(String name) {
        return new Summary(name, looks, garments, notes, sketches,
                fabricMeters, productionCost, sewingHours, new TreeMap<>(fabricByMaterial));
    }
}
