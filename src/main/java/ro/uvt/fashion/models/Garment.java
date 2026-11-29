package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import ro.uvt.fashion.visitors.Visitor;

/**
 * A piece of clothing (dress, jacket, hat...). A garment contains only details.
 */
@Entity
@JsonTypeName("garment")
public class Garment extends CompositeElement {

    private String category;

    public Garment() {
    }

    public Garment(String name, String category) {
        super(name);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    @Override
    protected boolean canContain(Element e) {
        return e instanceof GarmentDetail;
    }

    @Override
    public void render() {
        System.out.println("    Garment: " + getName() + " [" + category + "]");
        for (Element e : getChildren()) {
            e.render();
        }
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        acceptChildren(visitor);
    }
}
