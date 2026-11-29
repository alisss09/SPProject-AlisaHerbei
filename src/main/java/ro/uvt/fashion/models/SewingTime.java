package ro.uvt.fashion.models;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;

@Entity
@JsonTypeName("time")
public class SewingTime extends GarmentDetail {

    private double hours;

    public SewingTime() {
    }

    public SewingTime(double hours) {
        this.hours = hours;
    }

    public double getHours() {
        return hours;
    }

    @Override
    public void render() {
        System.out.println("      Sewing time: " + hours + " h");
    }
}
