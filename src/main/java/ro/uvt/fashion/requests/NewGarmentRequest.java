package ro.uvt.fashion.requests;

public class NewGarmentRequest {

    public String name;
    public String category;

    public void validate() {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Garment name is required");
        }
    }
}
