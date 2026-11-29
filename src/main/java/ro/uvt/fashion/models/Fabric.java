package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import ro.uvt.fashion.visitors.Visitor;

@Entity
@JsonTypeName("fabric")
public class Fabric extends GarmentDetail {

    private String material;
    private double meters;

    public Fabric() {
    }

    public Fabric(String material, double meters) {
        this.material = material;
        this.meters = meters;
    }

    public String getMaterial() {
        return material;
    }

    public double getMeters() {
        return meters;
    }

    @Override
    public void render() {
        System.out.println("      Fabric: " + material + ", " + meters + " m");
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
