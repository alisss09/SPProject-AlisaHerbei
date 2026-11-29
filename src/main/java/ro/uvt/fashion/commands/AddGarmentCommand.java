package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.requests.NewGarmentRequest;

public class AddGarmentCommand extends AddChildCommand<Look, Garment> {

    private final NewGarmentRequest request;

    public AddGarmentCommand(CommandContext context, Integer lookId, NewGarmentRequest request) {
        super(context, lookId, Look.class);
        this.request = request;
    }

    @Override
    protected Garment createChild() {
        request.validate();
        return new Garment(request.name, request.category);
    }
}
