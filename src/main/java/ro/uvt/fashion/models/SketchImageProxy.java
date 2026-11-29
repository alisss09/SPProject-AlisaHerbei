package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import ro.uvt.fashion.visitors.Visitor;

/**
 * Proxy pattern: keeps only the url of the sketch and creates the real
 * SketchImage (slow to load) the first time render() is called.
 */
@Entity
@JsonTypeName("sketch")
public class SketchImageProxy extends GarmentDetail {

    private String url;

    @Transient
    private SketchImage realImage;

    public SketchImageProxy() {
    }

    public SketchImageProxy(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    private SketchImage loadImage() {
        if (realImage == null) {
            realImage = new SketchImage(url);
        }
        return realImage;
    }

    @Override
    public void render() {
        loadImage().render();
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
