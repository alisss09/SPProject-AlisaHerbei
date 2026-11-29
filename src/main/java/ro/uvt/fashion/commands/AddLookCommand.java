package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.requests.NewLookRequest;

public class AddLookCommand extends AddChildCommand<FashionCollection, Look> {

    private final NewLookRequest request;

    public AddLookCommand(CommandContext context, Integer collectionId, NewLookRequest request) {
        super(context, collectionId, FashionCollection.class);
        this.request = request;
    }

    @Override
    protected Look createChild() {
        request.validate();
        return new Look(request.name, request.theme);
    }
}
