package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import ro.uvt.fashion.visitors.Visitor;

@Entity
@JsonTypeName("note")
public class DesignNote extends GarmentDetail {

    private String text;

    public DesignNote() {
    }

    public DesignNote(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public void render() {
        System.out.println("      Note: " + text);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
