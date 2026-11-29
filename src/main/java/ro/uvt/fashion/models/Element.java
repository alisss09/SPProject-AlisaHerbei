package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ro.uvt.fashion.visitors.Visitor;

/**
 * Common interface for every node in the collection tree (Composite pattern).
 * The "type" property is added to the JSON so the web page knows what kind of node it is.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
public interface Element {

    void render();

    void add(Element e);

    void remove(Element e);

    Element get(int index);

    void accept(Visitor visitor);
}
