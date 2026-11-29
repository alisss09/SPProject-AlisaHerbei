package ro.uvt.fashion.factory;

import ro.uvt.fashion.models.DesignNote;
import ro.uvt.fashion.models.Fabric;
import ro.uvt.fashion.models.GarmentDetail;
import ro.uvt.fashion.models.ProductionCost;
import ro.uvt.fashion.models.SewingTime;
import ro.uvt.fashion.models.SketchImageProxy;
import ro.uvt.fashion.requests.NewDetailRequest;

/**
 * Factory pattern: creates the right kind of garment detail
 * based on the "type" field from the request.
 */
public class GarmentDetailFactory {

    private GarmentDetailFactory() {
    }

    public static GarmentDetail create(NewDetailRequest request) {
        if (request.type == null || request.type.isBlank()) {
            throw new IllegalArgumentException("Detail type is required");
        }

        return switch (request.type.toLowerCase()) {
            case "note" -> new DesignNote(requireText(request.text, "text"));
            case "sketch" -> new SketchImageProxy(requireText(request.url, "url"));
            case "fabric" -> new Fabric(requireText(request.material, "material"),
                    requirePositive(request.meters, "meters"));
            case "cost" -> new ProductionCost(requirePositive(request.amount, "amount"));
            case "time" -> new SewingTime(requirePositive(request.hours, "hours"));
            default -> throw new IllegalArgumentException("Unknown detail type: " + request.type
                    + " (use note, sketch, fabric, cost or time)");
        };
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Field '" + field + "' is required");
        }
        return value;
    }

    private static double requirePositive(Double value, String field) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Field '" + field + "' must be a positive number");
        }
        return value;
    }
}
