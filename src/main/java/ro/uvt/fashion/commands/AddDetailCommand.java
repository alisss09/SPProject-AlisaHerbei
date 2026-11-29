package ro.uvt.fashion.commands;

import ro.uvt.fashion.factory.GarmentDetailFactory;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.models.GarmentDetail;
import ro.uvt.fashion.requests.NewDetailRequest;

public class AddDetailCommand extends AddChildCommand<Garment, GarmentDetail> {

    private final NewDetailRequest request;

    public AddDetailCommand(CommandContext context, Integer garmentId, NewDetailRequest request) {
        super(context, garmentId, Garment.class);
        this.request = request;
    }

    @Override
    protected GarmentDetail createChild() {
        return GarmentDetailFactory.create(request);
    }
}
