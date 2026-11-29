package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

/**
 * Base entity for all the elements in the tree.
 * By default an element is a leaf, so add/remove/get are not supported.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public abstract class BaseElement implements Element {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    public Integer getId() {
        return id;
    }

    @Override
    public void add(Element e) {
        throw new UnsupportedOperationException(getClass().getSimpleName() + " cannot have children");
    }

    @Override
    public void remove(Element e) {
        throw new UnsupportedOperationException(getClass().getSimpleName() + " cannot have children");
    }

    @Override
    public Element get(int index) {
        throw new UnsupportedOperationException(getClass().getSimpleName() + " cannot have children");
    }
}
