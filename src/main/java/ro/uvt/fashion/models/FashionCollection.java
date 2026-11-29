package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import ro.uvt.fashion.visitors.Visitor;

/**
 * Root of the tree. A collection contains only looks.
 * (Named FashionCollection so it doesn't clash with java.util.Collection.)
 */
@Entity
@Table(name = "fashion_collection")
@JsonTypeName("collection")
public class FashionCollection extends CompositeElement {

    private String season;
    private String designer;

    public FashionCollection() {
    }

    public FashionCollection(String name, String season, String designer) {
        super(name);
        this.season = season;
        this.designer = designer;
    }

    public String getSeason() {
        return season;
    }

    public String getDesigner() {
        return designer;
    }

    @Override
    protected boolean canContain(Element e) {
        return e instanceof Look;
    }

    @Override
    public void render() {
        System.out.println("Collection: " + getName() + " (" + season + ") by " + designer);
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
