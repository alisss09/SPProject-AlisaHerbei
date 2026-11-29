package ro.uvt.fashion.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import ro.uvt.fashion.visitors.Visitor;

import java.util.ArrayList;
import java.util.List;

/**
 * An element that has a name and can contain other elements (the "composite" in Composite).
 * Each subclass decides what kind of children it accepts in canContain().
 */
@Entity
public abstract class CompositeElement extends BaseElement {

    private String name;

    @OneToMany(targetEntity = BaseElement.class, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn
    private List<Element> children = new ArrayList<>();

    protected CompositeElement() {
    }

    protected CompositeElement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Element> getChildren() {
        return children;
    }

    protected abstract boolean canContain(Element e);

    @Override
    public void add(Element e) {
        if (!canContain(e)) {
            throw new IllegalArgumentException(getClass().getSimpleName()
                    + " cannot contain " + e.getClass().getSimpleName());
        }
        children.add(e);
    }

    @Override
    public void remove(Element e) {
        children.remove(e);
    }

    @Override
    public Element get(int index) {
        return children.get(index);
    }

    /**
     * Sends the visitor to all the children (used by accept() in the subclasses).
     */
    protected void acceptChildren(Visitor visitor) {
        for (Element e : children) {
            e.accept(visitor);
        }
    }

    @Override
    public void render() {
        System.out.println(name);
        for (Element e : children) {
            e.render();
        }
    }
}
