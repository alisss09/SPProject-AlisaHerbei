package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import ro.uvt.fashion.visitors.Visitor;

/**
 * One outfit shown on the runway. A look contains only garments.
 */
@Entity
@JsonTypeName("look")
public class Look extends CompositeElement {

    private String theme;

    public Look() {
    }

    public Look(String name, String theme) {
        super(name);
        this.theme = theme;
    }

    public String getTheme() {
        return theme;
    }

    @Override
    protected boolean canContain(Element e) {
        return e instanceof Garment;
    }

    @Override
    public void render() {
        System.out.println("  Look: " + getName() + " - " + theme);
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
