package ro.uvt.fashion.models;

import java.util.concurrent.TimeUnit;

/**
 * The "real" sketch. Loading it is slow (we simulate this with a sleep),
 * so it is only created by SketchImageProxy when it is really needed.
 * It is not an entity - only the proxy is saved in the database.
 */
public class SketchImage {

    private final String url;

    public SketchImage(String url) {
        this.url = url;
        System.out.println("Loading sketch " + url + " ...");
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getUrl() {
        return url;
    }

    public void render() {
        System.out.println("      Sketch: " + url);
    }
}
