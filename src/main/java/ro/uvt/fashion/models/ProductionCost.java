package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import ro.uvt.fashion.visitors.Visitor;

@Entity
@JsonTypeName("cost")
public class ProductionCost extends GarmentDetail {

    private double amount;

    public ProductionCost() {
    }

    public ProductionCost(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public void render() {
        System.out.println("      Cost: " + amount + " $");
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
