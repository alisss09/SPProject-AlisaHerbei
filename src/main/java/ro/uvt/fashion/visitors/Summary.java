package ro.uvt.fashion.visitors;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

/**
 * The result of the summary: totals for a collection or for a look.
 * For a collection we also keep one summary for each look (perLook).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Summary {

    private final String name;
    private final int looks;
    private final int garments;
    private final int notes;
    private final int sketches;
    private final double fabricMeters;
    private final double productionCost;
    private final double sewingHours;
    private final Map<String, Double> fabricByMaterial;
    private List<Summary> perLook;

    public Summary(String name, int looks, int garments, int notes, int sketches,
                   double fabricMeters, double productionCost, double sewingHours,
                   Map<String, Double> fabricByMaterial) {
        this.name = name;
        this.looks = looks;
        this.garments = garments;
        this.notes = notes;
        this.sketches = sketches;
        this.fabricMeters = round(fabricMeters);
        this.productionCost = round(productionCost);
        this.sewingHours = round(sewingHours);
        this.fabricByMaterial = fabricByMaterial;
        this.fabricByMaterial.replaceAll((material, meters) -> round(meters));
    }

    // 2 decimals, so we don't get things like 0.30000000000000004
    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public String getName() {
        return name;
    }

    public int getLooks() {
        return looks;
    }

    public int getGarments() {
        return garments;
    }

    public int getNotes() {
        return notes;
    }

    public int getSketches() {
        return sketches;
    }

    public double getFabricMeters() {
        return fabricMeters;
    }

    public double getProductionCost() {
        return productionCost;
    }

    public double getSewingHours() {
        return sewingHours;
    }

    public Map<String, Double> getFabricByMaterial() {
        return fabricByMaterial;
    }

    public List<Summary> getPerLook() {
        return perLook;
    }

    public void setPerLook(List<Summary> perLook) {
        this.perLook = perLook;
    }
}
