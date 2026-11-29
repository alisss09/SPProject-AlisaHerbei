package ro.uvt.fashion.requests;

public class NewCollectionRequest {

    public String name;
    public String season;
    public String designer;

    public void validate() {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Collection name is required");
        }
    }
}
