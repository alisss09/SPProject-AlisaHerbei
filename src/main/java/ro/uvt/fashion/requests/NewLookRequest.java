package ro.uvt.fashion.requests;

public class NewLookRequest {

    public String name;
    public String theme;

    public void validate() {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Look name is required");
        }
    }
}
