package ro.uvt.fashion.requests;

/**
 * One request class for all the detail types.
 * "type" says what we create: note, sketch, fabric, cost or time,
 * and only the fields for that type need to be filled in.
 *
 * Examples:
 *   {"type": "note",   "text": "..."}
 *   {"type": "sketch", "url": "sketch.png"}
 *   {"type": "fabric", "material": "...", "meters": 2.5}
 *   {"type": "cost",   "amount": 45}
 *   {"type": "time",   "hours": 6}
 */
public class NewDetailRequest {

    public String type;
    public String text;
    public String url;
    public String material;
    public Double meters;
    public Double amount;
    public Double hours;
}
